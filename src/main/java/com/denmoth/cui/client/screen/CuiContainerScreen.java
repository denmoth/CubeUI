package com.denmoth.cui.client.screen;

import com.denmoth.cui.api.theme.ICuiTheme;
import com.denmoth.cui.client.render.CuiRenderHelper;
import com.denmoth.cui.core.theme.ThemeManager;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.Slot;

public abstract class CuiContainerScreen<T extends AbstractContainerMenu> extends AbstractContainerScreen<T> {

    protected CuiContainerScreen(T menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title);
        this.imageWidth = 176;
        this.imageHeight = 166;
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        this.renderBackground(graphics);
        super.render(graphics, mouseX, mouseY, partialTick);
        
        // Render custom highlights AFTER items but BEFORE tooltips
        this.renderCustomHighlights(graphics, mouseX, mouseY);

        this.renderTooltip(graphics, mouseX, mouseY);
    }

    private void renderCustomHighlights(GuiGraphics graphics, int mouseX, int mouseY) {
        for (Slot slot : this.menu.slots) {
            // FIX: Check overlap only on the INNER 16x16 area.
            // Slot coordinates (slot.x, slot.y) point to the item position (inner part).
            if (isHovering(slot.x, slot.y, 16, 16, mouseX, mouseY)) {
                int screenX = this.leftPos + slot.x;
                int screenY = this.topPos + slot.y;
                
                graphics.pose().pushPose();
                // FIX: Reduced Z-Index from 400 to 100.
                // Enough to cover the slot item, but low enough to be under the dragged item.
                graphics.pose().translate(0, 0, 100); 
                
                // FIX: Draw 16x16 box strictly inside the border.
                graphics.fillGradient(screenX, screenY, screenX + 16, screenY + 16, 0x80FFFFFF, 0x80FFFFFF);
                graphics.pose().popPose();
            }
        }
    }

    @Override
    protected void renderBg(GuiGraphics graphics, float partialTick, int mouseX, int mouseY) {
        int x = this.leftPos;
        int y = this.topPos;

        ICuiTheme theme = ThemeManager.getTheme();
        int[] panelUV = theme.getPanelUVs();
        int[] slotUV = theme.getSlotUV();
        
        // Panel
        CuiRenderHelper.drawSplitPanel(
            graphics, 
            theme.getAtlasTexture(), 
            x, y, 
            this.imageWidth, this.imageHeight,
            panelUV[0], panelUV[1],
            panelUV[2], panelUV[3],
            panelUV[4], panelUV[5],
            panelUV[6], panelUV[7],
            4
        );

        // Slot Backgrounds (18x18, drawn at -1 offset relative to item)
        for (Slot slot : this.menu.slots) {
            int sx = x + slot.x - 1;
            int sy = y + slot.y - 1;

            CuiRenderHelper.drawTexture(
                graphics, 
                theme.getAtlasTexture(), 
                sx, sy, 
                slotUV[0], slotUV[1], 
                18, 18
            );
        }
    }
}