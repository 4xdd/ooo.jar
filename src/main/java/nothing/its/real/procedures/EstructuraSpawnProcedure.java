package nothing.its.real.procedures;

import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.neoforged.bus.api.Event;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import nothing.its.real.configuration.ConfiguracionConfiguration;
import nothing.its.real.Ashes1ashesMod;
import nothing.its.real.init.Ashes1ashesModBlocks;

@EventBusSubscriber(modid = Ashes1ashesMod.MODID)
public class EstructuraSpawnProcedure {
    @SubscribeEvent
    public static void onLeftClickBlock(PlayerInteractEvent.LeftClickBlock event) {
        if (event.getHand() != event.getEntity().getUsedItemHand()) {
            return;
        }
        EstructuraSpawnProcedure.execute((Event)event, (LevelAccessor)event.getLevel(), event.getPos().getX(), event.getPos().getY(), event.getPos().getZ());
    }

    public static void execute(LevelAccessor world, double x, double y, double z) {
        EstructuraSpawnProcedure.execute(null, world, x, y, z);
    }

    private static void execute(@Nullable Event event, LevelAccessor world, double x, double y, double z) {
        if (((Boolean)ConfiguracionConfiguration.ENABLEEYETOUCH.get()).booleanValue() && world.getBlockState(BlockPos.containing((double)x, (double)y, (double)z)).getBlock() == Ashes1ashesModBlocks.OJO.get() && ((Boolean)ConfiguracionConfiguration.ENABLEMAZE.get()).booleanValue()) {
            ServerLevel _serverworld;
            StructureTemplate template;
            if (((Boolean)ConfiguracionConfiguration.ENABLEBEDROCK.get()).booleanValue()) {
                if (Mth.nextInt((RandomSource)RandomSource.create(), (int)0, (int)((int)((Double)ConfiguracionConfiguration.MAXTOUCHPROBABILITY.get()).doubleValue())) == 0) {
                    if (world instanceof ServerLevel && (template = (_serverworld = (ServerLevel)world).getStructureManager().getOrCreate(ResourceLocation.fromNamespaceAndPath("ashes1ashes", "maze"))) != null) {
                        template.placeInWorld((ServerLevelAccessor)_serverworld, BlockPos.containing((double)(x - 5.0), (double)(y - 49.0), (double)(z - 27.0)), BlockPos.containing((double)(x - 5.0), (double)(y - 49.0), (double)(z - 27.0)), new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
                    }
                    world.setBlock(BlockPos.containing((double)x, (double)y, (double)z), Blocks.AIR.defaultBlockState(), 3);
                }
                if (Mth.nextInt((RandomSource)RandomSource.create(), (int)0, (int)((int)((Double)ConfiguracionConfiguration.MAXTOUCHPROBABILITY.get()).doubleValue())) == 0) {
                    if (world instanceof ServerLevel && (template = (_serverworld = (ServerLevel)world).getStructureManager().getOrCreate(ResourceLocation.fromNamespaceAndPath("ashes1ashes", "maze2"))) != null) {
                        template.placeInWorld((ServerLevelAccessor)_serverworld, BlockPos.containing((double)(x - 37.0), (double)(y - 48.0), (double)(z - 18.0)), BlockPos.containing((double)(x - 37.0), (double)(y - 48.0), (double)(z - 18.0)), new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
                    }
                    world.setBlock(BlockPos.containing((double)x, (double)y, (double)z), Blocks.AIR.defaultBlockState(), 3);
                }
                if (Mth.nextInt((RandomSource)RandomSource.create(), (int)0, (int)((int)((Double)ConfiguracionConfiguration.MAXTOUCHPROBABILITY.get()).doubleValue())) == 0) {
                    if (world instanceof ServerLevel && (template = (_serverworld = (ServerLevel)world).getStructureManager().getOrCreate(ResourceLocation.fromNamespaceAndPath("ashes1ashes", "pasillos"))) != null) {
                        template.placeInWorld((ServerLevelAccessor)_serverworld, BlockPos.containing((double)(x - 2.0), (double)(y - 49.0), (double)(z - 42.0)), BlockPos.containing((double)(x - 2.0), (double)(y - 49.0), (double)(z - 42.0)), new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
                    }
                    world.setBlock(BlockPos.containing((double)x, (double)y, (double)z), Blocks.AIR.defaultBlockState(), 3);
                }
            }
            if (((Boolean)ConfiguracionConfiguration.ENABLEOBSIDIAN.get()).booleanValue()) {
                if (Mth.nextInt((RandomSource)RandomSource.create(), (int)0, (int)((int)((Double)ConfiguracionConfiguration.MAXTOUCHPROBABILITY.get()).doubleValue())) == 0) {
                    if (world instanceof ServerLevel && (template = (_serverworld = (ServerLevel)world).getStructureManager().getOrCreate(ResourceLocation.fromNamespaceAndPath("ashes1ashes", "maze1obsidian"))) != null) {
                        template.placeInWorld((ServerLevelAccessor)_serverworld, BlockPos.containing((double)(x - 5.0), (double)(y - 49.0), (double)(z - 27.0)), BlockPos.containing((double)(x - 5.0), (double)(y - 49.0), (double)(z - 27.0)), new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
                    }
                    world.setBlock(BlockPos.containing((double)x, (double)y, (double)z), Blocks.AIR.defaultBlockState(), 3);
                }
                if (Mth.nextInt((RandomSource)RandomSource.create(), (int)0, (int)((int)((Double)ConfiguracionConfiguration.MAXTOUCHPROBABILITY.get()).doubleValue())) == 0) {
                    if (world instanceof ServerLevel && (template = (_serverworld = (ServerLevel)world).getStructureManager().getOrCreate(ResourceLocation.fromNamespaceAndPath("ashes1ashes", "maze2obsidian"))) != null) {
                        template.placeInWorld((ServerLevelAccessor)_serverworld, BlockPos.containing((double)(x - 37.0), (double)(y - 48.0), (double)(z - 18.0)), BlockPos.containing((double)(x - 37.0), (double)(y - 48.0), (double)(z - 18.0)), new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
                    }
                    world.setBlock(BlockPos.containing((double)x, (double)y, (double)z), Blocks.AIR.defaultBlockState(), 3);
                }
                if (Mth.nextInt((RandomSource)RandomSource.create(), (int)0, (int)((int)((Double)ConfiguracionConfiguration.MAXTOUCHPROBABILITY.get()).doubleValue())) == 0) {
                    if (world instanceof ServerLevel && (template = (_serverworld = (ServerLevel)world).getStructureManager().getOrCreate(ResourceLocation.fromNamespaceAndPath("ashes1ashes", "hallwaysobsidian"))) != null) {
                        template.placeInWorld((ServerLevelAccessor)_serverworld, BlockPos.containing((double)(x - 2.0), (double)(y - 49.0), (double)(z - 42.0)), BlockPos.containing((double)(x - 2.0), (double)(y - 49.0), (double)(z - 42.0)), new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
                    }
                    world.setBlock(BlockPos.containing((double)x, (double)y, (double)z), Blocks.AIR.defaultBlockState(), 3);
                }
            }
        }
    }
}

