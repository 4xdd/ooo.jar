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
import nothing.its.real.entity.Sonido1Entity;
import nothing.its.real.entity.Sonido2Entity;
import nothing.its.real.entity.Sonido3Entity;
import nothing.its.real.entity.Sonido4Entity;
import nothing.its.real.entity.Sonido5Entity;
import nothing.its.real.init.Ashes1ashesModEntities;

@EventBusSubscriber(modid = Ashes1ashesMod.MODID)
public class SonidosInvisiblesProcedure {
    @SubscribeEvent
    public static void onPlayerTick(PlayerTickEvent.Post event) {
        if (!OverworldTickGuard.isOverworldServerPlayerTick(event)) {
            return;
        }
        SonidosInvisiblesProcedure.execute((Event)event, (LevelAccessor)event.getEntity().level(), event.getEntity().getX(), event.getEntity().getY(), event.getEntity().getZ(), (Entity)event.getEntity());
    }

    public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
        SonidosInvisiblesProcedure.execute(null, world, x, y, z, entity);
    }

    private static void execute(@Nullable Event event, LevelAccessor world, double x, double y, double z, Entity entity) {
        if (entity == null) {
            return;
        }
        if (((Boolean)ConfiguracionConfiguration.ACTIVATEDESPAWNSOUNDS.get()).booleanValue()) {
            Entity entityToSpawn;
            ServerLevel _level;
            if (!world.getEntitiesOfClass(Sonido1Entity.class, AABB.ofSize((Vec3)new Vec3(x, y, z), (double)45.0, (double)45.0, (double)45.0), e -> true).isEmpty() && Mth.nextInt((RandomSource)RandomSource.create(), (int)1, (int)2) == 1) {
                if (entity.getPersistentData().getDouble("audio") == 0.0) {
                    entity.getPersistentData().putDouble("audio", 1200.0);
                } else {
                    entity.getPersistentData().putDouble("audio", entity.getPersistentData().getDouble("audio") - 1.0);
                }
                if (entity.getPersistentData().getDouble("audio") == 0.0) {
                    if (world instanceof ServerLevel) {
                        _level = (ServerLevel)world;
                        entityToSpawn = ((EntityType)Ashes1ashesModEntities.NO_FACE_V.get()).spawn(_level, BlockPos.containing((double)x, (double)y, (double)z), MobSpawnType.MOB_SUMMONED);
                        if (entityToSpawn != null) {
                            entityToSpawn.setDeltaMovement(0.0, 0.0, 0.0);
                        }
                    }
                    if (world instanceof ServerLevel) {
                        _level = (ServerLevel)world;
                        _level.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, 4, "", (Component)Component.literal(""), _level.getServer(), null).withSuppressedOutput(), "playsound ashes1ashes:cuevas hostile @a");
                    }
                }
            }
            if (!world.getEntitiesOfClass(Sonido2Entity.class, AABB.ofSize((Vec3)new Vec3(x, y, z), (double)45.0, (double)45.0, (double)45.0), e -> true).isEmpty() && Mth.nextInt((RandomSource)RandomSource.create(), (int)1, (int)2) == 1) {
                if (entity.getPersistentData().getDouble("audio2") == 0.0) {
                    entity.getPersistentData().putDouble("audio2", 1200.0);
                } else {
                    entity.getPersistentData().putDouble("audio2", entity.getPersistentData().getDouble("audio2") - 1.0);
                }
                if (entity.getPersistentData().getDouble("audio2") == 0.0) {
                    if (world instanceof ServerLevel) {
                        _level = (ServerLevel)world;
                        entityToSpawn = ((EntityType)Ashes1ashesModEntities.NO_FACE_V.get()).spawn(_level, BlockPos.containing((double)x, (double)y, (double)z), MobSpawnType.MOB_SUMMONED);
                        if (entityToSpawn != null) {
                            entityToSpawn.setDeltaMovement(0.0, 0.0, 0.0);
                        }
                    }
                    if (world instanceof ServerLevel) {
                        _level = (ServerLevel)world;
                        _level.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, 4, "", (Component)Component.literal(""), _level.getServer(), null).withSuppressedOutput(), "playsound ashes1ashes:cave12 hostile @a");
                    }
                }
            }
            if (!world.getEntitiesOfClass(Sonido3Entity.class, AABB.ofSize((Vec3)new Vec3(x, y, z), (double)45.0, (double)45.0, (double)45.0), e -> true).isEmpty() && Mth.nextInt((RandomSource)RandomSource.create(), (int)1, (int)2) == 1) {
                if (entity.getPersistentData().getDouble("audio3") == 0.0) {
                    entity.getPersistentData().putDouble("audio3", 1200.0);
                } else {
                    entity.getPersistentData().putDouble("audio3", entity.getPersistentData().getDouble("audio3") - 1.0);
                }
                if (entity.getPersistentData().getDouble("audio3") == 0.0) {
                    if (world instanceof ServerLevel) {
                        _level = (ServerLevel)world;
                        entityToSpawn = ((EntityType)Ashes1ashesModEntities.NO_FACE_V.get()).spawn(_level, BlockPos.containing((double)x, (double)y, (double)z), MobSpawnType.MOB_SUMMONED);
                        if (entityToSpawn != null) {
                            entityToSpawn.setDeltaMovement(0.0, 0.0, 0.0);
                        }
                    }
                    if (world instanceof ServerLevel) {
                        _level = (ServerLevel)world;
                        _level.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, 4, "", (Component)Component.literal(""), _level.getServer(), null).withSuppressedOutput(), "playsound ashes1ashes:cave11 hostile @a");
                    }
                }
            }
            if (!world.getEntitiesOfClass(Sonido4Entity.class, AABB.ofSize((Vec3)new Vec3(x, y, z), (double)45.0, (double)45.0, (double)45.0), e -> true).isEmpty() && Mth.nextInt((RandomSource)RandomSource.create(), (int)1, (int)2) == 1) {
                if (entity.getPersistentData().getDouble("audio4") == 0.0) {
                    entity.getPersistentData().putDouble("audio4", 1200.0);
                } else {
                    entity.getPersistentData().putDouble("audio4", entity.getPersistentData().getDouble("audio4") - 1.0);
                }
                if (entity.getPersistentData().getDouble("audio4") == 0.0) {
                    if (world instanceof ServerLevel) {
                        _level = (ServerLevel)world;
                        entityToSpawn = ((EntityType)Ashes1ashesModEntities.NO_FACE_V.get()).spawn(_level, BlockPos.containing((double)x, (double)y, (double)z), MobSpawnType.MOB_SUMMONED);
                        if (entityToSpawn != null) {
                            entityToSpawn.setDeltaMovement(0.0, 0.0, 0.0);
                        }
                    }
                    if (world instanceof ServerLevel) {
                        _level = (ServerLevel)world;
                        _level.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, 4, "", (Component)Component.literal(""), _level.getServer(), null).withSuppressedOutput(), "playsound ashes1ashes:disc13 ambient @a");
                    }
                }
            }
            if (!world.getEntitiesOfClass(Sonido5Entity.class, AABB.ofSize((Vec3)new Vec3(x, y, z), (double)45.0, (double)45.0, (double)45.0), e -> true).isEmpty() && Mth.nextInt((RandomSource)RandomSource.create(), (int)1, (int)2) == 1) {
                if (entity.getPersistentData().getDouble("audio5") == 0.0) {
                    entity.getPersistentData().putDouble("audio5", 1200.0);
                } else {
                    entity.getPersistentData().putDouble("audio5", entity.getPersistentData().getDouble("audio5") - 1.0);
                }
                if (entity.getPersistentData().getDouble("audio5") == 0.0) {
                    if (world instanceof ServerLevel) {
                        _level = (ServerLevel)world;
                        entityToSpawn = ((EntityType)Ashes1ashesModEntities.NO_FACE_V.get()).spawn(_level, BlockPos.containing((double)x, (double)y, (double)z), MobSpawnType.MOB_SUMMONED);
                        if (entityToSpawn != null) {
                            entityToSpawn.setDeltaMovement(0.0, 0.0, 0.0);
                        }
                    }
                    if (world instanceof ServerLevel) {
                        _level = (ServerLevel)world;
                        _level.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, 4, "", (Component)Component.literal(""), _level.getServer(), null).withSuppressedOutput(), "playsound ashes1ashes:cave8sound hostile @a");
                    }
                }
            }
        }
    }
}

