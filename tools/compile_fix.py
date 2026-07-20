#!/usr/bin/env python3
"""Fix common compile errors for NeoForge 1.21.1."""

import re
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1] / "src" / "main" / "java"

EXTRA_REPLACEMENTS = [
    ("m_8107_", "aiStep"),
    ("m_6075_", "travel"),
    ("m_7380_", "addAdditionalSaveData"),
    ("m_7378_", "readAdditionalSaveData"),
    ("m_6210_", "refreshDimensions"),
    ("m_6153_", "tickDeath"),
    ("m_6037_", "createNavigation"),
    ("m_142535_", "causeFallDamage"),
    ("m_6094_", "isPushable"),
    ("m_7324_", "push"),
    ("m_7840_", "checkFallDamage"),
    ("m_7515_", "getAmbientSound"),
    ("m_7355_", "playStepSound"),
    ("m_5496_", "playSound"),
    ("m_7975_", "getHurtSound"),
    ("m_5592_", "getDeathSound"),
    ("m_7106_", "addParticle"),
    ("m_5594_", "playSound"),
    ("m_7785_", "playSeededSound"),
    ("m_6593_", "setCustomName"),
    ("m_9598_", "registryAccess"),
    ("m_284310_", "createNavigation"),
    ("m_280658_", "instrument"),
    ("m_60918_", "sound"),
    ("m_60913_", "strength"),
    ("m_7753_", "getLightBlock"),
    ("BlockBehaviour.Properties.getNavigation()", "BlockBehaviour.Properties.of()"),
    ("BuiltInRegistries.SOUND_EVENT.getValue(", "BuiltInRegistries.SOUND_EVENT.get("),
    ("new ResourceLocation(", "ResourceLocation.parse("),
    ("createBlockStateDefinition(", "getDrops("),
    ("super.createBlockStateDefinition(", "super.getDrops("),
    ("this.discard(Entity.RemovalReason.KILLED)", "this.discard()"),
    ("this.dropExperience()", "this.dropExperience(null)"),
    ("TickEvent.PlayerTickEvent", "PlayerTickEvent.Post"),
    ("TickEvent.LevelTickEvent", "LevelTickEvent.Post"),
    ("event.player", "event.getEntity()"),
]

IMPORTS = {
    "BuiltInRegistries": "import net.minecraft.core.registries.BuiltInRegistries;",
    "Vec3": "import net.minecraft.world.phys.Vec3;",
    "Item.TooltipContext": "import net.minecraft.world.item.Item;",
}


def add_import_after_package(text: str, imp: str) -> str:
    if imp in text:
        return text
    return re.sub(
        r"(package [^;]+;\n)",
        rf"\1\n{imp}\n",
        text,
        count=1,
    )


def ensure_imports(text: str) -> str:
    if "BuiltInRegistries" in text:
        text = add_import_after_package(text, "import net.minecraft.core.registries.BuiltInRegistries;")
    if "PlayerTickEvent.Post" in text:
        text = add_import_after_package(text, "import net.neoforged.neoforge.event.tick.PlayerTickEvent;")
    if "LevelTickEvent.Post" in text:
        text = add_import_after_package(text, "import net.neoforged.neoforge.event.tick.LevelTickEvent;")
    if re.search(r"public void travel\(Vec3", text):
        text = add_import_after_package(text, "import net.minecraft.world.phys.Vec3;")
    if "Item.TooltipContext" in text:
        text = add_import_after_package(text, "import net.minecraft.world.item.Item;")
    return text


def fix_define_synched_data(text: str) -> str:
    text = re.sub(
        r"protected void defineSynchedData\(\)\s*\{\s*super\.defineSynchedData\(\);",
        "protected void defineSynchedData(SynchedEntityData.Builder builder) {\n        super.defineSynchedData(builder);",
        text,
    )

    def repl_set(match: re.Match) -> str:
        accessor, value = match.group(1), match.group(2)
        return f"builder.define({accessor}, {value})"

    in_define = False
    lines = []
    for line in text.splitlines():
        if "protected void defineSynchedData(SynchedEntityData.Builder builder)" in line:
            in_define = True
        elif in_define and line.strip().startswith("}"):
            in_define = False
        if in_define:
            line = re.sub(
                r"this\.entityData\.set\((\w+), \(Object\)(.+?)\);",
                r"builder.define(\1, \2);",
                line,
            )
        lines.append(line)
    return "\n".join(lines) + ("\n" if text.endswith("\n") else "")


def fix_travel(text: str) -> str:
    text = re.sub(
        r"public void travel\(\)\s*\{\s*super\.travel\(\);",
        "public void travel(Vec3 travelVector) {\n        super.travel(travelVector);",
        text,
    )
    return text


def fix_dimensions(text: str) -> str:
    text = text.replace(
        "public EntityDimensions getDimensions(Pose ",
        "protected EntityDimensions getDefaultDimensions(Pose ",
    )
    text = text.replace(
        "return super.getDimensions(",
        "return super.getDefaultDimensions(",
    )
    return text


def fix_entity_data_set(text: str) -> str:
    return re.sub(
        r"this\.entityData\.set\((\w+), \(Object\)(.+?)\)",
        r"this.entityData.set(\1, \2)",
        text,
    )


def fix_append_hover_text(text: str) -> str:
    return re.sub(
        r"public void appendHoverText\(ItemStack itemstack, BlockGetter world, List<Component> list, TooltipFlag flag\)",
        "public void appendHoverText(ItemStack itemstack, Item.TooltipContext context, List<Component> list, TooltipFlag flag)",
        text,
    ).replace(
        "super.appendHoverText(itemstack, world, list, flag)",
        "super.appendHoverText(itemstack, context, list, flag)",
    )


def fix_block_light(text: str) -> str:
    if "getLightBlock(BlockState state, BlockGetter worldIn, BlockPos pos)" not in text:
        return text
    text = re.sub(
        r"\.strength\(([^)]+)\)\);",
        r".strength(\1).lightLevel(state -> 15));",
        text,
        count=1,
    )
    text = re.sub(
        r"\n\s*public int getLightBlock\(BlockState state, BlockGetter worldIn, BlockPos pos\) \{\s*return 15;\s*\}\s*",
        "\n",
        text,
    )
    return text


def fix_file(path: Path) -> bool:
    text = path.read_text(encoding="utf-8")
    original = text

    text = text.replace("import net.neoforged.neoforge.common.ForgeConfigSpec;", "import net.neoforged.neoforge.common.ModConfigSpec;")
    text = text.replace("import net.neoforged.fml.config.ModConfigSpec;", "import net.neoforged.neoforge.common.ModConfigSpec;")
    text = text.replace("ForgeConfigSpec", "ModConfigSpec")
    text = text.replace("import net.neoforged.eventbus.api.Event;", "import net.neoforged.bus.api.Event;")
    text = text.replace("import net.neoforged.eventbus.api.SubscribeEvent;", "import net.neoforged.bus.api.SubscribeEvent;")
    text = text.replace("TickEvent.ServerTickEvent", "ServerTickEvent.Post")
    text = text.replace(
        "import net.neoforged.neoforge.event.entity.living.LivingAttackEvent;",
        "import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;",
    )
    text = text.replace("LivingAttackEvent", "LivingIncomingDamageEvent")
    text = text.replace(
        "import net.neoforged.neoforge.event.entity.player.PlayerSleepInBedEvent;",
        "import net.neoforged.neoforge.event.entity.player.CanPlayerSleepEvent;",
    )
    text = text.replace("PlayerSleepInBedEvent", "CanPlayerSleepEvent")
    text = text.replace("LivingEvent.LivingTickEvent", "EntityTickEvent.Post")
    if "EntityTickEvent.Post" in text and "import net.neoforged.neoforge.event.tick.EntityTickEvent;" not in text:
        text = text.replace(
            "import net.neoforged.bus.api.SubscribeEvent;",
            "import net.neoforged.bus.api.SubscribeEvent;\nimport net.neoforged.neoforge.event.tick.EntityTickEvent;",
        )
    if "ServerTickEvent.Post" in text and "import net.neoforged.neoforge.event.tick.ServerTickEvent;" not in text:
        text = text.replace(
            "import net.neoforged.bus.api.SubscribeEvent;",
            "import net.neoforged.bus.api.SubscribeEvent;\nimport net.neoforged.neoforge.event.tick.ServerTickEvent;",
        )

    text = re.sub(
        r"DeferredHolder<EntityType<([^>]+)>>",
        r"DeferredHolder<EntityType<\1>, EntityType<\1>>",
        text,
    )
    text = re.sub(r"\.INVALID\([^)]*::new\)", "", text)
    text = re.sub(r"\n\s*this\.setMaxUpStep\([^)]*\);\s*", "\n", text)

    for old, new in EXTRA_REPLACEMENTS:
        if new:
            text = text.replace(old, new)

    text = fix_define_synched_data(text)
    text = fix_travel(text)
    text = fix_dimensions(text)
    text = fix_entity_data_set(text)
    if path.parent.name == "block":
        text = fix_append_hover_text(text)
        text = fix_block_light(text)

    text = ensure_imports(text)

    text = text.replace("(LevelAccessor)event.level", "(LevelAccessor)event.getLevel()")
    text = re.sub(r"event\.level([,;)])", r"event.getLevel()\1", text)

    if path.name == "EntityAnimationFactory.java":
        text = text.replace(
            "import net.neoforged.neoforge.event.entity.living.LivingEvent;",
            "import net.neoforged.neoforge.event.tick.EntityTickEvent;",
        )
        text = text.replace("LivingEntity livingEntity = event.getEntity();", "LivingEntity livingEntity = (LivingEntity) event.getEntity();")

    if path.name == "Ashes1ashesModVariables.java":
        text = text.replace("import net.minecraft.world.level.saveddata.SavedDataType;", "")
        text = text.replace(
            """        private static final SavedDataType<MapVariables> TYPE = new SavedDataType<>(
                DATA_NAME,
                MapVariables::new,
                MapVariables::load,
                null
        );""",
            """        private static final SavedData.Factory<MapVariables> FACTORY = new SavedData.Factory<>(
                MapVariables::new,
                (tag, provider) -> MapVariables.load(tag)
        );""",
        )
        text = text.replace(
            "return overworld.getDataStorage().computeIfAbsent(TYPE, MapVariables::new, DATA_NAME);",
            "return overworld.getDataStorage().computeIfAbsent(FACTORY, DATA_NAME);",
        )
        text = text.replace(
            """        private static final SavedDataType<WorldVariables> TYPE = new SavedDataType<>(
                DATA_NAME,
                WorldVariables::new,
                WorldVariables::load,
                null
        );""",
            """        private static final SavedData.Factory<WorldVariables> FACTORY = new SavedData.Factory<>(
                WorldVariables::new,
                (tag, provider) -> WorldVariables.load(tag)
        );""",
        )
        text = text.replace(
            "return level.getDataStorage().computeIfAbsent(TYPE, WorldVariables::new, DATA_NAME);",
            "return level.getDataStorage().computeIfAbsent(FACTORY, DATA_NAME);",
        )

    if text != original:
        path.write_text(text, encoding="utf-8")
        return True
    return False


def main() -> None:
    changed = 0
    for path in ROOT.rglob("*.java"):
        if fix_file(path):
            changed += 1
            print(f"fixed {path.relative_to(ROOT)}")
    print(f"Updated {changed} files")


if __name__ == "__main__":
    main()
