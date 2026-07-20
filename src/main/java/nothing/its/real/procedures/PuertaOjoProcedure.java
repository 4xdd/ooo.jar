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
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.neoforged.bus.api.Event;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import nothing.its.real.Ashes1ashesMod;
import nothing.its.real.configuration.ConfiguracionConfiguration;
import nothing.its.real.Ashes1ashesMod;
import nothing.its.real.init.Ashes1ashesModBlocks;

@EventBusSubscriber(modid = Ashes1ashesMod.MODID)
public class PuertaOjoProcedure {
    @SubscribeEvent
    public static void onRightClickBlock(PlayerInteractEvent.RightClickBlock event) {
        if (event.getHand() != event.getEntity().getUsedItemHand()) {
            return;
        }
        PuertaOjoProcedure.execute((Event)event, (LevelAccessor)event.getLevel(), event.getPos().getX(), event.getPos().getY(), event.getPos().getZ());
    }

    public static void execute(LevelAccessor world, double x, double y, double z) {
        PuertaOjoProcedure.execute(null, world, x, y, z);
    }

    private static void execute(@Nullable Event event, LevelAccessor world, double x, double y, double z) {
        if (((Boolean)ConfiguracionConfiguration.SPAWNBLOCKEYE.get()).booleanValue() && world.getBlockState(BlockPos.containing((double)x, (double)y, (double)z)).is(BlockTags.create((ResourceLocation)ResourceLocation.parse("minecraft:doors"))) && Mth.nextInt((RandomSource)RandomSource.create(), (int)0, (int)((int)((Double)ConfiguracionConfiguration.EYEBLOCKSPAWN.get()).doubleValue())) == 0) {
            Ashes1ashesMod.queueServerWork(1200, () -> {
                BlockPos _bp = BlockPos.containing((double)x, (double)y, (double)z);
                BlockState _bs = ((Block)Ashes1ashesModBlocks.OJO.get()).defaultBlockState();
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

