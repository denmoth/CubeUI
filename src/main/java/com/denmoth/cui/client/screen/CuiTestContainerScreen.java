package com.denmoth.cui.client.screen;

import com.denmoth.cui.api.widget.CuiButton;
import com.denmoth.cui.common.menu.TestMenu;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

public class CuiTestContainerScreen extends CuiContainerScreen<TestMenu> {

    public CuiTestContainerScreen(TestMenu menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title);
        this.imageWidth = 176;
        this.imageHeight = 166;
    }

    @Override
    protected void init() {
        super.init();
        
        int x = (this.width - this.imageWidth) / 2;
        int y = (this.height - this.imageHeight) / 2;

        // We can still add buttons!
        this.addRenderableWidget(new CuiButton(x + 7, y + 20, 80, 20, Component.literal("Action"), btn -> {
            System.out.println("Button Clicked!");
        }));

        // Slots are NOT added here. 
        // They are rendered automatically because they are in TestMenu.
    }
}