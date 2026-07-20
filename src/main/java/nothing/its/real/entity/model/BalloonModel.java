/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.resources.ResourceLocation
 *  software.bernie.geckolib.model.GeoModel
 */
package nothing.its.real.entity.model;

import net.minecraft.resources.ResourceLocation;
import nothing.its.real.entity.BalloonEntity;
import software.bernie.geckolib.model.GeoModel;

public class BalloonModel
extends GeoModel<BalloonEntity> {
    public ResourceLocation getAnimationResource(BalloonEntity entity) {
        return new ResourceLocation("ashes1ashes", "animations/balloon.animation.json");
    }

    public ResourceLocation getModelResource(BalloonEntity entity) {
        return new ResourceLocation("ashes1ashes", "geo/balloon.geo.json");
    }

    public ResourceLocation getTextureResource(BalloonEntity entity) {
        return new ResourceLocation("ashes1ashes", "textures/entities/" + entity.getTexture() + ".png");
    }
}

