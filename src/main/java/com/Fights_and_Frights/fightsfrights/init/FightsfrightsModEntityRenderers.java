
/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package com.Fights_and_Frights.fightsfrights.init;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.api.distmarker.Dist;

import net.minecraft.client.renderer.entity.ThrownItemRenderer;

import com.Fights_and_Frights.fightsfrights.client.renderer.WitherProboscisRenderer;
import com.Fights_and_Frights.fightsfrights.client.renderer.WickeWarmongerRenderer;
import com.Fights_and_Frights.fightsfrights.client.renderer.TerrifiedProboscisRenderer;
import com.Fights_and_Frights.fightsfrights.client.renderer.TerrantulaRenderer;
import com.Fights_and_Frights.fightsfrights.client.renderer.SupaiRenderer;
import com.Fights_and_Frights.fightsfrights.client.renderer.ShadowcompanioncompanionRenderer;
import com.Fights_and_Frights.fightsfrights.client.renderer.ShadowcompanionRenderer;
import com.Fights_and_Frights.fightsfrights.client.renderer.ShadowRenderer;
import com.Fights_and_Frights.fightsfrights.client.renderer.ShackledRenderer;
import com.Fights_and_Frights.fightsfrights.client.renderer.SeerRenderer;
import com.Fights_and_Frights.fightsfrights.client.renderer.ScowlRenderer;
import com.Fights_and_Frights.fightsfrights.client.renderer.ReanimatedRenderer;
import com.Fights_and_Frights.fightsfrights.client.renderer.PoisonProboscisRenderer;
import com.Fights_and_Frights.fightsfrights.client.renderer.PoisonOrbRenderer;
import com.Fights_and_Frights.fightsfrights.client.renderer.PioneerRenderer;
import com.Fights_and_Frights.fightsfrights.client.renderer.PioneerHeadRenderer;
import com.Fights_and_Frights.fightsfrights.client.renderer.PiglinProsecutorRenderer;
import com.Fights_and_Frights.fightsfrights.client.renderer.PatutiRenderer;
import com.Fights_and_Frights.fightsfrights.client.renderer.NethersilverfishRenderer;
import com.Fights_and_Frights.fightsfrights.client.renderer.NethercavespiderRenderer;
import com.Fights_and_Frights.fightsfrights.client.renderer.NetherSpiderRenderer;
import com.Fights_and_Frights.fightsfrights.client.renderer.NetherBanshaaRenderer;
import com.Fights_and_Frights.fightsfrights.client.renderer.MossBombProyectileRenderer;
import com.Fights_and_Frights.fightsfrights.client.renderer.MimicTerrantulaRenderer;
import com.Fights_and_Frights.fightsfrights.client.renderer.MimicSeerRenderer;
import com.Fights_and_Frights.fightsfrights.client.renderer.MimicScowlRenderer;
import com.Fights_and_Frights.fightsfrights.client.renderer.MimicPioneerRenderer;
import com.Fights_and_Frights.fightsfrights.client.renderer.MimicPatutiRenderer;
import com.Fights_and_Frights.fightsfrights.client.renderer.MimicGrimmsquitoRenderer;
import com.Fights_and_Frights.fightsfrights.client.renderer.MimicBeetlesRenderer;
import com.Fights_and_Frights.fightsfrights.client.renderer.MimicBanshaaRenderer;
import com.Fights_and_Frights.fightsfrights.client.renderer.MimicAllmanRenderer;
import com.Fights_and_Frights.fightsfrights.client.renderer.MimentisRenderer;
import com.Fights_and_Frights.fightsfrights.client.renderer.MaliciousMonarchP2Renderer;
import com.Fights_and_Frights.fightsfrights.client.renderer.MaliciousMonarchP1Renderer;
import com.Fights_and_Frights.fightsfrights.client.renderer.InfectedProboscisRenderer;
import com.Fights_and_Frights.fightsfrights.client.renderer.ImperialIllagerP2Renderer;
import com.Fights_and_Frights.fightsfrights.client.renderer.ImperialIllagerP1Renderer;
import com.Fights_and_Frights.fightsfrights.client.renderer.IIproyectileRenderer;
import com.Fights_and_Frights.fightsfrights.client.renderer.GrimmsquitoRenderer;
import com.Fights_and_Frights.fightsfrights.client.renderer.GhastlyGeneralRenderer;
import com.Fights_and_Frights.fightsfrights.client.renderer.FireSwarmRenderer;
import com.Fights_and_Frights.fightsfrights.client.renderer.EffigyRenderer;
import com.Fights_and_Frights.fightsfrights.client.renderer.ChargedScrapProyectileRenderer;
import com.Fights_and_Frights.fightsfrights.client.renderer.CallousCommander1Renderer;
import com.Fights_and_Frights.fightsfrights.client.renderer.BluntjavelinproyectileRenderer;
import com.Fights_and_Frights.fightsfrights.client.renderer.BlindnessProboscisRenderer;
import com.Fights_and_Frights.fightsfrights.client.renderer.BanshaaRenderer;
import com.Fights_and_Frights.fightsfrights.client.renderer.AllmanRenderer;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class FightsfrightsModEntityRenderers {
	@SubscribeEvent
	public static void registerEntityRenderers(EntityRenderersEvent.RegisterRenderers event) {
		event.registerEntityRenderer(FightsfrightsModEntities.ALLMAN.get(), AllmanRenderer::new);
		event.registerEntityRenderer(FightsfrightsModEntities.SCOWL.get(), ScowlRenderer::new);
		event.registerEntityRenderer(FightsfrightsModEntities.MOSS_BOMB_PROYECTILE.get(), MossBombProyectileRenderer::new);
		event.registerEntityRenderer(FightsfrightsModEntities.SEER.get(), SeerRenderer::new);
		event.registerEntityRenderer(FightsfrightsModEntities.PATUTI.get(), PatutiRenderer::new);
		event.registerEntityRenderer(FightsfrightsModEntities.PIONEER.get(), PioneerRenderer::new);
		event.registerEntityRenderer(FightsfrightsModEntities.TERRANTULA.get(), TerrantulaRenderer::new);
		event.registerEntityRenderer(FightsfrightsModEntities.BANSHAA.get(), BanshaaRenderer::new);
		event.registerEntityRenderer(FightsfrightsModEntities.REANIMATED.get(), ReanimatedRenderer::new);
		event.registerEntityRenderer(FightsfrightsModEntities.CHARGED_SCRAP_PROYECTILE.get(), ChargedScrapProyectileRenderer::new);
		event.registerEntityRenderer(FightsfrightsModEntities.GHASTLY_GENERAL.get(), GhastlyGeneralRenderer::new);
		event.registerEntityRenderer(FightsfrightsModEntities.POISON_ORB.get(), PoisonOrbRenderer::new);
		event.registerEntityRenderer(FightsfrightsModEntities.SHACKLED.get(), ShackledRenderer::new);
		event.registerEntityRenderer(FightsfrightsModEntities.ALLBOMB_PROYECTILE.get(), ThrownItemRenderer::new);
		event.registerEntityRenderer(FightsfrightsModEntities.PIGLIN_PROSECUTOR.get(), PiglinProsecutorRenderer::new);
		event.registerEntityRenderer(FightsfrightsModEntities.BLUNTJAVELINPROYECTILE.get(), BluntjavelinproyectileRenderer::new);
		event.registerEntityRenderer(FightsfrightsModEntities.IMPERIAL_ILLAGER_P_1.get(), ImperialIllagerP1Renderer::new);
		event.registerEntityRenderer(FightsfrightsModEntities.IMPERIAL_ILLAGER_P_2.get(), ImperialIllagerP2Renderer::new);
		event.registerEntityRenderer(FightsfrightsModEntities.I_IPROYECTILE.get(), IIproyectileRenderer::new);
		event.registerEntityRenderer(FightsfrightsModEntities.EFFIGY.get(), EffigyRenderer::new);
		event.registerEntityRenderer(FightsfrightsModEntities.WICKE_WARMONGER.get(), WickeWarmongerRenderer::new);
		event.registerEntityRenderer(FightsfrightsModEntities.MALICIOUS_MONARCH_P_1.get(), MaliciousMonarchP1Renderer::new);
		event.registerEntityRenderer(FightsfrightsModEntities.MALICIOUS_MONARCH_P_2.get(), MaliciousMonarchP2Renderer::new);
		event.registerEntityRenderer(FightsfrightsModEntities.CALLOUS_COMMANDER_1.get(), CallousCommander1Renderer::new);
		event.registerEntityRenderer(FightsfrightsModEntities.GRIMMSQUITO.get(), GrimmsquitoRenderer::new);
		event.registerEntityRenderer(FightsfrightsModEntities.SHADOW.get(), ShadowRenderer::new);
		event.registerEntityRenderer(FightsfrightsModEntities.SHADOWCOMPANION.get(), ShadowcompanionRenderer::new);
		event.registerEntityRenderer(FightsfrightsModEntities.SHADOWCOMPANIONCOMPANION.get(), ShadowcompanioncompanionRenderer::new);
		event.registerEntityRenderer(FightsfrightsModEntities.MIMENTIS.get(), MimentisRenderer::new);
		event.registerEntityRenderer(FightsfrightsModEntities.MIMIC_SCOWL.get(), MimicScowlRenderer::new);
		event.registerEntityRenderer(FightsfrightsModEntities.MIMIC_BANSHAA.get(), MimicBanshaaRenderer::new);
		event.registerEntityRenderer(FightsfrightsModEntities.MIMIC_TERRANTULA.get(), MimicTerrantulaRenderer::new);
		event.registerEntityRenderer(FightsfrightsModEntities.MIMIC_PIONEER.get(), MimicPioneerRenderer::new);
		event.registerEntityRenderer(FightsfrightsModEntities.MIMIC_SEER.get(), MimicSeerRenderer::new);
		event.registerEntityRenderer(FightsfrightsModEntities.MIMIC_ALLMAN.get(), MimicAllmanRenderer::new);
		event.registerEntityRenderer(FightsfrightsModEntities.MIMIC_GRIMMSQUITO.get(), MimicGrimmsquitoRenderer::new);
		event.registerEntityRenderer(FightsfrightsModEntities.MIMIC_PATUTI.get(), MimicPatutiRenderer::new);
		event.registerEntityRenderer(FightsfrightsModEntities.SUPAI.get(), SupaiRenderer::new);
		event.registerEntityRenderer(FightsfrightsModEntities.POISON_PROBOSCIS.get(), PoisonProboscisRenderer::new);
		event.registerEntityRenderer(FightsfrightsModEntities.TERRIFIED_PROBOSCIS.get(), TerrifiedProboscisRenderer::new);
		event.registerEntityRenderer(FightsfrightsModEntities.BLINDNESS_PROBOSCIS.get(), BlindnessProboscisRenderer::new);
		event.registerEntityRenderer(FightsfrightsModEntities.INFECTED_PROBOSCIS.get(), InfectedProboscisRenderer::new);
		event.registerEntityRenderer(FightsfrightsModEntities.WITHER_PROBOSCIS.get(), WitherProboscisRenderer::new);
		event.registerEntityRenderer(FightsfrightsModEntities.NETHER_BANSHAA.get(), NetherBanshaaRenderer::new);
		event.registerEntityRenderer(FightsfrightsModEntities.HIVEMITE.get(), NethersilverfishRenderer::new);
		event.registerEntityRenderer(FightsfrightsModEntities.NETHER_SPIDER.get(), NetherSpiderRenderer::new);
		event.registerEntityRenderer(FightsfrightsModEntities.NETHERCAVESPIDER.get(), NethercavespiderRenderer::new);
		event.registerEntityRenderer(FightsfrightsModEntities.MIMIC_BEETLES.get(), MimicBeetlesRenderer::new);
		event.registerEntityRenderer(FightsfrightsModEntities.FIRE_SWARM.get(), FireSwarmRenderer::new);
		event.registerEntityRenderer(FightsfrightsModEntities.PIONEER_HEAD.get(), PioneerHeadRenderer::new);
	}
}
