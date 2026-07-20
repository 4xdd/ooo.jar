/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.resources.ResourceLocation
 *  software.bernie.geckolib.model.GeoModel
 */
package nothing.its.real.entity.model;

import net.minecraft.resources.ResourceLocation;
import nothing.its.real.entity.ChickenEntity;
import software.bernie.geckolib.model.GeoModel;

public class ChickenModel
extends GeoModel<ChickenEntity> {
    public ResourceLocation getAnimationResource(ChickenEntity entity) {
        return new ResourceLocation("ashes1ashes", "animations/chicken.animation.json");
    }

    public ResourceLocation getModelResource(ChickenEntity entity) {
        return new ResourceLocation("ashes1ashes", "geo/chicken.geo.json");
    }

    public ResourceLocation getTextureResource(ChickenEntity entity) {
        return new ResourceLocation("ashes1ashes", "textures/entities/" + entity.getTexture() + ".png");
    }
}

