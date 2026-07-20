package nothing.its.real.procedures;

import net.minecraft.core.registries.BuiltInRegistries;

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
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.neoforged.bus.api.Event;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;

import nothing.its.real.Ashes1ashesMod;
import nothing.its.real.configuration.ConfiguracionConfiguration;

@EventBusSubscriber(modid = Ashes1ashesMod.MODID)
public class PuertaProcedure {
    @SubscribeEvent
    public static void onRightClickBlock(PlayerInteractEvent.RightClickBlock event) {
        if (event.getHand() != event.getEntity().getUsedItemHand()) {
            return;
        }
        PuertaProcedure.execute((Event)event, (LevelAccessor)event.getLevel(), event.getPos().getX(), event.getPos().getY(), event.getPos().getZ());
    }

    public static void execute(LevelAccessor world, double x, double y, double z) {
        PuertaProcedure.execute(null, world, x, y, z);
    }

    private static void execute(@Nullable Event event, LevelAccessor world, double x, double y, double z) {
        if (((Boolean)ConfiguracionConfiguration.OPENDOOR.get()).booleanValue() && world.getBlockState(BlockPos.containing((double)x, (double)y, (double)z)).is(BlockTags.create((ResourceLocation)ResourceLocation.parse("minecraft:doors")))) {
            if (Mth.nextInt((RandomSource)RandomSource.create(), (int)0, (int)((int)((Double)ConfiguracionConfiguration.ENTIDADABRELAPUERTA.get()).doubleValue())) == 0) {
                Ashes1ashesMod.queueServerWork(350, () -> {
                    if (world instanceof Level) {
                        Level _level = (Level)world;
                        if (!_level.isClientSide()) {
                            _level.playSound(null, BlockPos.containing((double)x, (double)y, (double)z), (SoundEvent)BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("block.wooden_door.open")), SoundSource.NEUTRAL, 1.0f, 1.0f);
                        } else {
                            _level.playLocalSound(x, y, z, (SoundEvent)BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("block.wooden_door.open")), SoundSource.NEUTRAL, 1.0f, 1.0f, false);
                        }
                    }
                });
            } else if (Mth.nextInt((RandomSource)RandomSource.create(), (int)0, (int)((int)((Double)ConfiguracionConfiguration.ENTIDADCIERRALAPUERTA.get()).doubleValue())) == 0) {
                Ashes1ashesMod.queueServerWork(350, () -> {
                    if (world instanceof Level) {
                        Level _level = (Level)world;
                        if (!_level.isClientSide()) {
                            _level.playSound(null, BlockPos.containing((double)x, (double)y, (double)z), (SoundEvent)BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("block.cherry_wood_door.close")), SoundSource.NEUTRAL, 1.0f, 1.0f);
                        } else {
                            _level.playLocalSound(x, y, z, (SoundEvent)BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("block.cherry_wood_door.close")), SoundSource.NEUTRAL, 1.0f, 1.0f, false);
                        }
                    }
                });
            }
        }
        if (((Boolean)ConfiguracionConfiguration.GLASSBREAK.get()).booleanValue() && (world.getBlockState(BlockPos.containing((double)x, (double)y, (double)z)).getBlock() == Blocks.GLASS || world.getBlockState(BlockPos.containing((double)x, (double)y, (double)z)).is(BlockTags.create((ResourceLocation)ResourceLocation.parse("minecraft:impermeable")))) && Mth.nextInt((RandomSource)RandomSource.create(), (int)0, (int)((int)((Double)ConfiguracionConfiguration.ENTIDADROMPEVIDRIOS.get()).doubleValue())) == 0) {
            Ashes1ashesMod.queueServerWork(350, () -> {
                if (world instanceof Level) {
                    Level _level = (Level)world;
                    if (!_level.isClientSide()) {
                        _level.playSound(null, BlockPos.containing((double)x, (double)y, (double)z), (SoundEvent)BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("block.glass.break")), SoundSource.NEUTRAL, 1.0f, 1.0f);
                    } else {
                        _level.playLocalSound(x, y, z, (SoundEvent)BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("block.glass.break")), SoundSource.NEUTRAL, 1.0f, 1.0f, false);
                    }
                }
                BlockPos _bp = BlockPos.containing((double)x, (double)y, (double)z);
                BlockState _bs = Blocks.CAVE_AIR.defaultBlockState();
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

