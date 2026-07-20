# ashes1ashes — NeoForge 1.21.1 Port

Port of the Forge 1.20.1 `ashes1ashes` mod to **NeoForge 1.21.1**, including the multiplayer NPE fix.

## Requirements

- **Java 21** (Minecraft 1.21.1 toolchain)
- **NeoForge 21.1.241**
- **GeckoLib 4.8.4** for NeoForge 1.21.1 (declared as optional dependency; install separately in your mods folder)

## Install (players)

1. Install NeoForge 1.21.1 for Minecraft 1.21.1
2. Install [GeckoLib for NeoForge 1.21.1](https://www.curseforge.com/minecraft/mc-mods/geckolib/files/all?version=1.21.1)
3. Copy `build/libs/ashes1ashes-2.5-neoforge.jar` into your `mods` folder

## Build from source

```bash
export JAVA_HOME=/path/to/jdk-21
./gradlew build
```

Output JAR: `build/libs/ashes1ashes-2.5-neoforge.jar`

> **Note:** If your project path contains special characters, run Gradle from a path without them (or use `/tmp/ashes-build` as a staging copy). Gradle can mis-resolve paths with trailing backslashes.

## What changed in the port

| Area | Forge 1.20.1 | NeoForge 1.21.1 |
|------|----------------|-----------------|
| Loader packages | `net.minecraftforge.*` | `net.neoforged.*` |
| Registries | `ForgeRegistries`, `RegistryObject` | `Registries`, `DeferredHolder` |
| Player variables | Capabilities (`LazyOptional`) | **Data attachments** (`AttachmentType`) |
| Networking | `SimpleChannel` | `RegisterPayloadHandlersEvent` + `CustomPacketPayload` |
| Entities | `PlayMessages` / `NetworkHooks` spawn | Vanilla entity spawn (constructors removed) |
| GeckoLib | `core.animation` packages | `software.bernie.geckolib.animation` |
| Tick events | `TickEvent.ServerTickEvent` + phase | `ServerTickEvent.Post` |
| Saved data | `save(CompoundTag)` | `save(CompoundTag, HolderLookup.Provider)` |

## Debug commands (cheats enabled, permission level 2)

```
/ashes1ashes debug timers              # show all map timer values
/ashes1ashes debug timers zero         # set all timers to 0 (ready to fire)
/ashes1ashes debug timers set <name> <value>
/ashes1ashes debug player              # show your player attachment variables
/ashes1ashes trigger list              # list triggerable events
/ashes1ashes trigger <event>           # fire an event at your position
```

Timer names: `spawn`, `sounds`, `night`, `entities`, `structures`, `n_spawn`, `glass`

Example: `/ashes1ashes debug timers zero` then `/ashes1ashes trigger spawn`


The original multiplayer crash (`NullPointerException` on null NBT in `PlayerVariables.readNBT`) is fixed in `Ashes1ashesModVariables` via null-safe reads and attachment-based player data.

## Project layout

```
rebuild-neoforge/
├── build.gradle          # NeoForge ModDevGradle + GeckoLib
├── gradle.properties
├── src/main/java/        # Ported sources (146 classes)
├── src/main/resources/   # Assets (unchanged from original mod)
└── tools/                # Port scripts (mapping, GeckoLib, fixes)
```
