/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.commands.CommandSource
 *  net.minecraft.commands.CommandSourceStack
 *  net.minecraft.core.BlockPos
 *  net.minecraft.network.chat.Component
 *  net.minecraft.resources.ResourceLocation
 *  net.minecraft.server.level.ServerLevel
 *  net.minecraft.util.Mth
 *  net.minecraft.util.RandomSource
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.entity.player.Player
 *  net.minecraft.world.level.LevelAccessor
 *  net.minecraft.world.level.ServerLevelAccessor
 *  net.minecraft.world.level.block.Mirror
 *  net.minecraft.world.level.block.Rotation
 *  net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings
 *  net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.Vec2
 *  net.minecraft.world.phys.Vec3
 *  net.minecraftforge.event.entity.living.LivingEvent$LivingTickEvent
 *  net.minecraftforge.eventbus.api.Event
 *  net.minecraftforge.eventbus.api.SubscribeEvent
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 */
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
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import nothing.its.real.Ashes1ashesMod;
import nothing.its.real.configuration.ConfiguracionConfiguration;
import nothing.its.real.entity.BalloonEntity;
import nothing.its.real.entity.JarEntity;

@Mod.EventBusSubscriber
public class ExplotarGloboProcedure {
    @SubscribeEvent
    public static void onEntityTick(LivingEvent.LivingTickEvent event) {
        ExplotarGloboProcedure.execute((Event)event, (LevelAccessor)event.getEntity().m_9236_(), event.getEntity().m_20185_(), event.getEntity().m_20186_(), event.getEntity().m_20189_(), (Entity)event.getEntity());
    }

    public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
        ExplotarGloboProcedure.execute(null, world, x, y, z, entity);
    }

    private static void execute(@Nullable Event event, LevelAccessor world, double x, double y, double z, Entity entity) {
        if (entity == null) {
            return;
        }
        if (entity instanceof BalloonEntity && !world.m_6443_(Player.class, AABB.m_165882_((Vec3)new Vec3(x, y, z), (double)3.0, (double)3.0, (double)3.0), e -> true).isEmpty() && Mth.m_216271_((RandomSource)RandomSource.m_216327_(), (int)1, (int)((int)((Double)ConfiguracionConfiguration.EXPLODEBALLOONPROBABILITY.get()).doubleValue())) == 1) {
            if (!entity.m_9236_().m_5776_()) {
                entity.m_146870_();
            }
            if (world instanceof ServerLevel) {
                ServerLevel _level = (ServerLevel)world;
                _level.m_7654_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, new Vec3(x, y, z), Vec2.f_82462_, _level, 4, "", (Component)Component.m_237113_((String)""), _level.m_7654_(), null).m_81324_(), "playsound ashes1ashes:balloon record @a");
            }
            Ashes1ashesMod.queueServerWork(200, () -> {
                if (Mth.m_216271_((RandomSource)RandomSource.m_216327_(), (int)1, (int)((int)((Double)ConfiguracionConfiguration.BALLOONSTRUCTUREPROBABILITY.get()).doubleValue())) == 1) {
                    ServerLevel _serverworld;
                    StructureTemplate template;
                    ServerLevel _level;
                    if (Mth.m_216271_((RandomSource)RandomSource.m_216327_(), (int)1, (int)((int)((Double)ConfiguracionConfiguration.CRUZ000PROBABILITY.get()).doubleValue())) == 1) {
                        if (world instanceof ServerLevel) {
                            _level = (ServerLevel)world;
                            _level.m_7654_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, new Vec3(x, y, z), Vec2.f_82462_, _level, 4, "", (Component)Component.m_237113_((String)""), _level.m_7654_(), null).m_81324_(), "time set night");
                        }
                        if (world instanceof ServerLevel) {
                            _level = (ServerLevel)world;
                            _level.m_7654_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, new Vec3(x, y, z), Vec2.f_82462_, _level, 4, "", (Component)Component.m_237113_((String)""), _level.m_7654_(), null).m_81324_(), "weather thunder");
                        }
                        if (world.m_6443_(BalloonEntity.class, AABB.m_165882_((Vec3)new Vec3(x, y, z), (double)3.0, (double)3.0, (double)3.0), e -> true).isEmpty() && world.m_6443_(JarEntity.class, AABB.m_165882_((Vec3)new Vec3(x, y, z), (double)1000.0, (double)1000.0, (double)1000.0), e -> true).isEmpty() && world instanceof ServerLevel && (template = (_serverworld = (ServerLevel)world).m_215082_().m_230359_(new ResourceLocation("ashes1ashes", "cruz000"))) != null) {
                            template.m_230328_((ServerLevelAccessor)_serverworld, BlockPos.m_274561_((double)x, (double)y, (double)z), BlockPos.m_274561_((double)x, (double)y, (double)z), new StructurePlaceSettings().m_74379_(Rotation.NONE).m_74377_(Mirror.NONE).m_74392_(false), _serverworld.f_46441_, 3);
                        }
                    }
                    if (Mth.m_216271_((RandomSource)RandomSource.m_216327_(), (int)1, (int)((int)((Double)ConfiguracionConfiguration.NORMALCRUZPROBABILITY.get()).doubleValue())) == 1) {
                        if (world instanceof ServerLevel) {
                            _level = (ServerLevel)world;
                            _level.m_7654_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, new Vec3(x, y, z), Vec2.f_82462_, _level, 4, "", (Component)Component.m_237113_((String)""), _level.m_7654_(), null).m_81324_(), "time set night");
                        }
                        if (world instanceof ServerLevel) {
                            _level = (ServerLevel)world;
                            _level.m_7654_().m_129892_().m_230957_(new CommandSourceStack(CommandSource.f_80164_, new Vec3(x, y, z), Vec2.f_82462_, _level, 4, "", (Component)Component.m_237113_((String)""), _level.m_7654_(), null).m_81324_(), "weather thunder");
                        }
                        if (world.m_6443_(BalloonEntity.class, AABB.m_165882_((Vec3)new Vec3(x, y, z), (double)3.0, (double)3.0, (double)3.0), e -> true).isEmpty() && world instanceof ServerLevel && (template = (_serverworld = (ServerLevel)world).m_215082_().m_230359_(new ResourceLocation("ashes1ashes", "cruznormal"))) != null) {
                            template.m_230328_((ServerLevelAccessor)_serverworld, BlockPos.m_274561_((double)x, (double)y, (double)z), BlockPos.m_274561_((double)x, (double)y, (double)z), new StructurePlaceSettings().m_74379_(Rotation.NONE).m_74377_(Mirror.NONE).m_74392_(false), _serverworld.f_46441_, 3);
                        }
                    }
                }
            });
        }
    }
}

