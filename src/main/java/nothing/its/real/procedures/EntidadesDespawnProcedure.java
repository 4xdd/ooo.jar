package nothing.its.real.procedures;

import nothing.its.real.Ashes1ashesMod;

import javax.annotation.Nullable;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.event.entity.living.LivingEvent;
import net.neoforged.bus.api.Event;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.tick.EntityTickEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import nothing.its.real.configuration.ConfiguracionConfiguration;
import nothing.its.real.network.Ashes1ashesModVariables;

@EventBusSubscriber(modid = Ashes1ashesMod.MODID)
public class EntidadesDespawnProcedure {
    @SubscribeEvent
    public static void onEntityTick(EntityTickEvent.Post event) {
        EntidadesDespawnProcedure.execute((Event)event, (LevelAccessor)event.getEntity().level(), event.getEntity().getX(), event.getEntity().getY(), event.getEntity().getZ(), (Entity)event.getEntity());
    }

    public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
        EntidadesDespawnProcedure.execute(null, world, x, y, z, entity);
    }

    private static void execute(@Nullable Event event, LevelAccessor world, double x, double y, double z, Entity entity) {
        if (entity == null) {
            return;
        }
        if (Ashes1ashesModVariables.MapVariables.get((LevelAccessor)world).tiempoEntidades == 0.0 && ((Boolean)ConfiguracionConfiguration.DESPAWNENTITIESRANDOM.get()).booleanValue() && Mth.nextInt((RandomSource)RandomSource.create(), (int)((int)((Double)ConfiguracionConfiguration.PROBABILIDADMIN.get()).doubleValue()), (int)((int)((Double)ConfiguracionConfiguration.PROBABILIDADMAX.get()).doubleValue())) == 1 && entity instanceof Mob && !world.getEntitiesOfClass(Player.class, AABB.ofSize((Vec3)new Vec3(x, y, z), (double)100.0, (double)100.0, (double)100.0), e -> true).isEmpty() && !entity.level().isClientSide()) {
            entity.discard();
        }
    }
}

