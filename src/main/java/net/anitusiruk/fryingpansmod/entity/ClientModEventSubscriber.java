package net.anitusiruk.fryingpansmod.entity;

import net.anitusiruk.fryingpansmod.FryingPanMod;
import net.anitusiruk.fryingpansmod.client.renderer.entity.FryingPanRenderer;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = FryingPanMod.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ClientModEventSubscriber {

    @SubscribeEvent
    public static void onClientSetup(EntityRenderersEvent.RegisterRenderers event){
        event.registerEntityRenderer(ModEntityType.FRYING_PAN.get(), FryingPanRenderer::new);
        event.registerEntityRenderer(ModEntityType.COSMIC_PAN.get(), FryingPanRenderer::new);

    }
}