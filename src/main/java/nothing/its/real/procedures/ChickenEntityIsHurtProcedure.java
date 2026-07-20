package nothing.its.real.procedures;

import javax.annotation.Nullable;
import net.minecraft.commands.CommandSource;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.event.entity.living.LivingIncomingDamageEvent;
import net.neoforged.bus.api.Event;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import nothing.its.real.Ashes1ashesMod;
import nothing.its.real.configuration.ConfiguracionConfiguration;
import nothing.its.real.entity.ChickenEntity;
import nothing.its.real.entity.CowEntity;
import nothing.its.real.init.Ashes1ashesModEntities;

@EventBusSubscriber(modid = Ashes1ashesMod.MODID)
public class ChickenEntityIsHurtProcedure {
    @SubscribeEvent
    public static void onEntityAttacked(LivingIncomingDamageEvent event) {
        if (event != null && event.getEntity() != null) {
            ChickenEntityIsHurtProcedure.execute((Event)event, (LevelAccessor)event.getEntity().level(), event.getEntity().getX(), event.getEntity().getY(), event.getEntity().getZ(), (Entity)event.getEntity());
        }
    }

    public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
        ChickenEntityIsHurtProcedure.execute(null, world, x, y, z, entity);
    }

    private static void execute(@Nullable Event event, LevelAccessor world, double x, double y, double z, Entity entity) {
        if (entity == null) {
            return;
        }
        if (((Boolean)ConfiguracionConfiguration.SPAWNCHICKEN.get()).booleanValue() && Mth.nextInt((RandomSource)RandomSource.create(), (int)((int)((Double)ConfiguracionConfiguration.CHICKENSPAWNMIN.get()).doubleValue()), (int)((int)((Double)ConfiguracionConfiguration.CHICKENSPAWNMAX.get()).doubleValue())) == 1 && (entity instanceof ChickenEntity || entity instanceof CowEntity)) {
            if (!entity.level().isClientSide()) {
                entity.discard();
            }
            if (world instanceof ServerLevel) {
                ServerLevel _level = (ServerLevel)world;
                _level.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, 4, "", (Component)Component.literal(""), _level.getServer(), null).withSuppressedOutput(), "playsound ashes1ashes:cuevas hostile @a");
            }
            if (Mth.nextInt((RandomSource)RandomSource.create(), (int)1, (int)2) == 1) {
                Ashes1ashesMod.queueServerWork(1, () -> {
                    if (world instanceof ServerLevel) {
                        ServerLevel _level = (ServerLevel)world;
                        Entity entityToSpawn = ((EntityType)Ashes1ashesModEntities.NO_FACE_V.get()).spawn(_level, BlockPos.containing((double)x, (double)y, (double)z), MobSpawnType.MOB_SUMMONED);
                        if (entityToSpawn != null) {
                            entityToSpawn.setDeltaMovement(0.0, 0.0, 0.0);
                        }
                    }
                });
            }
        }
    }
}

