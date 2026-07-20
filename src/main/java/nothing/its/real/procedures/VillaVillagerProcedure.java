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
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.event.tick.ServerTickEvent;
import net.neoforged.bus.api.Event;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import nothing.its.real.configuration.ConfiguracionConfiguration;
import nothing.its.real.entity.VillagrrEntity;
import nothing.its.real.init.Ashes1ashesModEntities;
import nothing.its.real.network.Ashes1ashesModVariables;

@EventBusSubscriber(modid = Ashes1ashesMod.MODID)
public class VillaVillagerProcedure {
    @SubscribeEvent
    public static void onPlayerTick(PlayerTickEvent.Post event) {
        if (!OverworldTickGuard.isOverworldServerPlayerTick(event)) {
            return;
        }
        VillaVillagerProcedure.execute((Event)event, (LevelAccessor)event.getEntity().level(), event.getEntity().getX(), event.getEntity().getY(), event.getEntity().getZ());
    }

    public static void execute(LevelAccessor world, double x, double y, double z) {
        VillaVillagerProcedure.execute(null, world, x, y, z);
    }

    private static void execute(@Nullable Event event, LevelAccessor world, double x, double y, double z) {
        if (Ashes1ashesModVariables.MapVariables.get((LevelAccessor)world).tiempoEntidades == 0.0 && ((Boolean)ConfiguracionConfiguration.ENABLEVILLAGERSTALKER.get()).booleanValue() && world.getEntitiesOfClass(VillagrrEntity.class, AABB.ofSize((Vec3)new Vec3(x, y, z), (double)4000.0, (double)4000.0, (double)4000.0), e -> true).isEmpty() && world.canSeeSkyFromBelowWater(BlockPos.containing((double)x, (double)y, (double)z)) && Mth.nextInt((RandomSource)RandomSource.create(), (int)((int)((Double)ConfiguracionConfiguration.VILLAGERSTALKERMIN.get()).doubleValue()), (int)((int)((Double)ConfiguracionConfiguration.VILLAGERSTALKERMAX.get()).doubleValue())) == 1 && world instanceof ServerLevel) {
            ServerLevel _level = (ServerLevel)world;
            Entity entityToSpawn = ((EntityType)Ashes1ashesModEntities.VILLAGRR.get()).spawn(_level, BlockPos.containing((double)(x + (double)Mth.nextInt((RandomSource)RandomSource.create(), (int)5, (int)8)), (double)(y + (double)Mth.nextInt((RandomSource)RandomSource.create(), (int)3, (int)5)), (double)z), MobSpawnType.MOB_SUMMONED);
            if (entityToSpawn != null) {
                entityToSpawn.setDeltaMovement(0.0, 0.0, 0.0);
            }
        }
    }
}

