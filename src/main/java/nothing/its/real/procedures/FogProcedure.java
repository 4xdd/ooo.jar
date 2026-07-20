package nothing.its.real.procedures;

import nothing.its.real.Ashes1ashesMod;

import com.mojang.blaze3d.shaders.FogShape;
import javax.annotation.Nullable;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.FogRenderer;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.neoforge.client.event.ViewportEvent;
import net.neoforged.bus.api.Event;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import nothing.its.real.configuration.ConfiguracionConfiguration;
import nothing.its.real.entity.MazeEntity;
import nothing.its.real.entity.MazeInvisible2Entity;

@EventBusSubscriber(modid = Ashes1ashesMod.MODID, value = Dist.CLIENT)
public class FogProcedure {
    public static ViewportEvent.RenderFog provider = null;

    public static void setDistance(float start, float end) {
        provider.setNearPlaneDistance(start);
        provider.setFarPlaneDistance(end);
        if (!provider.isCanceled()) {
            provider.setCanceled(true);
        }
    }

    public static void setShape(FogShape shape) {
        provider.setFogShape(shape);
        if (!provider.isCanceled()) {
            provider.setCanceled(true);
        }
    }

    @SubscribeEvent
    public static void renderFog(ViewportEvent.RenderFog event) {
        provider = event;
        if (provider.getMode() == FogRenderer.FogMode.FOG_TERRAIN) {
            ClientLevel level = Minecraft.getInstance().level;
            Entity entity = provider.getCamera().getEntity();
            if (level != null && entity != null) {
                Vec3 pos = entity.getPosition((float)provider.getPartialTick());
                FogProcedure.execute((Event)provider, (LevelAccessor)level, pos.x, pos.y, pos.z, level.dimension());
            }
        }
    }

    public static void execute(LevelAccessor world, double x, double y, double z, ResourceKey<Level> dimension) {
        FogProcedure.execute(null, world, x, y, z, dimension);
    }

    private static void execute(@Nullable Event event, LevelAccessor world, double x, double y, double z, ResourceKey<Level> dimension) {
        if (dimension == null) {
            return;
        }
        if (((Boolean)ConfiguracionConfiguration.DESHABILITARFOG.get()).booleanValue() && dimension == Level.OVERWORLD) {
            if (!world.getEntitiesOfClass(MazeEntity.class, AABB.ofSize((Vec3)new Vec3(x, y, z), (double)5.0, (double)5.0, (double)5.0), e -> true).isEmpty()) {
                FogProcedure.setShape(FogShape.CYLINDER);
                FogProcedure.setDistance(1.0f, 2.0f);
            }
            if (!world.getEntitiesOfClass(MazeInvisible2Entity.class, AABB.ofSize((Vec3)new Vec3(x, y, z), (double)10.0, (double)10.0, (double)10.0), e -> true).isEmpty()) {
                FogProcedure.setShape(FogShape.CYLINDER);
                FogProcedure.setDistance(1.0f, 3.0f);
            }
        }
    }
}

