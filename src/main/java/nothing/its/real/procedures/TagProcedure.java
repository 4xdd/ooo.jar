package nothing.its.real.procedures;

import nothing.its.real.Ashes1ashesMod;

import javax.annotation.Nullable;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.Entity;
import net.neoforged.neoforge.event.entity.living.LivingEvent;
import net.neoforged.bus.api.Event;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.tick.EntityTickEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import nothing.its.real.entity.JarEntity;
import nothing.its.real.entity.JarHostileEntity;

@EventBusSubscriber(modid = Ashes1ashesMod.MODID)
public class TagProcedure {
    @SubscribeEvent
    public static void onEntityTick(EntityTickEvent.Post event) {
        TagProcedure.execute((Event)event, (Entity)event.getEntity());
    }

    public static void execute(Entity entity) {
        TagProcedure.execute(null, entity);
    }

    private static void execute(@Nullable Event event, Entity entity) {
        if (entity == null) {
            return;
        }
        if (entity instanceof JarEntity) {
            entity.setCustomName((Component)Component.literal("\u00a7k000"));
        }
        if (entity instanceof JarHostileEntity) {
            entity.setCustomName((Component)Component.literal("\u00a7k000"));
        }
    }
}

