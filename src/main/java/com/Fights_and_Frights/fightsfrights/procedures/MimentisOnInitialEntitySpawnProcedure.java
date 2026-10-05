package com.Fights_and_Frights.fightsfrights.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.Entity;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.BlockPos;

import com.Fights_and_Frights.fightsfrights.entity.MimentisEntity;

public class MimentisOnInitialEntitySpawnProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity) {
		if (entity == null)
			return;
		if (world.getBiome(BlockPos.containing(x, y, z)).is(new ResourceLocation("fightsfrights:bug_den"))) {
			if (entity instanceof MimentisEntity animatable)
				animatable.setTexture("nether_mimentis");
		}
	}
}
