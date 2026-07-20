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
public class EntidadesGlobalProcedure {
    @SubscribeEvent
    public static void onWorldTick(LevelTickEvent.Post event) {
        if (!OverworldTickGuard.isOverworldServerTick(event)) {
            return;
        }
        EntidadesGlobalProcedure.execute((Event)event, (LevelAccessor)event.getLevel());
    }

    public static void execute(LevelAccessor world) {
        EntidadesGlobalProcedure.execute(null, world);
    }

    private static void execute(@Nullable Event event, LevelAccessor world) {
        if (Ashes1ashesModVariables.MapVariables.get((LevelAccessor)world).tiempoEntidades == 0.0) {
            Ashes1ashesModVariables.MapVariables.get((LevelAccessor)world).tiempoEntidades = Mth.nextInt((RandomSource)RandomSource.create(), (int)((int)((Double)ConfiguracionConfiguration.CAMBIARSPAWNMINIMO.get()).doubleValue()), (int)((int)((Double)ConfiguracionConfiguration.CAMBIARSPAWNMAXIMO.get()).doubleValue()));
            Ashes1ashesModVariables.MapVariables.get(world).syncData(world);
        } else {
            Ashes1ashesModVariables.MapVariables.get((LevelAccessor)world).tiempoEntidades -= 1.0;
            Ashes1ashesModVariables.MapVariables.get(world).syncData(world);
        }
    }
}

