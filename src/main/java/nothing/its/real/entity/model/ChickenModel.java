package nothing.its.real.entity.model;

import net.minecraft.resources.ResourceLocation;
import nothing.its.real.entity.ChickenEntity;
import software.bernie.geckolib.model.GeoModel;

public class ChickenModel
extends GeoModel<ChickenEntity> {
    public ResourceLocation getAnimationResource(ChickenEntity entity) {
        return ResourceLocation.fromNamespaceAndPath("ashes1ashes", "animations/chicken.animation.json");
    }

    public ResourceLocation getModelResource(ChickenEntity entity) {
        return ResourceLocation.fromNamespaceAndPath("ashes1ashes", "geo/chicken.geo.json");
    }

    public ResourceLocation getTextureResource(ChickenEntity entity) {
        return ResourceLocation.fromNamespaceAndPath("ashes1ashes", "textures/entities/" + entity.getTexture() + ".png");
    }
}

