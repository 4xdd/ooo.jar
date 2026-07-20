/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.resources.ResourceLocation
 *  software.bernie.geckolib.model.GeoModel
 */
package nothing.its.real.entity.model;

import net.minecraft.resources.ResourceLocation;
import nothing.its.real.entity.SquidEntity;
import software.bernie.geckolib.model.GeoModel;

public class SquidModel
extends GeoModel<SquidEntity> {
    public ResourceLocation getAnimationResource(SquidEntity entity) {
        return new ResourceLocation("ashes1ashes", "animations/squid.animation.json");
    }

    public ResourceLocation getModelResource(SquidEntity entity) {
        return new ResourceLocation("ashes1ashes", "geo/squid.geo.json");
    }

    public ResourceLocation getTextureResource(SquidEntity entity) {
        return new ResourceLocation("ashes1ashes", "textures/entities/" + entity.getTexture() + ".png");
    }
}

