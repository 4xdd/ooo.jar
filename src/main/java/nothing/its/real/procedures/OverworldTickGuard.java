package nothing.its.real.procedures;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.neoforged.neoforge.event.tick.LevelTickEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;

public final class OverworldTickGuard {
    private OverworldTickGuard() {
    }

    public static boolean isOverworldServerTick(LevelTickEvent.Post event) {
        if (!(event.getLevel() instanceof ServerLevel level)) {
            return false;
        }
        return !level.isClientSide() && level.dimension() == Level.OVERWORLD;
    }

    public static boolean isOverworldServerPlayerTick(PlayerTickEvent.Post event) {
        Player player = event.getEntity();
        return !player.level().isClientSide() && player.level().dimension() == Level.OVERWORLD;
    }
}
