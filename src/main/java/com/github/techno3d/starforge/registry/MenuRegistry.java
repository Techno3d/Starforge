package com.github.techno3d.starforge.registry;

import java.util.function.Supplier;

import com.github.techno3d.starforge.Starforge;
import com.github.techno3d.starforge.menus.InfusingTableMenu;
import com.github.techno3d.starforge.screens.InfusingTableScreen;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.inventory.MenuType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
import net.neoforged.neoforge.registries.DeferredRegister;

@EventBusSubscriber(modid = Starforge.MODID)
public class MenuRegistry {
    public static final DeferredRegister<MenuType<?>> MENUS = DeferredRegister.create(Registries.MENU, Starforge.MODID);

    // create a new menu?
    public static final Supplier<MenuType<InfusingTableMenu>> InfusingTableSuplier = MENUS.register("infusing_table", () -> new MenuType<InfusingTableMenu>(InfusingTableMenu::new, FeatureFlags.DEFAULT_FLAGS));

    public static void register(IEventBus bus) {
        MENUS.register(bus);
    }

    @SubscribeEvent
    public static void registerMenuScreen(RegisterMenuScreensEvent rmse) {
        rmse.register(InfusingTableSuplier.get(), InfusingTableScreen::new);
    }
}
