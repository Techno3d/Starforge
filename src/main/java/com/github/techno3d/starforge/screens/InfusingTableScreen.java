package com.github.techno3d.starforge.screens;

import com.github.techno3d.starforge.menus.InfusingTableMenu;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;

public class InfusingTableScreen extends AbstractContainerScreen<InfusingTableMenu>{

    public static final ResourceLocation TEXTURE = ResourceLocation.fromNamespaceAndPath("starforge", "textures/gui/container/infusing_table.png");

    public InfusingTableScreen(InfusingTableMenu menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title);
        //TODO Auto-generated constructor stub
    }

    @Override
    protected void init() {
        // TODO Auto-generated method stub
        super.init();
        Button infuseButton = Button.builder(Component.literal("Infuse"), button -> {
            minecraft.gameMode.handleInventoryButtonClick(menu.containerId, 0);
        }).bounds(leftPos + 105, topPos+33, 50, 20).build();
        addRenderableWidget(infuseButton);
    }

    @Override
    protected void renderBg(GuiGraphics guiGraphics, float arg1, int arg2, int arg3) {
        // TODO Auto-generated method stub
        guiGraphics.blit(TEXTURE ,leftPos, topPos, 0, 0, imageWidth, imageHeight);
        
    }

    @Override
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        // TODO Auto-generated method stub
        super.render(guiGraphics, mouseX, mouseY, partialTick);
        renderTooltip(guiGraphics, mouseX, mouseY);
    }
    
}
