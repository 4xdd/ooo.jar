package nothing.its.real.procedures;

import net.minecraft.core.registries.BuiltInRegistries;

import nothing.its.real.Ashes1ashesMod;

import java.util.ArrayList;
import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.neoforged.neoforge.event.tick.ServerTickEvent;
import net.neoforged.bus.api.Event;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import net.neoforged.fml.common.EventBusSubscriber;

import nothing.its.real.configuration.ConfiguracionConfiguration;
import nothing.its.real.network.Ashes1ashesModVariables;

@EventBusSubscriber(modid = Ashes1ashesMod.MODID)
public class SonidosProcedure {
    @SubscribeEvent
    public static void onPlayerTick(PlayerTickEvent.Post event) {
        if (!OverworldTickGuard.isOverworldServerPlayerTick(event)) {
            return;
        }
        SonidosProcedure.execute((Event)event, (LevelAccessor)event.getEntity().level(), event.getEntity().getX(), event.getEntity().getY(), event.getEntity().getZ());
    }

    public static void execute(LevelAccessor world, double x, double y, double z) {
        SonidosProcedure.execute(null, world, x, y, z);
    }

    private static void execute(@Nullable Event event, LevelAccessor world, double x, double y, double z) {
        double SelectorSonidos3 = 0.0;
        double SelectorSonidos2 = 0.0;
        double SelectorSonidos = 0.0;
        for (Player entityiterator : new ArrayList<>(world.players())) {
            if (Ashes1ashesModVariables.MapVariables.get((LevelAccessor)world).tiempoSonidos != 0.0 || !(entityiterator instanceof Player) || !((Boolean)ConfiguracionConfiguration.ACTIVATESOUNDS.get()).booleanValue()) continue;
            if (Math.random() < (Double)ConfiguracionConfiguration.FRECUENCIASONIDOS.get() && world.canSeeSkyFromBelowWater(BlockPos.containing((double)x, (double)y, (double)z))) {
                SelectorSonidos2 = Mth.nextInt((RandomSource)RandomSource.create(), (int)0, (int)17);
                if (SelectorSonidos2 == 0.0 && world instanceof Level) {
                    ((Level)world).playSound(null, BlockPos.containing((double)x, (double)y, (double)z), (SoundEvent)BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("ashes1ashes:caminartierra")), SoundSource.AMBIENT, 1.0f, 1.0f);
                }
                if (SelectorSonidos2 == 1.0 && world instanceof Level) {
                    ((Level)world).playSound(null, BlockPos.containing((double)x, (double)y, (double)z), (SoundEvent)BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("ashes1ashes:caminarpiedra")), SoundSource.AMBIENT, 1.0f, 1.0f);
                }
                if (SelectorSonidos2 == 2.0 && world instanceof Level) {
                    ((Level)world).playSound(null, BlockPos.containing((double)x, (double)y, (double)z), (SoundEvent)BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("ashes1ashes:corriendo")), SoundSource.AMBIENT, 1.0f, 1.0f);
                }
                if (SelectorSonidos2 == 3.0 && Math.random() < 0.1 && world instanceof Level) {
                    ((Level)world).playSound(null, BlockPos.containing((double)x, (double)y, (double)z), (SoundEvent)BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("entity.player.breath")), SoundSource.AMBIENT, 1.0f, 1.0f);
                }
                if (SelectorSonidos2 == 4.0 && world instanceof Level) {
                    ((Level)world).playSound(null, BlockPos.containing((double)x, (double)y, (double)z), (SoundEvent)BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("ashes1ashes:ambience01")), SoundSource.AMBIENT, 1.0f, 1.0f);
                }
                if (SelectorSonidos2 == 5.0 && world instanceof Level) {
                    ((Level)world).playSound(null, BlockPos.containing((double)x, (double)y, (double)z), (SoundEvent)BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("ashes1ashes:ambience02")), SoundSource.AMBIENT, 1.0f, 1.0f);
                }
                if (SelectorSonidos2 == 6.0 && world instanceof Level) {
                    ((Level)world).playSound(null, BlockPos.containing((double)x, (double)y, (double)z), (SoundEvent)BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("ashes1ashes:ambience06")), SoundSource.AMBIENT, 1.0f, 1.0f);
                }
                if (SelectorSonidos2 == 7.0 && world instanceof Level) {
                    ((Level)world).playSound(null, BlockPos.containing((double)x, (double)y, (double)z), (SoundEvent)BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("ashes1ashes:ambience07")), SoundSource.AMBIENT, 1.0f, 1.0f);
                }
                if (SelectorSonidos2 == 8.0 && world instanceof Level) {
                    ((Level)world).playSound(null, BlockPos.containing((double)x, (double)y, (double)z), (SoundEvent)BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("ashes1ashes:ambience08")), SoundSource.AMBIENT, 1.0f, 1.0f);
                }
                if (SelectorSonidos2 == 9.0 && world instanceof Level) {
                    ((Level)world).playSound(null, BlockPos.containing((double)x, (double)y, (double)z), (SoundEvent)BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("ashes1ashes:ambience09")), SoundSource.AMBIENT, 1.0f, 1.0f);
                }
                if (SelectorSonidos2 == 10.0 && world instanceof Level) {
                    ((Level)world).playSound(null, BlockPos.containing((double)x, (double)y, (double)z), (SoundEvent)BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("ashes1ashes:ambience10")), SoundSource.AMBIENT, 1.0f, 1.0f);
                }
                if (SelectorSonidos2 == 11.0 && world instanceof Level) {
                    ((Level)world).playSound(null, BlockPos.containing((double)x, (double)y, (double)z), (SoundEvent)BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("ashes1ashes:ambience12")), SoundSource.AMBIENT, 1.0f, 1.0f);
                }
                if (SelectorSonidos2 == 12.0 && world instanceof Level) {
                    ((Level)world).playSound(null, BlockPos.containing((double)x, (double)y, (double)z), (SoundEvent)BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("ashes1ashes:ambience13")), SoundSource.AMBIENT, 1.0f, 1.0f);
                }
                if (SelectorSonidos2 == 13.0 && world instanceof Level) {
                    ((Level)world).playSound(null, BlockPos.containing((double)x, (double)y, (double)z), (SoundEvent)BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("ashes1ashes:ambience14")), SoundSource.AMBIENT, 1.0f, 1.0f);
                }
                if (SelectorSonidos2 == 14.0 && world instanceof Level) {
                    ((Level)world).playSound(null, BlockPos.containing((double)x, (double)y, (double)z), (SoundEvent)BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("ashes1ashes:ambience15")), SoundSource.AMBIENT, 1.0f, 1.0f);
                }
                if (SelectorSonidos2 == 15.0 && world instanceof Level) {
                    ((Level)world).playSound(null, BlockPos.containing((double)x, (double)y, (double)z), (SoundEvent)BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("ashes1ashes:ambience16")), SoundSource.AMBIENT, 1.0f, 1.0f);
                }
                if (SelectorSonidos2 == 16.0 && world instanceof Level) {
                    ((Level)world).playSound(null, BlockPos.containing((double)x, (double)y, (double)z), (SoundEvent)BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("ashes1ashes:ambience17")), SoundSource.AMBIENT, 1.0f, 1.0f);
                }
                if (SelectorSonidos2 == 17.0 && world instanceof Level) {
                    ((Level)world).playSound(null, BlockPos.containing((double)x, (double)y, (double)z), (SoundEvent)BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("ashes1ashes:ambience18")), SoundSource.AMBIENT, 1.0f, 1.0f);
                }
            }
            if (Math.random() < (Double)ConfiguracionConfiguration.FRECUENCIASONIDOS2.get() && (!world.canSeeSkyFromBelowWater(BlockPos.containing((double)x, (double)y, (double)z)) || world.getBiome(BlockPos.containing((double)x, (double)y, (double)z)).is(ResourceLocation.parse("lush_caves")) || world.getBiome(BlockPos.containing((double)x, (double)y, (double)z)).is(ResourceLocation.parse("dripstone_caves")))) {
                SelectorSonidos = Mth.nextInt((RandomSource)RandomSource.create(), (int)0, (int)23);
                if (SelectorSonidos == 0.0 && world instanceof Level) {
                    ((Level)world).playSound(null, BlockPos.containing((double)x, (double)y, (double)z), (SoundEvent)BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("ashes1ashes:cave-sound-5")), SoundSource.AMBIENT, 1.0f, 1.0f);
                }
                if (SelectorSonidos == 1.0 && world instanceof Level) {
                    ((Level)world).playSound(null, BlockPos.containing((double)x, (double)y, (double)z), (SoundEvent)BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("ashes1ashes:cave-sound-4")), SoundSource.AMBIENT, 1.0f, 1.0f);
                }
                if (SelectorSonidos == 2.0 && world instanceof Level) {
                    ((Level)world).playSound(null, BlockPos.containing((double)x, (double)y, (double)z), (SoundEvent)BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("ashes1ashes:cave-sound-14")), SoundSource.AMBIENT, 1.0f, 1.0f);
                }
                if (SelectorSonidos == 3.0 && world instanceof Level) {
                    ((Level)world).playSound(null, BlockPos.containing((double)x, (double)y, (double)z), (SoundEvent)BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("ashes1ashes:cave-sound-19")), SoundSource.AMBIENT, 1.0f, 1.0f);
                }
                if (SelectorSonidos == 4.0 && world instanceof Level) {
                    ((Level)world).playSound(null, BlockPos.containing((double)x, (double)y, (double)z), (SoundEvent)BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("ashes1ashes:cave-sound-12")), SoundSource.AMBIENT, 1.0f, 1.0f);
                }
                if (SelectorSonidos == 5.0 && world instanceof Level) {
                    ((Level)world).playSound(null, BlockPos.containing((double)x, (double)y, (double)z), (SoundEvent)BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("ashes1ashes:cave-sound-11")), SoundSource.AMBIENT, 1.0f, 1.0f);
                }
                if (SelectorSonidos == 6.0 && world instanceof Level) {
                    ((Level)world).playSound(null, BlockPos.containing((double)x, (double)y, (double)z), (SoundEvent)BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("ashes1ashes:cave-sound-7")), SoundSource.AMBIENT, 1.0f, 1.0f);
                }
                if (SelectorSonidos == 7.0 && world instanceof Level) {
                    ((Level)world).playSound(null, BlockPos.containing((double)x, (double)y, (double)z), (SoundEvent)BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("ashes1ashes:cueva21")), SoundSource.AMBIENT, 1.0f, 1.0f);
                }
                if (SelectorSonidos == 8.0 && world instanceof Level) {
                    ((Level)world).playSound(null, BlockPos.containing((double)x, (double)y, (double)z), (SoundEvent)BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("ashes1ashes:caminarpiedra")), SoundSource.AMBIENT, 1.0f, 1.0f);
                }
                if (SelectorSonidos == 9.0 && Math.random() < 0.1 && world instanceof Level) {
                    ((Level)world).playSound(null, BlockPos.containing((double)x, (double)y, (double)z), (SoundEvent)BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("entity.player.breath")), SoundSource.AMBIENT, 1.0f, 1.0f);
                }
                if (SelectorSonidos == 10.0 && world instanceof Level) {
                    ((Level)world).playSound(null, BlockPos.containing((double)x, (double)y, (double)z), (SoundEvent)BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("ashes1ashes:ambience01")), SoundSource.AMBIENT, 1.0f, 1.0f);
                }
                if (SelectorSonidos == 11.0 && world instanceof Level) {
                    ((Level)world).playSound(null, BlockPos.containing((double)x, (double)y, (double)z), (SoundEvent)BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("ashes1ashes:ambience02")), SoundSource.AMBIENT, 1.0f, 1.0f);
                }
                if (SelectorSonidos == 12.0 && world instanceof Level) {
                    ((Level)world).playSound(null, BlockPos.containing((double)x, (double)y, (double)z), (SoundEvent)BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("ashes1ashes:ambience06")), SoundSource.AMBIENT, 1.0f, 1.0f);
                }
                if (SelectorSonidos == 13.0 && world instanceof Level) {
                    ((Level)world).playSound(null, BlockPos.containing((double)x, (double)y, (double)z), (SoundEvent)BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("ashes1ashes:ambience07")), SoundSource.AMBIENT, 1.0f, 1.0f);
                }
                if (SelectorSonidos == 14.0 && world instanceof Level) {
                    ((Level)world).playSound(null, BlockPos.containing((double)x, (double)y, (double)z), (SoundEvent)BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("ashes1ashes:ambience08")), SoundSource.AMBIENT, 1.0f, 1.0f);
                }
                if (SelectorSonidos == 15.0 && world instanceof Level) {
                    ((Level)world).playSound(null, BlockPos.containing((double)x, (double)y, (double)z), (SoundEvent)BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("ashes1ashes:ambience09")), SoundSource.AMBIENT, 1.0f, 1.0f);
                }
                if (SelectorSonidos == 16.0 && world instanceof Level) {
                    ((Level)world).playSound(null, BlockPos.containing((double)x, (double)y, (double)z), (SoundEvent)BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("ashes1ashes:ambience10")), SoundSource.AMBIENT, 1.0f, 1.0f);
                }
                if (SelectorSonidos == 17.0 && world instanceof Level) {
                    ((Level)world).playSound(null, BlockPos.containing((double)x, (double)y, (double)z), (SoundEvent)BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("ashes1ashes:ambience12")), SoundSource.AMBIENT, 1.0f, 1.0f);
                }
                if (SelectorSonidos == 18.0 && world instanceof Level) {
                    ((Level)world).playSound(null, BlockPos.containing((double)x, (double)y, (double)z), (SoundEvent)BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("ashes1ashes:ambience13")), SoundSource.AMBIENT, 1.0f, 1.0f);
                }
                if (SelectorSonidos == 19.0 && world instanceof Level) {
                    ((Level)world).playSound(null, BlockPos.containing((double)x, (double)y, (double)z), (SoundEvent)BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("ashes1ashes:ambience14")), SoundSource.AMBIENT, 1.0f, 1.0f);
                }
                if (SelectorSonidos == 20.0 && world instanceof Level) {
                    ((Level)world).playSound(null, BlockPos.containing((double)x, (double)y, (double)z), (SoundEvent)BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("ashes1ashes:ambience15")), SoundSource.AMBIENT, 1.0f, 1.0f);
                }
                if (SelectorSonidos == 21.0 && world instanceof Level) {
                    ((Level)world).playSound(null, BlockPos.containing((double)x, (double)y, (double)z), (SoundEvent)BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("ashes1ashes:ambience16")), SoundSource.AMBIENT, 1.0f, 1.0f);
                }
                if (SelectorSonidos == 22.0 && world instanceof Level) {
                    ((Level)world).playSound(null, BlockPos.containing((double)x, (double)y, (double)z), (SoundEvent)BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("ashes1ashes:ambience17")), SoundSource.AMBIENT, 1.0f, 1.0f);
                }
                if (SelectorSonidos == 23.0 && world instanceof Level) {
                    ((Level)world).playSound(null, BlockPos.containing((double)x, (double)y, (double)z), (SoundEvent)BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("ashes1ashes:ambience18")), SoundSource.AMBIENT, 1.0f, 1.0f);
                }
            }
            if (!(Math.random() < (Double)ConfiguracionConfiguration.FRECUENCIASONIDOS3.get()) || world.canSeeSkyFromBelowWater(BlockPos.containing((double)x, (double)y, (double)z)) && !world.getBiome(BlockPos.containing((double)x, (double)y, (double)z)).is(ResourceLocation.parse("lush_caves")) && !world.getBiome(BlockPos.containing((double)x, (double)y, (double)z)).is(ResourceLocation.parse("dripstone_caves"))) continue;
            SelectorSonidos3 = Mth.nextInt((RandomSource)RandomSource.create(), (int)0, (int)3);
            if (SelectorSonidos3 == 0.0 && world instanceof Level) {
                ((Level)world).playSound(null, BlockPos.containing((double)x, (double)y, (double)z), (SoundEvent)BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("ashes1ashes:caminarpiedra")), SoundSource.AMBIENT, 1.0f, 1.0f);
            }
            if (SelectorSonidos3 == 1.0 && world instanceof Level) {
                ((Level)world).playSound(null, BlockPos.containing((double)x, (double)y, (double)z), (SoundEvent)BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("ashes1ashes:caminartierra")), SoundSource.AMBIENT, 1.0f, 1.0f);
            }
            if (SelectorSonidos3 == 2.0 && world instanceof Level) {
                ((Level)world).playSound(null, BlockPos.containing((double)x, (double)y, (double)z), (SoundEvent)BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("ashes1ashes:corriendo")), SoundSource.AMBIENT, 1.0f, 1.0f);
            }
            if (SelectorSonidos3 != 3.0 || !(Math.random() < 0.1) || !(world instanceof Level)) continue;
            ((Level)world).playSound(null, BlockPos.containing((double)x, (double)y, (double)z), (SoundEvent)BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("entity.player.breath")), SoundSource.AMBIENT, 1.0f, 1.0f);
        }
    }
}

