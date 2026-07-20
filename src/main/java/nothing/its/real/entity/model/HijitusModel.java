/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.resources.ResourceLocation
 *  software.bernie.geckolib.model.GeoModel
 */
package nothing.its.real.entity.model;

import net.minecraft.resources.ResourceLocation;
import nothing.its.real.entity.HijitusEntity;
import software.bernie.geckolib.model.GeoModel;

public class HijitusModel
extends GeoModel<HijitusEntity> {
    public ResourceLocation getAnimationResource(HijitusEntity entity) {
        return new ResourceLocation("ashes1ashes", "animations/hijitus.animation.json");
    }

    public ResourceLocation getModelResource(HijitusEntity entity) {
        return new ResourceLocation("ashes1ashes", "geo/hijitus.geo.json");
    }

    public ResourceLocation getTextureResource(HijitusEntity entity) {
        return new ResourceLocation("ashes1ashes", "textures/entities/" + entity.getTexture() + ".png");
    }
}

