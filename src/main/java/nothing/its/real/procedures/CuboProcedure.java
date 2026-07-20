/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.commands.CommandSource
 *  net.minecraft.commands.CommandSourceStack
 *  net.minecraft.core.BlockPos
 *  net.minecraft.network.chat.Component
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.server.level.ServerLevel
 *  net.minecraft.sounds.SoundEvent
 *  net.minecraft.sounds.SoundSource
 *  net.minecraft.util.Mth
 *  net.minecraft.util.RandomSource
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.LevelAccessor
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.Vec2
 *  net.minecraft.world.phys.Vec3
 *  net.minecraftforge.event.entity.living.LivingEvent$LivingTickEvent
 *  net.minecraftforge.eventbus.api.Event
 *  net.minecraftforge.eventbus.api.SubscribeEvent
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  net.minecraftforge.registries.ForgeRegistries
 */
package nothing.its.real.procedures;

import javax.annotation.Nullable;
import net.minecraft.commands.CommandSource;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.ForgeRegistries;
import nothing.its.real.Ashes1ashesMod;
import nothing.its.real.configuration.ConfiguracionConfiguration;
import nothing.its.real.entity.JarCube2Entity;
import nothing.its.real.entity.JarCubeCloseEntity;
import nothing.its.real.entity.JarCuboEntity;
import nothing.its.real.entity.VillagrrEntity;

@Mod.EventBusSubscriber
public class CuboProcedure {
    @SubscribeEvent
    public static void onEntityTick(LivingEvent.LivingTickEvent event) {
        CuboProcedure.execute((Event)event, (LevelAccessor)event.getEntity().m_9236_(), event.getEntity().m_20185_(), event.getEntity().m_20186_(), event.getEntity().m_20189_(), (Entity)event.getEntity());
    }

    public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
        CuboProcedure.execute(null, world, x, y, z, entity);
    }

    private static void execute(@Nullable Event event, LevelAccessor world, double x, double y, double z, Entity entity) {
        if (entity == null) {
            return;
        }
        double ElegirJar = 0.0;
        if (((Boolean)ConfiguracionConfiguration.ACTIVARVIDRIO.get()).booleanValue()) {
            if (entity instanceof JarCube2Entity && !world.m_6443_(Player.class, AABB.m_165882_((Vec3)new Vec3(x, y, z), (double)1000.0, (double)1000.0, (double)1000.0), e -> true).isEmpty()) {
                Ashes1ashesMod.queueServerWork(20, () -> {
                    ServerLevel _level;
                    if (world instanceof ServerLevel) {
                        _level = (ServerLevel)world;
                        _level.m_7654_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, new Vec3(x, y, z), Vec2.f_82462_, _level, 4, "", (Component)Component.m_237113_((String)""), _level.m_7654_(), null).m_81324_(), "execute as @a at @s run fill ~-1 ~ ~-1 ~1 ~2 ~1 minecraft:glass");
                    }
                    if (world instanceof ServerLevel) {
                        _level = (ServerLevel)world;
                        _level.m_7654_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, new Vec3(x, y, z), Vec2.f_82462_, _level, 4, "", (Component)Component.m_237113_((String)""), _level.m_7654_(), null).m_81324_(), "effect give @p minecraft:slowness 99999 255 true");
                    }
                    if (world instanceof ServerLevel) {
                        _level = (ServerLevel)world;
                        _level.m_7654_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, new Vec3(x, y, z), Vec2.f_82462_, _level, 4, "", (Component)Component.m_237113_((String)""), _level.m_7654_(), null).m_81324_(), "execute as @p at @p run tp @s ^ ^ ^ facing entity @e[type=ashes1ashes:jar_cube_2,limit=1,sort=nearest] feet");
                    }
                    if (Mth.m_216271_((RandomSource)RandomSource.m_216327_(), (int)1, (int)3) == 1 && world instanceof Level) {
                        _level = (Level)world;
                        if (!_level.m_5776_()) {
                            _level.m_5594_(null, BlockPos.m_274561_((double)x, (double)y, (double)z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("ashes1ashes:bitcrushjar1part")), SoundSource.NEUTRAL, 1.0f, 1.0f);
                        } else {
                            _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("ashes1ashes:bitcrushjar1part")), SoundSource.NEUTRAL, 1.0f, 1.0f, false);
                        }
                    }
                    if (Mth.m_216271_((RandomSource)RandomSource.m_216327_(), (int)1, (int)3) == 1 && world instanceof Level) {
                        _level = (Level)world;
                        if (!_level.m_5776_()) {
                            _level.m_5594_(null, BlockPos.m_274561_((double)x, (double)y, (double)z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("ashes1ashes:bitcrush1de2")), SoundSource.NEUTRAL, 1.0f, 1.0f);
                        } else {
                            _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("ashes1ashes:bitcrush1de2")), SoundSource.NEUTRAL, 1.0f, 1.0f, false);
                        }
                    }
                    if (Mth.m_216271_((RandomSource)RandomSource.m_216327_(), (int)1, (int)3) == 1 && world instanceof Level) {
                        _level = (Level)world;
                        if (!_level.m_5776_()) {
                            _level.m_5594_(null, BlockPos.m_274561_((double)x, (double)y, (double)z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("ashes1ashes:bitcrush2de2")), SoundSource.NEUTRAL, 1.0f, 1.0f);
                        } else {
                            _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("ashes1ashes:bitcrush2de2")), SoundSource.NEUTRAL, 1.0f, 1.0f, false);
                        }
                    }
                    if (Mth.m_216271_((RandomSource)RandomSource.m_216327_(), (int)1, (int)3) == 1 && !world.m_5776_() && world.m_7654_() != null) {
                        world.m_7654_().m_6846_().m_240416_((Component)Component.m_237113_((String)"\u00a74\u00a7owhat are you pretending? get out of my world"), false);
                    }
                    if (Mth.m_216271_((RandomSource)RandomSource.m_216327_(), (int)1, (int)3) == 1 && !world.m_5776_() && world.m_7654_() != null) {
                        world.m_7654_().m_6846_().m_240416_((Component)Component.m_237113_((String)"\u00a70\u00a7mthis is my house"), false);
                    }
                    Ashes1ashesMod.queueServerWork(180, () -> {
                        if (world instanceof ServerLevel) {
                            ServerLevel _level = (ServerLevel)world;
                            _level.m_7654_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, new Vec3(x, y, z), Vec2.f_82462_, _level, 4, "", (Component)Component.m_237113_((String)""), _level.m_7654_(), null).m_81324_(), "execute as @a at @a run fill ~-4 ~ ~-4 ~4 ~4 ~4 minecraft:air replace minecraft:glass");
                        }
                    });
                });
            }
            if (entity instanceof VillagrrEntity && !world.m_6443_(Player.class, AABB.m_165882_((Vec3)new Vec3(x, y, z), (double)1000.0, (double)1000.0, (double)1000.0), e -> true).isEmpty()) {
                Ashes1ashesMod.queueServerWork(20, () -> {
                    ServerLevel _level;
                    if (world instanceof ServerLevel) {
                        _level = (ServerLevel)world;
                        _level.m_7654_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, new Vec3(x, y, z), Vec2.f_82462_, _level, 4, "", (Component)Component.m_237113_((String)""), _level.m_7654_(), null).m_81324_(), "execute as @a at @s run fill ~-1 ~ ~-1 ~1 ~2 ~1 minecraft:glass");
                    }
                    if (world instanceof ServerLevel) {
                        _level = (ServerLevel)world;
                        _level.m_7654_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, new Vec3(x, y, z), Vec2.f_82462_, _level, 4, "", (Component)Component.m_237113_((String)""), _level.m_7654_(), null).m_81324_(), "effect give @p minecraft:slowness 99999 255 true");
                    }
                    if (world instanceof ServerLevel) {
                        _level = (ServerLevel)world;
                        _level.m_7654_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, new Vec3(x, y, z), Vec2.f_82462_, _level, 4, "", (Component)Component.m_237113_((String)""), _level.m_7654_(), null).m_81324_(), "execute as @p at @p run tp @s ^ ^ ^ facing entity @e[type=ashes1ashes:villagrr,limit=1,sort=nearest] feet");
                    }
                    Ashes1ashesMod.queueServerWork(180, () -> {
                        if (world instanceof ServerLevel) {
                            ServerLevel _level = (ServerLevel)world;
                            _level.m_7654_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, new Vec3(x, y, z), Vec2.f_82462_, _level, 4, "", (Component)Component.m_237113_((String)""), _level.m_7654_(), null).m_81324_(), "execute as @a at @a run fill ~-4 ~ ~-4 ~4 ~4 ~4 minecraft:air replace minecraft:glass");
                        }
                    });
                });
            }
            if (entity instanceof JarCuboEntity && !world.m_6443_(Player.class, AABB.m_165882_((Vec3)new Vec3(x, y, z), (double)1000.0, (double)1000.0, (double)1000.0), e -> true).isEmpty()) {
                Ashes1ashesMod.queueServerWork(20, () -> {
                    ServerLevel _level;
                    if (world instanceof ServerLevel) {
                        _level = (ServerLevel)world;
                        _level.m_7654_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, new Vec3(x, y, z), Vec2.f_82462_, _level, 4, "", (Component)Component.m_237113_((String)""), _level.m_7654_(), null).m_81324_(), "execute as @a at @s run fill ~-1 ~ ~-1 ~1 ~2 ~1 minecraft:glass");
                    }
                    if (world instanceof ServerLevel) {
                        _level = (ServerLevel)world;
                        _level.m_7654_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, new Vec3(x, y, z), Vec2.f_82462_, _level, 4, "", (Component)Component.m_237113_((String)""), _level.m_7654_(), null).m_81324_(), "effect give @p minecraft:slowness 99999 255 true");
                    }
                    if (world instanceof ServerLevel) {
                        _level = (ServerLevel)world;
                        _level.m_7654_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, new Vec3(x, y, z), Vec2.f_82462_, _level, 4, "", (Component)Component.m_237113_((String)""), _level.m_7654_(), null).m_81324_(), "execute as @p at @p run tp @s ^ ^ ^ facing entity @e[type=ashes1ashes:jar_cubo,limit=1,sort=nearest] feet");
                    }
                    if (world instanceof Level) {
                        _level = (Level)world;
                        if (!_level.m_5776_()) {
                            _level.m_5594_(null, BlockPos.m_274561_((double)x, (double)y, (double)z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("ashes1ashes:bitcrushjar2part")), SoundSource.NEUTRAL, 1.0f, 1.0f);
                        } else {
                            _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("ashes1ashes:bitcrushjar2part")), SoundSource.NEUTRAL, 1.0f, 1.0f, false);
                        }
                    }
                    Ashes1ashesMod.queueServerWork(180, () -> {
                        if (world instanceof ServerLevel) {
                            ServerLevel _level = (ServerLevel)world;
                            _level.m_7654_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, new Vec3(x, y, z), Vec2.f_82462_, _level, 4, "", (Component)Component.m_237113_((String)""), _level.m_7654_(), null).m_81324_(), "execute as @a at @a run fill ~-4 ~ ~-4 ~4 ~4 ~4 minecraft:air replace minecraft:glass");
                        }
                    });
                });
            }
            if (entity instanceof JarCubeCloseEntity && !world.m_6443_(Player.class, AABB.m_165882_((Vec3)new Vec3(x, y, z), (double)1000.0, (double)1000.0, (double)1000.0), e -> true).isEmpty()) {
                Ashes1ashesMod.queueServerWork(20, () -> {
                    ServerLevel _level;
                    if (world instanceof ServerLevel) {
                        _level = (ServerLevel)world;
                        _level.m_7654_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, new Vec3(x, y, z), Vec2.f_82462_, _level, 4, "", (Component)Component.m_237113_((String)""), _level.m_7654_(), null).m_81324_(), "execute as @a at @s run fill ~-1 ~ ~-1 ~1 ~2 ~1 minecraft:glass");
                    }
                    if (world instanceof ServerLevel) {
                        _level = (ServerLevel)world;
                        _level.m_7654_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, new Vec3(x, y, z), Vec2.f_82462_, _level, 4, "", (Component)Component.m_237113_((String)""), _level.m_7654_(), null).m_81324_(), "effect give @p minecraft:slowness 99999 255 true");
                    }
                    if (world instanceof ServerLevel) {
                        _level = (ServerLevel)world;
                        _level.m_7654_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, new Vec3(x, y, z), Vec2.f_82462_, _level, 4, "", (Component)Component.m_237113_((String)""), _level.m_7654_(), null).m_81324_(), "execute as @p at @p run tp @s ^ ^ ^ facing entity @e[type=ashes1ashes:jar_cube_close,limit=1,sort=nearest] feet");
                    }
                    if (world instanceof Level) {
                        _level = (Level)world;
                        if (!_level.m_5776_()) {
                            _level.m_5594_(null, BlockPos.m_274561_((double)x, (double)y, (double)z), (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("ashes1ashes:bitcrushjar1part")), SoundSource.NEUTRAL, 1.0f, 1.0f);
                        } else {
                            _level.m_7785_(x, y, z, (SoundEvent)ForgeRegistries.SOUND_EVENTS.getValue(new ResourceLocation("ashes1ashes:bitcrushjar1part")), SoundSource.NEUTRAL, 1.0f, 1.0f, false);
                        }
                    }
                    Ashes1ashesMod.queueServerWork(180, () -> {
                        if (world instanceof ServerLevel) {
                            ServerLevel _level = (ServerLevel)world;
                            _level.m_7654_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, new Vec3(x, y, z), Vec2.f_82462_, _level, 4, "", (Component)Component.m_237113_((String)""), _level.m_7654_(), null).m_81324_(), "execute as @a at @a run fill ~-4 ~ ~-4 ~4 ~4 ~4 minecraft:air replace minecraft:glass");
                        }
                    });
                });
            }
        }
    }
}

