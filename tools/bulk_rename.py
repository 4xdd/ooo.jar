#!/usr/bin/env python3
"""Apply safe global obfuscated-name replacements."""

from pathlib import Path

ROOT = Path(__file__).resolve().parents[1] / "src" / "main" / "java"

# Sorted by length descending
REPLACEMENTS = [
    ("m_274367_", "setMaxUpStep"),
    ("m_142687_", "discard"),
    ("m_21530_", "setPersistenceRequired"),
    ("m_21557_", "setNoAi"),
    ("m_20185_", "getX"),
    ("m_20186_", "getY"),
    ("m_20189_", "getZ"),
    ("m_19879_", "getId"),
    ("m_130260_", "readNbt"),
    ("m_130079_", "writeNbt"),
    ("m_128347_", "putDouble"),
    ("m_128459_", "getDouble"),
    ("m_164861_", "computeIfAbsent"),
    ("f_114477_", "shadowRadius"),
    ("f_21346_", "targetSelector"),
    ("f_21345_", "goalSelector"),
    ("f_21342_", "moveControl"),
    ("f_19804_", "entityData"),
    ("f_21364_", "xpReward"),
    ("m_22268_", "add"),
    ("m_8097_", "defineSynchedData"),
    ("m_8099_", "registerGoals"),
    ("m_6071_", "isInvulnerableTo"),
    ("m_6138_", "getMyRidingOffset"),
    ("m_6049_", "getPassengersRidingOffset"),
    ("m_6048_", "getStandingEyeHeight"),
    ("m_6134_", "isShiftKeyDown"),
    ("m_5776_", "isClientSide"),
    ("m_46472_", "dimension"),
    ("m_77762_", "setDirty"),
    ("m_9236_", "level"),
    ("m_7654_", "getServer"),
    ("m_6469_", "hurt"),
    ("m_6785_", "removeWhenFarAway"),
    ("m_6907_", "players"),
    ("m_8895_", "getServer"),
    ("m_129892_", "getCommands"),
]

SKIP = {"Ashes1ashesMod.java", "Ashes1ashesModVariables.java"}


def main() -> None:
    changed = 0
    total = 0
    for path in sorted(ROOT.rglob("*.java")):
        if path.name in SKIP:
            continue
        text = path.read_text(encoding="utf-8")
        original = text
        for old, new in REPLACEMENTS:
            if old in text:
                count = text.count(old)
                text = text.replace(old, new)
                total += count
        if text != original:
            path.write_text(text, encoding="utf-8")
            changed += 1
    print(f"Updated {changed} files ({total} replacements)")


if __name__ == "__main__":
    main()
