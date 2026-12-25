package com.github.techno3d.starforge.registry;

import java.util.function.Supplier;

import com.github.techno3d.starforge.Starforge;
import com.github.techno3d.starforge.menus.InfusingTableMenu;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.inventory.MenuType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

public class MenuRegistry {
    // Used to register menus
    public static final DeferredRegister<MenuType<?>> MENUS = DeferredRegister.create(Registries.MENU, Starforge.MODID);

    public static final Supplier<MenuType<InfusingTableMenu>> INFUSING_TABLE = MENUS.register(
        "infusing_table",
        () -> new MenuType<InfusingTableMenu>(InfusingTableMenu::new, FeatureFlags.DEFAULT_FLAGS)
    );

    public static void register(IEventBus bus) {
        MENUS.register(bus);
    }
}
