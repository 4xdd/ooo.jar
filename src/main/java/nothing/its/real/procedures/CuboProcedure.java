package nothing.its.real.procedures;

import net.minecraft.core.registries.BuiltInRegistries;

import javax.annotation.Nullable;
import net.minecraft.commands.CommandSource;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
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
import nothing.its.real.entity.JarCube2Entity;
import nothing.its.real.entity.JarCubeCloseEntity;
import nothing.its.real.entity.JarCuboEntity;
import nothing.its.real.entity.VillagrrEntity;

@EventBusSubscriber(modid = Ashes1ashesMod.MODID)
public class CuboProcedure {
    @SubscribeEvent
    public static void onEntityTick(EntityTickEvent.Post event) {
        CuboProcedure.execute((Event)event, (LevelAccessor)event.getEntity().level(), event.getEntity().getX(), event.getEntity().getY(), event.getEntity().getZ(), (Entity)event.getEntity());
    }

    public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
        CuboProcedure.execute(null, world, x, y, z, entity);
    }

    private static void execute(@Nullable Event event, LevelAccessor world, double x, double y, double z, Entity entity) {
        if (entity == null) {
            return;
        }
        double ElegirJar = 0.0;
        if (((Boolean)ConfiguracionConfiguration.ACTIVARVIDRIO.get()).booleanValue()) {
            if (entity instanceof JarCube2Entity && !world.getEntitiesOfClass(Player.class, AABB.ofSize((Vec3)new Vec3(x, y, z), (double)1000.0, (double)1000.0, (double)1000.0), e -> true).isEmpty()) {
                Ashes1ashesMod.queueServerWork(20, () -> {
                    if (world instanceof ServerLevel _level) {
                        _level.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, 4, "", (Component)Component.literal(""), _level.getServer(), null).withSuppressedOutput(), "execute as @a at @s run fill ~-1 ~ ~-1 ~1 ~2 ~1 minecraft:glass");
                    }
                    if (world instanceof ServerLevel _level) {
                        _level.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, 4, "", (Component)Component.literal(""), _level.getServer(), null).withSuppressedOutput(), "effect give @p minecraft:slowness 99999 255 true");
                    }
                    if (world instanceof ServerLevel _level) {
                        _level.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, 4, "", (Component)Component.literal(""), _level.getServer(), null).withSuppressedOutput(), "execute as @p at @p run tp @s ^ ^ ^ facing entity @e[type=ashes1ashes:jar_cube_2,limit=1,sort=nearest] feet");
                    }
                    if (Mth.nextInt((RandomSource)RandomSource.create(), (int)1, (int)3) == 1 && world instanceof Level) {
                        Level _level = (Level)world;
                        if (!_level.isClientSide()) {
                            _level.playSound(null, BlockPos.containing((double)x, (double)y, (double)z), (SoundEvent)BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("ashes1ashes:bitcrushjar1part")), SoundSource.NEUTRAL, 1.0f, 1.0f);
                        } else {
                            _level.playLocalSound(x, y, z, (SoundEvent)BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("ashes1ashes:bitcrushjar1part")), SoundSource.NEUTRAL, 1.0f, 1.0f, false);
                        }
                    }
                    if (Mth.nextInt((RandomSource)RandomSource.create(), (int)1, (int)3) == 1 && world instanceof Level) {
                        Level _level = (Level)world;
                        if (!_level.isClientSide()) {
                            _level.playSound(null, BlockPos.containing((double)x, (double)y, (double)z), (SoundEvent)BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("ashes1ashes:bitcrush1de2")), SoundSource.NEUTRAL, 1.0f, 1.0f);
                        } else {
                            _level.playLocalSound(x, y, z, (SoundEvent)BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("ashes1ashes:bitcrush1de2")), SoundSource.NEUTRAL, 1.0f, 1.0f, false);
                        }
                    }
                    if (Mth.nextInt((RandomSource)RandomSource.create(), (int)1, (int)3) == 1 && world instanceof Level) {
                        Level _level = (Level)world;
                        if (!_level.isClientSide()) {
                            _level.playSound(null, BlockPos.containing((double)x, (double)y, (double)z), (SoundEvent)BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("ashes1ashes:bitcrush2de2")), SoundSource.NEUTRAL, 1.0f, 1.0f);
                        } else {
                            _level.playLocalSound(x, y, z, (SoundEvent)BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("ashes1ashes:bitcrush2de2")), SoundSource.NEUTRAL, 1.0f, 1.0f, false);
                        }
                    }
                    if (Mth.nextInt((RandomSource)RandomSource.create(), (int)1, (int)3) == 1 && !world.isClientSide() && world.getServer() != null) {
                        world.getServer().getPlayerList().broadcastSystemMessage((Component)Component.literal("\u00a74\u00a7owhat are you pretending? get out of my world"), false);
                    }
                    if (Mth.nextInt((RandomSource)RandomSource.create(), (int)1, (int)3) == 1 && !world.isClientSide() && world.getServer() != null) {
                        world.getServer().getPlayerList().broadcastSystemMessage((Component)Component.literal("\u00a70\u00a7mthis is my house"), false);
                    }
                    Ashes1ashesMod.queueServerWork(180, () -> {
                        if (world instanceof ServerLevel) {
                            ServerLevel _level = (ServerLevel)world;
                            _level.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, 4, "", (Component)Component.literal(""), _level.getServer(), null).withSuppressedOutput(), "execute as @a at @a run fill ~-4 ~ ~-4 ~4 ~4 ~4 minecraft:air replace minecraft:glass");
                        }
                    });
                });
            }
            if (entity instanceof VillagrrEntity && !world.getEntitiesOfClass(Player.class, AABB.ofSize((Vec3)new Vec3(x, y, z), (double)1000.0, (double)1000.0, (double)1000.0), e -> true).isEmpty()) {
                Ashes1ashesMod.queueServerWork(20, () -> {
                    if (world instanceof ServerLevel _level) {
                        _level.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, 4, "", (Component)Component.literal(""), _level.getServer(), null).withSuppressedOutput(), "execute as @a at @s run fill ~-1 ~ ~-1 ~1 ~2 ~1 minecraft:glass");
                    }
                    if (world instanceof ServerLevel _level) {
                        _level.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, 4, "", (Component)Component.literal(""), _level.getServer(), null).withSuppressedOutput(), "effect give @p minecraft:slowness 99999 255 true");
                    }
                    if (world instanceof ServerLevel _level) {
                        _level.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, 4, "", (Component)Component.literal(""), _level.getServer(), null).withSuppressedOutput(), "execute as @p at @p run tp @s ^ ^ ^ facing entity @e[type=ashes1ashes:villagrr,limit=1,sort=nearest] feet");
                    }
                    Ashes1ashesMod.queueServerWork(180, () -> {
                        if (world instanceof ServerLevel) {
                            ServerLevel _level = (ServerLevel)world;
                            _level.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, 4, "", (Component)Component.literal(""), _level.getServer(), null).withSuppressedOutput(), "execute as @a at @a run fill ~-4 ~ ~-4 ~4 ~4 ~4 minecraft:air replace minecraft:glass");
                        }
                    });
                });
            }
            if (entity instanceof JarCuboEntity && !world.getEntitiesOfClass(Player.class, AABB.ofSize((Vec3)new Vec3(x, y, z), (double)1000.0, (double)1000.0, (double)1000.0), e -> true).isEmpty()) {
                Ashes1ashesMod.queueServerWork(20, () -> {
                    if (world instanceof ServerLevel _level) {
                        _level.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, 4, "", (Component)Component.literal(""), _level.getServer(), null).withSuppressedOutput(), "execute as @a at @s run fill ~-1 ~ ~-1 ~1 ~2 ~1 minecraft:glass");
                    }
                    if (world instanceof ServerLevel _level) {
                        _level.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, 4, "", (Component)Component.literal(""), _level.getServer(), null).withSuppressedOutput(), "effect give @p minecraft:slowness 99999 255 true");
                    }
                    if (world instanceof ServerLevel _level) {
                        _level.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, 4, "", (Component)Component.literal(""), _level.getServer(), null).withSuppressedOutput(), "execute as @p at @p run tp @s ^ ^ ^ facing entity @e[type=ashes1ashes:jar_cubo,limit=1,sort=nearest] feet");
                    }
                    if (world instanceof Level) {
                        Level _level = (Level)world;
                        if (!_level.isClientSide()) {
                            _level.playSound(null, BlockPos.containing((double)x, (double)y, (double)z), (SoundEvent)BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("ashes1ashes:bitcrushjar2part")), SoundSource.NEUTRAL, 1.0f, 1.0f);
                        } else {
                            _level.playLocalSound(x, y, z, (SoundEvent)BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("ashes1ashes:bitcrushjar2part")), SoundSource.NEUTRAL, 1.0f, 1.0f, false);
                        }
                    }
                    Ashes1ashesMod.queueServerWork(180, () -> {
                        if (world instanceof ServerLevel) {
                            ServerLevel _level = (ServerLevel)world;
                            _level.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, 4, "", (Component)Component.literal(""), _level.getServer(), null).withSuppressedOutput(), "execute as @a at @a run fill ~-4 ~ ~-4 ~4 ~4 ~4 minecraft:air replace minecraft:glass");
                        }
                    });
                });
            }
            if (entity instanceof JarCubeCloseEntity && !world.getEntitiesOfClass(Player.class, AABB.ofSize((Vec3)new Vec3(x, y, z), (double)1000.0, (double)1000.0, (double)1000.0), e -> true).isEmpty()) {
                Ashes1ashesMod.queueServerWork(20, () -> {
                    if (world instanceof ServerLevel _level) {
                        _level.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, 4, "", (Component)Component.literal(""), _level.getServer(), null).withSuppressedOutput(), "execute as @a at @s run fill ~-1 ~ ~-1 ~1 ~2 ~1 minecraft:glass");
                    }
                    if (world instanceof ServerLevel _level) {
                        _level.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, 4, "", (Component)Component.literal(""), _level.getServer(), null).withSuppressedOutput(), "effect give @p minecraft:slowness 99999 255 true");
                    }
                    if (world instanceof ServerLevel _level) {
                        _level.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, 4, "", (Component)Component.literal(""), _level.getServer(), null).withSuppressedOutput(), "execute as @p at @p run tp @s ^ ^ ^ facing entity @e[type=ashes1ashes:jar_cube_close,limit=1,sort=nearest] feet");
                    }
                    if (world instanceof Level) {
                        Level _level = (Level)world;
                        if (!_level.isClientSide()) {
                            _level.playSound(null, BlockPos.containing((double)x, (double)y, (double)z), (SoundEvent)BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("ashes1ashes:bitcrushjar1part")), SoundSource.NEUTRAL, 1.0f, 1.0f);
                        } else {
                            _level.playLocalSound(x, y, z, (SoundEvent)BuiltInRegistries.SOUND_EVENT.get(ResourceLocation.parse("ashes1ashes:bitcrushjar1part")), SoundSource.NEUTRAL, 1.0f, 1.0f, false);
                        }
                    }
                    Ashes1ashesMod.queueServerWork(180, () -> {
                        if (world instanceof ServerLevel) {
                            ServerLevel _level = (ServerLevel)world;
                            _level.getServer().getCommands().performPrefixedCommand(new CommandSourceStack(CommandSource.NULL, new Vec3(x, y, z), Vec2.ZERO, _level, 4, "", (Component)Component.literal(""), _level.getServer(), null).withSuppressedOutput(), "execute as @a at @a run fill ~-4 ~ ~-4 ~4 ~4 ~4 minecraft:air replace minecraft:glass");
                        }
                    });
                });
            }
        }
    }
}

