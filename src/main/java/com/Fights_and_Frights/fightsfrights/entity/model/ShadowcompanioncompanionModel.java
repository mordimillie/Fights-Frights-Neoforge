package com.Fights_and_Frights.fightsfrights.entity.model;

import software.bernie.geckolib.model.GeoModel;

import net.minecraft.resources.ResourceLocation;

import com.Fights_and_Frights.fightsfrights.entity.ShadowcompanioncompanionEntity;

public class ShadowcompanioncompanionModel extends GeoModel<ShadowcompanioncompanionEntity> {
	@Override
	public ResourceLocation getAnimationResource(ShadowcompanioncompanionEntity entity) {
		return new ResourceLocation("fightsfrights", "animations/shadow.animation.json");
	}

	@Override
	public ResourceLocation getModelResource(ShadowcompanioncompanionEntity entity) {
		return new ResourceLocation("fightsfrights", "geo/shadow.geo.json");
	}

	@Override
	public ResourceLocation getTextureResource(ShadowcompanioncompanionEntity entity) {
		return new ResourceLocation("fightsfrights", "textures/entities/" + entity.getTexture() + ".png");
	}

}
