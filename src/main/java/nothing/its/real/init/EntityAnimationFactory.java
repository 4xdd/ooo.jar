/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.world.entity.LivingEntity
 *  net.minecraftforge.event.entity.living.LivingEvent$LivingTickEvent
 *  net.minecraftforge.eventbus.api.SubscribeEvent
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 *  software.bernie.geckolib.animatable.GeoEntity
 */
package nothing.its.real.init;

import net.minecraft.world.entity.LivingEntity;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import nothing.its.real.entity.BalloonEntity;
import nothing.its.real.entity.ChickenEntity;
import nothing.its.real.entity.HijitusEntity;
import nothing.its.real.entity.SquidEntity;
import nothing.its.real.entity.VEntity;
import software.bernie.geckolib.animatable.GeoEntity;

@Mod.EventBusSubscriber
public class EntityAnimationFactory {
    @SubscribeEvent
    public static void onEntityTick(LivingEvent.LivingTickEvent event) {
        if (event != null && event.getEntity() != null) {
            GeoEntity syncable;
            Object animation;
            LivingEntity livingEntity = event.getEntity();
            if (livingEntity instanceof ChickenEntity && !((String)(animation = (syncable = (ChickenEntity)livingEntity).getSyncedAnimation())).equals("undefined")) {
                syncable.setAnimation("undefined");
                syncable.animationprocedure = animation;
            }
            if ((animation = event.getEntity()) instanceof SquidEntity && !((String)(animation = (syncable = (SquidEntity)((Object)animation)).getSyncedAnimation())).equals("undefined")) {
                syncable.setAnimation("undefined");
                syncable.animationprocedure = animation;
            }
            if ((animation = event.getEntity()) instanceof VEntity && !((String)(animation = (syncable = (VEntity)((Object)animation)).getSyncedAnimation())).equals("undefined")) {
                syncable.setAnimation("undefined");
                syncable.animationprocedure = animation;
            }
            if ((animation = event.getEntity()) instanceof BalloonEntity && !((String)(animation = (syncable = (BalloonEntity)((Object)animation)).getSyncedAnimation())).equals("undefined")) {
                syncable.setAnimation("undefined");
                syncable.animationprocedure = animation;
            }
            if ((animation = event.getEntity()) instanceof HijitusEntity && !((String)(animation = (syncable = (HijitusEntity)((Object)animation)).getSyncedAnimation())).equals("undefined")) {
                syncable.setAnimation("undefined");
                syncable.animationprocedure = animation;
            }
        }
    }
}

