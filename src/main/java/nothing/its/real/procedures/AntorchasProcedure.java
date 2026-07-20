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
import net.neoforged.neoforge.event.level.BlockEvent;
import net.neoforged.bus.api.Event;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import nothing.its.real.Ashes1ashesMod;
import nothing.its.real.configuration.ConfiguracionConfiguration;

@EventBusSubscriber(modid = Ashes1ashesMod.MODID)
public class AntorchasProcedure {
    @SubscribeEvent
    public static void onBlockPlace(BlockEvent.EntityPlaceEvent event) {
        AntorchasProcedure.execute((Event)event, event.getLevel(), event.getPos().getX(), event.getPos().getY(), event.getPos().getZ());
    }

    public static void execute(LevelAccessor world, double x, double y, double z) {
        AntorchasProcedure.execute(null, world, x, y, z);
    }

    private static void execute(@Nullable Event event, LevelAccessor world, double x, double y, double z) {
        if (((Boolean)ConfiguracionConfiguration.TORCHES.get()).booleanValue() && (world.getBlockState(BlockPos.containing((double)x, (double)y, (double)z)).getBlock() == Blocks.TORCH || world.getBlockState(BlockPos.containing((double)x, (double)y, (double)z)).getBlock() == Blocks.WALL_TORCH) && Math.random() < (Double)ConfiguracionConfiguration.RANDOMTORCH.get()) {
            Ashes1ashesMod.queueServerWork((int)Mth.nextDouble((RandomSource)RandomSource.create(), (double)((Double)ConfiguracionConfiguration.MINTICKSTORCH.get()), (double)((Double)ConfiguracionConfiguration.MAXTICKSTORCH.get())), () -> {
                BlockPos _bp = BlockPos.containing((double)x, (double)y, (double)z);
                BlockState _bs = Blocks.VOID_AIR.defaultBlockState();
                BlockState _bso = world.getBlockState(_bp);
                for (Map.Entry entry : _bso.getValues().entrySet()) {
                    Property _property = _bs.getBlock().getStateDefinition().getProperty(((Property)entry.getKey()).getName());
                    if (_property == null || _bs.getValue(_property) == null) continue;
                    try {
                        _bs = (BlockState)_bs.setValue(_property, (Comparable)entry.getValue());
                    }
                    catch (Exception exception) {}
                }
                world.setBlock(_bp, _bs, 3);
            });
        }
    }
}

