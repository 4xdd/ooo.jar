package nothing.its.real.init;

import nothing.its.real.Ashes1ashesMod;
import nothing.its.real.entity.BalloonEntity;
import nothing.its.real.entity.ChickenEntity;
import nothing.its.real.entity.HijitusEntity;
import nothing.its.real.entity.SquidEntity;
import nothing.its.real.entity.VEntity;
import net.minecraft.world.entity.LivingEntity;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.tick.EntityTickEvent;

@EventBusSubscriber(modid = Ashes1ashesMod.MODID)
public class EntityAnimationFactory {
    @SubscribeEvent
    public static void onEntityTick(EntityTickEvent.Post event) {
        if (event.getEntity() instanceof LivingEntity livingEntity) {
            handleChicken(livingEntity);
            handleSquid(livingEntity);
            handleV(livingEntity);
            handleBalloon(livingEntity);
            handleHijitus(livingEntity);
        }
    }

    private static void handleChicken(LivingEntity livingEntity) {
        if (livingEntity instanceof ChickenEntity entity) {
            syncAnimation(entity);
        }
    }

    private static void handleSquid(LivingEntity livingEntity) {
        if (livingEntity instanceof SquidEntity entity) {
            syncAnimation(entity);
        }
    }

    private static void handleV(LivingEntity livingEntity) {
        if (livingEntity instanceof VEntity entity) {
            syncAnimation(entity);
        }
    }

    private static void handleBalloon(LivingEntity livingEntity) {
        if (livingEntity instanceof BalloonEntity entity) {
            syncAnimation(entity);
        }
    }

    private static void handleHijitus(LivingEntity livingEntity) {
        if (livingEntity instanceof HijitusEntity entity) {
            syncAnimation(entity);
        }
    }

    private static void syncAnimation(ChickenEntity entity) {
        String animation = entity.getSyncedAnimation();
        if (!"undefined".equals(animation)) {
            entity.setAnimation("undefined");
            entity.animationprocedure = animation;
        }
    }

    private static void syncAnimation(SquidEntity entity) {
        String animation = entity.getSyncedAnimation();
        if (!"undefined".equals(animation)) {
            entity.setAnimation("undefined");
            entity.animationprocedure = animation;
        }
    }

    private static void syncAnimation(VEntity entity) {
        String animation = entity.getSyncedAnimation();
        if (!"undefined".equals(animation)) {
            entity.setAnimation("undefined");
            entity.animationprocedure = animation;
        }
    }

    private static void syncAnimation(BalloonEntity entity) {
        String animation = entity.getSyncedAnimation();
        if (!"undefined".equals(animation)) {
            entity.setAnimation("undefined");
            entity.animationprocedure = animation;
        }
    }

    private static void syncAnimation(HijitusEntity entity) {
        String animation = entity.getSyncedAnimation();
        if (!"undefined".equals(animation)) {
            entity.setAnimation("undefined");
            entity.animationprocedure = animation;
        }
    }
}
