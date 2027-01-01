package com.github.techno3d.starforge.data;

import java.util.concurrent.CompletableFuture;

import org.jetbrains.annotations.Nullable;

import com.github.techno3d.starforge.gems.Gems;

import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

public class StarforgeItemTagProvider extends ItemTagsProvider {

    public StarforgeItemTagProvider(PackOutput output, CompletableFuture<Provider> lookupProvider,
            CompletableFuture<TagLookup<Block>> blockTags, String modId,
            @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, blockTags, modId, existingFileHelper);
        //TODO Auto-generated constructor stub
    }

    @Override
    protected void addTags(Provider arg0) {
        for (Gems gem: Gems.values()) {
            
            tag(Tags.Items.GEMS).add(gem.getInfusedGem().asItem());
            
            tag(Tags.Items.GEMS).add(gem.getGem());
            
        }
    }
    
}
