package nothing.its.real.procedures;

import nothing.its.real.Ashes1ashesMod;

import javax.annotation.Nullable;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;
import net.neoforged.bus.api.Event;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import nothing.its.real.entity.JarHostileEntity;

@EventBusSubscriber(modid = Ashes1ashesMod.MODID)
public class JarAtacaJugadorProcedure {
    @SubscribeEvent
    public static void onEntityAttacked(LivingIncomingDamageEvent event) {
        if (event != null && event.getEntity() != null) {
            JarAtacaJugadorProcedure.execute((Event)event, (Entity)event.getEntity(), event.getSource().getEntity());
        }
    }

    public static void execute(Entity entity, Entity sourceentity) {
        JarAtacaJugadorProcedure.execute(null, entity, sourceentity);
    }

    private static void execute(@Nullable Event event, Entity entity, Entity sourceentity) {
        if (entity == null || sourceentity == null) {
            return;
        }
        if (sourceentity instanceof JarHostileEntity && entity instanceof Player && !sourceentity.level().isClientSide()) {
            sourceentity.discard();
        }
    }
}

