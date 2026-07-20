/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.core.BlockPos
 *  net.minecraft.util.Mth
 *  net.minecraft.util.RandomSource
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.level.LevelAccessor
 *  net.minecraft.world.level.block.Block
 *  net.minecraftforge.event.entity.player.PlayerEvent$PlayerLoggedInEvent
 *  net.minecraftforge.eventbus.api.Event
 *  net.minecraftforge.eventbus.api.SubscribeEvent
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 */
package nothing.its.real.procedures;

import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import nothing.its.real.configuration.ConfiguracionConfiguration;
import nothing.its.real.init.Ashes1ashesModBlocks;
import nothing.its.real.network.Ashes1ashesModVariables;

@Mod.EventBusSubscriber
public class SpawnBloqueInicioProcedure {
    @SubscribeEvent
    public static void onPlayerLoggedIn(PlayerEvent.PlayerLoggedInEvent event) {
        SpawnBloqueInicioProcedure.execute((Event)event, (LevelAccessor)event.getEntity().m_9236_(), event.getEntity().m_20185_(), event.getEntity().m_20186_(), event.getEntity().m_20189_(), (Entity)event.getEntity());
    }

    public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
        SpawnBloqueInicioProcedure.execute(null, world, x, y, z, entity);
    }

    private static void execute(@Nullable Event event, LevelAccessor world, double x, double y, double z, Entity entity) {
        if (entity == null) {
            return;
        }
        if (((Boolean)ConfiguracionConfiguration.SMILESPAWN.get()).booleanValue() && ((Ashes1ashesModVariables.PlayerVariables)entity.getCapability(Ashes1ashesModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)new Ashes1ashesModVariables.PlayerVariables())).PlayerEntraBloque == 0.0) {
            double _setval = ((Ashes1ashesModVariables.PlayerVariables)entity.getCapability(Ashes1ashesModVariables.PLAYER_VARIABLES_CAPABILITY, null).orElse((Object)new Ashes1ashesModVariables.PlayerVariables())).PlayerEntraBloque + 1.0;
            entity.getCapability(Ashes1ashesModVariables.PLAYER_VARIABLES_CAPABILITY, null).ifPresent(capability -> {
                capability.PlayerEntraBloque = _setval;
                capability.syncPlayerVariables(entity);
            });
            if (Mth.m_216271_((RandomSource)RandomSource.m_216327_(), (int)1, (int)5) == 1) {
                world.m_7731_(BlockPos.m_274561_((double)(x + 1.0), (double)y, (double)z), ((Block)Ashes1ashesModBlocks.SMILE.get()).m_49966_(), 3);
            }
        }
    }
}

