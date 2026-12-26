package com.github.techno3d.starforge.data;

import com.github.techno3d.starforge.Starforge;
import com.github.techno3d.starforge.gems.InfusedGemItem;
import com.github.techno3d.starforge.registry.ComponentsRegistry;
import com.github.techno3d.starforge.registry.RecipeSerializerRegistry;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.SmithingRecipe;
import net.minecraft.world.item.crafting.SmithingRecipeInput;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.Level;

/*
 * Read [SmithingTransformRecipe](net.minecraft.data.recipe.SmithingTransformRecipe) from net.minecraft.data.recipe to understand this better.
 * Basically just took that code, but the recipe uses ItemStacks so we can attach additional enchants on top of what was there previously
 */

public class InfusedGemSmithingRecipe implements SmithingRecipe {
    final Ingredient template;
    final Ingredient base;
    final InfusedGemItem gem;
    final ItemStack result;

    public InfusedGemSmithingRecipe(Ingredient template, Ingredient base, InfusedGemItem infused_gem) {
        this.template = template;
        this.base = base;
        this.gem = infused_gem;
        
        // cursed and can crash
        this.result = base.getItems()[0];
    }

    // Literally checks if the inputed recipe matches this recipe
    @Override
    public boolean matches(SmithingRecipeInput input, Level level) {
        return this.template.test(input.template()) && this.base.test(input.base()) && isAdditionIngredient(input.addition());
    }

    @Override
    public ItemStack assemble(SmithingRecipeInput input, Provider registries) {
        ItemStack itemstack = input.base().transmuteCopy(this.result.getItem(), this.result.getCount());
        itemstack.applyComponents(this.result.getComponentsPatch());
        int infusion_level = input.addition().getOrDefault(ComponentsRegistry.INFUSION_LEVEL.get(), 1);
        itemstack.enchant(registries.holderOrThrow(Enchantments.SHARPNESS), infusion_level);
        Starforge.LOGGER.debug("hi");
        // TODO: use the provided gem to add enchants using some sort of component patch ig
        // My current plan is that the infused gems level is used as enchantment level, and gem type dictactes the type of enchant, though ig that depends on what enchants this item can take?
        return itemstack;
    }

    @Override
    public ItemStack getResultItem(Provider registries) {
        return this.result;
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return RecipeSerializerRegistry.INFUSED_GEM_SMITHING.get();
    }

    @Override
    public boolean isTemplateIngredient(ItemStack stack) {
        return this.template.test(stack);
    }

    @Override
    public boolean isBaseIngredient(ItemStack stack) {
        return this.base.test(stack);
    }

    @Override
    public boolean isAdditionIngredient(ItemStack stack) {
        // Should be covered by short circuiting
        if (stack == null || stack.getOrDefault(ComponentsRegistry.INFUSION_LEVEL.get(), 0) == 0) {
            return false;
        } else {
            return stack.getItem().equals(gem);
        }
    }

    public static class Serializer implements RecipeSerializer<InfusedGemSmithingRecipe> {
        private static final MapCodec<InfusedGemSmithingRecipe> CODEC = RecordCodecBuilder.mapCodec(
            (codec) -> codec.group(
                        Ingredient.CODEC.fieldOf("template").forGetter(recipe -> recipe.template),
                        Ingredient.CODEC.fieldOf("base").forGetter(recipe -> recipe.base),
                        ItemStack.STRICT_CODEC.fieldOf("gem").forGetter(recipe -> recipe.gem.getDefaultInstance())
                    )
                    .apply(codec, (template, base, gem) -> new InfusedGemSmithingRecipe(template, base, (InfusedGemItem)gem.getItem()))
        );
        public static final StreamCodec<RegistryFriendlyByteBuf, InfusedGemSmithingRecipe> STREAM_CODEC = StreamCodec.of(
            InfusedGemSmithingRecipe.Serializer::toNetwork, InfusedGemSmithingRecipe.Serializer::fromNetwork
        );

        @Override
        public MapCodec<InfusedGemSmithingRecipe> codec() {
            return CODEC;
        }

        @Override
        public StreamCodec<RegistryFriendlyByteBuf, InfusedGemSmithingRecipe> streamCodec() {
            return STREAM_CODEC;
        }

        private static InfusedGemSmithingRecipe fromNetwork(RegistryFriendlyByteBuf buffer) {
            Ingredient ingredient = Ingredient.CONTENTS_STREAM_CODEC.decode(buffer);
            Ingredient ingredient1 = Ingredient.CONTENTS_STREAM_CODEC.decode(buffer);
            ItemStack gem = ItemStack.STREAM_CODEC.decode(buffer);
            return new InfusedGemSmithingRecipe(ingredient, ingredient1, (InfusedGemItem)gem.getItem());
        }

        private static void toNetwork(RegistryFriendlyByteBuf buffer, InfusedGemSmithingRecipe recipe) {
            Ingredient.CONTENTS_STREAM_CODEC.encode(buffer, recipe.template);
            Ingredient.CONTENTS_STREAM_CODEC.encode(buffer, recipe.base);
            ItemStack.STREAM_CODEC.encode(buffer, recipe.gem.getDefaultInstance());
        }
    }
    
}
