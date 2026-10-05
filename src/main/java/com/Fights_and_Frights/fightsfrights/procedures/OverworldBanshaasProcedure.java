package com.Fights_and_Frights.fightsfrights.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.core.BlockPos;

import com.Fights_and_Frights.fightsfrights.init.FightsfrightsModGameRules;

public class OverworldBanshaasProcedure {
	public static boolean execute(LevelAccessor world, double x, double y, double z) {
		if (Math.random() < ((world.getLevelData().getGameRules().getInt(FightsfrightsModGameRules.FIGHTSFRIGHTSMOBSPAWNCHANCE))) / ((float) 20) && world.getMaxLocalRawBrightness(BlockPos.containing(x, y, z)) < 7
				&& world.getLevelData().getGameRules().getBoolean(FightsfrightsModGameRules.SPAWN_BANSHAA) == true && world.getLevelData().getGameRules().getBoolean(FightsfrightsModGameRules.SPAWN_OVERWORLD_BANSHAAS) == true) {
			return true;
		}
		return false;
	}
}
