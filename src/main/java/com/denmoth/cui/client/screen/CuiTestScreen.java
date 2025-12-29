package com.denmoth.cui.client.screen;

import com.denmoth.cui.api.widget.CuiArrow;
import com.denmoth.cui.api.widget.CuiButton;
import com.denmoth.cui.api.widget.CuiPanel;
import com.denmoth.cui.api.widget.CuiSlot;
import com.denmoth.cui.api.widget.CuiTextField;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Renderable;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public class CuiTestScreen extends Screen {
    
    private CuiArrow testArrow;

    public CuiTestScreen() {
        super(Component.literal("Widget Debug"));
    }

    @Override
    protected void init() {
        int w = 200;
        int h = 200; // Increased height
        int x = (width - w) / 2;
        int y = (height - h) / 2;

        this.addRenderableWidget(new CuiPanel(x, y, w, h));

        // --- Text Fields ---
        // 1. With Placeholder
        CuiTextField field1 = new CuiTextField(font, x + 10, y + 20, 150, 20, Component.empty());
        field1.setPlaceholder(Component.literal("Type something..."));
        field1.setResponder(val -> System.out.println("Field 1: " + val)); // Simple logic
        this.addRenderableWidget(field1);

        // 2. Empty / Standard
        CuiTextField field2 = new CuiTextField(font, x + 10, y + 50, 150, 20, Component.literal("Default Value"));
        this.addRenderableWidget(field2);

        // --- Other Widgets ---
        this.addRenderableWidget(new CuiButton(x + 10, y + 80, 80, 20, Component.literal("Normal"), btn -> {}));
        
        CuiButton disabled = new CuiButton(x + 100, y + 80, 80, 20, Component.literal("Disabled"), btn -> {});
        disabled.active = false;
        this.addRenderableWidget(disabled);

        CuiSlot slot1 = new CuiSlot(x + 20, y + 120);
        slot1.setItem(new ItemStack(Items.DIAMOND_SWORD));
        this.addRenderableWidget(slot1);

        CuiSlot slot2 = new CuiSlot(x + 40, y + 120);
        slot2.setItem(new ItemStack(Items.APPLE, 64));
        this.addRenderableWidget(slot2);

        this.testArrow = new CuiArrow(x + 90, y + 121);
        this.addRenderableWidget(this.testArrow);

        // Back Button
        this.addRenderableWidget(new CuiButton(x + 10, y + h - 30, 50, 20, Component.literal("< Back"), btn -> {
            this.minecraft.setScreen(new CuiModMenuScreen());
        }));
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        this.renderBackground(graphics);
        
        long time = System.currentTimeMillis() % 2000;
        if (testArrow != null) {
            testArrow.setProgress(time / 2000f);
        }

        super.render(graphics, mouseX, mouseY, partialTick);
        graphics.drawCenteredString(font, title, width / 2, (height - 200) / 2 + 5, 0xFFFFFF);

        for (Renderable widget : this.renderables) {
            if (widget instanceof CuiSlot slot) {
                slot.renderTooltip(graphics, mouseX, mouseY);
            }
        }
    }
}