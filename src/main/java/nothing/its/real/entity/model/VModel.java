package nothing.its.real.entity.model;

import net.minecraft.resources.ResourceLocation;
import nothing.its.real.entity.VEntity;
import software.bernie.geckolib.model.GeoModel;

public class VModel
extends GeoModel<VEntity> {
    public ResourceLocation getAnimationResource(VEntity entity) {
        return ResourceLocation.fromNamespaceAndPath("ashes1ashes", "animations/v.animation.json");
    }

    public ResourceLocation getModelResource(VEntity entity) {
        return ResourceLocation.fromNamespaceAndPath("ashes1ashes", "geo/v.geo.json");
    }

    public ResourceLocation getTextureResource(VEntity entity) {
        return ResourceLocation.fromNamespaceAndPath("ashes1ashes", "textures/entities/" + entity.getTexture() + ".png");
    }
}

