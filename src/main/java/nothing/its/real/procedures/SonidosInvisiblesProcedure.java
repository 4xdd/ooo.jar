/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.commands.CommandSource
 *  net.minecraft.commands.CommandSourceStack
 *  net.minecraft.core.BlockPos
 *  net.minecraft.network.chat.Component
 *  net.minecraft.server.level.ServerLevel
 *  net.minecraft.util.Mth
 *  net.minecraft.util.RandomSource
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.EntityType
 *  net.minecraft.world.entity.MobSpawnType
 *  net.minecraft.world.level.LevelAccessor
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.Vec2
 *  net.minecraft.world.phys.Vec3
 *  net.minecraftforge.event.TickEvent$Phase
 *  net.minecraftforge.event.TickEvent$PlayerTickEvent
 *  net.minecraftforge.eventbus.api.Event
 *  net.minecraftforge.eventbus.api.SubscribeEvent
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 */
package nothing.its.real.procedures;

import javax.annotation.Nullable;
import net.minecraft.commands.CommandSource;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import nothing.its.real.configuration.ConfiguracionConfiguration;
import nothing.its.real.entity.Sonido1Entity;
import nothing.its.real.entity.Sonido2Entity;
import nothing.its.real.entity.Sonido3Entity;
import nothing.its.real.entity.Sonido4Entity;
import nothing.its.real.entity.Sonido5Entity;
import nothing.its.real.init.Ashes1ashesModEntities;

@Mod.EventBusSubscriber
public class SonidosInvisiblesProcedure {
    @SubscribeEvent
    public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
        if (event.phase == TickEvent.Phase.END) {
            SonidosInvisiblesProcedure.execute((Event)event, (LevelAccessor)event.player.m_9236_(), event.player.m_20185_(), event.player.m_20186_(), event.player.m_20189_(), (Entity)event.player);
        }
    }

    public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
        SonidosInvisiblesProcedure.execute(null, world, x, y, z, entity);
    }

    private static void execute(@Nullable Event event, LevelAccessor world, double x, double y, double z, Entity entity) {
        if (entity == null) {
            return;
        }
        if (((Boolean)ConfiguracionConfiguration.ACTIVATEDESPAWNSOUNDS.get()).booleanValue()) {
            Entity entityToSpawn;
            ServerLevel _level;
            if (!world.m_6443_(Sonido1Entity.class, AABB.m_165882_((Vec3)new Vec3(x, y, z), (double)45.0, (double)45.0, (double)45.0), e -> true).isEmpty() && Mth.m_216271_((RandomSource)RandomSource.m_216327_(), (int)1, (int)2) == 1) {
                if (entity.getPersistentData().m_128459_("audio") == 0.0) {
                    entity.getPersistentData().m_128347_("audio", 1200.0);
                } else {
                    entity.getPersistentData().m_128347_("audio", entity.getPersistentData().m_128459_("audio") - 1.0);
                }
                if (entity.getPersistentData().m_128459_("audio") == 0.0) {
                    if (world instanceof ServerLevel) {
                        _level = (ServerLevel)world;
                        entityToSpawn = ((EntityType)Ashes1ashesModEntities.NO_FACE_V.get()).m_262496_(_level, BlockPos.m_274561_((double)x, (double)y, (double)z), MobSpawnType.MOB_SUMMONED);
                        if (entityToSpawn != null) {
                            entityToSpawn.m_20334_(0.0, 0.0, 0.0);
                        }
                    }
                    if (world instanceof ServerLevel) {
                        _level = (ServerLevel)world;
                        _level.m_7654_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, new Vec3(x, y, z), Vec2.f_82462_, _level, 4, "", (Component)Component.m_237113_((String)""), _level.m_7654_(), null).m_81324_(), "playsound ashes1ashes:cuevas hostile @a");
                    }
                }
            }
            if (!world.m_6443_(Sonido2Entity.class, AABB.m_165882_((Vec3)new Vec3(x, y, z), (double)45.0, (double)45.0, (double)45.0), e -> true).isEmpty() && Mth.m_216271_((RandomSource)RandomSource.m_216327_(), (int)1, (int)2) == 1) {
                if (entity.getPersistentData().m_128459_("audio2") == 0.0) {
                    entity.getPersistentData().m_128347_("audio2", 1200.0);
                } else {
                    entity.getPersistentData().m_128347_("audio2", entity.getPersistentData().m_128459_("audio2") - 1.0);
                }
                if (entity.getPersistentData().m_128459_("audio2") == 0.0) {
                    if (world instanceof ServerLevel) {
                        _level = (ServerLevel)world;
                        entityToSpawn = ((EntityType)Ashes1ashesModEntities.NO_FACE_V.get()).m_262496_(_level, BlockPos.m_274561_((double)x, (double)y, (double)z), MobSpawnType.MOB_SUMMONED);
                        if (entityToSpawn != null) {
                            entityToSpawn.m_20334_(0.0, 0.0, 0.0);
                        }
                    }
                    if (world instanceof ServerLevel) {
                        _level = (ServerLevel)world;
                        _level.m_7654_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, new Vec3(x, y, z), Vec2.f_82462_, _level, 4, "", (Component)Component.m_237113_((String)""), _level.m_7654_(), null).m_81324_(), "playsound ashes1ashes:cave12 hostile @a");
                    }
                }
            }
            if (!world.m_6443_(Sonido3Entity.class, AABB.m_165882_((Vec3)new Vec3(x, y, z), (double)45.0, (double)45.0, (double)45.0), e -> true).isEmpty() && Mth.m_216271_((RandomSource)RandomSource.m_216327_(), (int)1, (int)2) == 1) {
                if (entity.getPersistentData().m_128459_("audio3") == 0.0) {
                    entity.getPersistentData().m_128347_("audio3", 1200.0);
                } else {
                    entity.getPersistentData().m_128347_("audio3", entity.getPersistentData().m_128459_("audio3") - 1.0);
                }
                if (entity.getPersistentData().m_128459_("audio3") == 0.0) {
                    if (world instanceof ServerLevel) {
                        _level = (ServerLevel)world;
                        entityToSpawn = ((EntityType)Ashes1ashesModEntities.NO_FACE_V.get()).m_262496_(_level, BlockPos.m_274561_((double)x, (double)y, (double)z), MobSpawnType.MOB_SUMMONED);
                        if (entityToSpawn != null) {
                            entityToSpawn.m_20334_(0.0, 0.0, 0.0);
                        }
                    }
                    if (world instanceof ServerLevel) {
                        _level = (ServerLevel)world;
                        _level.m_7654_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, new Vec3(x, y, z), Vec2.f_82462_, _level, 4, "", (Component)Component.m_237113_((String)""), _level.m_7654_(), null).m_81324_(), "playsound ashes1ashes:cave11 hostile @a");
                    }
                }
            }
            if (!world.m_6443_(Sonido4Entity.class, AABB.m_165882_((Vec3)new Vec3(x, y, z), (double)45.0, (double)45.0, (double)45.0), e -> true).isEmpty() && Mth.m_216271_((RandomSource)RandomSource.m_216327_(), (int)1, (int)2) == 1) {
                if (entity.getPersistentData().m_128459_("audio4") == 0.0) {
                    entity.getPersistentData().m_128347_("audio4", 1200.0);
                } else {
                    entity.getPersistentData().m_128347_("audio4", entity.getPersistentData().m_128459_("audio4") - 1.0);
                }
                if (entity.getPersistentData().m_128459_("audio4") == 0.0) {
                    if (world instanceof ServerLevel) {
                        _level = (ServerLevel)world;
                        entityToSpawn = ((EntityType)Ashes1ashesModEntities.NO_FACE_V.get()).m_262496_(_level, BlockPos.m_274561_((double)x, (double)y, (double)z), MobSpawnType.MOB_SUMMONED);
                        if (entityToSpawn != null) {
                            entityToSpawn.m_20334_(0.0, 0.0, 0.0);
                        }
                    }
                    if (world instanceof ServerLevel) {
                        _level = (ServerLevel)world;
                        _level.m_7654_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, new Vec3(x, y, z), Vec2.f_82462_, _level, 4, "", (Component)Component.m_237113_((String)""), _level.m_7654_(), null).m_81324_(), "playsound ashes1ashes:disc13 ambient @a");
                    }
                }
            }
            if (!world.m_6443_(Sonido5Entity.class, AABB.m_165882_((Vec3)new Vec3(x, y, z), (double)45.0, (double)45.0, (double)45.0), e -> true).isEmpty() && Mth.m_216271_((RandomSource)RandomSource.m_216327_(), (int)1, (int)2) == 1) {
                if (entity.getPersistentData().m_128459_("audio5") == 0.0) {
                    entity.getPersistentData().m_128347_("audio5", 1200.0);
                } else {
                    entity.getPersistentData().m_128347_("audio5", entity.getPersistentData().m_128459_("audio5") - 1.0);
                }
                if (entity.getPersistentData().m_128459_("audio5") == 0.0) {
                    if (world instanceof ServerLevel) {
                        _level = (ServerLevel)world;
                        entityToSpawn = ((EntityType)Ashes1ashesModEntities.NO_FACE_V.get()).m_262496_(_level, BlockPos.m_274561_((double)x, (double)y, (double)z), MobSpawnType.MOB_SUMMONED);
                        if (entityToSpawn != null) {
                            entityToSpawn.m_20334_(0.0, 0.0, 0.0);
                        }
                    }
                    if (world instanceof ServerLevel) {
                        _level = (ServerLevel)world;
                        _level.m_7654_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, new Vec3(x, y, z), Vec2.f_82462_, _level, 4, "", (Component)Component.m_237113_((String)""), _level.m_7654_(), null).m_81324_(), "playsound ashes1ashes:cave8sound hostile @a");
                    }
                }
            }
        }
    }
}

