package nothing.its.real.procedures;

import nothing.its.real.Ashes1ashesMod;

import javax.annotation.Nullable;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.event.tick.ServerTickEvent;
import net.neoforged.bus.api.Event;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import nothing.its.real.configuration.ConfiguracionConfiguration;
import nothing.its.real.entity.MazeEntity;
import nothing.its.real.entity.MazeInvisible2Entity;

@EventBusSubscriber(modid = Ashes1ashesMod.MODID)
public class DarkEfectProcedure {
    @SubscribeEvent
    public static void onPlayerTick(PlayerTickEvent.Post event) {
        if (!OverworldTickGuard.isOverworldServerPlayerTick(event)) {
            return;
        }
        DarkEfectProcedure.execute((Event)event, (LevelAccessor)event.getEntity().level(), event.getEntity().getX(), event.getEntity().getY(), event.getEntity().getZ(), (Entity)event.getEntity());
    }

    public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
        DarkEfectProcedure.execute(null, world, x, y, z, entity);
    }

    private static void execute(@Nullable Event event, LevelAccessor world, double x, double y, double z, Entity entity) {
        if (entity == null) {
            return;
        }
        if (((Boolean)ConfiguracionConfiguration.DARKBLIND.get()).booleanValue()) {
            LivingEntity _entity;
            if (!world.getEntitiesOfClass(MazeEntity.class, AABB.ofSize((Vec3)new Vec3(x, y, z), (double)5.0, (double)5.0, (double)5.0), e -> true).isEmpty()) {
                if (((Boolean)ConfiguracionConfiguration.BLINDNESS.get()).booleanValue() && entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).level().isClientSide()) {
                    _entity.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 35, 100, false, false));
                }
                if (((Boolean)ConfiguracionConfiguration.DARKNESS.get()).booleanValue() && entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).level().isClientSide()) {
                    _entity.addEffect(new MobEffectInstance(MobEffects.DARKNESS, 35, 100, false, false));
                }
                if (((Boolean)ConfiguracionConfiguration.SLOWNESS.get()).booleanValue() && entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).level().isClientSide()) {
                    _entity.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 35, 2, false, false));
                }
            }
            if (!world.getEntitiesOfClass(MazeInvisible2Entity.class, AABB.ofSize((Vec3)new Vec3(x, y, z), (double)10.0, (double)10.0, (double)10.0), e -> true).isEmpty()) {
                if (((Boolean)ConfiguracionConfiguration.BLINDNESS.get()).booleanValue() && entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).level().isClientSide()) {
                    _entity.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 35, 100, false, false));
                }
                if (((Boolean)ConfiguracionConfiguration.DARKNESS.get()).booleanValue() && entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).level().isClientSide()) {
                    _entity.addEffect(new MobEffectInstance(MobEffects.DARKNESS, 35, 100, false, false));
                }
                if (((Boolean)ConfiguracionConfiguration.SLOWNESS.get()).booleanValue() && entity instanceof LivingEntity && !(_entity = (LivingEntity)entity).level().isClientSide()) {
                    _entity.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 35, 4, false, false));
                }
            }
        }
    }
}

