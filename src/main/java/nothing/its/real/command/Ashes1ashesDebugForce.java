package nothing.its.real.command;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.DoubleBlockHalf;
import net.minecraft.world.level.levelgen.structure.templatesystem.BlockIgnoreProcessor;
import net.minecraft.world.level.levelgen.structure.templatesystem.LiquidSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;
import net.minecraft.world.phys.Vec3;
import nothing.its.real.init.Ashes1ashesModBlocks;
import nothing.its.real.init.Ashes1ashesModEntities;
import nothing.its.real.network.Ashes1ashesModVariables;
import nothing.its.real.procedures.DarkEfectProcedure;
import nothing.its.real.procedures.EntidadesGlobalProcedure;
import nothing.its.real.procedures.EstructuraGlobalProcedure;
import nothing.its.real.procedures.EstructuraSpawnProcedure;
import nothing.its.real.procedures.GlobalVidriosProcedure;
import nothing.its.real.procedures.NocheGlobalProcedure;
import nothing.its.real.procedures.NocheProcedure;
import nothing.its.real.procedures.PuertaProcedure;
import nothing.its.real.procedures.RomperVidrioAlrededorProcedure;
import nothing.its.real.procedures.SonidosGlobalProcedure;
import nothing.its.real.procedures.SonidosInvisiblesProcedure;
import nothing.its.real.procedures.SonidosProcedure;
import nothing.its.real.procedures.SpawnBloqueInicioProcedure;
import nothing.its.real.procedures.SpawnGlobalProcedure;
import nothing.its.real.procedures.SpawnJarGlobalProcedure;
import nothing.its.real.procedures.SpawnJarProcedure;
import nothing.its.real.procedures.SpawnNEntidadProcedure;
import nothing.its.real.procedures.SpawnNGlobalProcedure;
import nothing.its.real.procedures.SpawnProcedure;
import nothing.its.real.procedures.SpawnearGloboProcedure;
import nothing.its.real.procedures.VilaProcedure;
import nothing.its.real.procedures.VillaVillagerProcedure;

import java.util.List;

/** Guaranteed debug actions that bypass config flags, RNG, and block-context checks. */
public final class Ashes1ashesDebugForce {
    private static final List<ResourceLocation> SAMPLE_SOUNDS = List.of(
            ResourceLocation.fromNamespaceAndPath("ashes1ashes", "ambience01"),
            ResourceLocation.fromNamespaceAndPath("ashes1ashes", "ambience02"),
            ResourceLocation.fromNamespaceAndPath("ashes1ashes", "caminartierra"),
            ResourceLocation.fromNamespaceAndPath("ashes1ashes", "caminarpiedra"),
            ResourceLocation.fromNamespaceAndPath("ashes1ashes", "corriendo"),
            ResourceLocation.fromNamespaceAndPath("ashes1ashes", "cave-sound-4"),
            ResourceLocation.fromNamespaceAndPath("ashes1ashes", "cueva21")
    );

    private Ashes1ashesDebugForce() {
    }

    public static String force(String event, ServerPlayer player) {
        ServerLevel level = player.serverLevel();
        BlockPos pos = player.blockPosition();
        Vec3 vec = player.position();
        double x = vec.x;
        double y = vec.y;
        double z = vec.z;

        return switch (event) {
            case "spawn" -> summon(level, Ashes1ashesModEntities.COW.get(), pos)
                    ? "Spawned stalker cow at your position."
                    : "Failed to spawn cow.";
            case "sounds" -> {
                playSound(level, pos, SAMPLE_SOUNDS.get(level.random.nextInt(SAMPLE_SOUNDS.size())));
                yield "Played random ambient sound.";
            }
            case "sounds_invisible" -> {
                summon(level, Ashes1ashesModEntities.SONIDO_1.get(), pos);
                summon(level, Ashes1ashesModEntities.INVISIBLE.get(), pos.offset(2, 0, 0));
                yield "Spawned sonido_1 + invisible entities nearby.";
            }
            case "night" -> {
                level.setDayTime(18000L);
                level.setWeatherParameters(0, 6000, true, true);
                yield "Set time to midnight and started thunder.";
            }
            case "jar" -> summon(level, Ashes1ashesModEntities.JAR.get(), pos)
                    ? "Spawned jar entity."
                    : "Failed to spawn jar.";
            case "balloon" -> summon(level, Ashes1ashesModEntities.BALLOON.get(), pos.above(20))
                    ? "Spawned balloon 20 blocks above you."
                    : "Failed to spawn balloon.";
            case "n_entity" -> {
                boolean ok = summon(level, Ashes1ashesModEntities.N.get(), pos.offset(2, 0, 0));
                playSound(level, pos, ResourceLocation.fromNamespaceAndPath("ashes1ashes", "cueva21"));
                yield ok ? "Spawned N entity + cueva21 sound." : "Failed to spawn N entity.";
            }
            case "villager" -> summon(level, Ashes1ashesModEntities.VILLAGRR.get(), pos.offset(5, 3, 0))
                    ? "Spawned villagrr stalker nearby."
                    : "Failed to spawn villagrr.";
            case "vila" -> {
                boolean ok = summon(level, Ashes1ashesModEntities.V.get(), pos.offset(0, 130, 0));
                playSound(level, pos, ResourceLocation.fromNamespaceAndPath("ashes1ashes", "cave-sound-4"));
                yield ok ? "Spawned flying V high above + cave sound." : "Failed to spawn V.";
            }
            case "glass" -> "Broke " + breakGlassAround(level, pos, 6) + " glass block(s) nearby.";
            case "dark" -> {
                player.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 200, 1, false, false));
                player.addEffect(new MobEffectInstance(MobEffects.DARKNESS, 200, 1, false, false));
                yield "Applied blindness + darkness for 10 seconds.";
            }
            case "door" -> forceDoor(level, pos);
            case "structure" -> placeStructure(level, pos, "maze", 0, 0, 0);
            case "structure_base" -> placeStructure(level, pos, "beta", 0, 0, 0);
            case "structure_village" -> placeStructure(level, pos, "pueblo", 0, 0, 0);
            case "spawn_block" -> {
                level.setBlock(pos.east(), Ashes1ashesModBlocks.SMILE.get().defaultBlockState(), 3);
                yield "Placed smile block east of you.";
            }
            case "global_spawn" -> {
                zeroTimer(level, "spawn");
                yield "Set spawn timer to 0 (ticks down each world tick).";
            }
            case "global_sounds" -> {
                zeroTimer(level, "sounds");
                yield "Set sounds timer to 0.";
            }
            case "global_night" -> {
                zeroTimer(level, "night");
                yield "Set night timer to 0.";
            }
            case "global_entities" -> {
                zeroTimer(level, "entities");
                yield "Set entities timer to 0.";
            }
            case "global_structures" -> {
                zeroTimer(level, "structures");
                yield "Set structures timer to 0.";
            }
            case "global_n_spawn" -> {
                zeroTimer(level, "n_spawn");
                yield "Set n_spawn timer to 0.";
            }
            case "global_glass" -> {
                zeroTimer(level, "glass");
                yield "Set glass timer to 0.";
            }
            case "global_jar" -> {
                zeroTimer(level, "structures");
                yield "Set structures timer to 0 (jar uses this timer in original mod).";
            }
            default -> null;
        };
    }

    public static String natural(String event, ServerPlayer player) {
        Level level = player.level();
        double x = player.getX();
        double y = player.getY();
        double z = player.getZ();
        Entity entity = player;
        Ashes1ashesModVariables.MapVariables map = Ashes1ashesModVariables.MapVariables.get(level);

        switch (event) {
            case "spawn" -> {
                map.tiempoSpawn = 0;
                map.syncData(level);
                SpawnProcedure.execute(level, x, y, z);
            }
            case "sounds" -> {
                map.tiempoSonidos = 0;
                map.syncData(level);
                SonidosProcedure.execute(level, x, y, z);
            }
            case "sounds_invisible" -> SonidosInvisiblesProcedure.execute(level, x, y, z, entity);
            case "night" -> {
                map.tiempoNoche = 0;
                map.syncData(level);
                NocheProcedure.execute(level, x, y, z);
            }
            case "jar" -> {
                map.tiempoEstructuras = 0;
                map.syncData(level);
                SpawnJarProcedure.execute(level, x, y, z);
            }
            case "balloon" -> {
                map.tiempoEstructuras = 0;
                map.syncData(level);
                SpawnearGloboProcedure.execute(level, x, y, z);
            }
            case "n_entity" -> {
                map.spawnNGlobal = 0;
                map.syncData(level);
                SpawnNEntidadProcedure.execute(level, x, y, z);
            }
            case "villager" -> {
                map.tiempoEntidades = 0;
                map.syncData(level);
                VillaVillagerProcedure.execute(level, x, y, z);
            }
            case "vila" -> {
                map.tiempoSpawn = 0;
                map.syncData(level);
                VilaProcedure.execute(level, x, y, z);
            }
            case "glass" -> {
                map.tiempoRompeVidrios = 0;
                map.syncData(level);
                RomperVidrioAlrededorProcedure.execute(level, x, y, z);
            }
            case "dark" -> DarkEfectProcedure.execute(level, x, y, z, entity);
            case "door" -> PuertaProcedure.execute(level, x, y, z);
            case "structure" -> EstructuraSpawnProcedure.execute(level, x, y, z);
            case "spawn_block" -> SpawnBloqueInicioProcedure.execute(level, x, y, z, entity);
            case "global_spawn" -> SpawnGlobalProcedure.execute(level);
            case "global_sounds" -> SonidosGlobalProcedure.execute(level);
            case "global_night" -> NocheGlobalProcedure.execute(level);
            case "global_entities" -> EntidadesGlobalProcedure.execute(level);
            case "global_structures" -> EstructuraGlobalProcedure.execute(level);
            case "global_n_spawn" -> SpawnNGlobalProcedure.execute(level);
            case "global_glass" -> GlobalVidriosProcedure.execute(level);
            case "global_jar" -> SpawnJarGlobalProcedure.execute(level);
            default -> {
                return null;
            }
        }

        return "Ran natural procedure once (may still do nothing: needs config ON, sky visible, RNG, correct blocks). Use trigger without 'natural' for guaranteed effect.";
    }

    private static boolean summon(ServerLevel level, EntityType<?> type, BlockPos spawnPos) {
        Entity entity = type.spawn(level, spawnPos, MobSpawnType.COMMAND);
        if (entity == null) {
            return false;
        }
        entity.setDeltaMovement(0, 0, 0);
        return true;
    }

    private static void playSound(ServerLevel level, BlockPos pos, ResourceLocation soundId) {
        SoundEvent sound = BuiltInRegistries.SOUND_EVENT.get(soundId);
        if (sound != null) {
            level.playSound(null, pos, sound, SoundSource.AMBIENT, 1.0f, 1.0f);
        }
    }

    private static int breakGlassAround(ServerLevel level, BlockPos center, int radius) {
        int broken = 0;
        for (BlockPos check : BlockPos.betweenClosed(center.offset(-radius, -2, -radius), center.offset(radius, 2, radius))) {
            BlockState state = level.getBlockState(check);
            if (state.is(Blocks.GLASS) || state.is(Blocks.GLASS_PANE)
                    || state.is(Blocks.TINTED_GLASS) || state.is(BlockTags.create(ResourceLocation.parse("minecraft:impermeable")))) {
                level.destroyBlock(check, true);
                if (++broken >= 12) {
                    break;
                }
            }
        }
        return broken;
    }

    private static String forceDoor(ServerLevel level, BlockPos center) {
        BlockPos doorPos = findNearestDoor(level, center, 8);
        if (doorPos == null) {
            BlockPos placePos = center;
            Direction facing = Direction.SOUTH;
            level.setBlock(placePos, Blocks.OAK_DOOR.defaultBlockState()
                    .setValue(BlockStateProperties.DOUBLE_BLOCK_HALF, DoubleBlockHalf.LOWER)
                    .setValue(BlockStateProperties.HORIZONTAL_FACING, facing), 3);
            level.setBlock(placePos.above(), Blocks.OAK_DOOR.defaultBlockState()
                    .setValue(BlockStateProperties.DOUBLE_BLOCK_HALF, DoubleBlockHalf.UPPER)
                    .setValue(BlockStateProperties.HORIZONTAL_FACING, facing), 3);
            doorPos = placePos;
        }

        BlockState state = level.getBlockState(doorPos);
        if (state.hasProperty(BlockStateProperties.OPEN)) {
            if (state.hasProperty(BlockStateProperties.DOUBLE_BLOCK_HALF)
                    && state.getValue(BlockStateProperties.DOUBLE_BLOCK_HALF) == DoubleBlockHalf.UPPER) {
                doorPos = doorPos.below();
                state = level.getBlockState(doorPos);
            }
            level.setBlock(doorPos, state.setValue(BlockStateProperties.OPEN, true), 3);
            playSound(level, doorPos, ResourceLocation.parse("block.wooden_door.open"));
            return "Opened door at " + doorPos.toShortString() + ".";
        }

        playSound(level, doorPos, ResourceLocation.parse("block.wooden_door.open"));
        return "Played door sound at " + doorPos.toShortString() + ".";
    }

    private static BlockPos findNearestDoor(ServerLevel level, BlockPos center, int radius) {
        BlockPos best = null;
        double bestDist = Double.MAX_VALUE;
        for (BlockPos check : BlockPos.betweenClosed(center.offset(-radius, -2, -radius), center.offset(radius, 2, radius))) {
            if (level.getBlockState(check).is(BlockTags.create(ResourceLocation.parse("minecraft:doors")))) {
                double dist = center.distSqr(check);
                if (dist < bestDist) {
                    bestDist = dist;
                    best = check.immutable();
                }
            }
        }
        return best;
    }

    private static String placeStructure(ServerLevel level, BlockPos playerPos, String structureName, int ox, int oy, int oz) {
        StructureTemplate template = level.getStructureManager()
                .getOrCreate(ResourceLocation.fromNamespaceAndPath("ashes1ashes", structureName));
        if (template.getSize().equals(net.minecraft.core.Vec3i.ZERO)) {
            return "Structure ashes1ashes:" + structureName + " loaded empty (missing or invalid NBT).";
        }
        BlockPos placeAt = playerPos.offset(ox, oy, oz);
        StructurePlaceSettings settings = new StructurePlaceSettings()
                .setRotation(Rotation.NONE)
                .setMirror(Mirror.NONE)
                .addProcessor(BlockIgnoreProcessor.STRUCTURE_BLOCK)
                .setLiquidSettings(LiquidSettings.APPLY_WATERLOGGING);
        boolean placed = template.placeInWorld(level, placeAt, placeAt, settings, level.random, 2);
        return (placed ? "Placed" : "Failed to place")
                + " ashes1ashes:" + structureName
                + " at " + placeAt.toShortString()
                + " (size " + template.getSize().getX() + "x" + template.getSize().getY() + "x" + template.getSize().getZ() + ").";
    }

    private static void zeroTimer(ServerLevel level, String name) {
        Ashes1ashesModVariables.MapVariables vars = Ashes1ashesModVariables.MapVariables.get(level);
        switch (name) {
            case "spawn" -> vars.tiempoSpawn = 0;
            case "sounds" -> vars.tiempoSonidos = 0;
            case "night" -> vars.tiempoNoche = 0;
            case "entities" -> vars.tiempoEntidades = 0;
            case "structures" -> vars.tiempoEstructuras = 0;
            case "n_spawn" -> vars.spawnNGlobal = 0;
            case "glass" -> vars.tiempoRompeVidrios = 0;
            default -> {
            }
        }
        vars.syncData(level);
    }
}
