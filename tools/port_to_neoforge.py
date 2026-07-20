#!/usr/bin/env python3
"""Port Forge 1.20.1 decompiled sources to NeoForge 1.21.1."""

from __future__ import annotations

import re
import shutil
import sys
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
SRC = ROOT.parent / "rebuild" / "src" / "main" / "java"
DST = ROOT / "src" / "main" / "java"
MAPPINGS = Path("/tmp/mc-1.20.1-mappings.txt")

SKIP_FILES = {
    "Ashes1ashesMod.java",
    "Ashes1ashesModVariables.java",
}


def load_mappings(path: Path) -> dict[str, str]:
    mapping: dict[str, str] = {}
    if not path.exists():
        print(f"Warning: mappings file missing: {path}", file=sys.stderr)
        return mapping

    for raw in path.read_text(encoding="utf-8").splitlines():
        if " -> " not in raw:
            continue
        left, right = raw.rsplit(" -> ", 1)
        right = right.strip()
        if not right or right.startswith("f_") or right.startswith("m_"):
            continue

        if "(" in left:
            # method: ... m_12345_ (args)return
            m = re.search(r"\b(m_\d+_)\s*\(", left)
            if m:
                mapping[m.group(1)] = right
        elif ":" in left:
            # field: ... f_12345_ :Type
            m = re.search(r"\b(f_\d+_)\s*:", left)
            if m:
                mapping[m.group(1)] = right
    return mapping


def apply_obf_mapping(text: str, mapping: dict[str, str]) -> str:
    for obf in sorted(mapping, key=len, reverse=True):
        text = text.replace(obf, mapping[obf])
    return text


def apply_forge_to_neoforge(text: str) -> str:
    replacements = [
        ("import net.minecraftforge.", "import net.neoforged."),
        ("net.minecraftforge.fml.", "net.neoforged.fml."),
        ("net.minecraftforge.eventbus.", "net.neoforged.bus.api."),
        ("net.minecraftforge.event.", "net.neoforged.neoforge.event."),
        ("net.minecraftforge.registries.", "net.neoforged.neoforge.registries."),
        ("net.minecraftforge.common.", "net.neoforged.neoforge.common."),
        ("net.minecraftforge.network.", "net.neoforged.neoforge.network."),
        ("net.minecraftforge.client.", "net.neoforged.neoforge.client."),
        ("net.minecraftforge.api.distmarker.", "net.neoforged.api.distmarker."),
        ("MinecraftForge.EVENT_BUS", "NeoForge.EVENT_BUS"),
        ("import net.neoforged.neoforge.registries.ForgeRegistries;", "import net.minecraft.core.registries.BuiltInRegistries;\nimport net.minecraft.core.registries.Registries;"),
        ("import net.neoforged.neoforge.registries.IForgeRegistry;", ""),
        ("DeferredRegister.create((IForgeRegistry)ForgeRegistries.BLOCKS, (String)\"ashes1ashes\")",
         "DeferredRegister.create(Registries.BLOCK, \"ashes1ashes\")"),
        ("DeferredRegister.create((IForgeRegistry)ForgeRegistries.ITEMS, (String)\"ashes1ashes\")",
         "DeferredRegister.create(Registries.ITEM, \"ashes1ashes\")"),
        ("DeferredRegister.create((IForgeRegistry)ForgeRegistries.ENTITY_TYPES, (String)\"ashes1ashes\")",
         "DeferredRegister.create(Registries.ENTITY_TYPE, \"ashes1ashes\")"),
        ("DeferredRegister.create((IForgeRegistry)ForgeRegistries.SOUND_EVENTS, (String)\"ashes1ashes\")",
         "DeferredRegister.create(Registries.SOUND_EVENT, \"ashes1ashes\")"),
        ("DeferredRegister.create((IForgeRegistry)ForgeRegistries.MOB_EFFECTS, (String)\"ashes1ashes\")",
         "DeferredRegister.create(Registries.MOB_EFFECT, \"ashes1ashes\")"),
        ("DeferredRegister.create((IForgeRegistry)ForgeRegistries.PARTICLE_TYPES, (String)\"ashes1ashes\")",
         "DeferredRegister.create(Registries.PARTICLE_TYPE, \"ashes1ashes\")"),
        ("DeferredRegister.create((IForgeRegistry)ForgeRegistries.PAINTING_VARIANTS, (String)\"ashes1ashes\")",
         "DeferredRegister.create(Registries.PAINTING_VARIANT, \"ashes1ashes\")"),
        ("DeferredRegister.create((ResourceKey)Registries.CREATIVE_MODE_TAB, (String)\"ashes1ashes\")",
         "DeferredRegister.create(Registries.CREATIVE_MODE_TAB, \"ashes1ashes\")"),
        ("DeferredRegister.create(ForgeRegistries.BLOCKS, \"ashes1ashes\")", "DeferredRegister.create(Registries.BLOCK, \"ashes1ashes\")"),
        ("DeferredRegister.create(ForgeRegistries.ITEMS, \"ashes1ashes\")", "DeferredRegister.create(Registries.ITEM, \"ashes1ashes\")"),
        ("DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, \"ashes1ashes\")", "DeferredRegister.create(Registries.ENTITY_TYPE, \"ashes1ashes\")"),
        ("DeferredRegister.create(ForgeRegistries.SOUND_EVENTS, \"ashes1ashes\")", "DeferredRegister.create(Registries.SOUND_EVENT, \"ashes1ashes\")"),
        ("DeferredRegister.create(ForgeRegistries.MOB_EFFECTS, \"ashes1ashes\")", "DeferredRegister.create(Registries.MOB_EFFECT, \"ashes1ashes\")"),
        ("DeferredRegister.create(ForgeRegistries.PARTICLE_TYPES, \"ashes1ashes\")", "DeferredRegister.create(Registries.PARTICLE_TYPE, \"ashes1ashes\")"),
        ("DeferredRegister.create(ForgeRegistries.PAINTING_VARIANTS, \"ashes1ashes\")", "DeferredRegister.create(Registries.PAINTING_VARIANT, \"ashes1ashes\")"),
        ("RegistryObject<", "DeferredHolder<"),
        ("import net.neoforged.neoforge.registries.RegistryObject;", "import net.neoforged.neoforge.registries.DeferredHolder;"),
        ("ForgeRegistries.SOUND_EVENTS", "BuiltInRegistries.SOUND_EVENT"),
        ("ForgeRegistries.MOB_EFFECTS", "BuiltInRegistries.MOB_EFFECT"),
        ("ForgeRegistries.PARTICLE_TYPES", "BuiltInRegistries.PARTICLE_TYPE"),
        ("ForgeRegistries.PAINTING_VARIANTS", "BuiltInRegistries.PAINTING_VARIANT"),
        ("ForgeRegistries.BLOCKS", "BuiltInRegistries.BLOCK"),
        ("ForgeRegistries.ITEMS", "BuiltInRegistries.ITEM"),
        ("ForgeRegistries.ENTITY_TYPES", "BuiltInRegistries.ENTITY_TYPE"),
        ("new ResourceLocation(\"ashes1ashes\", ", "ResourceLocation.fromNamespaceAndPath(\"ashes1ashes\", "),
        ("new ResourceLocation((String)", "ResourceLocation.parse((String)"),
        ("Mod.EventBusSubscriber.Bus.MOD", "Mod.EventBusSubscriber.Bus.MOD"),
        ("@Mod.EventBusSubscriber(bus=Mod.EventBusSubscriber.Bus.MOD)", "@EventBusSubscriber(modid = Ashes1ashesMod.MODID, bus = EventBusSubscriber.Bus.MOD)"),
        ("@Mod.EventBusSubscriber(modid=\"ashes1ashes\", bus=Mod.EventBusSubscriber.Bus.MOD)", "@EventBusSubscriber(modid = Ashes1ashesMod.MODID, bus = EventBusSubscriber.Bus.MOD)"),
        ("@Mod.EventBusSubscriber", "@EventBusSubscriber(modid = Ashes1ashesMod.MODID)"),
        ("import net.neoforged.fml.common.Mod;", "import net.neoforged.fml.common.Mod;\nimport net.neoforged.fml.common.EventBusSubscriber;"),
        ("import net.neoforged.neoforge.network.NetworkHooks;", ""),
        ("import net.neoforged.neoforge.network.PlayMessages;", ""),
        ("import net.minecraft.network.protocol.Packet;\nimport net.minecraft.network.protocol.game.ClientGamePacketListener;\n", ""),
        ("TickEvent.ServerTickEvent", "ServerTickEvent.Post"),
        ("event.phase == TickEvent.Phase.END", "true"),
        ("ModLoadingContext.get().registerConfig", "/* moved to mod constructor */ ModLoadingContext.get().registerConfig"),
        ("FMLConstructModEvent", "FMLCommonSetupEvent"),
        ("IConfigSpec", "ModConfigSpec"),
        ("import net.neoforged.fml.config.IConfigSpec;", "import net.neoforged.fml.config.ModConfigSpec;"),
        ("EntityType.Builder.m_20704_", "EntityType.Builder.of"),
        (".setShouldReceiveVelocityUpdates(true)", ""),
        (".setCustomClientFactory(", ".REMOVE_setCustomClientFactory("),
        (".m_20719_()", ".fireImmune()"),
        (".m_20699_(", ".sized("),
        (".m_20712_(registryname)", ".build(ResourceLocation.fromNamespaceAndPath(\"ashes1ashes\", registryname))"),
        (".m_22265_()", ".build()"),
        ("Registries.CREATIVE_MODE_TAB", "Registries.CREATIVE_MODE_TAB"),
        ("CreativeModeTabs.f_256776_", "CreativeModeTabs.BUILDING_BLOCKS"),
        ("Registries.f_279569_", "Registries.CREATIVE_MODE_TAB"),
        ("EntityDataSerializers.f_135035_", "EntityDataSerializers.BOOLEAN"),
        ("EntityDataSerializers.f_135030_", "EntityDataSerializers.STRING"),
        ("DamageTypes.f_268612_", "DamageTypes.GENERIC"),
        ("DamageTypes.f_268722_", "DamageTypes.GENERIC"),
        ("Level.f_46428_", "Level.OVERWORLD"),
        ("getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)new PlayerVariables())",
         "getData(Ashes1ashesModVariables.PLAYER_VARIABLES)"),
        ("getCapability(PLAYER_VARIABLES_CAPABILITY, null).orElse(new PlayerVariables())",
         "getData(Ashes1ashesModVariables.PLAYER_VARIABLES)"),
    ]

    for old, new in replacements:
        text = text.replace(old, new)

    # Remove PlayMessages spawn constructors
    text = re.sub(
        r"\n\s*public\s+\w+\(PlayMessages\.SpawnEntity\s+packet,\s*Level\s+world\)\s*\{[^}]*\}\s*",
        "\n",
        text,
    )

    # Remove getAddPacket overrides using NetworkHooks
    text = re.sub(
        r"\n\s*public\s+Packet<ClientGamePacketListener>\s+\w+\(\)\s*\{\s*return\s+NetworkHooks\.getEntitySpawningPacket\([^)]*\);\s*\}\s*",
        "\n",
        text,
    )

    # Remove broken setCustomClientFactory remnants
    text = re.sub(r"\.REMOVE_setCustomClientFactory\w+::new\),?\s*", "", text)

    # Fix duplicate blank lines
    text = re.sub(r"\n{3,}", "\n\n", text)
    return text


def port_file(src: Path, dst: Path, mapping: dict[str, str]) -> None:
    text = src.read_text(encoding="utf-8")

    # Strip CFR header comments
    if text.startswith("/*\n * Decompiled with CFR"):
        end = text.find("*/")
        if end != -1:
            text = text[end + 2 :].lstrip()

    text = apply_obf_mapping(text, mapping)
    text = apply_forge_to_neoforge(text)
    dst.parent.mkdir(parents=True, exist_ok=True)
    dst.write_text(text, encoding="utf-8")


def main() -> None:
    mapping = load_mappings(MAPPINGS)
    print(f"Loaded {len(mapping)} obfuscation mappings")

    if DST.exists():
        shutil.rmtree(DST)
    DST.mkdir(parents=True)

    for src in sorted(SRC.rglob("*.java")):
        rel = src.relative_to(SRC)
        if rel.name in SKIP_FILES:
            print(f"skip {rel}")
            continue
        dst = DST / rel
        port_file(src, dst, mapping)
        print(f"ported {rel}")

    print("Done.")


if __name__ == "__main__":
    main()
