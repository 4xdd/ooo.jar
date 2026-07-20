#!/usr/bin/env python3
"""Fix common port issues across all NeoForge sources."""

from pathlib import Path
import re

ROOT = Path(__file__).resolve().parents[1] / "src" / "main" / "java"

REPLACEMENTS = [
    ("net.neoforged.registries.", "net.neoforged.neoforge.registries."),
    ("net.neoforged.event.", "net.neoforged.neoforge.event."),
    ("net.neoforged.client.", "net.neoforged.neoforge.client."),
    ("net.neoforged.common.", "net.neoforged.neoforge.common."),
    ("net.neoforged.network.", "net.neoforged.neoforge.network."),
    ("net.neoforged.api.distmarker.", "net.neoforged.api.distmarker."),
    ("import net.neoforged.registries.ForgeRegistries;", ""),
    ("import net.neoforged.registries.IForgeRegistry;", ""),
    ("import net.neoforged.registries.RegistryObject;", "import net.neoforged.neoforge.registries.DeferredHolder;"),
    ("DeferredHolder<Block>", "DeferredHolder<Block, Block>"),
    ("DeferredHolder<Item>", "DeferredHolder<Item, Item>"),
    (".REMOVE_setCustomClientFactory(", ".INVALID("),
    ("import nothing.its.real.init.Ashes1ashesModBlocks;", "import nothing.its.real.Ashes1ashesMod;\nimport nothing.its.real.init.Ashes1ashesModBlocks;"),
]

IMPORT_FIXES = {
    "Ashes1ashesModEntities.java": [
        "import net.minecraft.core.registries.Registries;",
        "import net.minecraft.resources.ResourceLocation;",
        "import net.neoforged.neoforge.registries.DeferredHolder;",
        "import net.neoforged.neoforge.registries.DeferredRegister;",
        "import nothing.its.real.Ashes1ashesMod;",
    ],
    "Ashes1ashesModBlocks.java": [
        "import net.minecraft.core.registries.Registries;",
        "import net.neoforged.neoforge.registries.DeferredHolder;",
        "import net.neoforged.neoforge.registries.DeferredRegister;",
    ],
    "Ashes1ashesModItems.java": [
        "import net.minecraft.core.registries.Registries;",
        "import net.neoforged.neoforge.registries.DeferredHolder;",
        "import net.neoforged.neoforge.registries.DeferredRegister;",
    ],
    "Ashes1ashesModSounds.java": [
        "import net.minecraft.core.registries.Registries;",
        "import net.neoforged.neoforge.registries.DeferredHolder;",
        "import net.neoforged.neoforge.registries.DeferredRegister;",
    ],
    "Ashes1ashesModMobEffects.java": [
        "import net.minecraft.core.registries.Registries;",
        "import net.neoforged.neoforge.registries.DeferredHolder;",
        "import net.neoforged.neoforge.registries.DeferredRegister;",
    ],
    "Ashes1ashesModParticleTypes.java": [
        "import net.minecraft.core.registries.Registries;",
        "import net.neoforged.neoforge.registries.DeferredHolder;",
        "import net.neoforged.neoforge.registries.DeferredRegister;",
    ],
    "Ashes1ashesModPaintings.java": [
        "import net.minecraft.core.registries.Registries;",
        "import net.neoforged.neoforge.registries.DeferredHolder;",
        "import net.neoforged.neoforge.registries.DeferredRegister;",
    ],
    "Ashes1ashesModTabs.java": [
        "import net.minecraft.core.registries.Registries;",
        "import net.neoforged.neoforge.registries.DeferredRegister;",
        "import nothing.its.real.Ashes1ashesMod;",
    ],
}


def fix_file(path: Path) -> None:
    text = path.read_text(encoding="utf-8")
    original = text

    for old, new in REPLACEMENTS:
        text = text.replace(old, new)

    # Remove broken setCustomClientFactory remnants
    text = re.sub(r"\.INVALID\w+::new\)", ")", text)

    if path.name in IMPORT_FIXES:
        for imp in IMPORT_FIXES[path.name]:
            if imp not in text:
                text = imp + "\n" + text

    if path.name == "Ashes1ashesModConfigs.java":
        return  # will delete

    if text != original:
        path.write_text(text, encoding="utf-8")
        print(f"fixed {path.relative_to(ROOT)}")


def main() -> None:
    configs = ROOT / "nothing/its/real/init/Ashes1ashesModConfigs.java"
    if configs.exists():
        configs.unlink()
        print("deleted Ashes1ashesModConfigs.java")

    for path in ROOT.rglob("*.java"):
        fix_file(path)


if __name__ == "__main__":
    main()
