package nothing.its.real.procedures;

import net.minecraft.core.registries.BuiltInRegistries;

import nothing.its.real.Ashes1ashesMod;

import java.util.Map;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Property;
import net.neoforged.neoforge.event.tick.ServerTickEvent;
import net.neoforged.bus.api.Event;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import net.neoforged.fml.common.EventBusSubscriber;

import nothing.its.real.configuration.ConfiguracionConfiguration;
import nothing.its.real.network.Ashes1ashesModVariables;

@EventBusSubscriber(modid = Ashes1ashesMod.MODID)
public class RomperVidrioAlrededorProcedure {
    @SubscribeEvent
    public static void onPlayerTick(PlayerTickEvent.Post event) {
        if (!OverworldTickGuard.isOverworldServerPlayerTick(event)) {
            return;
        }
        RomperVidrioAlrededorProcedure.execute((Event)event, (LevelAccessor)event.getEntity().level(), event.getEntity().getX(), event.getEntity().getY(), event.getEntity().getZ());
    }

    public static void execute(LevelAccessor world, double x, double y, double z) {
        RomperVidrioAlrededorProcedure.execute(null, world, x, y, z);
    }

    private static void execute(@Nullable Event event, LevelAccessor world, double x, double y, double z) {
        boolean found = false;
        double sx = 0.0;
        double sy = 0.0;
        double sz = 0.0;
        if (((Boolean)ConfiguracionConfiguration.GLASSBREAK2.get()).booleanValue() && Ashes1ashesModVariables.MapVariables.get((LevelAccessor)world).tiempoRompeVidrios == 0.0 && Mth.nextInt((RandomSource)RandomSource.create(), (int)1, (int)((int)((Double)ConfiguracionConfiguration.JUGADORROMPEVIDRIOS.get()).doubleValue())) == 1) {
            sx = Mth.nextDouble((RandomSource)RandomSource.create(), (double)-1.0, (double)((Double)ConfiguracionConfiguration.BLOQUESDISTANCIA.get()));
            found = false;
            for (int index0 = 0; index0 < 6; ++index0) {
                sy = Mth.nextDouble((RandomSource)RandomSource.create(), (double)-1.0, (double)((Double)ConfiguracionConfiguration.BLOQUESDISTANCIA.get()));
                for (int index1 = 0; index1 < 6; ++index1) {
                    sz = Mth.nextDouble((RandomSource)RandomSource.create(), (double)-1.0, (double)((Double)ConfiguracionConfiguration.BLOQUESDISTANCIA.get()));
                    for (int index2 = 0; index2 < 6; ++index2) {
                        if (world.getBlockState(BlockPos.containing((double)(x + sx), (double)(y + sy), (double)(z + sz))).getBlock() == Blocks.GLASS || world.getBlockState(BlockPos.containing((double)(x + sx), (double)(y + sy), (double)(z + sz))).getBlock() == Blocks.GLASS_PANE || world.getBlockState(BlockPos.containing((double)(x + sx), (double)(y + sy), (double)(z + sz))).is(BlockTags.create((ResourceLocation)ResourceLocation.parse("minecraft:impermeable")))) {
                            BlockPos _bp = BlockPos.containing((double)(x + sx), (double)(y + sy), (double)(z + sz));
                            BlockState _bs = Blocks.AIR.defaultBlockState();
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
                            found = true;
                        }
                        sz += 1.0;
                    }
                    sy += 1.0;
                }
                sx += 1.0;
            }
            if (found && world instanceof Level) {
                Level _level = (Level)world;
                if (!_level.isClientSide()) {
                    _level.playSound(null, BlockPos.containing((double)x, (double)y, (double)z), (SoundEvent)BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("block.glass.break")), SoundSource.NEUTRAL, 1.0f, 1.0f);
                } else {
                    _level.playLocalSound(x, y, z, (SoundEvent)BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("block.glass.break")), SoundSource.NEUTRAL, 1.0f, 1.0f, false);
                }
            }
        }
    }
}

