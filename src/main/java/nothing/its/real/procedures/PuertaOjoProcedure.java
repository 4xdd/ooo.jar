/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.core.BlockPos
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.tags.BlockTags
 *  net.minecraft.util.Mth
 *  net.minecraft.util.RandomSource
 *  net.minecraft.world.level.LevelAccessor
 *  net.minecraft.world.level.block.Block
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.level.block.state.properties.Property
 *  net.minecraftforge.event.entity.player.PlayerInteractEvent$RightClickBlock
 *  net.minecraftforge.eventbus.api.Event
 *  net.minecraftforge.eventbus.api.SubscribeEvent
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 */
package nothing.its.real.procedures;

import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import nothing.its.real.Ashes1ashesMod;
import nothing.its.real.configuration.ConfiguracionConfiguration;
import nothing.its.real.init.Ashes1ashesModBlocks;

@Mod.EventBusSubscriber
public class PuertaOjoProcedure {
    @SubscribeEvent
    public static void onRightClickBlock(PlayerInteractEvent.RightClickBlock event) {
        if (event.getHand() != event.getEntity().m_7655_()) {
            return;
        }
        PuertaOjoProcedure.execute((Event)event, (LevelAccessor)event.getLevel(), event.getPos().m_123341_(), event.getPos().m_123342_(), event.getPos().m_123343_());
    }

    public static void execute(LevelAccessor world, double x, double y, double z) {
        PuertaOjoProcedure.execute(null, world, x, y, z);
    }

    private static void execute(@Nullable Event event, LevelAccessor world, double x, double y, double z) {
        if (((Boolean)ConfiguracionConfiguration.SPAWNBLOCKEYE.get()).booleanValue() && world.m_8055_(BlockPos.m_274561_((double)x, (double)y, (double)z)).m_204336_(BlockTags.create((ResourceLocation)new ResourceLocation("minecraft:doors"))) && Mth.m_216271_((RandomSource)RandomSource.m_216327_(), (int)0, (int)((int)((Double)ConfiguracionConfiguration.EYEBLOCKSPAWN.get()).doubleValue())) == 0) {
            Ashes1ashesMod.queueServerWork(1200, () -> {
                BlockPos _bp = BlockPos.m_274561_((double)x, (double)y, (double)z);
                BlockState _bs = ((Block)Ashes1ashesModBlocks.OJO.get()).m_49966_();
                BlockState _bso = world.m_8055_(_bp);
                for (Map.Entry entry : _bso.m_61148_().entrySet()) {
                    Property _property = _bs.m_60734_().m_49965_().m_61081_(((Property)entry.getKey()).m_61708_());
                    if (_property == null || _bs.m_61143_(_property) == null) continue;
                    try {
                        _bs = (BlockState)_bs.m_61124_(_property, (Comparable)entry.getValue());
                    }
                    catch (Exception exception) {}
                }
                world.m_7731_(_bp, _bs, 3);
            });
        }
    }
}

