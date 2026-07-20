/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.annotation.Nullable
 *  net.minecraft.client.Minecraft
 *  net.minecraft.client.multiplayer.ClientLevel
 *  net.minecraft.resources.ResourceKey
 *  net.minecraft.util.Mth
 *  net.minecraft.world.entity.Entity
 *  net.minecraft.world.level.Level
 *  net.minecraft.world.level.LevelAccessor
 *  net.minecraft.world.phys.AABB
 *  net.minecraft.world.phys.Vec3
 *  net.minecraftforge.api.distmarker.Dist
 *  net.minecraftforge.client.event.ViewportEvent$ComputeFogColor
 *  net.minecraftforge.eventbus.api.Event
 *  net.minecraftforge.eventbus.api.SubscribeEvent
 *  net.minecraftforge.fml.common.Mod$EventBusSubscriber
 */
package nothing.its.real.procedures;

import javax.annotation.Nullable;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.Mth;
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
public class FogColorProcedure {
    public static ViewportEvent.ComputeFogColor provider = null;

    public static void setColor(float level, int color) {
        if (level <= 0.0f) {
            return;
        }
        if (level >= 1.0f) {
            provider.setRed((float)(color >> 16 & 0xFF) / 255.0f);
            provider.setGreen((float)(color >> 8 & 0xFF) / 255.0f);
            provider.setBlue((float)(color & 0xFF) / 255.0f);
        } else {
            level = Mth.m_14036_((float)level, (float)0.0f, (float)1.0f);
            provider.setRed(Mth.m_14036_((float)Mth.m_14179_((float)level, (float)Mth.m_14036_((float)provider.getRed(), (float)0.0f, (float)1.0f), (float)((float)(color >> 16 & 0xFF) / 255.0f)), (float)0.0f, (float)1.0f));
            provider.setGreen(Mth.m_14036_((float)Mth.m_14179_((float)level, (float)Mth.m_14036_((float)provider.getGreen(), (float)0.0f, (float)1.0f), (float)((float)(color >> 8 & 0xFF) / 255.0f)), (float)0.0f, (float)1.0f));
            provider.setBlue(Mth.m_14036_((float)Mth.m_14179_((float)level, (float)Mth.m_14036_((float)provider.getBlue(), (float)0.0f, (float)1.0f), (float)((float)(color & 0xFF) / 255.0f)), (float)0.0f, (float)1.0f));
        }
    }

    @SubscribeEvent
    public static void computeFogColor(ViewportEvent.ComputeFogColor event) {
        provider = event;
        ClientLevel level = Minecraft.m_91087_().f_91073_;
        Entity entity = provider.getCamera().m_90592_();
        if (level != null && entity != null) {
            Vec3 entPos = entity.m_20318_((float)provider.getPartialTick());
            FogColorProcedure.execute((Event)provider, (LevelAccessor)level, entPos.m_7096_(), entPos.m_7098_(), entPos.m_7094_(), (ResourceKey<Level>)level.m_46472_());
        }
    }

    public static void execute(LevelAccessor world, double x, double y, double z, ResourceKey<Level> dimension) {
        FogColorProcedure.execute(null, world, x, y, z, dimension);
    }

    private static void execute(@Nullable Event event, LevelAccessor world, double x, double y, double z, ResourceKey<Level> dimension) {
        if (dimension == null) {
            return;
        }
        if (((Boolean)ConfiguracionConfiguration.DESHABILITARFOG.get()).booleanValue() && dimension == Level.f_46428_) {
            if (!world.m_6443_(MazeEntity.class, AABB.m_165882_((Vec3)new Vec3(x, y, z), (double)5.0, (double)5.0, (double)5.0), e -> true).isEmpty()) {
                FogColorProcedure.setColor(1.0f, -16777216);
            }
            if (!world.m_6443_(MazeInvisible2Entity.class, AABB.m_165882_((Vec3)new Vec3(x, y, z), (double)10.0, (double)10.0, (double)10.0), e -> true).isEmpty()) {
                FogColorProcedure.setColor(1.0f, -16777216);
            }
        }
    }
}

