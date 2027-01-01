package com.github.techno3d.starforge.data;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;

import javax.annotation.Nullable;

import com.github.techno3d.starforge.gems.InfusedGemItem;

import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.AdvancementRequirements;
import net.minecraft.advancements.AdvancementRewards;
import net.minecraft.advancements.Criterion;
import net.minecraft.advancements.critereon.RecipeUnlockedTrigger;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.enchantment.Enchantment;

/*
 * Read [SmithingTransformRecipeBuilder](net.minecraft.data.recipe.SmithingTransformRecipeBuilder) from net.minecraft.data.recipe to understand this better.
 * Basically just took that code, but the recipe uses ItemStacks so we can attach additional enchants on top of what was there previously
 */

public class InfusedGemSmithingBuilder {
    private final Ingredient template;
    private final Ingredient base;
    private final InfusedGemItem gem;
    private final RecipeCategory category;
    final @Nullable ResourceKey<Enchantment> override;
    private final Map<String, Criterion<?>> criteria = new LinkedHashMap<>();

    public InfusedGemSmithingBuilder(Ingredient template, Ingredient base, InfusedGemItem gem, @Nullable ResourceKey<Enchantment> override, RecipeCategory category) {
        this.category = category;
        this.template = template;
        this.base = base;
        this.gem = gem;
        this.override = override;
    }

    public InfusedGemSmithingBuilder(Ingredient base, InfusedGemItem gem, RecipeCategory category) {
        this.category = category;
        this.template = Ingredient.of(Items.AIR);
        this.base = base;
        this.gem = gem;
        this.override = null;
    }

    public InfusedGemSmithingBuilder unlocks(String key, Criterion<?> criterion) {
        this.criteria.put(key, criterion);
        return this;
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
        InfusedGemSmithingRecipe smithingtransformrecipe = new InfusedGemSmithingRecipe(this.template, this.base, this.gem, this.override == null ? Optional.empty() : Optional.of(this.override.location()));
        recipeOutput.accept(recipeId, smithingtransformrecipe, advancement$builder.build(recipeId.withPrefix("recipes/" + this.category.getFolderName() + "/")));
    }

    private void ensureValid(ResourceLocation location) {
        if (this.criteria.isEmpty()) {
            throw new IllegalStateException("No way of obtaining recipe " + location);
        }
    }
}
