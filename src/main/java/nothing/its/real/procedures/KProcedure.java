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
import net.neoforged.neoforge.event.entity.living.LivingEvent;
import net.neoforged.bus.api.Event;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.tick.EntityTickEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import nothing.its.real.Ashes1ashesMod;
import nothing.its.real.entity.AldeanoMladitoEntity;
import nothing.its.real.entity.HijitusEntity;
import nothing.its.real.entity.Spawn2Entity;
import nothing.its.real.entity.Spawn3Entity;
import nothing.its.real.init.Ashes1ashesModEntities;

@EventBusSubscriber(modid = Ashes1ashesMod.MODID)
public class KProcedure {
    @SubscribeEvent
    public static void onEntityTick(EntityTickEvent.Post event) {
        KProcedure.execute((Event)event, (LevelAccessor)event.getEntity().level(), event.getEntity().getX(), event.getEntity().getY(), event.getEntity().getZ(), (Entity)event.getEntity());
    }

    public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
        KProcedure.execute(null, world, x, y, z, entity);
    }

    private static void execute(@Nullable Event event, LevelAccessor world, double x, double y, double z, Entity entity) {
        if (entity == null) {
            return;
        }
        if (entity instanceof Spawn2Entity && !world.getEntitiesOfClass(Player.class, AABB.ofSize((Vec3)new Vec3(x, y, z), (double)6.0, (double)6.0, (double)6.0), e -> true).isEmpty() && !entity.level().isClientSide()) {
            entity.discard();
        }
        if (entity instanceof Spawn3Entity) {
            if (Mth.nextInt((RandomSource)RandomSource.create(), (int)1, (int)2) == 1 && world.getEntitiesOfClass(Spawn2Entity.class, AABB.ofSize((Vec3)new Vec3(x, y, z), (double)70.0, (double)70.0, (double)70.0), e -> true).isEmpty() && world.getEntitiesOfClass(HijitusEntity.class, AABB.ofSize((Vec3)new Vec3(x, y, z), (double)150.0, (double)150.0, (double)150.0), e -> true).isEmpty()) {
                if (!entity.level().isClientSide()) {
                    entity.discard();
                }
                Ashes1ashesMod.queueServerWork(200, () -> {
                    if (world instanceof ServerLevel) {
                        ServerLevel _level = (ServerLevel)world;
                        Entity entityToSpawn = ((EntityType)Ashes1ashesModEntities.ALDEANO_MLADITO.get()).spawn(_level, BlockPos.containing((double)x, (double)y, (double)z), MobSpawnType.MOB_SUMMONED);
                        if (entityToSpawn != null) {
                            entityToSpawn.setDeltaMovement(0.0, 0.0, 0.0);
                        }
                    }
                });
            }
            if (Mth.nextInt((RandomSource)RandomSource.create(), (int)1, (int)2) == 1 && world.getEntitiesOfClass(Spawn2Entity.class, AABB.ofSize((Vec3)new Vec3(x, y, z), (double)70.0, (double)70.0, (double)70.0), e -> true).isEmpty() && world.getEntitiesOfClass(AldeanoMladitoEntity.class, AABB.ofSize((Vec3)new Vec3(x, y, z), (double)150.0, (double)150.0, (double)150.0), e -> true).isEmpty()) {
                if (!entity.level().isClientSide()) {
                    entity.discard();
                }
                Ashes1ashesMod.queueServerWork(200, () -> {
                    if (world instanceof ServerLevel) {
                        ServerLevel _level = (ServerLevel)world;
                        Entity entityToSpawn = ((EntityType)Ashes1ashesModEntities.HIJITUS.get()).spawn(_level, BlockPos.containing((double)x, (double)y, (double)z), MobSpawnType.MOB_SUMMONED);
                        if (entityToSpawn != null) {
                            entityToSpawn.setDeltaMovement(0.0, 0.0, 0.0);
                        }
                    }
                });
            }
        }
        if (entity instanceof AldeanoMladitoEntity && !world.getEntitiesOfClass(HijitusEntity.class, AABB.ofSize((Vec3)new Vec3(x, y, z), (double)150.0, (double)150.0, (double)150.0), e -> true).isEmpty() && !entity.level().isClientSide()) {
            entity.discard();
        }
        if (entity instanceof HijitusEntity && !world.getEntitiesOfClass(AldeanoMladitoEntity.class, AABB.ofSize((Vec3)new Vec3(x, y, z), (double)150.0, (double)150.0, (double)150.0), e -> true).isEmpty() && !entity.level().isClientSide()) {
            entity.discard();
        }
    }
}

