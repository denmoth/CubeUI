package com.denmoth.cui.client.screen;

import com.denmoth.cui.api.widget.CuiButton;
import com.denmoth.cui.api.widget.CuiPanel;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class CuiModMenuScreen extends Screen {

    public CuiModMenuScreen() {
        super(Component.literal("CubeUI Dev Menu"));
    }

    @Override
    protected void init() {
        int w = 200;
        int h = 160;
        int x = (width - w) / 2;
        int y = (height - h) / 2;

        this.addRenderableWidget(new CuiPanel(x, y, w, h));

        // Editor
        this.addRenderableWidget(new CuiButton(x + 50, y + 30, 100, 20, Component.literal("UI Editor"), btn -> {
            this.minecraft.setScreen(new CuiEditorScreen());
        }));

        // Widgets
        this.addRenderableWidget(new CuiButton(x + 50, y + 55, 100, 20, Component.literal("Widgets Debug"), btn -> {
            this.minecraft.setScreen(new CuiTestScreen());
        }));

        // Inventory (Sends Command!)
        CuiButton invBtn = new CuiButton(x + 50, y + 80, 100, 20, Component.literal("Inventory Test"), btn -> {
            this.onClose(); 
            if (this.minecraft.player != null) {
                // FIXED: Method name
                this.minecraft.player.connection.sendCommand("cui_inv");
            }
        });

        if (this.minecraft.level == null) {
            invBtn.active = false;
        }

        this.addRenderableWidget(invBtn);

        // Close
        this.addRenderableWidget(new CuiButton(x + 50, y + 120, 100, 20, Component.literal("Close"), btn -> {
            this.onClose();
        }));
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        this.renderBackground(graphics);
        super.render(graphics, mouseX, mouseY, partialTick);
        graphics.drawCenteredString(font, title, width / 2, (height - 160) / 2 + 10, 0xFFFFFF);
    }
}