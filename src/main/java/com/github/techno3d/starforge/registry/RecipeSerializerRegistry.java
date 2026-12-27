package com.github.techno3d.starforge.registry;

import com.github.techno3d.starforge.Starforge;
import com.github.techno3d.starforge.data.GemInfusionRecipe;
import com.github.techno3d.starforge.data.InfusedGemSmithingRecipe;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class RecipeSerializerRegistry {
    public static final DeferredRegister<RecipeSerializer<?>> SERIALIZERS = DeferredRegister.create(Registries.RECIPE_SERIALIZER, Starforge.MODID);

    public static final DeferredHolder<RecipeSerializer<?>, InfusedGemSmithingRecipe.Serializer> INFUSED_GEM_SMITHING = SERIALIZERS.register(
        "infused_gem_smithing", 
        () -> RecipeSerializer.register("infused_gem_smithing", new InfusedGemSmithingRecipe.Serializer())
    );

    public static final DeferredHolder<RecipeSerializer<?>, GemInfusionRecipe.Serializer> GEM_INFUSION = SERIALIZERS.register(
        "gem_infusion", 
        () -> RecipeSerializer.register("infused_gem_smithing", new GemInfusionRecipe.Serializer())
    );

    public static void register(IEventBus bus) {
        SERIALIZERS.register(bus);
    }
}
