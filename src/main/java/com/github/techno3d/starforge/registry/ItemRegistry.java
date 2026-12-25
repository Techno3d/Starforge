package com.github.techno3d.starforge.registry;


import com.github.techno3d.starforge.Starforge;
import com.github.techno3d.starforge.gems.GemItem;
import com.github.techno3d.starforge.gems.Gems;
import com.github.techno3d.starforge.gems.InfusedGemItem;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ItemRegistry {
    // Used to register items
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(Starforge.MODID);
    // Used to registar a tab in the creative menu
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, Starforge.MODID);

    // Creates a new BlockItem with the id "starforge:example_block"
    public static final DeferredItem<BlockItem> EXAMPLE_BLOCK_ITEM = ITEMS.registerSimpleBlockItem("example_block", BlockRegistry.EXAMPLE_BLOCK);

    public static final DeferredItem<GemItem> RUBY = ITEMS.registerItem(Gems.RUBY.regularName(), (props) -> new GemItem(props, Gems.RUBY), Gems.RUBY.itemProps());
    public static final DeferredItem<InfusedGemItem> INFUSED_RUBY = ITEMS.registerItem(Gems.RUBY.infusedName(), (props) -> new InfusedGemItem(props, Gems.RUBY), Gems.RUBY.itemProps());
    public static final DeferredItem<BlockItem> RUBY_ORE = ITEMS.registerSimpleBlockItem(BlockRegistry.RUBY_ORE);

    public static final DeferredItem<BlockItem> INFUSING_TABLE_ITEM = ITEMS.registerSimpleBlockItem("infusing_table", BlockRegistry.INFUSING_TABLE);

    // Creates a creative tab with the id "starforge:example_tab"
    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> EXAMPLE_TAB = CREATIVE_MODE_TABS.register("starforge", () -> CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.starforge")) //The language key for the title of your CreativeModeTab
            .icon(() -> RUBY.get().getDefaultInstance())
            .displayItems((parameters, output) -> {
                output.accept(RUBY.get()); // Add the example item to the tab. For your own tabs, this method is preferred over the event
                output.accept(INFUSED_RUBY.get());
                output.accept(RUBY_ORE.get());
            }).build()
        );

    public static void register(IEventBus bus) {
        ITEMS.register(bus);
        CREATIVE_MODE_TABS.register(bus);
    }
}
