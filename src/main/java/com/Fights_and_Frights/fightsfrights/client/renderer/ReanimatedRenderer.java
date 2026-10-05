
package com.Fights_and_Frights.fightsfrights.client.renderer;

import software.bernie.geckolib.renderer.GeoEntityRenderer;
import software.bernie.geckolib.cache.object.BakedGeoModel;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.MultiBufferSource;

import com.Fights_and_Frights.fightsfrights.entity.model.ReanimatedModel;
import com.Fights_and_Frights.fightsfrights.entity.layer.ReanimatedLayer;
import com.Fights_and_Frights.fightsfrights.entity.ReanimatedEntity;

import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.PoseStack;

public class ReanimatedRenderer extends GeoEntityRenderer<ReanimatedEntity> {
	public ReanimatedRenderer(EntityRendererProvider.Context renderManager) {
		super(renderManager, new ReanimatedModel());
		this.shadowRadius = 0.8f;
		this.addRenderLayer(new ReanimatedLayer(this));
	}

	@Override
	public RenderType getRenderType(ReanimatedEntity animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
		return RenderType.entityTranslucent(getTextureLocation(animatable));
	}

	@Override
	public void preRender(PoseStack poseStack, ReanimatedEntity entity, BakedGeoModel model, MultiBufferSource bufferSource, VertexConsumer buffer, boolean isReRender, float partialTick, int packedLight, int packedOverlay, float red, float green,
			float blue, float alpha) {
		float scale = 1f;
		this.scaleHeight = scale;
		this.scaleWidth = scale;
		super.preRender(poseStack, entity, model, bufferSource, buffer, isReRender, partialTick, packedLight, packedOverlay, red, green, blue, alpha);
	}
}
