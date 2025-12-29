package com.denmoth.cui.api.widget;

import com.denmoth.cui.api.theme.ICuiTheme;
import com.denmoth.cui.client.render.CuiRenderHelper;
import com.denmoth.cui.core.theme.ThemeManager;
import net.minecraft.client.gui.GuiGraphics;

public class CuiPanel extends CuiWidget {
    
    public CuiPanel(int x, int y, int width, int height) {
        super(x, y, width, height);
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        if (!visible) return;

        ICuiTheme theme = ThemeManager.getTheme();
        int[] uvs = theme.getPanelUVs();

        CuiRenderHelper.drawSplitPanel(
            graphics, 
            theme.getAtlasTexture(), 
            this.x, 
            this.y, 
            this.width, 
            this.height, 
            uvs[0], uvs[1], // TL
            uvs[2], uvs[3], // TR
            uvs[4], uvs[5], // BL
            uvs[6], uvs[7], // BR
            4 // Corner Size (border thickness)
        );
    }
}