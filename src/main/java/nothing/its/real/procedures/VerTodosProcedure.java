package nothing.its.real.procedures;

import nothing.its.real.Ashes1ashesMod;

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
import net.neoforged.neoforge.event.entity.living.LivingEvent;
import net.neoforged.bus.api.Event;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.tick.EntityTickEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import nothing.its.real.entity.InvisibleCruzEntity;
import nothing.its.real.entity.JarEntity;
import nothing.its.real.entity.VillagrrEntity;

@EventBusSubscriber(modid = Ashes1ashesMod.MODID)
public class VerTodosProcedure {
    @SubscribeEvent
    public static void onEntityTick(EntityTickEvent.Post event) {
        VerTodosProcedure.execute((Event)event, (LevelAccessor)event.getEntity().level(), event.getEntity().getX(), event.getEntity().getY(), event.getEntity().getZ(), (Entity)event.getEntity());
    }

    public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
        VerTodosProcedure.execute(null, world, x, y, z, entity);
    }

    private static void execute(@Nullable Event event, LevelAccessor world, double x, double y, double z, Entity entity) {
        ServerLevel _level;
        if (entity == null) {
            return;
        }
        if (entity instanceof JarEntity && !world.getEntitiesOfClass(Player.class, AABB.ofSize((Vec3)new Vec3(x, y, z), (double)1000.0, (double)1000.0, (double)1000.0), e -> true).isEmpty()) {
            if (world instanceof ServerLevel) {
                _level = (ServerLevel)world;
                _level.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, 4, "", (Component)Component.literal(""), _level.getServer(), null).withSuppressedOutput(), "execute as @e[type=!minecraft:item,type=!minecraft:player,type=!minecraft:painting,type=!minecraft:item_frame,type=!minecraft:glow_item_frame] at @s run tp @s ~ ~ ~ facing entity @p[distance=6..400]");
            }
            if (world instanceof ServerLevel) {
                _level = (ServerLevel)world;
                _level.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, 4, "", (Component)Component.literal(""), _level.getServer(), null).withSuppressedOutput(), "execute as @e[type=!minecraft:item,type=!minecraft:player] at @s run data merge entity @s {NoAI:1,NoGravity:1}");
            }
        }
        if (entity instanceof Player && !world.getEntitiesOfClass(InvisibleCruzEntity.class, AABB.ofSize((Vec3)new Vec3(x, y, z), (double)1000.0, (double)1000.0, (double)1000.0), e -> true).isEmpty()) {
            if (world instanceof ServerLevel) {
                _level = (ServerLevel)world;
                _level.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, 4, "", (Component)Component.literal(""), _level.getServer(), null).withSuppressedOutput(), "execute as @e[type=!minecraft:item,type=!minecraft:player,type=!minecraft:painting,type=!minecraft:item_frame,type=!minecraft:glow_item_frame] at @s run tp @s ~ ~ ~ facing entity @p[distance=6..400]");
            }
            if (world instanceof ServerLevel) {
                _level = (ServerLevel)world;
                _level.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, 4, "", (Component)Component.literal(""), _level.getServer(), null).withSuppressedOutput(), "execute as @e[type=!minecraft:item,type=!minecraft:player] at @s run data merge entity @s {NoAI:1,NoGravity:1}");
            }
        }
        if (entity instanceof Player && !world.getEntitiesOfClass(VillagrrEntity.class, AABB.ofSize((Vec3)new Vec3(x, y, z), (double)1000.0, (double)1000.0, (double)1000.0), e -> true).isEmpty() && world instanceof ServerLevel) {
            _level = (ServerLevel)world;
            _level.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, 4, "", (Component)Component.literal(""), _level.getServer(), null).withSuppressedOutput(), "execute as @p at @s run tp @s ~ ~ ~ facing entity @e[type=ashes1ashes:villagrr,distance=..1000,limit=1,sort=nearest]");
        }
    }
}

