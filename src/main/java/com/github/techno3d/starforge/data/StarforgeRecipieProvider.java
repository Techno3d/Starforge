package com.github.techno3d.starforge.data;

import java.util.concurrent.CompletableFuture;

import com.github.techno3d.starforge.Starforge;
import com.github.techno3d.starforge.gems.Gems;
import com.github.techno3d.starforge.registry.ItemRegistry;

import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.enchantment.Enchantments;

public class StarforgeRecipieProvider extends RecipeProvider {
    public StarforgeRecipieProvider(PackOutput output, CompletableFuture<Provider> registries) {
        super(output, registries);
    }

    @Override
    protected void buildRecipes(RecipeOutput output) {
        // Add your recipes here.
        new InfusedGemSmithingBuilder(Ingredient.of(Items.DIAMOND_SWORD), ItemRegistry.INFUSED_RUBY.get(), RecipeCategory.COMBAT)
            .unlocks("has_ruby", has(ItemRegistry.RUBY))
            .save(output, Starforge.MODID + ":ruby_upgrade_sword");
        new InfusedGemSmithingBuilder(Ingredient.of(Items.DIAMOND_AXE), ItemRegistry.INFUSED_RUBY.get(), RecipeCategory.COMBAT)
            .unlocks("has_ruby", has(ItemRegistry.RUBY))
            .save(output, Starforge.MODID + ":ruby_upgrade_axe");
        new InfusedGemSmithingBuilder(Ingredient.of(Items.NETHERITE_UPGRADE_SMITHING_TEMPLATE), Ingredient.of(Items.DIAMOND_AXE), ItemRegistry.INFUSED_RUBY.get(), Enchantments.SHARPNESS, RecipeCategory.COMBAT)
            .unlocks("has_ruby", has(ItemRegistry.RUBY))
            .save(output, Starforge.MODID + ":ruby_upgrade_axe_sharpness");

        new GemInfusionRecipeBuilder(Ingredient.of(Items.DIAMOND, Gems.DIAMOND.getInfusedGem().get()), Gems.DIAMOND.getInfusedGem().toStack(), RecipeCategory.MISC)
            .unlocks("has_diamond", has(Items.DIAMOND))
            .save(output, Starforge.MODID + ":diamond_infusion");

        new GemInfusionRecipeBuilder(Ingredient.of(ItemRegistry.RUBY, Gems.RUBY.getInfusedGem().get()), Gems.RUBY.getInfusedGem().toStack(), RecipeCategory.MISC)
            .unlocks("has_ruby", has(ItemRegistry.RUBY))
            .save(output, Starforge.MODID + ":ruby_infusion");
    }
}
