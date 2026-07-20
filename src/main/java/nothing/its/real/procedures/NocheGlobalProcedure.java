package nothing.its.real.procedures;

import nothing.its.real.Ashes1ashesMod;

import javax.annotation.Nullable;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.LevelAccessor;
import net.neoforged.neoforge.event.tick.ServerTickEvent;
import net.neoforged.bus.api.Event;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.tick.LevelTickEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import nothing.its.real.configuration.ConfiguracionConfiguration;
import nothing.its.real.network.Ashes1ashesModVariables;

@EventBusSubscriber(modid = Ashes1ashesMod.MODID)
public class NocheGlobalProcedure {
    @SubscribeEvent
    public static void onWorldTick(LevelTickEvent.Post event) {
        if (!OverworldTickGuard.isOverworldServerTick(event)) {
            return;
        }
        NocheGlobalProcedure.execute((Event)event, (LevelAccessor)event.getLevel());
    }

    public static void execute(LevelAccessor world) {
        NocheGlobalProcedure.execute(null, world);
    }

    private static void execute(@Nullable Event event, LevelAccessor world) {
        if (((Boolean)ConfiguracionConfiguration.HABILITARNOCHE.get()).booleanValue()) {
            if (Ashes1ashesModVariables.MapVariables.get((LevelAccessor)world).tiempoNoche == 0.0) {
                Ashes1ashesModVariables.MapVariables.get((LevelAccessor)world).tiempoNoche = Mth.nextInt((RandomSource)RandomSource.create(), (int)((int)((Double)ConfiguracionConfiguration.NOCHEMINGLOBAL.get()).doubleValue()), (int)((int)((Double)ConfiguracionConfiguration.NOCHEMAXGLOBAL.get()).doubleValue()));
                Ashes1ashesModVariables.MapVariables.get(world).syncData(world);
            } else {
                Ashes1ashesModVariables.MapVariables.get((LevelAccessor)world).tiempoNoche -= 1.0;
                Ashes1ashesModVariables.MapVariables.get(world).syncData(world);
            }
        }
    }
}

