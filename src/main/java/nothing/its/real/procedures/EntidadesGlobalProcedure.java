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
public class EntidadesGlobalProcedure {
    @SubscribeEvent
    public static void onWorldTick(TickEvent.LevelTickEvent event) {
        if (event.phase == TickEvent.Phase.END) {
            EntidadesGlobalProcedure.execute((Event)event, (LevelAccessor)event.level);
        }
    }

    public static void execute(LevelAccessor world) {
        EntidadesGlobalProcedure.execute(null, world);
    }

    private static void execute(@Nullable Event event, LevelAccessor world) {
        if (Ashes1ashesModVariables.MapVariables.get((LevelAccessor)world).tiempoEntidades == 0.0) {
            Ashes1ashesModVariables.MapVariables.get((LevelAccessor)world).tiempoEntidades = Mth.m_216271_((RandomSource)RandomSource.m_216327_(), (int)((int)((Double)ConfiguracionConfiguration.CAMBIARSPAWNMINIMO.get()).doubleValue()), (int)((int)((Double)ConfiguracionConfiguration.CAMBIARSPAWNMAXIMO.get()).doubleValue()));
            Ashes1ashesModVariables.MapVariables.get(world).syncData(world);
        } else {
            Ashes1ashesModVariables.MapVariables.get((LevelAccessor)world).tiempoEntidades -= 1.0;
            Ashes1ashesModVariables.MapVariables.get(world).syncData(world);
        }
    }
}

