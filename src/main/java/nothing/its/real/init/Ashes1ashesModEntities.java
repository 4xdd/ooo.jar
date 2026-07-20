package nothing.its.real.init;

import nothing.its.real.Ashes1ashesMod;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.registries.DeferredRegister;

import nothing.its.real.entity.AldeanoMladitoEntity;
import nothing.its.real.entity.BalloonEntity;
import nothing.its.real.entity.ChickenEntity;
import nothing.its.real.entity.CowEntity;
import nothing.its.real.entity.HijitusEntity;
import nothing.its.real.entity.InvisibleCasaEntity;
import nothing.its.real.entity.InvisibleCruzEntity;
import nothing.its.real.entity.InvisibleEntity;
import nothing.its.real.entity.JarCube2Entity;
import nothing.its.real.entity.JarCubeCloseEntity;
import nothing.its.real.entity.JarCuboEntity;
import nothing.its.real.entity.JarEntity;
import nothing.its.real.entity.JarHostileEntity;
import nothing.its.real.entity.Maze1Entity;
import nothing.its.real.entity.Maze2Entity;
import nothing.its.real.entity.MazeEntity;
import nothing.its.real.entity.MazeInvisible2Entity;
import nothing.its.real.entity.NEntity;
import nothing.its.real.entity.NoFaceVEntity;
import nothing.its.real.entity.Sonido1Entity;
import nothing.its.real.entity.Sonido2Entity;
import nothing.its.real.entity.Sonido3Entity;
import nothing.its.real.entity.Sonido4Entity;
import nothing.its.real.entity.Sonido5Entity;
import nothing.its.real.entity.Spawn1Entity;
import nothing.its.real.entity.Spawn2Entity;
import nothing.its.real.entity.Spawn3Entity;
import nothing.its.real.entity.SquidEntity;
import nothing.its.real.entity.VEntity;
import nothing.its.real.entity.VillagerEntity;
import nothing.its.real.entity.VillagrrEntity;
@EventBusSubscriber(modid = Ashes1ashesMod.MODID, bus = EventBusSubscriber.Bus.MOD)
public class Ashes1ashesModEntities {
    public static final DeferredRegister<EntityType<?>> REGISTRY = DeferredRegister.create(Registries.ENTITY_TYPE, "ashes1ashes");
    public static final DeferredHolder<EntityType<CowEntity>, EntityType<CowEntity>> COW = Ashes1ashesModEntities.register("cow", EntityType.Builder.of(CowEntity::new, (MobCategory)MobCategory.MONSTER).setTrackingRange(64).setUpdateInterval(3).sized(0.9f, 1.4f));
    public static final DeferredHolder<EntityType<VillagerEntity>, EntityType<VillagerEntity>> VILLAGER = Ashes1ashesModEntities.register("villager", EntityType.Builder.of(VillagerEntity::new, (MobCategory)MobCategory.MONSTER).setTrackingRange(64).setUpdateInterval(3).fireImmune().sized(2.0f, 0.1f));
    public static final DeferredHolder<EntityType<ChickenEntity>, EntityType<ChickenEntity>> CHICKEN = Ashes1ashesModEntities.register("chicken", EntityType.Builder.of(ChickenEntity::new, (MobCategory)MobCategory.MONSTER).setTrackingRange(64).setUpdateInterval(3).sized(0.4f, 0.7f));
    public static final DeferredHolder<EntityType<NEntity>, EntityType<NEntity>> N = Ashes1ashesModEntities.register("n", EntityType.Builder.of(NEntity::new, (MobCategory)MobCategory.MONSTER).setTrackingRange(64).setUpdateInterval(3).fireImmune().sized(1.2f, 1.8f));
    public static final DeferredHolder<EntityType<SquidEntity>, EntityType<SquidEntity>> SQUID = Ashes1ashesModEntities.register("squid", EntityType.Builder.of(SquidEntity::new, (MobCategory)MobCategory.MONSTER).setTrackingRange(64).setUpdateInterval(3).fireImmune().sized(4.0f, 0.1f));
    public static final DeferredHolder<EntityType<VEntity>, EntityType<VEntity>> V = Ashes1ashesModEntities.register("v", EntityType.Builder.of(VEntity::new, (MobCategory)MobCategory.MONSTER).setTrackingRange(64).setUpdateInterval(3).fireImmune().sized(4.0f, 0.1f));
    public static final DeferredHolder<EntityType<VillagrrEntity>, EntityType<VillagrrEntity>> VILLAGRR = Ashes1ashesModEntities.register("villagrr", EntityType.Builder.of(VillagrrEntity::new, (MobCategory)MobCategory.MONSTER).setTrackingRange(1000).setUpdateInterval(3).fireImmune().sized(2.0f, 0.1f));
    public static final DeferredHolder<EntityType<InvisibleEntity>, EntityType<InvisibleEntity>> INVISIBLE = Ashes1ashesModEntities.register("invisible", EntityType.Builder.of(InvisibleEntity::new, (MobCategory)MobCategory.MONSTER).setTrackingRange(1000).setUpdateInterval(3).fireImmune().sized(0.0f, 0.001f));
    public static final DeferredHolder<EntityType<Sonido1Entity>, EntityType<Sonido1Entity>> SONIDO_1 = Ashes1ashesModEntities.register("sonido_1", EntityType.Builder.of(Sonido1Entity::new, (MobCategory)MobCategory.MONSTER).setTrackingRange(1000).setUpdateInterval(3).fireImmune().sized(0.0f, 0.0f));
    public static final DeferredHolder<EntityType<Sonido2Entity>, EntityType<Sonido2Entity>> SONIDO_2 = Ashes1ashesModEntities.register("sonido_2", EntityType.Builder.of(Sonido2Entity::new, (MobCategory)MobCategory.MONSTER).setTrackingRange(1000).setUpdateInterval(3).fireImmune().sized(0.0f, 0.0f));
    public static final DeferredHolder<EntityType<Sonido3Entity>, EntityType<Sonido3Entity>> SONIDO_3 = Ashes1ashesModEntities.register("sonido_3", EntityType.Builder.of(Sonido3Entity::new, (MobCategory)MobCategory.MONSTER).setTrackingRange(1000).setUpdateInterval(3).fireImmune().sized(0.0f, 0.0f));
    public static final DeferredHolder<EntityType<Sonido4Entity>, EntityType<Sonido4Entity>> SONIDO_4 = Ashes1ashesModEntities.register("sonido_4", EntityType.Builder.of(Sonido4Entity::new, (MobCategory)MobCategory.MONSTER).setTrackingRange(1000).setUpdateInterval(3).fireImmune().sized(0.0f, 0.0f));
    public static final DeferredHolder<EntityType<Sonido5Entity>, EntityType<Sonido5Entity>> SONIDO_5 = Ashes1ashesModEntities.register("sonido_5", EntityType.Builder.of(Sonido5Entity::new, (MobCategory)MobCategory.MONSTER).setTrackingRange(1000).setUpdateInterval(3).fireImmune().sized(0.0f, 0.0f));
    public static final DeferredHolder<EntityType<JarEntity>, EntityType<JarEntity>> JAR = Ashes1ashesModEntities.register("jar", EntityType.Builder.of(JarEntity::new, (MobCategory)MobCategory.MONSTER).setTrackingRange(1000).setUpdateInterval(3).fireImmune().sized(0.6f, 1.8f));
    public static final DeferredHolder<EntityType<BalloonEntity>, EntityType<BalloonEntity>> BALLOON = Ashes1ashesModEntities.register("balloon", EntityType.Builder.of(BalloonEntity::new, (MobCategory)MobCategory.MONSTER).setTrackingRange(2000).setUpdateInterval(3).fireImmune().sized(0.6f, 2.0f));
    public static final DeferredHolder<EntityType<InvisibleCruzEntity>, EntityType<InvisibleCruzEntity>> INVISIBLE_CRUZ = Ashes1ashesModEntities.register("invisible_cruz", EntityType.Builder.of(InvisibleCruzEntity::new, (MobCategory)MobCategory.MONSTER).setTrackingRange(1000).setUpdateInterval(3).fireImmune().sized(0.0f, 0.001f));
    public static final DeferredHolder<EntityType<JarHostileEntity>, EntityType<JarHostileEntity>> JAR_HOSTILE = Ashes1ashesModEntities.register("jar_hostile", EntityType.Builder.of(JarHostileEntity::new, (MobCategory)MobCategory.MONSTER).setTrackingRange(1000).setUpdateInterval(3).fireImmune().sized(1.0f, 1.8f));
    public static final DeferredHolder<EntityType<MazeEntity>, EntityType<MazeEntity>> MAZE = Ashes1ashesModEntities.register("maze", EntityType.Builder.of(MazeEntity::new, (MobCategory)MobCategory.MONSTER).setTrackingRange(1000).setUpdateInterval(3).fireImmune().sized(0.0f, 0.0f));
    public static final DeferredHolder<EntityType<Maze1Entity>, EntityType<Maze1Entity>> MAZE_1 = Ashes1ashesModEntities.register("maze_1", EntityType.Builder.of(Maze1Entity::new, (MobCategory)MobCategory.MONSTER).setTrackingRange(1000).setUpdateInterval(3).fireImmune().sized(0.6f, 0.1f));
    public static final DeferredHolder<EntityType<Maze2Entity>, EntityType<Maze2Entity>> MAZE_2 = Ashes1ashesModEntities.register("maze_2", EntityType.Builder.of(Maze2Entity::new, (MobCategory)MobCategory.MONSTER).setTrackingRange(1000).setUpdateInterval(3).fireImmune().sized(0.6f, 0.1f));
    public static final DeferredHolder<EntityType<MazeInvisible2Entity>, EntityType<MazeInvisible2Entity>> MAZE_INVISIBLE_2 = Ashes1ashesModEntities.register("maze_invisible_2", EntityType.Builder.of(MazeInvisible2Entity::new, (MobCategory)MobCategory.MONSTER).setTrackingRange(1000).setUpdateInterval(3).fireImmune().sized(0.0f, 0.0f));
    public static final DeferredHolder<EntityType<Spawn1Entity>, EntityType<Spawn1Entity>> SPAWN_1 = Ashes1ashesModEntities.register("spawn_1", EntityType.Builder.of(Spawn1Entity::new, (MobCategory)MobCategory.MONSTER).setTrackingRange(1000).setUpdateInterval(3).fireImmune().sized(0.0f, 0.0f));
    public static final DeferredHolder<EntityType<Spawn2Entity>, EntityType<Spawn2Entity>> SPAWN_2 = Ashes1ashesModEntities.register("spawn_2", EntityType.Builder.of(Spawn2Entity::new, (MobCategory)MobCategory.MONSTER).setTrackingRange(1000).setUpdateInterval(3).fireImmune().sized(0.0f, 0.1f));
    public static final DeferredHolder<EntityType<Spawn3Entity>, EntityType<Spawn3Entity>> SPAWN_3 = Ashes1ashesModEntities.register("spawn_3", EntityType.Builder.of(Spawn3Entity::new, (MobCategory)MobCategory.MONSTER).setTrackingRange(1000).setUpdateInterval(3).fireImmune().sized(0.0f, 0.1f));
    public static final DeferredHolder<EntityType<HijitusEntity>, EntityType<HijitusEntity>> HIJITUS = Ashes1ashesModEntities.register("hijitus", EntityType.Builder.of(HijitusEntity::new, (MobCategory)MobCategory.MONSTER).setTrackingRange(1000).setUpdateInterval(3).fireImmune().sized(1.0f, 0.1f));
    public static final DeferredHolder<EntityType<AldeanoMladitoEntity>, EntityType<AldeanoMladitoEntity>> ALDEANO_MLADITO = Ashes1ashesModEntities.register("aldeano_mladito", EntityType.Builder.of(AldeanoMladitoEntity::new, (MobCategory)MobCategory.MONSTER).setTrackingRange(1000).setUpdateInterval(3).fireImmune().sized(1.0f, 0.1f));
    public static final DeferredHolder<EntityType<NoFaceVEntity>, EntityType<NoFaceVEntity>> NO_FACE_V = Ashes1ashesModEntities.register("no_face_v", EntityType.Builder.of(NoFaceVEntity::new, (MobCategory)MobCategory.MONSTER).setTrackingRange(1000).setUpdateInterval(3).fireImmune().sized(0.6f, 1.8f));
    public static final DeferredHolder<EntityType<JarCuboEntity>, EntityType<JarCuboEntity>> JAR_CUBO = Ashes1ashesModEntities.register("jar_cubo", EntityType.Builder.of(JarCuboEntity::new, (MobCategory)MobCategory.MONSTER).setTrackingRange(1000).setUpdateInterval(3).fireImmune().sized(0.6f, 1.8f));
    public static final DeferredHolder<EntityType<InvisibleCasaEntity>, EntityType<InvisibleCasaEntity>> INVISIBLE_CASA = Ashes1ashesModEntities.register("invisible_casa", EntityType.Builder.of(InvisibleCasaEntity::new, (MobCategory)MobCategory.MONSTER).setTrackingRange(1000).setUpdateInterval(3).fireImmune().sized(0.0f, 0.001f));
    public static final DeferredHolder<EntityType<JarCube2Entity>, EntityType<JarCube2Entity>> JAR_CUBE_2 = Ashes1ashesModEntities.register("jar_cube_2", EntityType.Builder.of(JarCube2Entity::new, (MobCategory)MobCategory.MONSTER).setTrackingRange(1000).setUpdateInterval(3).fireImmune().sized(0.6f, 1.8f));
    public static final DeferredHolder<EntityType<JarCubeCloseEntity>, EntityType<JarCubeCloseEntity>> JAR_CUBE_CLOSE = Ashes1ashesModEntities.register("jar_cube_close", EntityType.Builder.of(JarCubeCloseEntity::new, (MobCategory)MobCategory.MONSTER).setTrackingRange(1000).setUpdateInterval(3).fireImmune().sized(0.6f, 1.8f));

    private static <T extends Entity> DeferredHolder<EntityType<T>, EntityType<T>> register(String registryname, EntityType.Builder<T> entityTypeBuilder) {
        return (DeferredHolder<EntityType<T>, EntityType<T>>) (DeferredHolder<?, ?>) REGISTRY.register(registryname, () -> entityTypeBuilder.build(registryname));
    }

    @SubscribeEvent
    public static void init(FMLCommonSetupEvent event) {
        event.enqueueWork(() -> {
            CowEntity.init();
            VillagerEntity.init();
            ChickenEntity.init();
            NEntity.init();
            SquidEntity.init();
            VEntity.init();
            VillagrrEntity.init();
            InvisibleEntity.init();
            Sonido1Entity.init();
            Sonido2Entity.init();
            Sonido3Entity.init();
            Sonido4Entity.init();
            Sonido5Entity.init();
            JarEntity.init();
            BalloonEntity.init();
            InvisibleCruzEntity.init();
            JarHostileEntity.init();
            MazeEntity.init();
            Maze1Entity.init();
            Maze2Entity.init();
            MazeInvisible2Entity.init();
            Spawn1Entity.init();
            Spawn2Entity.init();
            Spawn3Entity.init();
            HijitusEntity.init();
            AldeanoMladitoEntity.init();
            NoFaceVEntity.init();
            JarCuboEntity.init();
            InvisibleCasaEntity.init();
            JarCube2Entity.init();
            JarCubeCloseEntity.init();
        });
    }

    @SubscribeEvent
    public static void registerAttributes(EntityAttributeCreationEvent event) {
        event.put((EntityType)COW.get(), CowEntity.createAttributes().build());
        event.put((EntityType)VILLAGER.get(), VillagerEntity.createAttributes().build());
        event.put((EntityType)CHICKEN.get(), ChickenEntity.createAttributes().build());
        event.put((EntityType)N.get(), NEntity.createAttributes().build());
        event.put((EntityType)SQUID.get(), SquidEntity.createAttributes().build());
        event.put((EntityType)V.get(), VEntity.createAttributes().build());
        event.put((EntityType)VILLAGRR.get(), VillagrrEntity.createAttributes().build());
        event.put((EntityType)INVISIBLE.get(), InvisibleEntity.createAttributes().build());
        event.put((EntityType)SONIDO_1.get(), Sonido1Entity.createAttributes().build());
        event.put((EntityType)SONIDO_2.get(), Sonido2Entity.createAttributes().build());
        event.put((EntityType)SONIDO_3.get(), Sonido3Entity.createAttributes().build());
        event.put((EntityType)SONIDO_4.get(), Sonido4Entity.createAttributes().build());
        event.put((EntityType)SONIDO_5.get(), Sonido5Entity.createAttributes().build());
        event.put((EntityType)JAR.get(), JarEntity.createAttributes().build());
        event.put((EntityType)BALLOON.get(), BalloonEntity.createAttributes().build());
        event.put((EntityType)INVISIBLE_CRUZ.get(), InvisibleCruzEntity.createAttributes().build());
        event.put((EntityType)JAR_HOSTILE.get(), JarHostileEntity.createAttributes().build());
        event.put((EntityType)MAZE.get(), MazeEntity.createAttributes().build());
        event.put((EntityType)MAZE_1.get(), Maze1Entity.createAttributes().build());
        event.put((EntityType)MAZE_2.get(), Maze2Entity.createAttributes().build());
        event.put((EntityType)MAZE_INVISIBLE_2.get(), MazeInvisible2Entity.createAttributes().build());
        event.put((EntityType)SPAWN_1.get(), Spawn1Entity.createAttributes().build());
        event.put((EntityType)SPAWN_2.get(), Spawn2Entity.createAttributes().build());
        event.put((EntityType)SPAWN_3.get(), Spawn3Entity.createAttributes().build());
        event.put((EntityType)HIJITUS.get(), HijitusEntity.createAttributes().build());
        event.put((EntityType)ALDEANO_MLADITO.get(), AldeanoMladitoEntity.createAttributes().build());
        event.put((EntityType)NO_FACE_V.get(), NoFaceVEntity.createAttributes().build());
        event.put((EntityType)JAR_CUBO.get(), JarCuboEntity.createAttributes().build());
        event.put((EntityType)INVISIBLE_CASA.get(), InvisibleCasaEntity.createAttributes().build());
        event.put((EntityType)JAR_CUBE_2.get(), JarCube2Entity.createAttributes().build());
        event.put((EntityType)JAR_CUBE_CLOSE.get(), JarCubeCloseEntity.createAttributes().build());
    }
}

