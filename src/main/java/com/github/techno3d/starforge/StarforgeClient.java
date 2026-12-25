package com.github.techno3d.starforge;

import com.github.techno3d.starforge.registry.MenuRegistry;
import com.github.techno3d.starforge.screens.InfusingTableScreen;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;

@EventBusSubscriber(modid = Starforge.MODID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class StarforgeClient {
    @SubscribeEvent
    public static void registerMenuScreen(RegisterMenuScreensEvent event) {
        event.register(MenuRegistry.INFUSING_TABLE.get(), InfusingTableScreen::new);
    }
}
