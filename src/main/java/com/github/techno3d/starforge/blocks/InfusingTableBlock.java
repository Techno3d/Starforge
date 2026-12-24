package com.github.techno3d.starforge.blocks;

import com.github.techno3d.starforge.menus.InfusingTableMenu;
import com.mojang.serialization.MapCodec;
import net.minecraft.core.BlockPos;

import net.minecraft.network.chat.Component;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.inventory.CraftingMenu;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;

import javax.annotation.Nullable;


public class InfusingTableBlock extends Block {
    public static final MapCodec<InfusingTableBlock> CODEC = simpleCodec(InfusingTableBlock::new);
    private static final Component CONTAINER_TITLE = Component.translatable("container.enchanting");

    public InfusingTableBlock(Properties properties) {
        super(properties);
    }

    public MapCodec<? extends InfusingTableBlock> codec() {
        return CODEC;
    }


    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult) {
        if (level.isClientSide) {
            return InteractionResult.SUCCESS;
        } else {
            player.openMenu(state.getMenuProvider(level, pos));
            return InteractionResult.CONSUME;
        }
    }

    @Nullable
    protected MenuProvider getMenuProvider(BlockState state, Level level, BlockPos pos) {
        return new SimpleMenuProvider((p_52229_, p_52230_, p_52231_) -> new InfusingTableMenu(p_52229_, p_52230_, ContainerLevelAccess.create(level, pos)), CONTAINER_TITLE);
    }

}
