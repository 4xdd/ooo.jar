# ashes1ashes (Forge 1.20.1) — decompile / rebuild notes

## Layout

| Path | Purpose |
|------|---------|
| `mod-extract/` | Raw JAR contents (classes + assets) |
| `mod-decompiled/` | CFR-decompiled Java sources |
| `ashes1ashes-1.20.1-2.5-multiplayer-fix-patched.jar` | Bytecode-patched JAR (multiplayer NPE fix) |
| `tools/patch.sh` | Re-run the bytecode patcher |

## Multiplayer crash (NPE)

**Error:**
```
Internal Exception: java.lang.NullPointerException:
Cannot invoke "net.minecraft.nbt.CompoundTag.m_128459_(String)" because "nbt" is null
```

`m_128459_` is obfuscated `CompoundTag.getDouble()`.

### Root cause

This is **not** an intentional multiplayer block. It is a bug in MCreator-generated network/saved-data code in
`Ashes1ashesModVariables`:

1. **`PlayerVariables.readNBT(Tag)`** — calls `getDouble` on NBT without checking for `null`.
2. **`MapVariables.read(CompoundTag)`** — same issue for world map variables.
3. **`PlayerVariablesSyncMessage` constructor** — reads packet NBT and passes it straight to `readNBT` with no null guard (unlike `SavedDataSyncMessage`, which already checks).

On multiplayer join, Forge/the server can send **null or missing NBT** for new players or uninitialized saved data. Singleplayer often masks this because data is already present locally.

### Fix applied

The patched JAR adds early `if (nbt == null) return;` guards in:

- `Ashes1ashesModVariables$PlayerVariables.readNBT`
- `Ashes1ashesModVariables$MapVariables.read`

Matching source edits are in `mod-decompiled/nothing/its/real/network/Ashes1ashesModVariables.java`.

### Install

Replace the mod in your `mods` folder with:

`ashes1ashes-1.20.1-2.5-multiplayer-fix-patched.jar`

Server **and** all clients should use the same patched build.

### Re-patch

```bash
./tools/patch.sh
```

## Full source rebuild (Forge MDK)

Decompiled sources are a starting point only — they will not compile as-is without a Forge 1.20.1 MDK workspace and dependency setup (GeckoLib, etc.).

Suggested workflow:

1. Generate a Forge 1.20.1 MDK project (`gradle setup`).
2. Copy `mod-decompiled/nothing/` → `src/main/java/nothing/`.
3. Copy `mod-extract/assets/` → `src/main/resources/assets/`.
4. Copy `mod-extract/META-INF/mods.toml` and `pack.mcmeta`.
5. Add dependencies from `mods.toml` (GeckoLib for 1.20.1, etc.).
6. Apply the NBT null-check fix in `Ashes1ashesModVariables.java`.
7. `./gradlew build`

## Other notes

- Mod ID: `ashes1ashes`, package: `nothing.its.real`, author: EBALIA
- `PlayerVariablesSyncMessage` is registered **twice** in `FMLCommonSetupEvent` (`init` + `registerMessage`) — harmless but sloppy; a full rebuild should remove the duplicate registration.
- Some horror-event procedures run `kick @p` on certain deaths (e.g. balloon) — gameplay behavior, not a connection block.
