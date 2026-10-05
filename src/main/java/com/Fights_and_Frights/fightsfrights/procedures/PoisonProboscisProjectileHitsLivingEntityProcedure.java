package com.Fights_and_Frights.fightsfrights.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.core.particles.SimpleParticleType;

import com.Fights_and_Frights.fightsfrights.init.FightsfrightsModParticleTypes;
import com.Fights_and_Frights.fightsfrights.init.FightsfrightsModMobEffects;
import com.Fights_and_Frights.fightsfrights.entity.WitherProboscisEntity;
import com.Fights_and_Frights.fightsfrights.entity.TerrifiedProboscisEntity;
import com.Fights_and_Frights.fightsfrights.entity.PoisonProboscisEntity;
import com.Fights_and_Frights.fightsfrights.entity.InfectedProboscisEntity;
import com.Fights_and_Frights.fightsfrights.entity.BlindnessProboscisEntity;

public class PoisonProboscisProjectileHitsLivingEntityProcedure {
	public static void execute(LevelAccessor world, double x, double y, double z, Entity entity, Entity immediatesourceentity) {
		if (entity == null || immediatesourceentity == null)
			return;
		if (immediatesourceentity instanceof PoisonProboscisEntity) {
			if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
				_entity.addEffect(new MobEffectInstance(MobEffects.POISON, 200, 1, false, true));
		}
		if (immediatesourceentity instanceof TerrifiedProboscisEntity) {
			if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
				_entity.addEffect(new MobEffectInstance(FightsfrightsModMobEffects.TERRIFIED.get(), 100, 4, false, true));
		}
		if (immediatesourceentity instanceof BlindnessProboscisEntity) {
			if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
				_entity.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 160, 4, false, true));
		}
		if (immediatesourceentity instanceof InfectedProboscisEntity) {
			if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
				_entity.addEffect(new MobEffectInstance(FightsfrightsModMobEffects.INFECTED.get(), -1, 0, false, true));
		}
		if (immediatesourceentity instanceof WitherProboscisEntity) {
			if (entity instanceof LivingEntity _entity && !_entity.level().isClientSide())
				_entity.addEffect(new MobEffectInstance(MobEffects.WITHER, 180, 0, false, true));
		}
		if (world instanceof ServerLevel _level)
			_level.sendParticles((SimpleParticleType) (FightsfrightsModParticleTypes.PROBOSCISPARTICLE.get()), x, (y + 0.5), z, 15, 0.1, 0.1, 0.1, 0.05);
	}
}
