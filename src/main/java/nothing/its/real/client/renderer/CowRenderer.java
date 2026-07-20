package nothing.its.real.client.renderer;

import net.minecraft.client.model.CowModel;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import nothing.its.real.entity.CowEntity;

public class CowRenderer
extends MobRenderer<CowEntity, CowModel<CowEntity>> {
    public CowRenderer(EntityRendererProvider.Context context) {
        super(context, new CowModel(context.bakeLayer(ModelLayers.COW)), 0.5f);
    }

    public ResourceLocation getTextureLocation(CowEntity entity) {
        return ResourceLocation.parse("ashes1ashes:textures/entities/cow12.png");
    }
}

