package nothing.its.real.procedures;

import net.minecraft.core.registries.BuiltInRegistries;

import nothing.its.real.Ashes1ashesMod;

import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.event.tick.ServerTickEvent;
import net.neoforged.bus.api.Event;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import net.neoforged.fml.common.EventBusSubscriber;

import nothing.its.real.configuration.ConfiguracionConfiguration;
import nothing.its.real.entity.NEntity;
import nothing.its.real.init.Ashes1ashesModEntities;
import nothing.its.real.network.Ashes1ashesModVariables;

@EventBusSubscriber(modid = Ashes1ashesMod.MODID)
public class SpawnNEntidadProcedure {
    @SubscribeEvent
    public static void onPlayerTick(PlayerTickEvent.Post event) {
        if (!OverworldTickGuard.isOverworldServerPlayerTick(event)) {
            return;
        }
        SpawnNEntidadProcedure.execute((Event)event, (LevelAccessor)event.getEntity().level(), event.getEntity().getX(), event.getEntity().getY(), event.getEntity().getZ());
    }

    public static void execute(LevelAccessor world, double x, double y, double z) {
        SpawnNEntidadProcedure.execute(null, world, x, y, z);
    }

    private static void execute(@Nullable Event event, LevelAccessor world, double x, double y, double z) {
        if (((Boolean)ConfiguracionConfiguration.SPAWNEYE.get()).booleanValue() && Ashes1ashesModVariables.MapVariables.get((LevelAccessor)world).spawnNGlobal == 0.0 && world.getEntitiesOfClass(NEntity.class, AABB.ofSize((Vec3)new Vec3(x, y, z), (double)4000.0, (double)4000.0, (double)4000.0), e -> true).isEmpty() && world.canSeeSkyFromBelowWater(BlockPos.containing((double)x, (double)y, (double)z)) && Mth.nextInt((RandomSource)RandomSource.create(), (int)1, (int)3) == 1) {
            if (world instanceof ServerLevel serverLevel) {
                Entity entityToSpawn = ((EntityType)Ashes1ashesModEntities.N.get()).spawn(serverLevel, BlockPos.containing((double)(x + 2.0), (double)y, (double)z), MobSpawnType.MOB_SUMMONED);
                if (entityToSpawn != null) {
                    entityToSpawn.setDeltaMovement(0.0, 0.0, 0.0);
                }
            }
            if (world instanceof Level level) {
                if (!level.isClientSide()) {
                    level.playSound(null, BlockPos.containing((double)x, (double)y, (double)z), (SoundEvent)BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("ashes1ashes:cueva21")), SoundSource.AMBIENT, 1.0f, 1.0f);
                } else {
                    level.playLocalSound(x, y, z, (SoundEvent)BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("ashes1ashes:cueva21")), SoundSource.AMBIENT, 1.0f, 1.0f, false);
                }
            }
        }
    }
}

