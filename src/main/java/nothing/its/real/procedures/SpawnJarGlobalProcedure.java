package nothing.its.real.procedures;

import javax.annotation.Nullable;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.LevelAccessor;
import net.neoforged.bus.api.Event;
import nothing.its.real.configuration.ConfiguracionConfiguration;
import nothing.its.real.network.Ashes1ashesModVariables;

public class SpawnJarGlobalProcedure {
    public static void execute(LevelAccessor world) {
        SpawnJarGlobalProcedure.execute(null, world);
    }

    private static void execute(@Nullable Event event, LevelAccessor world) {
        if (Ashes1ashesModVariables.MapVariables.get((LevelAccessor)world).tiempoEstructuras == 0.0) {
            Ashes1ashesModVariables.MapVariables.get((LevelAccessor)world).tiempoEstructuras = Mth.nextInt((RandomSource)RandomSource.create(), (int)((int)((Double)ConfiguracionConfiguration.STUCTUREMIN.get()).doubleValue()), (int)((int)((Double)ConfiguracionConfiguration.STUCTUREMAX.get()).doubleValue()));
            Ashes1ashesModVariables.MapVariables.get(world).syncData(world);
        } else {
            Ashes1ashesModVariables.MapVariables.get((LevelAccessor)world).tiempoEstructuras -= 1.0;
            Ashes1ashesModVariables.MapVariables.get(world).syncData(world);
        }
    }
}
