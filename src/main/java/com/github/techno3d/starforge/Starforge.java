package com.github.techno3d.starforge;

import org.slf4j.Logger;

import com.github.techno3d.starforge.registry.BlockRegistry;
import com.github.techno3d.starforge.registry.ComponentRegistry;
import com.github.techno3d.starforge.registry.ItemRegistry;
import com.github.techno3d.starforge.registry.MenuRegistry;
import com.mojang.logging.LogUtils;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;

@Mod(Starforge.MODID)
public class Starforge {
    public static final String MODID = "starforge";
    public static final Logger LOGGER = LogUtils.getLogger();

    public Starforge(IEventBus modEventBus, ModContainer modContainer) {
        // Register the Deferred Registers to the mod event bus so their contents get registered
        BlockRegistry.register(modEventBus);
        ItemRegistry.register(modEventBus);
        MenuRegistry.register(modEventBus);
        ComponentRegistry.register(modEventBus);

        modEventBus.addListener(this::commonSetup);

        // Register our mod's ModConfigSpec so that FML can create and load the config file for us
        modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }

    private void commonSetup(FMLCommonSetupEvent event) {
        LOGGER.info("Initializing Starforge probs");
    }
}
