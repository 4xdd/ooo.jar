/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.commands.CommandSource
 *  net.minecraft.commands.CommandSourceStack
 *  net.minecraft.core.particles.ParticleOptions
 *  net.minecraft.core.particles.SimpleParticleType
 *  net.minecraft.network.chat.Component
 *  net.minecraft.server.level.ServerLevel
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.level.LevelAccessor
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.Vec2
 *  net.minecraft.world.phys.Vec3
 *  net.minecraftforge.event.entity.living.LivingEvent$LivingTickEvent
 *  net.minecraftforge.eventbus.api.Event
 *  net.minecraftforge.eventbus.api.SubscribeEvent
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 */
package nothing.its.real.procedures;

import javax.annotation.Nullable;
import net.minecraft.commands.CommandSource;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.SimpleParticleType;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import nothing.its.real.Ashes1ashesMod;
import nothing.its.real.entity.BalloonEntity;
import nothing.its.real.entity.JarCubeCloseEntity;
import nothing.its.real.entity.JarEntity;
import nothing.its.real.init.Ashes1ashesModParticleTypes;

@Mod.EventBusSubscriber
public class PunteroJarProcedure {
    @SubscribeEvent
    public static void onEntityTick(LivingEvent.LivingTickEvent event) {
        PunteroJarProcedure.execute((Event)event, (LevelAccessor)event.getEntity().m_9236_(), event.getEntity().m_20185_(), event.getEntity().m_20186_(), event.getEntity().m_20189_(), (Entity)event.getEntity());
    }

    public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
        PunteroJarProcedure.execute(null, world, x, y, z, entity);
    }

    private static void execute(@Nullable Event event, LevelAccessor world, double x, double y, double z, Entity entity) {
        if (entity == null) {
            return;
        }
        double jar = 0.0;
        double jar2 = 0.0;
        if (!(!(entity instanceof LivingEntity) || entity instanceof JarEntity || entity instanceof BalloonEntity || entity instanceof Player || world.m_6443_(JarEntity.class, AABB.m_165882_((Vec3)new Vec3(x, y, z), (double)100.0, (double)100.0, (double)100.0), e -> true).isEmpty())) {
            jar = 0.5;
            world.m_7106_((ParticleOptions)((SimpleParticleType)Ashes1ashesModParticleTypes.PUNTO.get()), entity.m_20185_() + entity.m_20154_().f_82479_ * jar, entity.m_20186_() + 2.5 + entity.m_20154_().f_82480_ * jar, entity.m_20189_() + entity.m_20154_().f_82481_ * jar, 0.0, 0.0, 0.0);
        }
        if (entity instanceof Player && !(entity instanceof JarCubeCloseEntity) && !(entity instanceof BalloonEntity) && !world.m_6443_(JarCubeCloseEntity.class, AABB.m_165882_((Vec3)new Vec3(x, y, z), (double)100.0, (double)100.0, (double)100.0), e -> true).isEmpty()) {
            jar2 = 0.5;
            world.m_7106_((ParticleOptions)((SimpleParticleType)Ashes1ashesModParticleTypes.PUNTO_DOS.get()), entity.m_20185_() + entity.m_20154_().f_82479_ * jar2, entity.m_20186_() + 2.5 + entity.m_20154_().f_82480_ * jar2, entity.m_20189_() + entity.m_20154_().f_82481_ * jar2, 0.0, 0.0, 0.0);
        }
        if (entity instanceof JarEntity && !world.m_6443_(Player.class, AABB.m_165882_((Vec3)new Vec3(x, y, z), (double)1000.0, (double)1000.0, (double)1000.0), e -> true).isEmpty()) {
            Ashes1ashesMod.queueServerWork(200, () -> {
                if (!entity.m_9236_().m_5776_()) {
                    entity.m_146870_();
                }
                if (world instanceof ServerLevel) {
                    ServerLevel _level = (ServerLevel)world;
                    _level.m_7654_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, new Vec3(x, y, z), Vec2.f_82462_, _level, 4, "", (Component)Component.m_237113_((String)""), _level.m_7654_(), null).m_81324_(), "execute as @e[type=!minecraft:item,type=!minecraft:player] at @s run data merge entity @s {NoAI:0,NoGravity:0}");
                }
            });
        }
    }
}

