package com.github.techno3d.starforge.data;

import java.util.concurrent.CompletableFuture;

import com.github.techno3d.starforge.Starforge;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.TagsProvider;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.data.event.GatherDataEvent;

public class DataGen {
    @SubscribeEvent
    public static void gatherData(GatherDataEvent event) {
        DataGenerator generator = event.getGenerator();
        PackOutput output = generator.getPackOutput();
        CompletableFuture<HolderLookup.Provider> lookupProvider = event.getLookupProvider();

        generator.addProvider(event.includeServer(), new StarforgeRecipieProvider(output, lookupProvider));
        generator.addProvider(event.includeServer(), new StarforgeItemTagProvider(output, lookupProvider, CompletableFuture.completedFuture(TagsProvider.TagLookup.empty()), Starforge.MODID, event.getExistingFileHelper()));
    }
}
