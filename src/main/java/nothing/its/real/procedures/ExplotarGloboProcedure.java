package nothing.its.real.procedures;

import javax.annotation.Nullable;
import net.minecraft.commands.CommandSource;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.block.Mirror;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec2;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.event.entity.living.LivingEvent;
import net.neoforged.bus.api.Event;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.tick.EntityTickEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import nothing.its.real.Ashes1ashesMod;
import nothing.its.real.configuration.ConfiguracionConfiguration;
import nothing.its.real.entity.BalloonEntity;
import nothing.its.real.entity.JarEntity;

@EventBusSubscriber(modid = Ashes1ashesMod.MODID)
public class ExplotarGloboProcedure {
    @SubscribeEvent
    public static void onEntityTick(EntityTickEvent.Post event) {
        ExplotarGloboProcedure.execute((Event)event, (LevelAccessor)event.getEntity().level(), event.getEntity().getX(), event.getEntity().getY(), event.getEntity().getZ(), (Entity)event.getEntity());
    }

    public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
        ExplotarGloboProcedure.execute(null, world, x, y, z, entity);
    }

    private static void execute(@Nullable Event event, LevelAccessor world, double x, double y, double z, Entity entity) {
        if (entity == null) {
            return;
        }
        if (entity instanceof BalloonEntity && !world.getEntitiesOfClass(Player.class, AABB.ofSize((Vec3)new Vec3(x, y, z), (double)3.0, (double)3.0, (double)3.0), e -> true).isEmpty() && Mth.nextInt((RandomSource)RandomSource.create(), (int)1, (int)((int)((Double)ConfiguracionConfiguration.EXPLODEBALLOONPROBABILITY.get()).doubleValue())) == 1) {
            if (!entity.level().isClientSide()) {
                entity.discard();
            }
            if (world instanceof ServerLevel) {
                ServerLevel _level = (ServerLevel)world;
                _level.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, 4, "", (Component)Component.literal(""), _level.getServer(), null).withSuppressedOutput(), "playsound ashes1ashes:balloon record @a");
            }
            Ashes1ashesMod.queueServerWork(200, () -> {
                if (Mth.nextInt((RandomSource)RandomSource.create(), (int)1, (int)((int)((Double)ConfiguracionConfiguration.BALLOONSTRUCTUREPROBABILITY.get()).doubleValue())) == 1) {
                    ServerLevel _serverworld;
                    StructureTemplate template;
                    ServerLevel _level;
                    if (Mth.nextInt((RandomSource)RandomSource.create(), (int)1, (int)((int)((Double)ConfiguracionConfiguration.CRUZ000PROBABILITY.get()).doubleValue())) == 1) {
                        if (world instanceof ServerLevel) {
                            _level = (ServerLevel)world;
                            _level.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, 4, "", (Component)Component.literal(""), _level.getServer(), null).withSuppressedOutput(), "time set night");
                        }
                        if (world instanceof ServerLevel) {
                            _level = (ServerLevel)world;
                            _level.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, 4, "", (Component)Component.literal(""), _level.getServer(), null).withSuppressedOutput(), "weather thunder");
                        }
                        if (world.getEntitiesOfClass(BalloonEntity.class, AABB.ofSize((Vec3)new Vec3(x, y, z), (double)3.0, (double)3.0, (double)3.0), e -> true).isEmpty() && world.getEntitiesOfClass(JarEntity.class, AABB.ofSize((Vec3)new Vec3(x, y, z), (double)1000.0, (double)1000.0, (double)1000.0), e -> true).isEmpty() && world instanceof ServerLevel && (template = (_serverworld = (ServerLevel)world).getStructureManager().getOrCreate(ResourceLocation.fromNamespaceAndPath("ashes1ashes", "cruz000"))) != null) {
                            template.placeInWorld((ServerLevelAccessor)_serverworld, BlockPos.containing((double)x, (double)y, (double)z), BlockPos.containing((double)x, (double)y, (double)z), new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
                        }
                    }
                    if (Mth.nextInt((RandomSource)RandomSource.create(), (int)1, (int)((int)((Double)ConfiguracionConfiguration.NORMALCRUZPROBABILITY.get()).doubleValue())) == 1) {
                        if (world instanceof ServerLevel) {
                            _level = (ServerLevel)world;
                            _level.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, 4, "", (Component)Component.literal(""), _level.getServer(), null).withSuppressedOutput(), "time set night");
                        }
                        if (world instanceof ServerLevel) {
                            _level = (ServerLevel)world;
                            _level.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, 4, "", (Component)Component.literal(""), _level.getServer(), null).withSuppressedOutput(), "weather thunder");
                        }
                        if (world.getEntitiesOfClass(BalloonEntity.class, AABB.ofSize((Vec3)new Vec3(x, y, z), (double)3.0, (double)3.0, (double)3.0), e -> true).isEmpty() && world instanceof ServerLevel && (template = (_serverworld = (ServerLevel)world).getStructureManager().getOrCreate(ResourceLocation.fromNamespaceAndPath("ashes1ashes", "cruznormal"))) != null) {
                            template.placeInWorld((ServerLevelAccessor)_serverworld, BlockPos.containing((double)x, (double)y, (double)z), BlockPos.containing((double)x, (double)y, (double)z), new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
                        }
                    }
                }
            });
        }
    }
}

