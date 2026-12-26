package com.github.techno3d.starforge.data;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import com.github.techno3d.starforge.Starforge;
import com.github.techno3d.starforge.gems.Gems;
import com.github.techno3d.starforge.gems.InfusedGemItem;
import com.github.techno3d.starforge.registry.ComponentsRegistry;
import com.github.techno3d.starforge.registry.RecipeSerializerRegistry;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;

import io.netty.buffer.ByteBuf;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.SmithingRecipe;
import net.minecraft.world.item.crafting.SmithingRecipeInput;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.EnchantmentInstance;
import net.minecraft.world.level.Level;

/*
 * Read [SmithingTransformRecipe](net.minecraft.data.recipe.SmithingTransformRecipe) from net.minecraft.data.recipe to understand this better.
 * Basically just took that code, but the recipe uses ItemStacks so we can attach additional enchants on top of what was there previously
 */

public class InfusedGemSmithingRecipe implements SmithingRecipe {
    final Ingredient template;
    final Ingredient base;
    final InfusedGemItem gem;
    final Optional<ResourceLocation> override;
    final ItemStack result;

    public InfusedGemSmithingRecipe(Ingredient template, Ingredient base, InfusedGemItem infused_gem, Optional<ResourceLocation> override) {
        this.template = template;
        this.base = base;
        this.gem = infused_gem;
        this.override = override;
        
        // cursed and can crash
        this.result = base.getItems()[0];
    }

    public InfusedGemSmithingRecipe(Ingredient base, InfusedGemItem infused_gem) {
        this(Ingredient.of(Items.AIR), base, infused_gem, null);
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
        if(override.isEmpty() && this.gem.gemType() != Gems.DIAMOND) {
            ResourceKey<Enchantment>[] availableEnchants = this.gem.possibleEnchants();
            List<EnchantmentInstance> validEnchants = EnchantmentHelper.getAvailableEnchantmentResults(infusion_level, itemstack, Arrays.stream(availableEnchants).map((elem) -> registries.holderOrThrow(elem)));
            for (EnchantmentInstance enchantmentInstance : validEnchants) {
                itemstack.enchant(enchantmentInstance.enchantment, infusion_level);
            }
        }  else if (this.gem.gemType() == Gems.DIAMOND) {
            // Enchantments.enchantments(null)
        } else {
            itemstack.enchant(registries.holderOrThrow(ResourceKey.create(Registries.ENCHANTMENT, override.get())), infusion_level);
        }
        Starforge.LOGGER.debug("hi");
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
        private static final StreamCodec<ByteBuf, Optional<ResourceLocation>> OPT_RESOURCE_LOCATION_STREAM_CODEC = ByteBufCodecs.optional(ResourceLocation.STREAM_CODEC);
        private static final MapCodec<InfusedGemSmithingRecipe> CODEC = RecordCodecBuilder.mapCodec(
            (codec) -> codec.group(
                        Ingredient.CODEC.fieldOf("template").forGetter(recipe -> recipe.template),
                        Ingredient.CODEC.fieldOf("base").forGetter(recipe -> recipe.base),
                        ItemStack.STRICT_CODEC.fieldOf("gem").forGetter(recipe -> recipe.gem.getDefaultInstance()),
                        ResourceLocation.CODEC.optionalFieldOf("override").forGetter(recipe -> recipe.override)
                    )
                    .apply(codec, (template, base, gem, override) -> new InfusedGemSmithingRecipe(template, base, (InfusedGemItem)gem.getItem(), override))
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
            Starforge.LOGGER.warn("HELP ME");
            Ingredient ingredient = Ingredient.CONTENTS_STREAM_CODEC.decode(buffer);
            Starforge.LOGGER.warn("Starforge - 1");
            Ingredient ingredient1 = Ingredient.CONTENTS_STREAM_CODEC.decode(buffer);
            Starforge.LOGGER.warn("Starforge - 2");
            ItemStack gem = ItemStack.STREAM_CODEC.decode(buffer);
            Starforge.LOGGER.warn("Starforge - 3");
            Optional<ResourceLocation> override_loc = OPT_RESOURCE_LOCATION_STREAM_CODEC.decode(buffer);
            Starforge.LOGGER.warn("Starforge - 4");
            return new InfusedGemSmithingRecipe(ingredient, ingredient1, (InfusedGemItem)gem.getItem(), override_loc);
        }

        private static void toNetwork(RegistryFriendlyByteBuf buffer, InfusedGemSmithingRecipe recipe) {
            Ingredient.CONTENTS_STREAM_CODEC.encode(buffer, recipe.template);
            Ingredient.CONTENTS_STREAM_CODEC.encode(buffer, recipe.base);
            ItemStack.STREAM_CODEC.encode(buffer, recipe.gem.getDefaultInstance());
            OPT_RESOURCE_LOCATION_STREAM_CODEC.encode(buffer, recipe.override);
        }
    }
    
}
