package com.github.techno3d.starforge.registry;

import java.util.function.Supplier;

import com.github.techno3d.starforge.Starforge;
import com.github.techno3d.starforge.data.GemInfusingRecipe;
import com.github.techno3d.starforge.data.InfusedGemSmithingRecipe;

import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class RecipeRegistry {
    public static final DeferredRegister<RecipeSerializer<?>> SERIALIZERS = DeferredRegister.create(Registries.RECIPE_SERIALIZER, Starforge.MODID);
    public static final DeferredRegister<RecipeType<?>> TYPES = DeferredRegister.create(Registries.RECIPE_TYPE, Starforge.MODID);

    public static final DeferredHolder<RecipeSerializer<?>, InfusedGemSmithingRecipe.Serializer> INFUSED_GEM_SMITHING = SERIALIZERS.register(
        "infused_gem_smithing", 
        () -> RecipeSerializer.register("infused_gem_smithing", new InfusedGemSmithingRecipe.Serializer())
    );

    public static Supplier<RecipeType<GemInfusingRecipe>> GEM_INFUSION_TYPE = TYPES.register(
        "gem_infusing", 
        RecipeType::simple
    );

    public static final DeferredHolder<RecipeSerializer<?>, GemInfusingRecipe.Serializer> GEM_INFUSION = SERIALIZERS.register(
        "gem_infusing", 
        () -> RecipeSerializer.register("gem_infusing", new GemInfusingRecipe.Serializer())
    );

    public static void register(IEventBus bus) {
        TYPES.register(bus);
        SERIALIZERS.register(bus);
    }
}
