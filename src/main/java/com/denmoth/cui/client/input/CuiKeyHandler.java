package com.denmoth.cui.client.input;

import com.denmoth.cui.CubeUI;
import com.denmoth.cui.client.screen.CuiModMenuScreen;
import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.InputEvent;
import net.minecraftforge.client.event.RegisterKeyMappingsEvent;
import net.minecraftforge.client.event.ScreenEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import org.lwjgl.glfw.GLFW;

@Mod.EventBusSubscriber(modid = CubeUI.MOD_ID, value = Dist.CLIENT)
public class CuiKeyHandler {
    
    public static final KeyMapping OPEN_MENU = new KeyMapping(
        "key.cubeui.menu",
        InputConstants.Type.KEYSYM,
        GLFW.GLFW_KEY_U,
        "key.categories.cubeui"
    );

    @SubscribeEvent
    public static void registerKeys(RegisterKeyMappingsEvent event) {
        event.register(OPEN_MENU);
    }

    @SubscribeEvent
    public static void onKeyInput(InputEvent.Key event) {
        checkAndOpen();
    }

    @SubscribeEvent
    public static void onScreenKey(ScreenEvent.KeyPressed.Pre event) {
        if (event.getKeyCode() == OPEN_MENU.getKey().getValue()) {
            checkAndOpen();
        }
    }

    private static void checkAndOpen() {
        if (OPEN_MENU.isDown() || InputConstants.isKeyDown(Minecraft.getInstance().getWindow().getWindow(), OPEN_MENU.getKey().getValue())) {
            if (Screen.hasControlDown() && Screen.hasShiftDown()) {
                if (!(Minecraft.getInstance().screen instanceof CuiModMenuScreen)) {
                    Minecraft.getInstance().setScreen(new CuiModMenuScreen());
                }
            }
        }
    }
}