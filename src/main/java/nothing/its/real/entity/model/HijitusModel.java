package nothing.its.real.entity.model;

import net.minecraft.resources.ResourceLocation;
import nothing.its.real.entity.HijitusEntity;
import software.bernie.geckolib.model.GeoModel;

public class HijitusModel
extends GeoModel<HijitusEntity> {
    public ResourceLocation getAnimationResource(HijitusEntity entity) {
        return ResourceLocation.fromNamespaceAndPath("ashes1ashes", "animations/hijitus.animation.json");
    }

    public ResourceLocation getModelResource(HijitusEntity entity) {
        return ResourceLocation.fromNamespaceAndPath("ashes1ashes", "geo/hijitus.geo.json");
    }

    public ResourceLocation getTextureResource(HijitusEntity entity) {
        return ResourceLocation.fromNamespaceAndPath("ashes1ashes", "textures/entities/" + entity.getTexture() + ".png");
    }
}

