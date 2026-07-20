package nothing.its.real.procedures;

import javax.annotation.Nullable;
import net.minecraft.core.BlockPos;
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
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.event.entity.living.LivingEvent;
import net.neoforged.bus.api.Event;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.event.tick.EntityTickEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import nothing.its.real.Ashes1ashesMod;
import nothing.its.real.configuration.ConfiguracionConfiguration;
import nothing.its.real.entity.NEntity;

@EventBusSubscriber(modid = Ashes1ashesMod.MODID)
public class SpawnNEstructuraProcedure {
    @SubscribeEvent
    public static void onEntityTick(EntityTickEvent.Post event) {
        SpawnNEstructuraProcedure.execute((Event)event, (LevelAccessor)event.getEntity().level(), event.getEntity().getX(), event.getEntity().getY(), event.getEntity().getZ(), (Entity)event.getEntity());
    }

    public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
        SpawnNEstructuraProcedure.execute(null, world, x, y, z, entity);
    }

    private static void execute(@Nullable Event event, LevelAccessor world, double x, double y, double z, Entity entity) {
        if (entity == null) {
            return;
        }
        if (((Boolean)ConfiguracionConfiguration.SPAWNNESTRUCTURATEST.get()).booleanValue() && entity instanceof NEntity && !world.getEntitiesOfClass(Player.class, AABB.ofSize((Vec3)new Vec3(x, y, z), (double)1000.0, (double)1000.0, (double)1000.0), e -> true).isEmpty() && Mth.nextInt((RandomSource)RandomSource.create(), (int)1, (int)((int)((Double)ConfiguracionConfiguration.PROBABILIDADMAXESTRUCTURA.get()).doubleValue())) == 1) {
            Ashes1ashesMod.queueServerWork(50, () -> {
                ServerLevel _serverworld;
                StructureTemplate template;
                if (world instanceof ServerLevel && (template = (_serverworld = (ServerLevel)world).getStructureManager().getOrCreate(ResourceLocation.fromNamespaceAndPath("ashes1ashes", "cruznormal"))) != null) {
                    template.placeInWorld((ServerLevelAccessor)_serverworld, BlockPos.containing((double)x, (double)(y + 10.0), (double)z), BlockPos.containing((double)x, (double)(y + 10.0), (double)z), new StructurePlaceSettings().setRotation(Rotation.NONE).setMirror(Mirror.NONE).setIgnoreEntities(false), _serverworld.random, 3);
                }
            });
        }
    }
}

