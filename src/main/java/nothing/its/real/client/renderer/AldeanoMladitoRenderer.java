/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.mojang.blaze3d.vertex.PoseStack
 *  net.minecraft.client.model.EntityModel
 *  net.minecraft.client.model.VillagerModel
 *  net.minecraft.client.model.geom.ModelLayers
 *  net.minecraft.client.renderer.entity.EntityRendererProvider$Context
 *  net.minecraft.client.renderer.entity.MobRenderer
 *  net.minecraft.resources.ResourceLocation
 */
package nothing.its.real.client.renderer;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.VillagerModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.MobRenderer;
import net.minecraft.resources.ResourceLocation;
import nothing.its.real.entity.AldeanoMladitoEntity;

public class AldeanoMladitoRenderer
extends MobRenderer<AldeanoMladitoEntity, VillagerModel<AldeanoMladitoEntity>> {
    public AldeanoMladitoRenderer(EntityRendererProvider.Context context) {
        super(context, (EntityModel)new VillagerModel(context.m_174023_(ModelLayers.f_171210_)), 0.0f);
    }

    protected void scale(AldeanoMladitoEntity entity, PoseStack poseStack, float f) {
        poseStack.m_85841_(0.9375f, 0.9375f, 0.9375f);
    }

    public ResourceLocation getTextureLocation(AldeanoMladitoEntity entity) {
        return new ResourceLocation("ashes1ashes:textures/entities/villager.png");
    }
}

