package com.github.techno3d.starforge.menus;

import java.util.List;
import java.util.Optional;

import com.github.techno3d.starforge.Starforge;
import com.github.techno3d.starforge.data.GemInfusingRecipe;
import com.github.techno3d.starforge.registry.BlockRegistry;
import com.github.techno3d.starforge.registry.MenuRegistry;
import com.github.techno3d.starforge.registry.RecipeRegistry;

import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.SingleRecipeInput;
import net.minecraft.world.level.Level;

public class InfusingTableMenu extends AbstractContainerMenu {
    private SimpleContainer gemSlot = new SimpleContainer(1);
    private ContainerLevelAccess cla;
    private final Level level;

    public InfusingTableMenu(int id, Inventory playerInventory, ContainerLevelAccess access) {
        super(MenuRegistry.InfusingTableSuplier.get(), id);
        cla = access;
        this.level = playerInventory.player.level();
        addSlot(new GemSlot(gemSlot, 0, 80, 35, this.level));
        // this is cursed
        // extract this for other menus
        // draw inventory
        for (int i =0; i < 3; i++){
            for (int j = 0; j < 9; j++){
                addSlot(new Slot(playerInventory,j + i * 9 + 9, 8 + j *18, 84+ i * 18));

            }
        }
        // draw hotbar
        for (int j = 0; j < 9; j++){
                addSlot(new Slot(playerInventory,j, 8 + j *18, 142));

            } 

    }
    
    public InfusingTableMenu(int id, Inventory playerInventory) {
        this(id, playerInventory, ContainerLevelAccess.NULL);

    }

    @Override
    public ItemStack quickMoveStack(Player arg0, int arg1) {
        return ItemStack.EMPTY;
    }

    @Override
    public boolean stillValid(Player arg0) {
        return super.stillValid(cla, arg0, BlockRegistry.INFUSING_TABLE.get());
    }

    @Override
    public void removed(Player player) {
        super.removed(player);
        cla.execute((level, blockpos) -> {
            clearContainer(player, gemSlot);
        });
        
    }

    
    @Override
    public boolean clickMenuButton(Player player, int id) {
        if (id != 0) return  false;
        if (gemSlot.isEmpty()) return false;
        ItemStack gem = gemSlot.getItem(0);
        SingleRecipeInput input = new SingleRecipeInput(gem);
        List<RecipeHolder<GemInfusingRecipe>> infusion_recipes = level.getRecipeManager().getAllRecipesFor(RecipeRegistry.GEM_INFUSION_TYPE.get());
        Optional<RecipeHolder<GemInfusingRecipe>> candidateRecipe = infusion_recipes.stream().filter(
            (elem) -> elem.value().matches(input, level)
        ).findFirst();
        if(candidateRecipe.isEmpty()) return false;
        GemInfusingRecipe selectedRecipe = candidateRecipe.get().value();
        int calcCost = selectedRecipe.levelCost(gem);
        if (player.experienceLevel < calcCost) return false;
        gemSlot.setItem(0, selectedRecipe.assemble(input, player.registryAccess()));
        player.giveExperienceLevels(-calcCost);
        return true;
    }

    
    
}
 class GemSlot extends Slot {
    private final Level level;

    public GemSlot(Container container, int slot, int x, int y, Level level) {
        super(container, slot, x, y);
        this.level = level;
    }

    @Override
    public boolean mayPlace(ItemStack stack) {
        List<RecipeHolder<GemInfusingRecipe>> infusion_recipes = level.getRecipeManager().getAllRecipesFor(RecipeRegistry.GEM_INFUSION_TYPE.get());
        Starforge.LOGGER.debug("Length of recipe list: " + infusion_recipes.size());
        SingleRecipeInput input = new SingleRecipeInput(stack);
        for(int i = 0; i < infusion_recipes.size(); i++) {
            if(infusion_recipes.get(i).value().matches(input, level)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public int getMaxStackSize() {
        return 1;
    }
}