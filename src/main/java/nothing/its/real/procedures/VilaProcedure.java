package nothing.its.real.procedures;

import nothing.its.real.Ashes1ashesMod;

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
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.event.tick.ServerTickEvent;
import net.neoforged.bus.api.Event;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.tick.PlayerTickEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import nothing.its.real.configuration.ConfiguracionConfiguration;
import nothing.its.real.entity.VEntity;
import nothing.its.real.init.Ashes1ashesModEntities;
import nothing.its.real.network.Ashes1ashesModVariables;

@EventBusSubscriber(modid = Ashes1ashesMod.MODID)
public class VilaProcedure {
    @SubscribeEvent
    public static void onPlayerTick(PlayerTickEvent.Post event) {
        if (!OverworldTickGuard.isOverworldServerPlayerTick(event)) {
            return;
        }
        VilaProcedure.execute((Event)event, (LevelAccessor)event.getEntity().level(), event.getEntity().getX(), event.getEntity().getY(), event.getEntity().getZ());
    }

    public static void execute(LevelAccessor world, double x, double y, double z) {
        VilaProcedure.execute(null, world, x, y, z);
    }

    private static void execute(@Nullable Event event, LevelAccessor world, double x, double y, double z) {
        if (Ashes1ashesModVariables.MapVariables.get((LevelAccessor)world).tiempoSpawn == 0.0 && world.getEntitiesOfClass(VEntity.class, AABB.ofSize((Vec3)new Vec3(x, y, z), (double)4000.0, (double)4000.0, (double)4000.0), e -> true).isEmpty() && world.canSeeSkyFromBelowWater(BlockPos.containing((double)x, (double)y, (double)z)) && Mth.nextInt((RandomSource)RandomSource.create(), (int)((int)((Double)ConfiguracionConfiguration.VILLAGERSVOLADORESMIN.get()).doubleValue()), (int)((int)((Double)ConfiguracionConfiguration.VILLAGERSVOLADORESMAX.get()).doubleValue())) == 1) {
            ServerLevel _level;
            if (world instanceof ServerLevel) {
                _level = (ServerLevel)world;
                Entity entityToSpawn = ((EntityType)Ashes1ashesModEntities.V.get()).spawn(_level, BlockPos.containing((double)x, (double)(y + (double)Mth.nextInt((RandomSource)RandomSource.create(), (int)110, (int)160)), (double)z), MobSpawnType.MOB_SUMMONED);
                if (entityToSpawn != null) {
                    entityToSpawn.setDeltaMovement(0.0, 0.0, 0.0);
                }
            }
            if (world instanceof ServerLevel) {
                _level = (ServerLevel)world;
                _level.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, 4, "", (Component)Component.literal(""), _level.getServer(), null).withSuppressedOutput(), "playsound ashes1ashes:cave-sound-4 ambient @a");
            }
        }
    }
}

