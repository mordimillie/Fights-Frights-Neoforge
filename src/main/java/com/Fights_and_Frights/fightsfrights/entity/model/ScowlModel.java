package com.Fights_and_Frights.fightsfrights.entity.model;

import software.bernie.geckolib.model.GeoModel;

import net.minecraft.resources.ResourceLocation;

import com.Fights_and_Frights.fightsfrights.entity.ScowlEntity;

public class ScowlModel extends GeoModel<ScowlEntity> {
	@Override
	public ResourceLocation getAnimationResource(ScowlEntity entity) {
		return new ResourceLocation("fightsfrights", "animations/scowl.animation.json");
	}

	@Override
	public ResourceLocation getModelResource(ScowlEntity entity) {
		return new ResourceLocation("fightsfrights", "geo/scowl.geo.json");
	}

	@Override
	public ResourceLocation getTextureResource(ScowlEntity entity) {
		return new ResourceLocation("fightsfrights", "textures/entities/" + entity.getTexture() + ".png");
	}

}
