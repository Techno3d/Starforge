package com.github.techno3d.starforge.data;

import com.github.techno3d.starforge.registry.ComponentsRegistry;
import com.github.techno3d.starforge.registry.RecipeSerializerRegistry;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CraftingBookCategory;
import net.minecraft.world.item.crafting.CraftingInput;
import net.minecraft.world.item.crafting.CustomRecipe;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.level.Level;

public class GemInfusionRecipe extends CustomRecipe {
    private final Ingredient inputGem;
    private final ItemStack result;
    private final CraftingBookCategory category;

    public GemInfusionRecipe(Ingredient input_gem, ItemStack result, CraftingBookCategory category) {
        super(category);
        this.inputGem = input_gem;
        this.result = result;
        this.category = category;
    }

    @Override
    public ItemStack assemble(CraftingInput input, Provider registries) {
        ItemStack gem = input.getItem(0);
        ItemStack output = gem.transmuteCopy(result.getItem(), 1);
        int currentLevel = gem.getOrDefault(ComponentsRegistry.INFUSION_LEVEL.get(), 0);
        output.set(ComponentsRegistry.INFUSION_LEVEL.get(), currentLevel + 1);
        output.set(DataComponents.ENCHANTMENT_GLINT_OVERRIDE, true);
        return output;
    }

    @Override
    public boolean canCraftInDimensions(int width, int height) {
        return width == 1 && height == 1;
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return RecipeSerializerRegistry.GEM_INFUSION.get();
    }

    @Override
    public boolean matches(CraftingInput input, Level level) {
        ItemStack gem = input.getItem(0);
        return inputGem.test(gem) && gem.getCount() == 1;
    }

    static Ingredient getInputGem(GemInfusionRecipe recipe) {
        return recipe.inputGem;
    }

    static ItemStack getResult(GemInfusionRecipe recipe) {
        return recipe.result;
    }

    static CraftingBookCategory getCategory(GemInfusionRecipe recipe) {
        return recipe.category;
    }

    public static class Serializer implements RecipeSerializer<GemInfusionRecipe> {
        // public static final StreamCodec STREAM_CODEC = StreamCodec.of();
        public static final StreamCodec<RegistryFriendlyByteBuf, GemInfusionRecipe> STREAM_CODEC = StreamCodec.composite(
            Ingredient.CONTENTS_STREAM_CODEC, GemInfusionRecipe::getInputGem,
            ItemStack.STREAM_CODEC, GemInfusionRecipe::getResult,
            CraftingBookCategory.STREAM_CODEC, GemInfusionRecipe::getCategory,
            GemInfusionRecipe::new
        );

        public static final MapCodec<GemInfusionRecipe> MAP_CODEC = RecordCodecBuilder.mapCodec(
            (codec) -> codec.group(
                Ingredient.CODEC.fieldOf("inputGem").forGetter(recipe -> recipe.inputGem),
                ItemStack.STRICT_CODEC.fieldOf("result").forGetter(recipe -> recipe.result),
                CraftingBookCategory.CODEC.fieldOf("category").forGetter(recipe -> recipe.category)
            ).apply(codec, GemInfusionRecipe::new)
        );

        @Override
        public MapCodec<GemInfusionRecipe> codec() {
            return MAP_CODEC;
        }

        @Override
        public StreamCodec<RegistryFriendlyByteBuf, GemInfusionRecipe> streamCodec() {
            return STREAM_CODEC;
        }

    }
    
}
