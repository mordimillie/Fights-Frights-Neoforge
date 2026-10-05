
package com.Fights_and_Frights.fightsfrights.client.renderer;

import software.bernie.geckolib.renderer.GeoEntityRenderer;
import software.bernie.geckolib.cache.object.BakedGeoModel;

import net.minecraft.world.level.Level;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.MultiBufferSource;

import com.Fights_and_Frights.fightsfrights.procedures.MimicTerrantulaEntityVisualScaleProcedure;
import com.Fights_and_Frights.fightsfrights.entity.model.MimicTerrantulaModel;
import com.Fights_and_Frights.fightsfrights.entity.layer.MimicTerrantulaLayer;
import com.Fights_and_Frights.fightsfrights.entity.MimicTerrantulaEntity;

import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.blaze3d.vertex.PoseStack;

public class MimicTerrantulaRenderer extends GeoEntityRenderer<MimicTerrantulaEntity> {
	public MimicTerrantulaRenderer(EntityRendererProvider.Context renderManager) {
		super(renderManager, new MimicTerrantulaModel());
		this.shadowRadius = 0f;
		this.addRenderLayer(new MimicTerrantulaLayer(this));
	}

	@Override
	public RenderType getRenderType(MimicTerrantulaEntity animatable, ResourceLocation texture, MultiBufferSource bufferSource, float partialTick) {
		return RenderType.entityTranslucent(getTextureLocation(animatable));
	}

	@Override
	public void preRender(PoseStack poseStack, MimicTerrantulaEntity entity, BakedGeoModel model, MultiBufferSource bufferSource, VertexConsumer buffer, boolean isReRender, float partialTick, int packedLight, int packedOverlay, float red,
			float green, float blue, float alpha) {
		Level world = entity.level();
		double x = entity.getX();
		double y = entity.getY();
		double z = entity.getZ();
		float scale = (float) MimicTerrantulaEntityVisualScaleProcedure.execute(entity);
		this.scaleHeight = scale;
		this.scaleWidth = scale;
		super.preRender(poseStack, entity, model, bufferSource, buffer, isReRender, partialTick, packedLight, packedOverlay, red, green, blue, alpha);
	}
}
