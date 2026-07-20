/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.core.BlockPos
 *  net.minecraft.util.Mth
 *  net.minecraft.util.RandomSource
 *  net.minecraft.world.level.LevelAccessor
 *  net.minecraft.world.level.block.Blocks
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.level.block.state.properties.Property
 *  net.minecraftforge.event.level.BlockEvent$EntityPlaceEvent
 *  net.minecraftforge.eventbus.api.Event
 *  net.minecraftforge.eventbus.api.SubscribeEvent
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 */
package nothing.its.real.procedures;

import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraftforge.event.level.BlockEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import nothing.its.real.Ashes1ashesMod;
import nothing.its.real.configuration.ConfiguracionConfiguration;

@Mod.EventBusSubscriber
public class AntorchasProcedure {
    @SubscribeEvent
    public static void onBlockPlace(BlockEvent.EntityPlaceEvent event) {
        AntorchasProcedure.execute((Event)event, event.getLevel(), event.getPos().m_123341_(), event.getPos().m_123342_(), event.getPos().m_123343_());
    }

    public static void execute(LevelAccessor world, double x, double y, double z) {
        AntorchasProcedure.execute(null, world, x, y, z);
    }

    private static void execute(@Nullable Event event, LevelAccessor world, double x, double y, double z) {
        if (((Boolean)ConfiguracionConfiguration.TORCHES.get()).booleanValue() && (world.m_8055_(BlockPos.m_274561_((double)x, (double)y, (double)z)).m_60734_() == Blocks.f_50081_ || world.m_8055_(BlockPos.m_274561_((double)x, (double)y, (double)z)).m_60734_() == Blocks.f_50082_) && Math.random() < (Double)ConfiguracionConfiguration.RANDOMTORCH.get()) {
            Ashes1ashesMod.queueServerWork((int)Mth.m_216263_((RandomSource)RandomSource.m_216327_(), (double)((Double)ConfiguracionConfiguration.MINTICKSTORCH.get()), (double)((Double)ConfiguracionConfiguration.MAXTICKSTORCH.get())), () -> {
                BlockPos _bp = BlockPos.m_274561_((double)x, (double)y, (double)z);
                BlockState _bs = Blocks.f_50626_.m_49966_();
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

