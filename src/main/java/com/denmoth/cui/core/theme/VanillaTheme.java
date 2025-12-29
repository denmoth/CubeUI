package com.denmoth.cui.core.theme;

import com.denmoth.cui.CubeUI;
import com.denmoth.cui.api.theme.ICuiTheme;
import net.minecraft.resources.ResourceLocation;

public class VanillaTheme implements ICuiTheme {
    
    public static final ResourceLocation ID = new ResourceLocation(CubeUI.MOD_ID, "vanilla");
    private static final ResourceLocation ATLAS = new ResourceLocation(CubeUI.MOD_ID, "textures/gui/gui_components.png");

    // --- Panel (Window) ---
    private static final int PANEL_TL_U = 0;
    private static final int PANEL_TL_V = 0;
    private static final int PANEL_TR_U = 10;
    private static final int PANEL_TR_V = 0;
    private static final int PANEL_BL_U = 0;
    private static final int PANEL_BL_V = 10;
    private static final int PANEL_BR_U = 10;
    private static final int PANEL_BR_V = 10;

    // --- Text Field (Dark Input) ---
    // Normal
    private static final int FIELD_NORM_LEFT_U = 95;
    private static final int FIELD_NORM_CENTER_U = 98; // Offset slightly to get clean center
    private static final int FIELD_NORM_RIGHT_U = 115;
    private static final int FIELD_NORM_V = 0;
    
    // Hovered (or Focused)
    private static final int FIELD_HOV_LEFT_U = 95;
    private static final int FIELD_HOV_CENTER_U = 98;
    private static final int FIELD_HOV_RIGHT_U = 115;
    private static final int FIELD_HOV_V = 22;

    // --- Slot ---
    private static final int SLOT_U = 49;
    private static final int SLOT_V = 0;

    // --- Button Normal ---
    private static final int BTN_NORM_LEFT_U = 22;
    private static final int BTN_NORM_CENTER_U = 25;
    private static final int BTN_NORM_RIGHT_U = 42;
    private static final int BTN_NORM_V = 0;

    // --- Button Hover ---
    private static final int BTN_HOVER_LEFT_U = 22;
    private static final int BTN_HOVER_CENTER_U = 25;
    private static final int BTN_HOVER_RIGHT_U = 42;
    private static final int BTN_HOVER_V = 22;

    // --- Button Disabled ---
    private static final int BTN_DIS_LEFT_U = 22;
    private static final int BTN_DIS_CENTER_U = 25;
    private static final int BTN_DIS_RIGHT_U = 42;
    private static final int BTN_DIS_V = 44;

    // --- Arrows ---
    private static final int ARROW_EMPTY_U = 69;
    private static final int ARROW_EMPTY_V = 0;
    private static final int ARROW_FULL_U = 69;
    private static final int ARROW_FULL_V = 18;

    @Override
    public ResourceLocation getId() { return ID; }

    @Override
    public ResourceLocation getAtlasTexture() { return ATLAS; }

    @Override
    public int[] getPanelUVs() {
        return new int[]{
            PANEL_TL_U, PANEL_TL_V,
            PANEL_TR_U, PANEL_TR_V,
            PANEL_BL_U, PANEL_BL_V,
            PANEL_BR_U, PANEL_BR_V
        };
    }

    // Returns [Left, V, Right, V, Center, V] for Normal/Focused
    @Override
    public int[] getFieldUVs(boolean focused) {
        if (focused) {
            return new int[]{FIELD_HOV_LEFT_U, FIELD_HOV_V, FIELD_HOV_RIGHT_U, FIELD_HOV_V, FIELD_HOV_CENTER_U, FIELD_HOV_V};
        } else {
            return new int[]{FIELD_NORM_LEFT_U, FIELD_NORM_V, FIELD_NORM_RIGHT_U, FIELD_NORM_V, FIELD_NORM_CENTER_U, FIELD_NORM_V};
        }
    }

    @Override
    public int[] getSlotUV() {
        return new int[]{SLOT_U, SLOT_V, 18, 18};
    }

    @Override
    public int[] getButtonUVs(boolean hovered, boolean disabled) {
        if (disabled) {
            return new int[]{BTN_DIS_LEFT_U, BTN_DIS_V, BTN_DIS_RIGHT_U, BTN_DIS_V, BTN_DIS_CENTER_U, BTN_DIS_V};
        } else if (hovered) {
            return new int[]{BTN_HOVER_LEFT_U, BTN_HOVER_V, BTN_HOVER_RIGHT_U, BTN_HOVER_V, BTN_HOVER_CENTER_U, BTN_HOVER_V};
        } else {
            return new int[]{BTN_NORM_LEFT_U, BTN_NORM_V, BTN_NORM_RIGHT_U, BTN_NORM_V, BTN_NORM_CENTER_U, BTN_NORM_V};
        }
    }

    @Override
    public int[] getArrowUV(boolean filled) {
        if (filled) {
            return new int[]{ARROW_FULL_U, ARROW_FULL_V, 24, 16};
        } else {
            return new int[]{ARROW_EMPTY_U, ARROW_EMPTY_V, 24, 16};
        }
    }

    @Override
    public int getPrimaryColor() { return 0xFFFFFF; }

    @Override
    public int getSecondaryColor() { return 0xC6C6C6; }

    @Override
    public int getTextColor(boolean hovered) { return hovered ? 0xFFFFA0 : 0xE0E0E0; }
}