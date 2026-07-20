package nothing.its.real.procedures;

import nothing.its.real.Ashes1ashesMod;

import javax.annotation.Nullable;
import net.neoforged.neoforge.event.tick.ServerTickEvent;
import net.neoforged.bus.api.Event;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.tick.LevelTickEvent;
import net.neoforged.fml.common.EventBusSubscriber;

@EventBusSubscriber(modid = Ashes1ashesMod.MODID)
public class JoinWorld000Procedure {
    @SubscribeEvent
    public static void onWorldTick(LevelTickEvent.Post event) {
        if (!OverworldTickGuard.isOverworldServerTick(event)) {
            return;
        }
        JoinWorld000Procedure.execute((Event)event);
    }

    public static void execute() {
        JoinWorld000Procedure.execute(null);
    }

    private static void execute(@Nullable Event event) {
        double puntero = 0.0;
    }
}

