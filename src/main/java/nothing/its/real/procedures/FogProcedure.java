/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.shaders.FogShape
 *  javax.annotation.Nullable
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.multiplayer.ClientLevel
 *  net.minecraft.client.renderer.FogRenderer$FogMode
 *  net.minecraft.resources.ResourceKey
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.LevelAccessor
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.Vec3
 *  net.minecraftforge.api.distmarker.Dist
 *  net.minecraftforge.client.event.ViewportEvent$RenderFog
 *  net.minecraftforge.eventbus.api.Event
 *  net.minecraftforge.eventbus.api.SubscribeEvent
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 */
package nothing.its.real.procedures;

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
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.ViewportEvent;
import net.minecraftforge.eventbus.api.Event;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import nothing.its.real.configuration.ConfiguracionConfiguration;
import nothing.its.real.entity.MazeEntity;
import nothing.its.real.entity.MazeInvisible2Entity;

@Mod.EventBusSubscriber(value={Dist.CLIENT})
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
            ClientLevel level = Minecraft.m_91087_().f_91073_;
            Entity entity = provider.getCamera().m_90592_();
            if (level != null && entity != null) {
                Vec3 pos = entity.m_20318_((float)provider.getPartialTick());
                FogProcedure.execute((Event)provider, (LevelAccessor)level, pos.m_7096_(), pos.m_7098_(), pos.m_7094_(), (ResourceKey<Level>)level.m_46472_());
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
        if (((Boolean)ConfiguracionConfiguration.DESHABILITARFOG.get()).booleanValue() && dimension == Level.f_46428_) {
            if (!world.m_6443_(MazeEntity.class, AABB.m_165882_((Vec3)new Vec3(x, y, z), (double)5.0, (double)5.0, (double)5.0), e -> true).isEmpty()) {
                FogProcedure.setShape(FogShape.CYLINDER);
                FogProcedure.setDistance(1.0f, 2.0f);
            }
            if (!world.m_6443_(MazeInvisible2Entity.class, AABB.m_165882_((Vec3)new Vec3(x, y, z), (double)10.0, (double)10.0, (double)10.0), e -> true).isEmpty()) {
                FogProcedure.setShape(FogShape.CYLINDER);
                FogProcedure.setDistance(1.0f, 3.0f);
            }
        }
    }
}

