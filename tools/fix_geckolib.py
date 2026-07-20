#!/usr/bin/env python3
"""Fix GeckoLib imports and remove obsolete Forge networking from entity sources."""

from __future__ import annotations

import re
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
JAVA_ROOT = ROOT / "src" / "main" / "java"

SKIP_FILES = {
    "Ashes1ashesMod.java",
    "Ashes1ashesModVariables.java",
}

IMPORT_REPLACEMENTS = [
    ("software.bernie.geckolib.core.animatable", "software.bernie.geckolib.animatable"),
    ("software.bernie.geckolib.core.animation", "software.bernie.geckolib.animation"),
    (
        "software.bernie.geckolib.core.object.PlayState",
        "software.bernie.geckolib.animation.PlayState",
    ),
]

REMOVE_IMPORTS = (
    "import net.neoforged.neoforge.network.NetworkHooks;",
    "import net.neoforged.neoforge.network.PlayMessages;",
    "import net.minecraft.network.protocol.Packet;",
    "import net.minecraft.network.protocol.game.ClientGamePacketListener;",
)

GET_ADD_PACKET = re.compile(
    r"\n\s*public\s+Packet<ClientGamePacketListener>\s+(?:m_5654_|getAddPacket|getAddEntityPacket)\(\)\s*\{[^{}]*return\s+NetworkHooks\.getEntitySpawningPacket\([^;]*;\s*\}\s*",
    re.MULTILINE,
)
PLAY_MESSAGES_CTOR = re.compile(
    r"\n\s*public\s+\w+\(PlayMessages\.SpawnEntity\s+packet,\s*Level\s+world\)\s*\{[^}]*\}\s*",
    re.MULTILINE,
)
MOB_TYPE_OVERRIDE = re.compile(
    r"\n\s*public\s+MobType\s+(?:m_6336_|\w+)\(\)\s*\{\s*return\s+MobType\.\w+;\s*\}\s*",
    re.MULTILINE,
)


def fix_file(path: Path) -> bool:
    text = path.read_text(encoding="utf-8")
    original = text

    for old, new in IMPORT_REPLACEMENTS:
        text = text.replace(old, new)

    for imp in REMOVE_IMPORTS:
        text = text.replace(imp + "\n", "")

    text = GET_ADD_PACKET.sub("\n", text)
    text = PLAY_MESSAGES_CTOR.sub("\n", text)
    text = MOB_TYPE_OVERRIDE.sub("\n", text)

    if "MobType" in original:
        text = text.replace("import net.minecraft.world.entity.MobType;\n", "")

    text = re.sub(r"\n{3,}", "\n\n", text)
    if text != original:
        path.write_text(text, encoding="utf-8")
        return True
    return False


def main() -> None:
    changed = 0
    for path in sorted(JAVA_ROOT.rglob("*.java")):
        if path.name in SKIP_FILES:
            continue
        if fix_file(path):
            changed += 1
            print(f"fixed {path.relative_to(JAVA_ROOT)}")
    print(f"Updated {changed} files")


if __name__ == "__main__":
    main()
