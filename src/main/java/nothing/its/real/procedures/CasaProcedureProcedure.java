package nothing.its.real.procedures;

import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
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
import nothing.its.real.configuration.ConfiguracionConfiguration;
import nothing.its.real.entity.InvisibleCasaEntity;
import nothing.its.real.init.Ashes1ashesModEntities;

@EventBusSubscriber(modid = Ashes1ashesMod.MODID)
public class CasaProcedureProcedure {
    @SubscribeEvent
    public static void onEntityTick(EntityTickEvent.Post event) {
        CasaProcedureProcedure.execute((Event)event, (LevelAccessor)event.getEntity().level(), event.getEntity().getX(), event.getEntity().getY(), event.getEntity().getZ(), (Entity)event.getEntity());
    }

    public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
        CasaProcedureProcedure.execute(null, world, x, y, z, entity);
    }

    private static void execute(@Nullable Event event, LevelAccessor world, double x, double y, double z, Entity entity) {
        if (entity == null) {
            return;
        }
        double CasaSpawn = 0.0;
        if (((Boolean)ConfiguracionConfiguration.ENABLEJAR.get()).booleanValue() && entity instanceof InvisibleCasaEntity) {
            CasaSpawn = Mth.nextInt((RandomSource)RandomSource.create(), (int)1, (int)2);
            if (CasaSpawn == 1.0 && !world.getEntitiesOfClass(Player.class, AABB.ofSize((Vec3)new Vec3(x, y, z), (double)2.0, (double)2.0, (double)2.0), e -> true).isEmpty()) {
                if (!entity.level().isClientSide()) {
                    entity.discard();
                }
                Ashes1ashesMod.queueServerWork(200, () -> {
                    if (world instanceof ServerLevel) {
                        ServerLevel _level = (ServerLevel)world;
                        Entity entityToSpawn = ((EntityType)Ashes1ashesModEntities.JAR_CUBE_2.get()).spawn(_level, BlockPos.containing((double)x, (double)y, (double)z), MobSpawnType.MOB_SUMMONED);
                        if (entityToSpawn != null) {
                            entityToSpawn.setDeltaMovement(0.0, 0.0, 0.0);
                        }
                    }
                });
            }
            if (CasaSpawn == 2.0 && !world.getEntitiesOfClass(Player.class, AABB.ofSize((Vec3)new Vec3(x, y, z), (double)2.0, (double)2.0, (double)2.0), e -> true).isEmpty()) {
                if (!entity.level().isClientSide()) {
                    entity.discard();
                }
                Ashes1ashesMod.queueServerWork(200, () -> {
                    for (int index0 = 0; index0 < 50; ++index0) {
                        if (world.isClientSide() || world.getServer() == null) continue;
                        world.getServer().getPlayerList().broadcastSystemMessage((Component)Component.literal("\u00a74\u00a7l\u00a7nGET OUT OF MY GAME"), false);
                    }
                    if (world instanceof ServerLevel) {
                        ServerLevel _level = (ServerLevel)world;
                        Entity entityToSpawn = ((EntityType)Ashes1ashesModEntities.JAR_CUBE_CLOSE.get()).spawn(_level, BlockPos.containing((double)x, (double)y, (double)z), MobSpawnType.MOB_SUMMONED);
                        if (entityToSpawn != null) {
                            entityToSpawn.setDeltaMovement(0.0, 0.0, 0.0);
                        }
                    }
                });
            }
        }
    }
}

