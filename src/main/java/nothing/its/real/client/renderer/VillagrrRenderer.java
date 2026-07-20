package nothing.its.real.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.VillagerModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import nothing.its.real.entity.VillagrrEntity;

public class VillagrrRenderer
extends MobRenderer<VillagrrEntity, VillagerModel<VillagrrEntity>> {
    public VillagrrRenderer(EntityRendererProvider.Context context) {
        super(context, new VillagerModel(context.bakeLayer(ModelLayers.VILLAGER)), 0.5f);
    }

    protected void scale(VillagrrEntity entity, PoseStack poseStack, float f) {
        poseStack.scale(0.9375f, 0.9375f, 0.9375f);
    }

    public ResourceLocation getTextureLocation(VillagrrEntity entity) {
        return ResourceLocation.parse("ashes1ashes:textures/entities/gltf_embedded_0.png");
    }
}

