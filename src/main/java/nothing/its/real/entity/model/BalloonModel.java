package nothing.its.real.entity.model;

import net.minecraft.resources.ResourceLocation;
import nothing.its.real.entity.BalloonEntity;
import software.bernie.geckolib.model.GeoModel;

public class BalloonModel
extends GeoModel<BalloonEntity> {
    public ResourceLocation getAnimationResource(BalloonEntity entity) {
        return ResourceLocation.fromNamespaceAndPath("ashes1ashes", "animations/balloon.animation.json");
    }

    public ResourceLocation getModelResource(BalloonEntity entity) {
        return ResourceLocation.fromNamespaceAndPath("ashes1ashes", "geo/balloon.geo.json");
    }

    public ResourceLocation getTextureResource(BalloonEntity entity) {
        return ResourceLocation.fromNamespaceAndPath("ashes1ashes", "textures/entities/" + entity.getTexture() + ".png");
    }
}

