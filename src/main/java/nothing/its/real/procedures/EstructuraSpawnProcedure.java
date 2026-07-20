/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.core.BlockPos
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.server.level.ServerLevel
 *  net.minecraft.util.Mth
 *  net.minecraft.util.RandomSource
 *  net.minecraft.world.level.LevelAccessor
 *  net.minecraft.world.level.ServerLevelAccessor
 *  net.minecraft.world.level.block.Blocks
 *  net.minecraft.world.level.block.Mirror
 *  net.minecraft.world.level.block.Rotation
 *  net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings
 *  net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate
 *  net.minecraftforge.event.entity.player.PlayerInteractEvent$LeftClickBlock
 *  net.minecraftforge.eventbus.api.Event
 *  net.minecraftforge.eventbus.api.SubscribeEvent
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 */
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
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import nothing.its.real.configuration.ConfiguracionConfiguration;
import nothing.its.real.init.Ashes1ashesModBlocks;

@Mod.EventBusSubscriber
public class EstructuraSpawnProcedure {
    @SubscribeEvent
    public static void onLeftClickBlock(PlayerInteractEvent.LeftClickBlock event) {
        if (event.getHand() != event.getEntity().m_7655_()) {
            return;
        }
        EstructuraSpawnProcedure.execute((Event)event, (LevelAccessor)event.getLevel(), event.getPos().m_123341_(), event.getPos().m_123342_(), event.getPos().m_123343_());
    }

    public static void execute(LevelAccessor world, double x, double y, double z) {
        EstructuraSpawnProcedure.execute(null, world, x, y, z);
    }

    private static void execute(@Nullable Event event, LevelAccessor world, double x, double y, double z) {
        if (((Boolean)ConfiguracionConfiguration.ENABLEEYETOUCH.get()).booleanValue() && world.m_8055_(BlockPos.m_274561_((double)x, (double)y, (double)z)).m_60734_() == Ashes1ashesModBlocks.OJO.get() && ((Boolean)ConfiguracionConfiguration.ENABLEMAZE.get()).booleanValue()) {
            ServerLevel _serverworld;
            StructureTemplate template;
            if (((Boolean)ConfiguracionConfiguration.ENABLEBEDROCK.get()).booleanValue()) {
                if (Mth.m_216271_((RandomSource)RandomSource.m_216327_(), (int)0, (int)((int)((Double)ConfiguracionConfiguration.MAXTOUCHPROBABILITY.get()).doubleValue())) == 0) {
                    if (world instanceof ServerLevel && (template = (_serverworld = (ServerLevel)world).m_215082_().m_230359_(new ResourceLocation("ashes1ashes", "maze"))) != null) {
                        template.m_230328_((ServerLevelAccessor)_serverworld, BlockPos.m_274561_((double)(x - 5.0), (double)(y - 49.0), (double)(z - 27.0)), BlockPos.m_274561_((double)(x - 5.0), (double)(y - 49.0), (double)(z - 27.0)), new StructurePlaceSettings().m_74379_(Rotation.NONE).m_74377_(Mirror.NONE).m_74392_(false), _serverworld.f_46441_, 3);
                    }
                    world.m_7731_(BlockPos.m_274561_((double)x, (double)y, (double)z), Blocks.f_50016_.m_49966_(), 3);
                }
                if (Mth.m_216271_((RandomSource)RandomSource.m_216327_(), (int)0, (int)((int)((Double)ConfiguracionConfiguration.MAXTOUCHPROBABILITY.get()).doubleValue())) == 0) {
                    if (world instanceof ServerLevel && (template = (_serverworld = (ServerLevel)world).m_215082_().m_230359_(new ResourceLocation("ashes1ashes", "maze2"))) != null) {
                        template.m_230328_((ServerLevelAccessor)_serverworld, BlockPos.m_274561_((double)(x - 37.0), (double)(y - 48.0), (double)(z - 18.0)), BlockPos.m_274561_((double)(x - 37.0), (double)(y - 48.0), (double)(z - 18.0)), new StructurePlaceSettings().m_74379_(Rotation.NONE).m_74377_(Mirror.NONE).m_74392_(false), _serverworld.f_46441_, 3);
                    }
                    world.m_7731_(BlockPos.m_274561_((double)x, (double)y, (double)z), Blocks.f_50016_.m_49966_(), 3);
                }
                if (Mth.m_216271_((RandomSource)RandomSource.m_216327_(), (int)0, (int)((int)((Double)ConfiguracionConfiguration.MAXTOUCHPROBABILITY.get()).doubleValue())) == 0) {
                    if (world instanceof ServerLevel && (template = (_serverworld = (ServerLevel)world).m_215082_().m_230359_(new ResourceLocation("ashes1ashes", "pasillos"))) != null) {
                        template.m_230328_((ServerLevelAccessor)_serverworld, BlockPos.m_274561_((double)(x - 2.0), (double)(y - 49.0), (double)(z - 42.0)), BlockPos.m_274561_((double)(x - 2.0), (double)(y - 49.0), (double)(z - 42.0)), new StructurePlaceSettings().m_74379_(Rotation.NONE).m_74377_(Mirror.NONE).m_74392_(false), _serverworld.f_46441_, 3);
                    }
                    world.m_7731_(BlockPos.m_274561_((double)x, (double)y, (double)z), Blocks.f_50016_.m_49966_(), 3);
                }
            }
            if (((Boolean)ConfiguracionConfiguration.ENABLEOBSIDIAN.get()).booleanValue()) {
                if (Mth.m_216271_((RandomSource)RandomSource.m_216327_(), (int)0, (int)((int)((Double)ConfiguracionConfiguration.MAXTOUCHPROBABILITY.get()).doubleValue())) == 0) {
                    if (world instanceof ServerLevel && (template = (_serverworld = (ServerLevel)world).m_215082_().m_230359_(new ResourceLocation("ashes1ashes", "maze1obsidian"))) != null) {
                        template.m_230328_((ServerLevelAccessor)_serverworld, BlockPos.m_274561_((double)(x - 5.0), (double)(y - 49.0), (double)(z - 27.0)), BlockPos.m_274561_((double)(x - 5.0), (double)(y - 49.0), (double)(z - 27.0)), new StructurePlaceSettings().m_74379_(Rotation.NONE).m_74377_(Mirror.NONE).m_74392_(false), _serverworld.f_46441_, 3);
                    }
                    world.m_7731_(BlockPos.m_274561_((double)x, (double)y, (double)z), Blocks.f_50016_.m_49966_(), 3);
                }
                if (Mth.m_216271_((RandomSource)RandomSource.m_216327_(), (int)0, (int)((int)((Double)ConfiguracionConfiguration.MAXTOUCHPROBABILITY.get()).doubleValue())) == 0) {
                    if (world instanceof ServerLevel && (template = (_serverworld = (ServerLevel)world).m_215082_().m_230359_(new ResourceLocation("ashes1ashes", "maze2obsidian"))) != null) {
                        template.m_230328_((ServerLevelAccessor)_serverworld, BlockPos.m_274561_((double)(x - 37.0), (double)(y - 48.0), (double)(z - 18.0)), BlockPos.m_274561_((double)(x - 37.0), (double)(y - 48.0), (double)(z - 18.0)), new StructurePlaceSettings().m_74379_(Rotation.NONE).m_74377_(Mirror.NONE).m_74392_(false), _serverworld.f_46441_, 3);
                    }
                    world.m_7731_(BlockPos.m_274561_((double)x, (double)y, (double)z), Blocks.f_50016_.m_49966_(), 3);
                }
                if (Mth.m_216271_((RandomSource)RandomSource.m_216327_(), (int)0, (int)((int)((Double)ConfiguracionConfiguration.MAXTOUCHPROBABILITY.get()).doubleValue())) == 0) {
                    if (world instanceof ServerLevel && (template = (_serverworld = (ServerLevel)world).m_215082_().m_230359_(new ResourceLocation("ashes1ashes", "hallwaysobsidian"))) != null) {
                        template.m_230328_((ServerLevelAccessor)_serverworld, BlockPos.m_274561_((double)(x - 2.0), (double)(y - 49.0), (double)(z - 42.0)), BlockPos.m_274561_((double)(x - 2.0), (double)(y - 49.0), (double)(z - 42.0)), new StructurePlaceSettings().m_74379_(Rotation.NONE).m_74377_(Mirror.NONE).m_74392_(false), _serverworld.f_46441_, 3);
                    }
                    world.m_7731_(BlockPos.m_274561_((double)x, (double)y, (double)z), Blocks.f_50016_.m_49966_(), 3);
                }
            }
        }
    }
}

