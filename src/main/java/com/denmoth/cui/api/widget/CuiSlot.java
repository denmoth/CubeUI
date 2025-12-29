package com.denmoth.cui.api.widget;

import com.denmoth.cui.api.theme.ICuiTheme;
import com.denmoth.cui.client.render.CuiRenderHelper;
import com.denmoth.cui.core.theme.ThemeManager;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.item.ItemStack;

public class CuiSlot extends CuiWidget {

    private ItemStack itemStack = ItemStack.EMPTY;

    public CuiSlot(int x, int y) {
        super(x, y, 18, 18);
    }

    public void setItem(ItemStack stack) {
        this.itemStack = stack;
    }

    public ItemStack getItem() {
        return itemStack;
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        if (!visible) return;

        ICuiTheme theme = ThemeManager.getTheme();
        int[] uv = theme.getSlotUV();

        // 1. Background (18x18)
        CuiRenderHelper.drawTexture(graphics, theme.getAtlasTexture(), x, y, uv[0], uv[1], width, height);

        // 2. Item (16x16 at +1 offset)
        if (!itemStack.isEmpty()) {
            CuiRenderHelper.drawItem(graphics, itemStack, x + 1, y + 1);
        }

        // 3. Highlight (Inner 16x16 only)
        // Check hover logic is still based on the full 18x18 widget area, 
        // but we draw the highlight only on the inner part.
        if (isHovered(mouseX, mouseY)) {
            graphics.pose().pushPose();
            graphics.pose().translate(0, 0, 100); // Z-Index 100
            
            // Draw strictly inside the 1px border
            // x+1 to x+17 = 16 pixels width
            graphics.fillGradient(x + 1, y + 1, x + width - 1, y + height - 1, 0x80FFFFFF, 0x80FFFFFF);
            
            graphics.pose().popPose();
        }
    }

    public void renderTooltip(GuiGraphics graphics, int mouseX, int mouseY) {
        if (visible && isHovered(mouseX, mouseY) && !itemStack.isEmpty()) {
            CuiRenderHelper.drawItemTooltip(graphics, Minecraft.getInstance().font, itemStack, mouseX, mouseY);
        }
    }
}