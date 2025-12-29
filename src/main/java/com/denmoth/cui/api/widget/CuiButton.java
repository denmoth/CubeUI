package com.denmoth.cui.api.widget;

import com.denmoth.cui.api.theme.ICuiTheme;
import com.denmoth.cui.client.render.CuiRenderHelper;
import com.denmoth.cui.core.theme.ThemeManager;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.network.chat.Component;

public class CuiButton extends Button {

    public CuiButton(int x, int y, int width, int height, Component message, OnPress onPress) {
        super(x, y, width, height, message, onPress, DEFAULT_NARRATION);
    }

    @Override
    public void renderWidget(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        ICuiTheme theme = ThemeManager.getTheme();
        
        // FIX: Visual hover only triggers on mouse over, ignores focus (click state)
        boolean hovered = this.isHovered; 
        
        int[] uvs = theme.getButtonUVs(hovered, !this.active);

        CuiRenderHelper.drawSplitButton(
            graphics,
            theme.getAtlasTexture(),
            getX(), getY(),
            width, height,
            uvs[0], uvs[1], 
            uvs[2], uvs[3], 
            uvs[4], uvs[5]  
        );

        int color = theme.getTextColor(hovered);
        int textY = getY() + (height - 8) / 2;
        graphics.drawCenteredString(Minecraft.getInstance().font, getMessage(), getX() + width / 2, textY, color);
    }
}