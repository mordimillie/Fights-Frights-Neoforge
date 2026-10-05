
/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package com.Fights_and_Frights.fightsfrights.init;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;

import net.minecraft.world.effect.MobEffect;

import com.Fights_and_Frights.fightsfrights.potion.TerrifiedMobEffect;
import com.Fights_and_Frights.fightsfrights.potion.SummonTimeMobEffect;
import com.Fights_and_Frights.fightsfrights.potion.MadMobEffect;
import com.Fights_and_Frights.fightsfrights.potion.JelliedMobEffect;
import com.Fights_and_Frights.fightsfrights.potion.InfectedMobEffect;
import com.Fights_and_Frights.fightsfrights.potion.HardenedMobEffect;
import com.Fights_and_Frights.fightsfrights.potion.GazedMobEffect;
import com.Fights_and_Frights.fightsfrights.potion.CursedMobEffect;
import com.Fights_and_Frights.fightsfrights.potion.CalmMobEffect;
import com.Fights_and_Frights.fightsfrights.potion.AvertedMobEffect;
import com.Fights_and_Frights.fightsfrights.potion.AsymptomaticMobEffect;
import com.Fights_and_Frights.fightsfrights.potion.AmphibianMobEffect;
import com.Fights_and_Frights.fightsfrights.potion.AddictedMobEffect;
import com.Fights_and_Frights.fightsfrights.FightsfrightsMod;

public class FightsfrightsModMobEffects {
	public static final DeferredRegister<MobEffect> REGISTRY = DeferredRegister.create(ForgeRegistries.MOB_EFFECTS, FightsfrightsMod.MODID);
	public static final RegistryObject<MobEffect> JELLIED = REGISTRY.register("jellied", () -> new JelliedMobEffect());
	public static final RegistryObject<MobEffect> AMPHIBIAN = REGISTRY.register("amphibian", () -> new AmphibianMobEffect());
	public static final RegistryObject<MobEffect> GAZED = REGISTRY.register("gazed", () -> new GazedMobEffect());
	public static final RegistryObject<MobEffect> MAD = REGISTRY.register("mad", () -> new MadMobEffect());
	public static final RegistryObject<MobEffect> CURSED = REGISTRY.register("cursed", () -> new CursedMobEffect());
	public static final RegistryObject<MobEffect> TERRIFIED = REGISTRY.register("terrified", () -> new TerrifiedMobEffect());
	public static final RegistryObject<MobEffect> SUMMON_TIME = REGISTRY.register("summon_time", () -> new SummonTimeMobEffect());
	public static final RegistryObject<MobEffect> AVERTED = REGISTRY.register("averted", () -> new AvertedMobEffect());
	public static final RegistryObject<MobEffect> CALM = REGISTRY.register("calm", () -> new CalmMobEffect());
	public static final RegistryObject<MobEffect> HARDENED = REGISTRY.register("hardened", () -> new HardenedMobEffect());
	public static final RegistryObject<MobEffect> ADDICTED = REGISTRY.register("addicted", () -> new AddictedMobEffect());
	public static final RegistryObject<MobEffect> INFECTED = REGISTRY.register("infected", () -> new InfectedMobEffect());
	public static final RegistryObject<MobEffect> ASYMPTOMATIC = REGISTRY.register("asymptomatic", () -> new AsymptomaticMobEffect());
}
