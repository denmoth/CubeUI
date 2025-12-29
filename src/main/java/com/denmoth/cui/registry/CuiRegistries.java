package com.denmoth.cui.registry;

import com.denmoth.cui.CubeUI;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class CuiRegistries {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, CubeUI.MOD_ID);

    public static final RegistryObject<CreativeModeTab> CUI_TAB = CREATIVE_TABS.register("tab", () -> CreativeModeTab.builder()
            .icon(() -> new ItemStack(Items.PAINTING)) // Placeholder
            .title(Component.translatable("itemGroup.cubeui"))
            .build());

    public static void register(IEventBus bus) {
        CREATIVE_TABS.register(bus);
    }
}