package com.denmoth.cui.client.screen;

import com.denmoth.cui.api.widget.CuiButton;
import com.denmoth.cui.api.widget.CuiPanel;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class CuiEditorScreen extends Screen {
    
    public CuiEditorScreen() {
        super(Component.literal("CubeUI Editor"));
    }

    @Override
    protected void init() {
        int w = 220;
        int h = 180;
        int x = (width - w) / 2;
        int y = (height - h) / 2;

        this.addRenderableWidget(new CuiPanel(x, y, w, h));

        this.addRenderableWidget(new CuiButton(x + 10, y + 50, 80, 20, Component.literal("Test"), btn -> {}));

        // Back button
        this.addRenderableWidget(new CuiButton(x + 10, y + h - 30, 60, 20, Component.literal("Back"), btn -> {
            this.minecraft.setScreen(new CuiModMenuScreen());
        }));
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        this.renderBackground(graphics);
        super.render(graphics, mouseX, mouseY, partialTick);
        graphics.drawCenteredString(font, title, width / 2, 10, 0xFFFFFF);
    }
}