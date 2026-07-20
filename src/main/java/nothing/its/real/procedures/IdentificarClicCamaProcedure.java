package nothing.its.real.procedures;

import nothing.its.real.Ashes1ashesMod;

import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.neoforged.bus.api.Event;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import nothing.its.real.network.Ashes1ashesModVariables;

@EventBusSubscriber(modid = Ashes1ashesMod.MODID)
public class IdentificarClicCamaProcedure {
    @SubscribeEvent
    public static void onRightClickBlock(PlayerInteractEvent.RightClickBlock event) {
        if (event.getHand() != event.getEntity().getUsedItemHand()) {
            return;
        }
        IdentificarClicCamaProcedure.execute((Event)event, (LevelAccessor)event.getLevel(), event.getPos().getX(), event.getPos().getY(), event.getPos().getZ(), (Entity)event.getEntity());
    }

    public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
        IdentificarClicCamaProcedure.execute(null, world, x, y, z, entity);
    }

    private static void execute(@Nullable Event event, LevelAccessor world, double x, double y, double z, Entity entity) {
        if (entity == null) {
            return;
        }
        if (world.getBlockState(BlockPos.containing((double)x, (double)y, (double)z)).is(BlockTags.create((ResourceLocation)ResourceLocation.parse("minecraft:beds")))) {
            double _setval = entity.getX();
            {
                Ashes1ashesModVariables.PlayerVariables capability = Ashes1ashesModVariables.getPlayerVariables(entity);
                capability.playerPosicionX = _setval;
                capability.syncPlayerVariables(entity);
            }
            _setval = entity.getY();
            {
                Ashes1ashesModVariables.PlayerVariables capability = Ashes1ashesModVariables.getPlayerVariables(entity);
                capability.playerPosicionY = _setval;
                capability.syncPlayerVariables(entity);
            }
            _setval = entity.getZ();
            {
                Ashes1ashesModVariables.PlayerVariables capability = Ashes1ashesModVariables.getPlayerVariables(entity);
                capability.playerPosicionZ = _setval;
                capability.syncPlayerVariables(entity);
            }
        }
    }
}
