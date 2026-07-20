/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.core.BlockPos
 *  net.minecraft.server.level.ServerLevel
 *  net.minecraft.util.Mth
 *  net.minecraft.util.RandomSource
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.EntityType
 *  net.minecraft.world.entity.MobSpawnType
 *  net.minecraft.world.level.LevelAccessor
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.Vec3
 *  net.minecraftforge.event.TickEvent$Phase
 *  net.minecraftforge.event.TickEvent$PlayerTickEvent
 *  net.minecraftforge.eventbus.api.Event
 *  net.minecraftforge.eventbus.api.SubscribeEvent
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 */
package nothing.its.real.procedures;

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
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import nothing.its.real.configuration.ConfiguracionConfiguration;
import nothing.its.real.entity.JarCuboEntity;
import nothing.its.real.entity.JarEntity;
import nothing.its.real.init.Ashes1ashesModEntities;
import nothing.its.real.network.Ashes1ashesModVariables;

@Mod.EventBusSubscriber
public class SpawnJarProcedure {
    @SubscribeEvent
    public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
        if (event.phase == TickEvent.Phase.END) {
            SpawnJarProcedure.execute((Event)event, (LevelAccessor)event.player.m_9236_(), event.player.m_20185_(), event.player.m_20186_(), event.player.m_20189_());
        }
    }

    public static void execute(LevelAccessor world, double x, double y, double z) {
        SpawnJarProcedure.execute(null, world, x, y, z);
    }

    private static void execute(@Nullable Event event, LevelAccessor world, double x, double y, double z) {
        if (Ashes1ashesModVariables.MapVariables.get((LevelAccessor)world).tiempoEstructuras == 0.0 && ((Boolean)ConfiguracionConfiguration.ENABLEJAR.get()).booleanValue()) {
            Entity entityToSpawn;
            ServerLevel _level;
            if (world.m_6443_(JarEntity.class, AABB.m_165882_((Vec3)new Vec3(x, y, z), (double)4000.0, (double)4000.0, (double)4000.0), e -> true).isEmpty() && world.m_46861_(BlockPos.m_274561_((double)x, (double)y, (double)z)) && Mth.m_216271_((RandomSource)RandomSource.m_216327_(), (int)1, (int)2) == 1 && world instanceof ServerLevel) {
                _level = (ServerLevel)world;
                entityToSpawn = ((EntityType)Ashes1ashesModEntities.JAR_CUBO.get()).m_262496_(_level, BlockPos.m_274561_((double)(x + 5.0), (double)(y + 0.5), (double)z), MobSpawnType.MOB_SUMMONED);
                if (entityToSpawn != null) {
                    entityToSpawn.m_20334_(0.0, 0.0, 0.0);
                }
            }
            if (world.m_6443_(JarCuboEntity.class, AABB.m_165882_((Vec3)new Vec3(x, y, z), (double)4000.0, (double)4000.0, (double)4000.0), e -> true).isEmpty() && world.m_46861_(BlockPos.m_274561_((double)x, (double)y, (double)z)) && Mth.m_216271_((RandomSource)RandomSource.m_216327_(), (int)1, (int)2) == 1 && world instanceof ServerLevel) {
                _level = (ServerLevel)world;
                entityToSpawn = ((EntityType)Ashes1ashesModEntities.JAR.get()).m_262496_(_level, BlockPos.m_274561_((double)(x + 20.0), (double)(y + 3.0), (double)z), MobSpawnType.MOB_SUMMONED);
                if (entityToSpawn != null) {
                    entityToSpawn.m_20334_(0.0, 0.0, 0.0);
                }
            }
        }
    }
}

