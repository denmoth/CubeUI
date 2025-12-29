package com.denmoth.cui.registry;

import com.denmoth.cui.CubeUI;
import com.denmoth.cui.common.menu.TestMenu;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.inventory.MenuType;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class CuiMenus {
    public static final DeferredRegister<MenuType<?>> MENUS = DeferredRegister.create(ForgeRegistries.MENU_TYPES, CubeUI.MOD_ID);

    public static final RegistryObject<MenuType<TestMenu>> TEST_MENU = MENUS.register("test_menu", () ->
        new MenuType<>(TestMenu::new, FeatureFlags.VANILLA_SET)
    );

    public static void register(IEventBus bus) {
        MENUS.register(bus);
    }
}