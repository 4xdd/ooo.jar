/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.network.chat.Component
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.level.LevelAccessor
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.Vec3
 *  net.minecraftforge.event.entity.EntityJoinLevelEvent
 *  net.minecraftforge.eventbus.api.Event
 *  net.minecraftforge.eventbus.api.SubscribeEvent
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 */
package nothing.its.real.procedures;

import javax.annotation.Nullable;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.event.entity.EntityJoinLevelEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import nothing.its.real.Ashes1ashesMod;
import nothing.its.real.configuration.ConfiguracionConfiguration;
import nothing.its.real.entity.NEntity;

@Mod.EventBusSubscriber
public class DespawnNProcedure {
    @SubscribeEvent
    public static void onEntitySpawned(EntityJoinLevelEvent event) {
        DespawnNProcedure.execute((Event)event, (LevelAccessor)event.getLevel(), event.getEntity().m_20185_(), event.getEntity().m_20186_(), event.getEntity().m_20189_(), event.getEntity());
    }

    public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
        DespawnNProcedure.execute(null, world, x, y, z, entity);
    }

    private static void execute(@Nullable Event event, LevelAccessor world, double x, double y, double z, Entity entity) {
        if (entity == null) {
            return;
        }
        if (entity instanceof NEntity && !world.m_6443_(Player.class, AABB.m_165882_((Vec3)new Vec3(x, y, z), (double)1000.0, (double)1000.0, (double)1000.0), e -> true).isEmpty()) {
            Ashes1ashesMod.queueServerWork((int)((Double)ConfiguracionConfiguration.DESPAWNN.get()).doubleValue(), () -> {
                if (!entity.m_9236_().m_5776_()) {
                    entity.m_146870_();
                }
                if (!world.m_5776_() && world.m_7654_() != null) {
                    world.m_7654_().m_6846_().m_240416_((Component)Component.m_237113_((String)"\u00a71\u00a7othere is always something new"), false);
                }
                Ashes1ashesMod.queueServerWork(100, () -> {
                    if (!world.m_5776_() && world.m_7654_() != null) {
                        world.m_7654_().m_6846_().m_240416_((Component)Component.m_237113_((String)"\u00a70\u00a7odon't touch the block"), false);
                    }
                });
            });
        }
    }
}

