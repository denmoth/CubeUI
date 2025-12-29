package com.denmoth.cui.api.widget;

import com.denmoth.cui.api.theme.ICuiTheme;
import com.denmoth.cui.client.render.CuiRenderHelper;
import com.denmoth.cui.core.theme.ThemeManager;
import net.minecraft.client.gui.GuiGraphics;

public class CuiArrow extends CuiWidget {
    
    private float progress = 0.0f;

    public CuiArrow(int x, int y) {
        super(x, y, 24, 16);
    }

    public void setProgress(float progress) {
        this.progress = progress;
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        if (!visible) return;

        ICuiTheme theme = ThemeManager.getTheme();
        
        int[] emptyUV = theme.getArrowUV(false);
        CuiRenderHelper.drawTexture(graphics, theme.getAtlasTexture(), x, y, emptyUV[0], emptyUV[1], width, height);

        if (progress > 0) {
            int[] fullUV = theme.getArrowUV(true);
            CuiRenderHelper.drawProgress(graphics, theme.getAtlasTexture(), 
                x, y, 
                fullUV[0], fullUV[1], 
                width, height, 
                progress, true
            );
        }
    }
}