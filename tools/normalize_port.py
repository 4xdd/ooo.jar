#!/usr/bin/env python3
"""Second-pass fixes for NeoForge port."""

from pathlib import Path
import re

ROOT = Path(__file__).resolve().parents[1] / "src" / "main" / "java"


def normalize_file(path: Path) -> None:
    text = path.read_text(encoding="utf-8")
    original = text

    # Move package to top, gather leading imports
    if not text.startswith("package "):
        pkg_match = re.search(r"^package\s+[\w.]+;", text, re.M)
        if pkg_match:
            package_line = pkg_match.group(0)
            text = text.replace(package_line + "\n", "", 1)
            leading_imports = []
            for line in text.splitlines():
                if line.startswith("import "):
                    leading_imports.append(line)
                elif line.strip() == "":
                    continue
                else:
                    break
            for imp in leading_imports:
                text = text.replace(imp + "\n", "", 1)
            text = package_line + "\n\n" + "\n".join(leading_imports) + ("\n" if leading_imports else "") + text.lstrip()

    replacements = [
        ("import net.neoforged.eventbus.api.SubscribeEvent;", "import net.neoforged.bus.api.SubscribeEvent;"),
        ("import net.neoforged.neoforge.registries.ForgeRegistries;", ""),
        ("import net.neoforged.neoforge.registries.IForgeRegistry;", ""),
        ("import net.neoforged.neoforge.registries.RegistryObject;", ""),
        ("import net.neoforged.fml.common.Mod;\n", ""),
        ("@EventBusSubscriber(modid = Ashes1ashesMod.MODID)(value={Dist.CLIENT})",
         "@EventBusSubscriber(modid = Ashes1ashesMod.MODID, value = Dist.CLIENT)"),
        ("@EventBusSubscriber(modid = Ashes1ashesMod.MODID)(bus=Mod.EventBusSubscriber.Bus.MOD, value={Dist.CLIENT})",
         "@EventBusSubscriber(modid = Ashes1ashesMod.MODID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)"),
        ("@EventBusSubscriber(modid = Ashes1ashesMod.MODID, bus = EventBusSubscriber.Bus.MOD)",
         "@EventBusSubscriber(modid = Ashes1ashesMod.MODID, bus = EventBusSubscriber.Bus.MOD)"),
        ("BuiltInRegistries.SOUND_EVENT", "BuiltInRegistries.SOUND_EVENT"),
        ("DeferredHolder<EntityType<", "DeferredHolder<EntityType<"),
        ("DeferredHolder<SimpleParticleType>", "DeferredHolder<ParticleType<?>, SimpleParticleType>"),
        ("DeferredHolder<MobEffect>", "DeferredHolder<MobEffect, MobEffect>"),
        ("DeferredHolder<SoundEvent>", "DeferredHolder<SoundEvent, SoundEvent>"),
        ("DeferredHolder<PaintingVariant>", "DeferredHolder<PaintingVariant, PaintingVariant>"),
        ("DeferredHolder<CreativeModeTab>", "DeferredHolder<CreativeModeTab, CreativeModeTab>"),
        ("DeferredHolder<Item>", "DeferredHolder<Item, Item>"),
    ]

    for old, new in replacements:
        text = text.replace(old, new)

    # Ensure Ashes1ashesMod import for EventBusSubscriber files
    if "@EventBusSubscriber" in text and "import nothing.its.real.Ashes1ashesMod;" not in text:
        text = re.sub(r"(package [^;]+;\n)", r"\1\nimport nothing.its.real.Ashes1ashesMod;\n", text, count=1)

    if "Dist.CLIENT" in text and "import net.neoforged.api.distmarker.Dist;" not in text:
        text = re.sub(r"(package [^;]+;\n)", r"\1\nimport net.neoforged.api.distmarker.Dist;\n", text, count=1)

    if "EventBusSubscriber" in text and "import net.neoforged.fml.common.EventBusSubscriber;" not in text:
        text = re.sub(r"(package [^;]+;\n)", r"\1\nimport net.neoforged.fml.common.EventBusSubscriber;\n", text, count=1)

    text = re.sub(r"\n{3,}", "\n\n", text)
    if text != original:
        path.write_text(text, encoding="utf-8")
        print(f"normalized {path.relative_to(ROOT)}")


def main() -> None:
    for path in ROOT.rglob("*.java"):
        normalize_file(path)


if __name__ == "__main__":
    main()
