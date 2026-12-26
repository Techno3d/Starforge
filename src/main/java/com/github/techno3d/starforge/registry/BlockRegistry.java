package com.github.techno3d.starforge.registry;

import com.github.techno3d.starforge.Starforge;
import com.github.techno3d.starforge.blocks.InfusingTableBlock;
import com.github.techno3d.starforge.gems.Gems;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;

public class BlockRegistry {
    // Used to register blocks
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(Starforge.MODID);
    public static final DeferredBlock<Block> RUBY_ORE = BLOCKS.registerSimpleBlock(Gems.RUBY.oreBlockName(), BlockBehaviour.Properties.of().sound(SoundType.STONE));

    // Creates a new Block with the id "starforge:example_block"
    public static final DeferredBlock<Block> EXAMPLE_BLOCK = BLOCKS.registerSimpleBlock(
        "example_block",
        BlockBehaviour.Properties.of().mapColor(MapColor.STONE)
    );

    public static final DeferredBlock<InfusingTableBlock> INFUSING_TABLE = BLOCKS.registerBlock(
            "infusing_table", (props) -> new InfusingTableBlock(props), BlockBehaviour.Properties.of().mapColor(MapColor.STONE));


    public static void register(IEventBus bus) {
        BLOCKS.register(bus);
    }
}
