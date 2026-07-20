package nothing.its.real.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.VillagerModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import nothing.its.real.entity.AldeanoMladitoEntity;

public class AldeanoMladitoRenderer
extends MobRenderer<AldeanoMladitoEntity, VillagerModel<AldeanoMladitoEntity>> {
    public AldeanoMladitoRenderer(EntityRendererProvider.Context context) {
        super(context, new VillagerModel(context.bakeLayer(ModelLayers.VILLAGER)), 0.0f);
    }

    protected void scale(AldeanoMladitoEntity entity, PoseStack poseStack, float f) {
        poseStack.scale(0.9375f, 0.9375f, 0.9375f);
    }

    public ResourceLocation getTextureLocation(AldeanoMladitoEntity entity) {
        return ResourceLocation.parse("ashes1ashes:textures/entities/villager.png");
    }
}

