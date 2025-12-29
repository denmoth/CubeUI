package com.denmoth.cui.api.theme;

import net.minecraft.resources.ResourceLocation;

public interface ICuiTheme {
    ResourceLocation getId();
    ResourceLocation getAtlasTexture();

    int[] getPanelUVs();
    
    // Updated: Returns 3-slice UVs [L, V, R, V, C, V]
    int[] getFieldUVs(boolean focused);
    
    int[] getSlotUV();
    
    int[] getButtonUVs(boolean hovered, boolean disabled);
    
    int[] getArrowUV(boolean filled);

    int getPrimaryColor();
    int getSecondaryColor();
    int getTextColor(boolean hovered);
}