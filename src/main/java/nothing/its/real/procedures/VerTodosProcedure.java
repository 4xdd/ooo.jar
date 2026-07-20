/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.commands.CommandSource
 *  net.minecraft.commands.CommandSourceStack
 *  net.minecraft.network.chat.Component
 *  net.minecraft.server.level.ServerLevel
 *  net.minecraft.world.entity.Entity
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
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import nothing.its.real.entity.InvisibleCruzEntity;
import nothing.its.real.entity.JarEntity;
import nothing.its.real.entity.VillagrrEntity;

@Mod.EventBusSubscriber
public class VerTodosProcedure {
    @SubscribeEvent
    public static void onEntityTick(LivingEvent.LivingTickEvent event) {
        VerTodosProcedure.execute((Event)event, (LevelAccessor)event.getEntity().m_9236_(), event.getEntity().m_20185_(), event.getEntity().m_20186_(), event.getEntity().m_20189_(), (Entity)event.getEntity());
    }

    public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
        VerTodosProcedure.execute(null, world, x, y, z, entity);
    }

    private static void execute(@Nullable Event event, LevelAccessor world, double x, double y, double z, Entity entity) {
        ServerLevel _level;
        if (entity == null) {
            return;
        }
        if (entity instanceof JarEntity && !world.m_6443_(Player.class, AABB.m_165882_((Vec3)new Vec3(x, y, z), (double)1000.0, (double)1000.0, (double)1000.0), e -> true).isEmpty()) {
            if (world instanceof ServerLevel) {
                _level = (ServerLevel)world;
                _level.m_7654_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, new Vec3(x, y, z), Vec2.f_82462_, _level, 4, "", (Component)Component.m_237113_((String)""), _level.m_7654_(), null).m_81324_(), "execute as @e[type=!minecraft:item,type=!minecraft:player,type=!minecraft:painting,type=!minecraft:item_frame,type=!minecraft:glow_item_frame] at @s run tp @s ~ ~ ~ facing entity @p[distance=6..400]");
            }
            if (world instanceof ServerLevel) {
                _level = (ServerLevel)world;
                _level.m_7654_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, new Vec3(x, y, z), Vec2.f_82462_, _level, 4, "", (Component)Component.m_237113_((String)""), _level.m_7654_(), null).m_81324_(), "execute as @e[type=!minecraft:item,type=!minecraft:player] at @s run data merge entity @s {NoAI:1,NoGravity:1}");
            }
        }
        if (entity instanceof Player && !world.m_6443_(InvisibleCruzEntity.class, AABB.m_165882_((Vec3)new Vec3(x, y, z), (double)1000.0, (double)1000.0, (double)1000.0), e -> true).isEmpty()) {
            if (world instanceof ServerLevel) {
                _level = (ServerLevel)world;
                _level.m_7654_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, new Vec3(x, y, z), Vec2.f_82462_, _level, 4, "", (Component)Component.m_237113_((String)""), _level.m_7654_(), null).m_81324_(), "execute as @e[type=!minecraft:item,type=!minecraft:player,type=!minecraft:painting,type=!minecraft:item_frame,type=!minecraft:glow_item_frame] at @s run tp @s ~ ~ ~ facing entity @p[distance=6..400]");
            }
            if (world instanceof ServerLevel) {
                _level = (ServerLevel)world;
                _level.m_7654_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, new Vec3(x, y, z), Vec2.f_82462_, _level, 4, "", (Component)Component.m_237113_((String)""), _level.m_7654_(), null).m_81324_(), "execute as @e[type=!minecraft:item,type=!minecraft:player] at @s run data merge entity @s {NoAI:1,NoGravity:1}");
            }
        }
        if (entity instanceof Player && !world.m_6443_(VillagrrEntity.class, AABB.m_165882_((Vec3)new Vec3(x, y, z), (double)1000.0, (double)1000.0, (double)1000.0), e -> true).isEmpty() && world instanceof ServerLevel) {
            _level = (ServerLevel)world;
            _level.m_7654_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, new Vec3(x, y, z), Vec2.f_82462_, _level, 4, "", (Component)Component.m_237113_((String)""), _level.m_7654_(), null).m_81324_(), "execute as @p at @s run tp @s ~ ~ ~ facing entity @e[type=ashes1ashes:villagrr,distance=..1000,limit=1,sort=nearest]");
        }
    }
}

