package nothing.its.real.procedures;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import nothing.its.real.network.Ashes1ashesModVariables;

public class EfectoTPProcedure {
    public static void execute(LevelAccessor world, Entity entity) {
        if (entity == null) {
            return;
        }
        if (Ashes1ashesModVariables.getPlayerVariables(entity).playerPosicionX == 0.0
                && Ashes1ashesModVariables.getPlayerVariables(entity).playerPosicionY == 0.0
                && Ashes1ashesModVariables.getPlayerVariables(entity).playerPosicionZ == 0.0) {
            if (world instanceof Level level) {
                BlockPos spawn = level.getSharedSpawnPos();
                entity.setPos(spawn.getX() + 0.5, spawn.getY(), spawn.getZ() + 0.5);
                if (entity instanceof ServerPlayer serverPlayer) {
                    serverPlayer.connection.teleport(spawn.getX() + 0.5, spawn.getY(), spawn.getZ() + 0.5, entity.getYRot(), entity.getXRot());
                }
            }
        } else {
            double px = Ashes1ashesModVariables.getPlayerVariables(entity).playerPosicionX;
            double py = Ashes1ashesModVariables.getPlayerVariables(entity).playerPosicionY;
            double pz = Ashes1ashesModVariables.getPlayerVariables(entity).playerPosicionZ;
            entity.setPos(px, py, pz);
            if (entity instanceof ServerPlayer serverPlayer) {
                serverPlayer.connection.teleport(px, py, pz, entity.getYRot(), entity.getXRot());
            }
        }
    }
}
