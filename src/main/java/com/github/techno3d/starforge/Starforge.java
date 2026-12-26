package com.github.techno3d.starforge;

import org.slf4j.Logger;

import com.github.techno3d.starforge.data.DataGen;
import com.github.techno3d.starforge.registry.BlockRegistry;
import com.github.techno3d.starforge.registry.ComponentsRegistry;
import com.github.techno3d.starforge.registry.ItemRegistry;
import com.github.techno3d.starforge.registry.MenuRegistry;
import com.github.techno3d.starforge.registry.RecipeSerializerRegistry;
import com.mojang.logging.LogUtils;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;

@Mod(Starforge.MODID)
public class Starforge {
    public static final String MODID = "starforge";
    public static final Logger LOGGER = LogUtils.getLogger();

    public Starforge(IEventBus modEventBus, ModContainer modContainer) {
        modEventBus.addListener(this::commonSetup);
        modEventBus.register(DataGen.class);
        RecipeSerializerRegistry.register(modEventBus);
        // Register the Deferred Register to the mod event bus so blocks get registered
        BlockRegistry.register(modEventBus);
        // Register the Deferred Register to the mod event bus so items get registered
        ItemRegistry.register(modEventBus);
        ComponentsRegistry.register(modEventBus);
        MenuRegistry.register(modEventBus);

        // Used to make sure SubscribeEvent annotated methods fire
        // NeoForge.EVENT_BUS.register(this);

        // Register our mod's ModConfigSpec so that FML can create and load the config file for us
        modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }

    private void commonSetup(FMLCommonSetupEvent event) {
        // Some common setup code
        LOGGER.info("Initializing Starforge probs");
    }

    /*
     * Keeping as an example for now

    // You can use SubscribeEvent and let the Event Bus discover methods to call
    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {
        // Do something when the server starts
        LOGGER.info("HELLO from server starting");
    }

    // You can use EventBusSubscriber to automatically register all static methods in the class annotated with @SubscribeEvent
    @EventBusSubscriber(modid = Starforge.MODID, bus = EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
    static class ClientModEvents {
        @SubscribeEvent
        static void onClientSetup(FMLClientSetupEvent event) {
            // Some client setup code
            LOGGER.info("HELLO FROM CLIENT SETUP");
            LOGGER.info("MINECRAFT NAME >> {}", Minecraft.getInstance().getUser().getName());
        }
    }
    */
}
