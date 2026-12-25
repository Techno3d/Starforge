package com.github.techno3d.starforge.menus;

import com.github.techno3d.starforge.registry.BlockRegistry;
import com.github.techno3d.starforge.registry.ComponentRegistry;
import com.github.techno3d.starforge.registry.MenuRegistry;

import net.minecraft.core.component.DataComponents;
import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.common.Tags;

public class InfusingTableMenu extends AbstractContainerMenu {
    SimpleContainer gemSlot = new SimpleContainer(1);
    ContainerLevelAccess cla;

    public InfusingTableMenu(int id, Inventory playerInventory, ContainerLevelAccess access) {
        super(MenuRegistry.INFUSING_TABLE.get(), id);
        cla = access;
        addSlot(new GemSlot(gemSlot, 0, 80, 35));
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
        // TODO Auto-generated method stub
        return ItemStack.EMPTY;
    }

    @Override
    public boolean stillValid(Player arg0) {
        // TODO Auto-generated method stub
        return super.stillValid(cla, arg0, BlockRegistry.INFUSING_TABLE.get());
    }

    @Override
    public void removed(Player player) {
        // TODO Auto-generated method stub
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
        int currentLevel = gem.getOrDefault(ComponentRegistry.INFUSION_LEVEL.get(), 0);
        int calcCost = currentLevel + 1;
        if (player.experienceLevel < calcCost) return false;
        gem.set(ComponentRegistry.INFUSION_LEVEL.get(), currentLevel + 1);
        gem.set(DataComponents.ENCHANTMENT_GLINT_OVERRIDE, true);


        player.giveExperienceLevels(-calcCost);
        return true;
    }

    
    
}
 class GemSlot extends  Slot {

    public GemSlot(Container container, int slot, int x, int y) {
        super(container, slot, x, y);
        //TODO Auto-generated constructor stub
    }

    @Override
    public boolean mayPlace(ItemStack stack) {
        return stack.is(Tags.Items.GEMS);
    }

    @Override
    public int getMaxStackSize() {
        // TODO Auto-generated method stub
        return 1;
    }
    

}