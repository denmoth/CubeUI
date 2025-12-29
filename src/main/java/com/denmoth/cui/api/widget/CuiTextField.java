package com.denmoth.cui.api.widget;

import com.denmoth.cui.api.theme.ICuiTheme;
import com.denmoth.cui.client.render.CuiRenderHelper;
import com.denmoth.cui.core.theme.ThemeManager;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.network.chat.Component;

public class CuiTextField extends EditBox {

    private Component placeholder = null;

    public CuiTextField(Font font, int x, int y, int width, int height, Component message) {
        super(font, x, y, width, height, message);
        this.setBordered(false); // We handle the border rendering
    }

    public void setPlaceholder(Component placeholder) {
        this.placeholder = placeholder;
    }

    @Override
    public void renderWidget(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        if (!isVisible()) return;

        ICuiTheme theme = ThemeManager.getTheme();
        boolean focused = isFocused();
        int[] uv = theme.getFieldUVs(focused);

        // 1. Draw Background (3-slice: Left, Tiled Center, Right)
        CuiRenderHelper.drawSplitButton(
            graphics,
            theme.getAtlasTexture(),
            getX(), getY(),
            width, height,
            uv[0], uv[1], 
            uv[2], uv[3], 
            uv[4], uv[5]  
        );

        // 2. Calculate Offsets
        // Font height is usually 8 (9 with shadow). 
        // For 20px height: (20 - 8) / 2 = 6px padding top.
        int xOffset = 5;
        int yOffset = (this.height - 8) / 2; 

        // 3. Render Text (Vanilla logic)
        // We shift the pose so vanilla render writes inside our padding
        graphics.pose().pushPose();
        graphics.pose().translate(xOffset, yOffset, 0); 
        
        int color = this.active ? 0xE0E0E0 : 0x707070;
        this.setTextColor(color);
        
        super.renderWidget(graphics, mouseX, mouseY, partialTick);
        
        graphics.pose().popPose();

        // 4. Render Placeholder
        // Condition: Text is empty. (We allow showing it even if focused, until user types)
        if (this.getValue().isEmpty() && this.placeholder != null) {
            // Draw relative to widget position + offsets
            graphics.drawString(
                Minecraft.getInstance().font, 
                this.placeholder, 
                getX() + xOffset, 
                getY() + yOffset, 
                0x808080, // Grey color
                false
            );
        }
    }
}