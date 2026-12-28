package com.github.techno3d.starforge.data;

import java.util.LinkedHashMap;
import java.util.Map;

import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementRequirements;
import net.minecraft.advancements.AdvancementRewards;
import net.minecraft.advancements.Criterion;
import net.minecraft.advancements.critereon.RecipeUnlockedTrigger;
import net.minecraft.data.recipes.RecipeBuilder;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;

/*
 * Read [SmithingTransformRecipeBuilder](net.minecraft.data.recipe.SmithingTransformRecipeBuilder) from net.minecraft.data.recipe to understand this better.
 * Basically just took that code, but the recipe uses ItemStacks so we can attach additional enchants on top of what was there previously
 */

public class GemInfusingRecipeBuilder implements RecipeBuilder {
    private final Ingredient inputGem;
    private final ItemStack result;
    private final Map<String, Criterion<?>> criteria = new LinkedHashMap<>();

    public GemInfusingRecipeBuilder(Ingredient inputGem, ItemStack result) {
        this.inputGem = inputGem;
        this.result = result;
    }

    public void save(RecipeOutput recipeOutput, String recipeId) {
        this.save(recipeOutput, ResourceLocation.parse(recipeId));
    }

    public void save(RecipeOutput recipeOutput, ResourceLocation recipeId) {
        this.ensureValid(recipeId);
        Advancement.Builder advancement$builder = recipeOutput.advancement()
            .addCriterion("has_the_recipe", RecipeUnlockedTrigger.unlocked(recipeId))
            .rewards(AdvancementRewards.Builder.recipe(recipeId))
            .requirements(AdvancementRequirements.Strategy.OR);
        this.criteria.forEach(advancement$builder::addCriterion);
        GemInfusingRecipe gemInfusionRecipe = new GemInfusingRecipe(inputGem, result);
        recipeOutput.accept(recipeId, gemInfusionRecipe, advancement$builder.build(recipeId.withPrefix("recipes/" + RecipeCategory.TOOLS.getFolderName() + "/")));
    }

    private void ensureValid(ResourceLocation location) {
        if (this.criteria.isEmpty()) {
            throw new IllegalStateException("No way of obtaining recipe " + location);
        }
    }

    @Override
    public Item getResult() {
        return result.getItem();
    }

    @Override
    public RecipeBuilder group(String arg0) {
        return this;
    }

    @Override
    public RecipeBuilder unlockedBy(String name, Criterion<?> criterion) {
        this.criteria.put(name, criterion);
        return this;
    }
}
