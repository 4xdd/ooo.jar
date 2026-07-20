/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.client.model.CowModel
 *  net.minecraft.client.model.EntityModel
 *  net.minecraft.client.model.geom.ModelLayers
 *  net.minecraft.client.renderer.entity.EntityRendererProvider$Context
 *  net.minecraft.client.renderer.entity.MobRenderer
 *  net.minecraft.resources.ResourceLocation
 */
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
        super(context, (EntityModel)new CowModel(context.m_174023_(ModelLayers.f_171284_)), 0.5f);
    }

    public ResourceLocation getTextureLocation(CowEntity entity) {
        return new ResourceLocation("ashes1ashes:textures/entities/cow12.png");
    }
}

