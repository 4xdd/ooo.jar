package nothing.its.real.procedures;

import javax.annotation.Nullable;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.event.entity.living.LivingEvent;
import net.neoforged.bus.api.Event;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.tick.EntityTickEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import nothing.its.real.Ashes1ashesMod;
import nothing.its.real.entity.SquidEntity;
import nothing.its.real.entity.VEntity;

@EventBusSubscriber(modid = Ashes1ashesMod.MODID)
public class DespawnVVoladoresProcedure {
    @SubscribeEvent
    public static void onEntityTick(EntityTickEvent.Post event) {
        DespawnVVoladoresProcedure.execute((Event)event, (LevelAccessor)event.getEntity().level(), event.getEntity().getX(), event.getEntity().getY(), event.getEntity().getZ(), (Entity)event.getEntity());
    }

    public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
        DespawnVVoladoresProcedure.execute(null, world, x, y, z, entity);
    }

    private static void execute(@Nullable Event event, LevelAccessor world, double x, double y, double z, Entity entity) {
        if (entity == null) {
            return;
        }
        if (entity instanceof VEntity && !world.getEntitiesOfClass(Player.class, AABB.ofSize((Vec3)new Vec3(x, y, z), (double)100.0, (double)100.0, (double)100.0), e -> true).isEmpty()) {
            Ashes1ashesMod.queueServerWork(1000, () -> {
                if (!entity.level().isClientSide()) {
                    entity.discard();
                }
            });
        }
        if (entity instanceof SquidEntity && !world.getEntitiesOfClass(Player.class, AABB.ofSize((Vec3)new Vec3(x, y, z), (double)100.0, (double)100.0, (double)100.0), e -> true).isEmpty()) {
            Ashes1ashesMod.queueServerWork(1000, () -> {
                if (!entity.level().isClientSide()) {
                    entity.discard();
                }
            });
        }
    }
}

