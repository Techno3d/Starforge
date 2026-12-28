package com.github.techno3d.starforge.data;

import com.github.techno3d.starforge.Starforge;
import com.github.techno3d.starforge.registry.ComponentsRegistry;
import com.github.techno3d.starforge.registry.RecipeRegistry;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.crafting.SingleRecipeInput;
import net.minecraft.world.level.Level;
import net.minecraft.world.item.crafting.Recipe;

public class GemInfusingRecipe implements Recipe<SingleRecipeInput> {
    private final Ingredient inputGem;
    private final ItemStack result;

    public GemInfusingRecipe(Ingredient input_gem, ItemStack result) {
        this.inputGem = input_gem;
        this.result = result;
    }

    @Override
    public ItemStack assemble(SingleRecipeInput input, Provider registries) {
        ItemStack gem = input.getItem(0);
        ItemStack output = gem.transmuteCopy(result.getItem(), 1);
        int currentLevel = gem.getOrDefault(ComponentsRegistry.INFUSION_LEVEL.get(), 0);
        output.set(ComponentsRegistry.INFUSION_LEVEL.get(), currentLevel + 1);
        output.set(DataComponents.ENCHANTMENT_GLINT_OVERRIDE, true);
        return output;
    }

    public int levelCost(ItemStack stack) {
        int currentLevel = stack.getOrDefault(ComponentsRegistry.INFUSION_LEVEL.get(), 0);
        return currentLevel + 1;
    }

    @Override
    public boolean matches(SingleRecipeInput input, Level level) {
        ItemStack gem = input.getItem(0);
        Starforge.LOGGER.debug("Matching gem with: " + gem.getDisplayName().getString());
        return inputGem.test(gem);
    }


    @Override
    public boolean canCraftInDimensions(int width, int height) {
        return width == 1 && height == 1;
    }

    @Override
    public ItemStack getResultItem(Provider arg0) {
        return result;
    }

    @Override
    public RecipeType<?> getType() {
        return RecipeRegistry.GEM_INFUSION_TYPE.get();
    }

    @Override
    public RecipeSerializer<?> getSerializer() {
        return RecipeRegistry.GEM_INFUSION.get();
    }

    public static class Serializer implements RecipeSerializer<GemInfusingRecipe> {
        // public static final StreamCodec STREAM_CODEC = StreamCodec.of();
        public static final StreamCodec<RegistryFriendlyByteBuf, GemInfusingRecipe> STREAM_CODEC = StreamCodec.composite(
            Ingredient.CONTENTS_STREAM_CODEC, (recipe) -> recipe.inputGem,
            ItemStack.STREAM_CODEC, (recipe) -> recipe.result,
            GemInfusingRecipe::new
        );

        public static final MapCodec<GemInfusingRecipe> MAP_CODEC = RecordCodecBuilder.mapCodec(
            (codec) -> codec.group(
                Ingredient.CODEC.fieldOf("inputGem").forGetter(recipe -> recipe.inputGem),
                ItemStack.STRICT_CODEC.fieldOf("result").forGetter(recipe -> recipe.result)
            ).apply(codec, GemInfusingRecipe::new)
        );

        @Override
        public MapCodec<GemInfusingRecipe> codec() {
            return MAP_CODEC;
        }

        @Override
        public StreamCodec<RegistryFriendlyByteBuf, GemInfusingRecipe> streamCodec() {
            return STREAM_CODEC;
        }

    }
}
