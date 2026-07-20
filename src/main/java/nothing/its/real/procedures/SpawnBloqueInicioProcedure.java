package nothing.its.real.procedures;

import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import net.neoforged.bus.api.Event;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import nothing.its.real.configuration.ConfiguracionConfiguration;
import nothing.its.real.Ashes1ashesMod;
import nothing.its.real.init.Ashes1ashesModBlocks;
import nothing.its.real.network.Ashes1ashesModVariables;

@EventBusSubscriber(modid = Ashes1ashesMod.MODID)
public class SpawnBloqueInicioProcedure {
    @SubscribeEvent
    public static void onPlayerLoggedIn(PlayerEvent.PlayerLoggedInEvent event) {
        SpawnBloqueInicioProcedure.execute((Event)event, (LevelAccessor)event.getEntity().level(), event.getEntity().getX(), event.getEntity().getY(), event.getEntity().getZ(), (Entity)event.getEntity());
    }

    public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
        SpawnBloqueInicioProcedure.execute(null, world, x, y, z, entity);
    }

    private static void execute(@Nullable Event event, LevelAccessor world, double x, double y, double z, Entity entity) {
        if (entity == null) {
            return;
        }
        if (((Boolean)ConfiguracionConfiguration.SMILESPAWN.get()).booleanValue() && Ashes1ashesModVariables.getPlayerVariables(entity).PlayerEntraBloque == 0.0) {
            double _setval = Ashes1ashesModVariables.getPlayerVariables(entity).PlayerEntraBloque + 1.0;
            {
                Ashes1ashesModVariables.PlayerVariables capability = Ashes1ashesModVariables.getPlayerVariables(entity);
                capability.PlayerEntraBloque = _setval;
                capability.syncPlayerVariables(entity);
            }
            if (Mth.nextInt((RandomSource)RandomSource.create(), (int)1, (int)5) == 1) {
                world.setBlock(BlockPos.containing((double)(x + 1.0), (double)y, (double)z), ((Block)Ashes1ashesModBlocks.SMILE.get()).defaultBlockState(), 3);
            }
        }
    }
}

