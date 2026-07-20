/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.commands.CommandSource
 *  net.minecraft.commands.CommandSourceStack
 *  net.minecraft.core.BlockPos
 *  net.minecraft.network.chat.Component
 *  net.minecraft.server.level.ServerLevel
 *  net.minecraft.util.Mth
 *  net.minecraft.util.RandomSource
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.EntityType
 *  net.minecraft.world.entity.MobSpawnType
 *  net.minecraft.world.level.LevelAccessor
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.Vec2
 *  net.minecraft.world.phys.Vec3
 *  net.minecraftforge.event.TickEvent$Phase
 *  net.minecraftforge.event.TickEvent$PlayerTickEvent
 *  net.minecraftforge.eventbus.api.Event
 *  net.minecraftforge.eventbus.api.SubscribeEvent
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 */
package nothing.its.real.procedures;

import javax.annotation.Nullable;
import net.minecraft.commands.CommandSource;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import nothing.its.real.configuration.ConfiguracionConfiguration;
import nothing.its.real.entity.VEntity;
import nothing.its.real.init.Ashes1ashesModEntities;
import nothing.its.real.network.Ashes1ashesModVariables;

@Mod.EventBusSubscriber
public class VilaProcedure {
    @SubscribeEvent
    public static void onPlayerTick(TickEvent.PlayerTickEvent event) {
        if (event.phase == TickEvent.Phase.END) {
            VilaProcedure.execute((Event)event, (LevelAccessor)event.player.m_9236_(), event.player.m_20185_(), event.player.m_20186_(), event.player.m_20189_());
        }
    }

    public static void execute(LevelAccessor world, double x, double y, double z) {
        VilaProcedure.execute(null, world, x, y, z);
    }

    private static void execute(@Nullable Event event, LevelAccessor world, double x, double y, double z) {
        if (Ashes1ashesModVariables.MapVariables.get((LevelAccessor)world).tiempoSpawn == 0.0 && world.m_6443_(VEntity.class, AABB.m_165882_((Vec3)new Vec3(x, y, z), (double)4000.0, (double)4000.0, (double)4000.0), e -> true).isEmpty() && world.m_46861_(BlockPos.m_274561_((double)x, (double)y, (double)z)) && Mth.m_216271_((RandomSource)RandomSource.m_216327_(), (int)((int)((Double)ConfiguracionConfiguration.VILLAGERSVOLADORESMIN.get()).doubleValue()), (int)((int)((Double)ConfiguracionConfiguration.VILLAGERSVOLADORESMAX.get()).doubleValue())) == 1) {
            ServerLevel _level;
            if (world instanceof ServerLevel) {
                _level = (ServerLevel)world;
                Entity entityToSpawn = ((EntityType)Ashes1ashesModEntities.V.get()).m_262496_(_level, BlockPos.m_274561_((double)x, (double)(y + (double)Mth.m_216271_((RandomSource)RandomSource.m_216327_(), (int)110, (int)160)), (double)z), MobSpawnType.MOB_SUMMONED);
                if (entityToSpawn != null) {
                    entityToSpawn.m_20334_(0.0, 0.0, 0.0);
                }
            }
            if (world instanceof ServerLevel) {
                _level = (ServerLevel)world;
                _level.m_7654_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, new Vec3(x, y, z), Vec2.f_82462_, _level, 4, "", (Component)Component.m_237113_((String)""), _level.m_7654_(), null).m_81324_(), "playsound ashes1ashes:cave-sound-4 ambient @a");
            }
        }
    }
}

