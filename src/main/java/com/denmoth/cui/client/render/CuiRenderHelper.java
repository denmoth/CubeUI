package com.denmoth.cui.client.render;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;

import java.util.List;

public class CuiRenderHelper {

    public static final int ATLAS_WIDTH = 256;
    public static final int ATLAS_HEIGHT = 256;

    public static void drawTexture(GuiGraphics graphics, ResourceLocation texture, int x, int y, int u, int v, int width, int height) {
        graphics.blit(texture, x, y, u, v, width, height, ATLAS_WIDTH, ATLAS_HEIGHT);
    }

    public static void drawProgress(GuiGraphics graphics, ResourceLocation texture, int x, int y, int u, int v, int width, int height, float progress, boolean horizontal) {
        if (progress > 1.0f) progress = 1.0f;
        if (progress < 0.0f) progress = 0.0f;

        int drawnWidth = width;
        int drawnHeight = height;
        int textureU = u;
        int textureV = v;

        if (horizontal) {
            drawnWidth = (int) (width * progress);
        } else {
            int pHeight = (int) (height * progress);
            textureV = v + height - pHeight;
            y = y + height - pHeight;
            drawnHeight = pHeight;
        }

        if (drawnWidth > 0 && drawnHeight > 0) {
            graphics.blit(texture, x, y, textureU, textureV, drawnWidth, drawnHeight, ATLAS_WIDTH, ATLAS_HEIGHT);
        }
    }

    public static void drawSplitPanel(GuiGraphics graphics, ResourceLocation texture, int x, int y, int width, int height, 
                                      int uTL, int vTL, int uTR, int vTR, 
                                      int uBL, int vBL, int uBR, int vBR, 
                                      int cornerSize) {
        int contentW = width - (cornerSize * 2);
        int contentH = height - (cornerSize * 2);

        graphics.blit(texture, x, y, uTL, vTL, cornerSize, cornerSize, ATLAS_WIDTH, ATLAS_HEIGHT);
        graphics.blit(texture, x + width - cornerSize, y, uTR + (10 - cornerSize), vTR, cornerSize, cornerSize, ATLAS_WIDTH, ATLAS_HEIGHT);
        graphics.blit(texture, x, y + height - cornerSize, uBL, vBL + (10 - cornerSize), cornerSize, cornerSize, ATLAS_WIDTH, ATLAS_HEIGHT);
        graphics.blit(texture, x + width - cornerSize, y + height - cornerSize, uBR + (10 - cornerSize), vBR + (10 - cornerSize), cornerSize, cornerSize, ATLAS_WIDTH, ATLAS_HEIGHT);

        graphics.blit(texture, x + cornerSize, y, contentW, cornerSize, uTL + cornerSize, vTL, 1, cornerSize, ATLAS_WIDTH, ATLAS_HEIGHT);
        graphics.blit(texture, x + cornerSize, y + height - cornerSize, contentW, cornerSize, uBL + cornerSize, vBL + (10 - cornerSize), 1, cornerSize, ATLAS_WIDTH, ATLAS_HEIGHT);
        graphics.blit(texture, x, y + cornerSize, cornerSize, contentH, uTL, vTL + cornerSize, cornerSize, 1, ATLAS_WIDTH, ATLAS_HEIGHT);
        graphics.blit(texture, x + width - cornerSize, y + cornerSize, cornerSize, contentH, uTR + (10 - cornerSize), vTR + cornerSize, cornerSize, 1, ATLAS_WIDTH, ATLAS_HEIGHT);

        graphics.blit(texture, x + cornerSize, y + cornerSize, contentW, contentH, uTL + cornerSize, vTL + cornerSize, 1, 1, ATLAS_WIDTH, ATLAS_HEIGHT);
    }

    public static void drawSplitButton(GuiGraphics graphics, ResourceLocation texture, int x, int y, int width, int height, 
                                       int uLeft, int vLeft, 
                                       int uRight, int vRight,
                                       int uCenter, int vCenter) {
        int capSize = 5; 
        if (width < capSize * 2) capSize = width / 2;
        int centerW = width - (capSize * 2);

        RenderSystem.enableBlend();
        RenderSystem.defaultBlendFunc();
        RenderSystem.enableDepthTest();

        graphics.blit(texture, x, y, uLeft, vLeft, capSize, height, ATLAS_WIDTH, ATLAS_HEIGHT);

        if (centerW > 0) {
            int currentX = x + capSize;
            int remainingW = centerW;
            int patternWidth = 20;

            while (remainingW > 0) {
                int drawW = Math.min(remainingW, patternWidth);
                graphics.blit(texture, currentX, y, uCenter, vCenter, drawW, height, ATLAS_WIDTH, ATLAS_HEIGHT);
                currentX += drawW;
                remainingW -= drawW;
            }
        }

        graphics.blit(texture, x + width - capSize, y, uRight, vRight, capSize, height, ATLAS_WIDTH, ATLAS_HEIGHT);
    }

    /**
     * Renders a standard Minecraft ItemStack into the GUI.
     */
    public static void drawItem(GuiGraphics graphics, ItemStack stack, int x, int y) {
        if (stack.isEmpty()) return;
        graphics.renderItem(stack, x, y);
        graphics.renderItemDecorations(net.minecraft.client.Minecraft.getInstance().font, stack, x, y);
    }

    /**
     * Renders the tooltip for an item.
     */
    public static void drawItemTooltip(GuiGraphics graphics, Font font, ItemStack stack, int mouseX, int mouseY) {
        if (stack.isEmpty()) return;
        List<Component> tooltip = stack.getTooltipLines(
            net.minecraft.client.Minecraft.getInstance().player, 
            TooltipFlag.Default.NORMAL
        );
        graphics.renderTooltip(font, tooltip, stack.getTooltipImage(), mouseX, mouseY);
    }
}