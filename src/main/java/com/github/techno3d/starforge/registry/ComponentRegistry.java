package com.github.techno3d.starforge.registry;

import java.util.function.Supplier;

import com.github.techno3d.starforge.Starforge;
import com.mojang.serialization.Codec;

import net.minecraft.core.component.DataComponentType;
import net.minecraft.network.codec.ByteBufCodecs;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ComponentRegistry {
    // Used to register data components
    public static final DeferredRegister.DataComponents COMPONENTS = DeferredRegister.createDataComponents(Starforge.MODID);

    public static final Supplier<DataComponentType<Integer>> INFUSION_LEVEL = COMPONENTS.registerComponentType(
        "infusion_level",
        builder -> builder.persistent(Codec.INT).networkSynchronized(ByteBufCodecs.VAR_INT)
    );

    public static void register(IEventBus bus) {
        COMPONENTS.register(bus);
    }
}
