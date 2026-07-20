/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.core.BlockPos
 *  net.minecraft.server.level.ServerLevel
 *  net.minecraft.util.Mth
 *  net.minecraft.util.RandomSource
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.EntityType
 *  net.minecraft.world.entity.MobSpawnType
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.level.LevelAccessor
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.Vec3
 *  net.minecraftforge.event.entity.living.LivingEvent$LivingTickEvent
 *  net.minecraftforge.eventbus.api.Event
 *  net.minecraftforge.eventbus.api.SubscribeEvent
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 */
package nothing.its.real.procedures;

import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import nothing.its.real.Ashes1ashesMod;
import nothing.its.real.entity.AldeanoMladitoEntity;
import nothing.its.real.entity.HijitusEntity;
import nothing.its.real.entity.Spawn2Entity;
import nothing.its.real.entity.Spawn3Entity;
import nothing.its.real.init.Ashes1ashesModEntities;

@Mod.EventBusSubscriber
public class KProcedure {
    @SubscribeEvent
    public static void onEntityTick(LivingEvent.LivingTickEvent event) {
        KProcedure.execute((Event)event, (LevelAccessor)event.getEntity().m_9236_(), event.getEntity().m_20185_(), event.getEntity().m_20186_(), event.getEntity().m_20189_(), (Entity)event.getEntity());
    }

    public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
        KProcedure.execute(null, world, x, y, z, entity);
    }

    private static void execute(@Nullable Event event, LevelAccessor world, double x, double y, double z, Entity entity) {
        if (entity == null) {
            return;
        }
        if (entity instanceof Spawn2Entity && !world.m_6443_(Player.class, AABB.m_165882_((Vec3)new Vec3(x, y, z), (double)6.0, (double)6.0, (double)6.0), e -> true).isEmpty() && !entity.m_9236_().m_5776_()) {
            entity.m_146870_();
        }
        if (entity instanceof Spawn3Entity) {
            if (Mth.m_216271_((RandomSource)RandomSource.m_216327_(), (int)1, (int)2) == 1 && world.m_6443_(Spawn2Entity.class, AABB.m_165882_((Vec3)new Vec3(x, y, z), (double)70.0, (double)70.0, (double)70.0), e -> true).isEmpty() && world.m_6443_(HijitusEntity.class, AABB.m_165882_((Vec3)new Vec3(x, y, z), (double)150.0, (double)150.0, (double)150.0), e -> true).isEmpty()) {
                if (!entity.m_9236_().m_5776_()) {
                    entity.m_146870_();
                }
                Ashes1ashesMod.queueServerWork(200, () -> {
                    if (world instanceof ServerLevel) {
                        ServerLevel _level = (ServerLevel)world;
                        Entity entityToSpawn = ((EntityType)Ashes1ashesModEntities.ALDEANO_MLADITO.get()).m_262496_(_level, BlockPos.m_274561_((double)x, (double)y, (double)z), MobSpawnType.MOB_SUMMONED);
                        if (entityToSpawn != null) {
                            entityToSpawn.m_20334_(0.0, 0.0, 0.0);
                        }
                    }
                });
            }
            if (Mth.m_216271_((RandomSource)RandomSource.m_216327_(), (int)1, (int)2) == 1 && world.m_6443_(Spawn2Entity.class, AABB.m_165882_((Vec3)new Vec3(x, y, z), (double)70.0, (double)70.0, (double)70.0), e -> true).isEmpty() && world.m_6443_(AldeanoMladitoEntity.class, AABB.m_165882_((Vec3)new Vec3(x, y, z), (double)150.0, (double)150.0, (double)150.0), e -> true).isEmpty()) {
                if (!entity.m_9236_().m_5776_()) {
                    entity.m_146870_();
                }
                Ashes1ashesMod.queueServerWork(200, () -> {
                    if (world instanceof ServerLevel) {
                        ServerLevel _level = (ServerLevel)world;
                        Entity entityToSpawn = ((EntityType)Ashes1ashesModEntities.HIJITUS.get()).m_262496_(_level, BlockPos.m_274561_((double)x, (double)y, (double)z), MobSpawnType.MOB_SUMMONED);
                        if (entityToSpawn != null) {
                            entityToSpawn.m_20334_(0.0, 0.0, 0.0);
                        }
                    }
                });
            }
        }
        if (entity instanceof AldeanoMladitoEntity && !world.m_6443_(HijitusEntity.class, AABB.m_165882_((Vec3)new Vec3(x, y, z), (double)150.0, (double)150.0, (double)150.0), e -> true).isEmpty() && !entity.m_9236_().m_5776_()) {
            entity.m_146870_();
        }
        if (entity instanceof HijitusEntity && !world.m_6443_(AldeanoMladitoEntity.class, AABB.m_165882_((Vec3)new Vec3(x, y, z), (double)150.0, (double)150.0, (double)150.0), e -> true).isEmpty() && !entity.m_9236_().m_5776_()) {
            entity.m_146870_();
        }
    }
}

