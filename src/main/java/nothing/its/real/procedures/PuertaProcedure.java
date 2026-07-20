/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.core.BlockPos
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.sounds.SoundEvent
 *  net.minecraft.sounds.SoundSource
 *  net.minecraft.tags.BlockTags
 *  net.minecraft.util.Mth
 *  net.minecraft.util.RandomSource
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.LevelAccessor
 *  net.minecraft.world.level.block.Blocks
 *  net.minecraft.world.level.block.state.BlockState
 *  net.minecraft.world.level.block.state.properties.Property
 *  net.minecraftforge.event.entity.player.PlayerInteractEvent$RightClickBlock
 *  net.minecraftforge.eventbus.api.Event
 *  net.minecraftforge.eventbus.api.SubscribeEvent
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.registries.ForgeRegistries
 */
package nothing.its.real.procedures;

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
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.ForgeRegistries;
import nothing.its.real.Ashes1ashesMod;
import nothing.its.real.configuration.ConfiguracionConfiguration;

@Mod.EventBusSubscriber
public class PuertaProcedure {
    @SubscribeEvent
    public static void onRightClickBlock(PlayerInteractEvent.RightClickBlock event) {
        if (event.getHand() != event.getEntity().m_7655_()) {
            return;
        }
        PuertaProcedure.execute((Event)event, (LevelAccessor)event.getLevel(), event.getPos().m_123341_(), event.getPos().m_123342_(), event.getPos().m_123343_());
    }

    public static void execute(LevelAccessor world, double x, double y, double z) {
        PuertaProcedure.execute(null, world, x, y, z);
    }

    private static void execute(@Nullable Event event, LevelAccessor world, double x, double y, double z) {
        if (((Boolean)ConfiguracionConfiguration.OPENDOOR.get()).booleanValue() && world.m_8055_(BlockPos.m_274561_((double)x, (double)y, (double)z)).m_204336_(BlockTags.create((ResourceLocation)new ResourceLocation("minecraft:doors")))) {
            if (Mth.m_216271_((RandomSource)RandomSource.m_216327_(), (int)0, (int)((int)((Double)ConfiguracionConfiguration.ENTIDADABRELAPUERTA.get()).doubleValue())) == 0) {
                Ashes1ashesMod.queueServerWork(350, () -> {
                    if (world instanceof Level) {
                        Level _level = (Level)world;
                        if (!_level.m_5776_()) {
                            _level.m_5594_(null, BlockPos.m_274561_((double)x, (double)y, (double)z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.wooden_door.open")), SoundSource.NEUTRAL, 1.0f, 1.0f);
                        } else {
                            _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.wooden_door.open")), SoundSource.NEUTRAL, 1.0f, 1.0f, false);
                        }
                    }
                });
            } else if (Mth.m_216271_((RandomSource)RandomSource.m_216327_(), (int)0, (int)((int)((Double)ConfiguracionConfiguration.ENTIDADCIERRALAPUERTA.get()).doubleValue())) == 0) {
                Ashes1ashesMod.queueServerWork(350, () -> {
                    if (world instanceof Level) {
                        Level _level = (Level)world;
                        if (!_level.m_5776_()) {
                            _level.m_5594_(null, BlockPos.m_274561_((double)x, (double)y, (double)z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.cherry_wood_door.close")), SoundSource.NEUTRAL, 1.0f, 1.0f);
                        } else {
                            _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.cherry_wood_door.close")), SoundSource.NEUTRAL, 1.0f, 1.0f, false);
                        }
                    }
                });
            }
        }
        if (((Boolean)ConfiguracionConfiguration.GLASSBREAK.get()).booleanValue() && (world.m_8055_(BlockPos.m_274561_((double)x, (double)y, (double)z)).m_60734_() == Blocks.f_50058_ || world.m_8055_(BlockPos.m_274561_((double)x, (double)y, (double)z)).m_204336_(BlockTags.create((ResourceLocation)new ResourceLocation("minecraft:impermeable")))) && Mth.m_216271_((RandomSource)RandomSource.m_216327_(), (int)0, (int)((int)((Double)ConfiguracionConfiguration.ENTIDADROMPEVIDRIOS.get()).doubleValue())) == 0) {
            Ashes1ashesMod.queueServerWork(350, () -> {
                if (world instanceof Level) {
                    Level _level = (Level)world;
                    if (!_level.m_5776_()) {
                        _level.m_5594_(null, BlockPos.m_274561_((double)x, (double)y, (double)z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.glass.break")), SoundSource.NEUTRAL, 1.0f, 1.0f);
                    } else {
                        _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("block.glass.break")), SoundSource.NEUTRAL, 1.0f, 1.0f, false);
                    }
                }
                BlockPos _bp = BlockPos.m_274561_((double)x, (double)y, (double)z);
                BlockState _bs = Blocks.f_50627_.m_49966_();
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

