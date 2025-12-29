package com.denmoth.cui;

import com.denmoth.cui.client.screen.CuiTestContainerScreen;
import com.denmoth.cui.common.command.CuiCommand;
import com.denmoth.cui.core.theme.ThemeManager;
import com.denmoth.cui.registry.CuiMenus;
import com.denmoth.cui.registry.CuiRegistries;
import com.mojang.logging.LogUtils;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.RegisterCommandsEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;

@Mod(CubeUI.MOD_ID)
public class CubeUI {
    public static final String MOD_ID = "cubeui";
    public static final Logger LOGGER = LogUtils.getLogger();

    public CubeUI() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();

        // Регистрируем предметы, блоки, меню
        CuiRegistries.register(modEventBus);
        CuiMenus.register(modEventBus);

        modEventBus.addListener(this::commonSetup);
        modEventBus.addListener(this::clientSetup);

        // Регистрируем этот класс в шине Forge для обработки серверных ивентов (команды)
        MinecraftForge.EVENT_BUS.register(this);
    }

    private void commonSetup(final FMLCommonSetupEvent event) {
        LOGGER.info("CubeUI Engine Initializing");
    }

    private void clientSetup(final FMLClientSetupEvent event) {
        ThemeManager.init();
        
        // Связываем Меню (Сервер) и Экран (Клиент)
        event.enqueueWork(() -> {
            MenuScreens.register(CuiMenus.TEST_MENU.get(), CuiTestContainerScreen::new);
        });
    }

    // ВОТ ЭТО ПРОПАЛО: Регистрация команды
    @SubscribeEvent
    public void onRegisterCommands(RegisterCommandsEvent event) {
        CuiCommand.register(event.getDispatcher());
    }
}