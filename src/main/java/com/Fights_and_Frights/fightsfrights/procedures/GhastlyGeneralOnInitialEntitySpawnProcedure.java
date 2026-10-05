package com.Fights_and_Frights.fightsfrights.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.Entity;

import com.Fights_and_Frights.fightsfrights.FightsfrightsMod;

public class GhastlyGeneralOnInitialEntitySpawnProcedure {
	public static void execute(LevelAccessor world, Entity entity) {
		if (entity == null)
			return;
		FightsfrightsMod.queueServerWork(20, () -> {
			entity.clearFire();
		});
	}
}
