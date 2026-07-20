package nothing.its.real.procedures;

import nothing.its.real.Ashes1ashesMod;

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
import net.neoforged.neoforge.event.entity.living.LivingEvent;
import net.neoforged.bus.api.Event;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.tick.EntityTickEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import nothing.its.real.configuration.ConfiguracionConfiguration;
import nothing.its.real.entity.VillagerEntity;

@EventBusSubscriber(modid = Ashes1ashesMod.MODID)
public class ElJugadorCercaVProcedure {
    @SubscribeEvent
    public static void onEntityTick(EntityTickEvent.Post event) {
        ElJugadorCercaVProcedure.execute((Event)event, (LevelAccessor)event.getEntity().level(), event.getEntity().getX(), event.getEntity().getY(), event.getEntity().getZ(), (Entity)event.getEntity());
    }

    public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
        ElJugadorCercaVProcedure.execute(null, world, x, y, z, entity);
    }

    private static void execute(@Nullable Event event, LevelAccessor world, double x, double y, double z, Entity entity) {
        ServerLevel _level;
        Entity entityToSpawn;
        if (entity == null) {
            return;
        }
        if (entity instanceof VillagerEntity && !world.getEntitiesOfClass(Player.class, AABB.ofSize((Vec3)new Vec3(x, y, z), (double)50.0, (double)50.0, (double)50.0), e -> true).isEmpty() && Mth.nextInt((RandomSource)RandomSource.create(), (int)((int)((Double)ConfiguracionConfiguration.RAINVILLAGERMIN.get()).doubleValue()), (int)((int)((Double)ConfiguracionConfiguration.RAINVILLAGERMAX.get()).doubleValue())) == 1 && world instanceof ServerLevel && (entityToSpawn = EntityType.VILLAGER.spawn(_level = (ServerLevel)world, BlockPos.containing((double)x, (double)(y + 45.0), (double)z), MobSpawnType.MOB_SUMMONED)) != null) {
            entityToSpawn.setDeltaMovement(0.0, 0.0, 0.0);
        }
    }
}

