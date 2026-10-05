package com.Fights_and_Frights.fightsfrights.entity.model;

import software.bernie.geckolib.model.GeoModel;

import net.minecraft.resources.ResourceLocation;

import com.Fights_and_Frights.fightsfrights.entity.SupaiEntity;

public class SupaiModel extends GeoModel<SupaiEntity> {
	@Override
	public ResourceLocation getAnimationResource(SupaiEntity entity) {
		return new ResourceLocation("fightsfrights", "animations/supai.animation.json");
	}

	@Override
	public ResourceLocation getModelResource(SupaiEntity entity) {
		return new ResourceLocation("fightsfrights", "geo/supai.geo.json");
	}

	@Override
	public ResourceLocation getTextureResource(SupaiEntity entity) {
		return new ResourceLocation("fightsfrights", "textures/entities/" + entity.getTexture() + ".png");
	}

}
