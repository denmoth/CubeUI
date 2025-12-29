package com.denmoth.cui.core.theme;

import com.denmoth.cui.CubeUI;
import com.denmoth.cui.api.theme.ICuiTheme;
import net.minecraft.resources.ResourceLocation;

import java.util.HashMap;
import java.util.Map;

public class ThemeManager {
    private static final Map<ResourceLocation, ICuiTheme> THEMES = new HashMap<>();
    private static ICuiTheme currentTheme;

    public static void init() {
        registerTheme(new VanillaTheme());
        setTheme(VanillaTheme.ID);
    }

    public static void registerTheme(ICuiTheme theme) {
        if (THEMES.containsKey(theme.getId())) {
            CubeUI.LOGGER.warn("Duplicate theme registration attempted: {}", theme.getId());
            return;
        }
        THEMES.put(theme.getId(), theme);
    }

    public static void setTheme(ResourceLocation id) {
        if (THEMES.containsKey(id)) {
            currentTheme = THEMES.get(id);
        } else {
            CubeUI.LOGGER.error("Attempted to set unknown theme: {}", id);
            currentTheme = THEMES.get(VanillaTheme.ID);
        }
    }

    public static ICuiTheme getTheme() {
        return currentTheme;
    }
}