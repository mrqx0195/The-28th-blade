package net.mrqx.slashblade.teblade.client;

import mods.flammpfeil.slashblade.SlashBlade;
import net.mrqx.slashblade.teblade.compat.TEBladeCompatManager;
import net.mrqx.slashblade.teblade.event.registry.AdvanceSlashEffectRenderConsumerRegistryHandler;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;

@EventBusSubscriber(Dist.CLIENT)
public final class TEBladeClientHandler {
    @SubscribeEvent
    public static void onFMLCommonSetupEvent(FMLCommonSetupEvent event) {
        SlashBlade.MOD_EVENT_BUS.register(AdvanceSlashEffectRenderConsumerRegistryHandler.class);
    }

    @SubscribeEvent
    public static void doClientStuff(FMLClientSetupEvent event) {
        TEBladeCompatManager.clientInit(event);
    }
}
