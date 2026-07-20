package nothing.its.real.procedures;

import javax.annotation.Nullable;
import net.minecraft.commands.CommandSource;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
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
import nothing.its.real.Ashes1ashesMod;
import nothing.its.real.configuration.ConfiguracionConfiguration;
import nothing.its.real.entity.JarCube2Entity;
import nothing.its.real.entity.JarCubeCloseEntity;
import nothing.its.real.entity.JarCuboEntity;
import nothing.its.real.entity.VillagrrEntity;

@EventBusSubscriber(modid = Ashes1ashesMod.MODID)
public class SpawnCuboProcedure {
    @SubscribeEvent
    public static void onEntityTick(EntityTickEvent.Post event) {
        SpawnCuboProcedure.execute((Event)event, (LevelAccessor)event.getEntity().level(), event.getEntity().getX(), event.getEntity().getY(), event.getEntity().getZ(), (Entity)event.getEntity());
    }

    public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
        SpawnCuboProcedure.execute(null, world, x, y, z, entity);
    }

    private static void execute(@Nullable Event event, LevelAccessor world, double x, double y, double z, Entity entity) {
        if (entity == null) {
            return;
        }
        if (entity instanceof JarCuboEntity && !world.getEntitiesOfClass(Player.class, AABB.ofSize((Vec3)new Vec3(x, y, z), (double)1000.0, (double)1000.0, (double)1000.0), e -> true).isEmpty()) {
            Ashes1ashesMod.queueServerWork(200, () -> {
                if (!entity.level().isClientSide()) {
                    entity.discard();
                }
                if (world instanceof ServerLevel) {
                    ServerLevel _level = (ServerLevel)world;
                    _level.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, 4, "", (Component)Component.literal(""), _level.getServer(), null).withSuppressedOutput(), "effect clear @p minecraft:slowness");
                }
            });
        }
        if (entity instanceof JarCube2Entity && !world.getEntitiesOfClass(Player.class, AABB.ofSize((Vec3)new Vec3(x, y, z), (double)1000.0, (double)1000.0, (double)1000.0), e -> true).isEmpty()) {
            Ashes1ashesMod.queueServerWork(200, () -> {
                if (!entity.level().isClientSide()) {
                    entity.discard();
                }
                if (world instanceof ServerLevel) {
                    ServerLevel _level = (ServerLevel)world;
                    _level.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, 4, "", (Component)Component.literal(""), _level.getServer(), null).withSuppressedOutput(), "effect clear @p minecraft:slowness");
                }
            });
        }
        if (entity instanceof JarCubeCloseEntity && !world.getEntitiesOfClass(Player.class, AABB.ofSize((Vec3)new Vec3(x, y, z), (double)1000.0, (double)1000.0, (double)1000.0), e -> true).isEmpty()) {
            Ashes1ashesMod.queueServerWork(200, () -> {
                if (!entity.level().isClientSide()) {
                    entity.discard();
                }
                if (world instanceof ServerLevel) {
                    ServerLevel _level = (ServerLevel)world;
                    _level.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, 4, "", (Component)Component.literal(""), _level.getServer(), null).withSuppressedOutput(), "effect clear @p minecraft:slowness");
                }
            });
        }
        if (entity instanceof VillagrrEntity) {
            Ashes1ashesMod.queueServerWork((int)Mth.nextDouble((RandomSource)RandomSource.create(), (double)((Double)ConfiguracionConfiguration.STALKERVILLAGERDESPAWNMIN.get()), (double)((Double)ConfiguracionConfiguration.STALKERVILLAGERDESPAWNMAX.get())), () -> {
                if (!entity.level().isClientSide()) {
                    entity.discard();
                }
                if (world instanceof ServerLevel) {
                    ServerLevel _level = (ServerLevel)world;
                    _level.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, 4, "", (Component)Component.literal(""), _level.getServer(), null).withSuppressedOutput(), "effect clear @p minecraft:slowness");
                }
            });
        }
    }
}

