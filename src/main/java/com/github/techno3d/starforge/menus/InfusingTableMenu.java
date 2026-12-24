package com.github.techno3d.starforge.menus;

import com.github.techno3d.starforge.Starforge;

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
        super(Starforge.InfusingTableSuplier.get(), id);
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
        return super.stillValid(cla, arg0, Starforge.INFUSING_TABLE.get());
    }

    @Override
    public void removed(Player player) {
        // TODO Auto-generated method stub
        super.removed(player);
        cla.execute((level, blockpos) -> {
            clearContainer(player, gemSlot);
        });
        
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
    

}