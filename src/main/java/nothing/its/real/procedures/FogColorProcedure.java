package nothing.its.real.procedures;

import nothing.its.real.Ashes1ashesMod;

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
import net.neoforged.api.distmarker.Dist;
import net.neoforged.neoforge.client.event.ViewportEvent;
import net.neoforged.bus.api.Event;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import nothing.its.real.configuration.ConfiguracionConfiguration;
import nothing.its.real.entity.MazeEntity;
import nothing.its.real.entity.MazeInvisible2Entity;

@EventBusSubscriber(modid = Ashes1ashesMod.MODID, value = Dist.CLIENT)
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
            level = Mth.clamp((float)level, (float)0.0f, (float)1.0f);
            provider.setRed(Mth.clamp((float)Mth.lerp((float)level, (float)Mth.clamp((float)provider.getRed(), (float)0.0f, (float)1.0f), (float)((float)(color >> 16 & 0xFF) / 255.0f)), (float)0.0f, (float)1.0f));
            provider.setGreen(Mth.clamp((float)Mth.lerp((float)level, (float)Mth.clamp((float)provider.getGreen(), (float)0.0f, (float)1.0f), (float)((float)(color >> 8 & 0xFF) / 255.0f)), (float)0.0f, (float)1.0f));
            provider.setBlue(Mth.clamp((float)Mth.lerp((float)level, (float)Mth.clamp((float)provider.getBlue(), (float)0.0f, (float)1.0f), (float)((float)(color & 0xFF) / 255.0f)), (float)0.0f, (float)1.0f));
        }
    }

    @SubscribeEvent
    public static void computeFogColor(ViewportEvent.ComputeFogColor event) {
        provider = event;
        ClientLevel level = Minecraft.getInstance().level;
        Entity entity = provider.getCamera().getEntity();
        if (level != null && entity != null) {
            Vec3 entPos = entity.getPosition((float)provider.getPartialTick());
            FogColorProcedure.execute((Event)provider, (LevelAccessor)level, entPos.x, entPos.y, entPos.z, level.dimension());
        }
    }

    public static void execute(LevelAccessor world, double x, double y, double z, ResourceKey<Level> dimension) {
        FogColorProcedure.execute(null, world, x, y, z, dimension);
    }

    private static void execute(@Nullable Event event, LevelAccessor world, double x, double y, double z, ResourceKey<Level> dimension) {
        if (dimension == null) {
            return;
        }
        if (((Boolean)ConfiguracionConfiguration.DESHABILITARFOG.get()).booleanValue() && dimension == Level.OVERWORLD) {
            if (!world.getEntitiesOfClass(MazeEntity.class, AABB.ofSize((Vec3)new Vec3(x, y, z), (double)5.0, (double)5.0, (double)5.0), e -> true).isEmpty()) {
                FogColorProcedure.setColor(1.0f, -16777216);
            }
            if (!world.getEntitiesOfClass(MazeInvisible2Entity.class, AABB.ofSize((Vec3)new Vec3(x, y, z), (double)10.0, (double)10.0, (double)10.0), e -> true).isEmpty()) {
                FogColorProcedure.setColor(1.0f, -16777216);
            }
        }
    }
}

