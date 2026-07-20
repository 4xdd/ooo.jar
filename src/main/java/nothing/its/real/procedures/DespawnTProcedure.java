package nothing.its.real.procedures;

import javax.annotation.Nullable;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;
import net.neoforged.neoforge.event.entity.EntityJoinLevelEvent;
import net.neoforged.bus.api.Event;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import nothing.its.real.Ashes1ashesMod;
import nothing.its.real.entity.NoFaceVEntity;

@EventBusSubscriber(modid = Ashes1ashesMod.MODID)
public class DespawnTProcedure {
    @SubscribeEvent
    public static void onEntitySpawned(EntityJoinLevelEvent event) {
        DespawnTProcedure.execute((Event)event, (LevelAccessor)event.getLevel(), event.getEntity());
    }

    public static void execute(LevelAccessor world, Entity entity) {
        DespawnTProcedure.execute(null, world, entity);
    }

    private static void execute(@Nullable Event event, LevelAccessor world, Entity entity) {
        if (entity == null) {
            return;
        }
        if (entity instanceof NoFaceVEntity) {
            Ashes1ashesMod.queueServerWork((int)Mth.nextDouble((RandomSource)RandomSource.create(), (double)150.0, (double)400.0), () -> {
                if (!entity.level().isClientSide()) {
                    entity.discard();
                }
            });
        }
    }
}

