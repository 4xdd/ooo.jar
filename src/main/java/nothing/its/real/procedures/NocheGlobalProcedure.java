/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.util.Mth
 *  net.minecraft.util.RandomSource
 *  net.minecraft.world.level.LevelAccessor
 *  net.minecraftforge.event.TickEvent$LevelTickEvent
 *  net.minecraftforge.event.TickEvent$Phase
 *  net.minecraftforge.eventbus.api.Event
 *  net.minecraftforge.eventbus.api.SubscribeEvent
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 */
package nothing.its.real.procedures;

import javax.annotation.Nullable;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.LevelAccessor;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import nothing.its.real.configuration.ConfiguracionConfiguration;
import nothing.its.real.network.Ashes1ashesModVariables;

@Mod.EventBusSubscriber
public class NocheGlobalProcedure {
    @SubscribeEvent
    public static void onWorldTick(TickEvent.LevelTickEvent event) {
        if (event.phase == TickEvent.Phase.END) {
            NocheGlobalProcedure.execute((Event)event, (LevelAccessor)event.level);
        }
    }

    public static void execute(LevelAccessor world) {
        NocheGlobalProcedure.execute(null, world);
    }

    private static void execute(@Nullable Event event, LevelAccessor world) {
        if (((Boolean)ConfiguracionConfiguration.HABILITARNOCHE.get()).booleanValue()) {
            if (Ashes1ashesModVariables.MapVariables.get((LevelAccessor)world).tiempoNoche == 0.0) {
                Ashes1ashesModVariables.MapVariables.get((LevelAccessor)world).tiempoNoche = Mth.m_216271_((RandomSource)RandomSource.m_216327_(), (int)((int)((Double)ConfiguracionConfiguration.NOCHEMINGLOBAL.get()).doubleValue()), (int)((int)((Double)ConfiguracionConfiguration.NOCHEMAXGLOBAL.get()).doubleValue()));
                Ashes1ashesModVariables.MapVariables.get(world).syncData(world);
            } else {
                Ashes1ashesModVariables.MapVariables.get((LevelAccessor)world).tiempoNoche -= 1.0;
                Ashes1ashesModVariables.MapVariables.get(world).syncData(world);
            }
        }
    }
}

