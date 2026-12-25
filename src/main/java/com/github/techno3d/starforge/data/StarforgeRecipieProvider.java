package com.github.techno3d.starforge.data;

import java.util.concurrent.CompletableFuture;

import com.github.techno3d.starforge.Starforge;
import com.github.techno3d.starforge.registry.ItemRegistry;

import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.SmithingTransformRecipeBuilder;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;

public class StarforgeRecipieProvider extends RecipeProvider {
    public StarforgeRecipieProvider(PackOutput output, CompletableFuture<Provider> registries) {
        super(output, registries);
    }

    @Override
    protected void buildRecipes(RecipeOutput output) {
        // Add your recipes here.
        new SmithingTransformRecipeBuilder(Ingredient.of(Items.AIR), Ingredient.of(Items.DIAMOND_SWORD), Ingredient.of(ItemRegistry.RUBY), RecipeCategory.COMBAT, Items.DIAMOND_SWORD)
            .unlocks("has_ruby", has(ItemRegistry.RUBY))
            .save(output, Starforge.MODID + ":ruby_upgrade");
    }
}
