package com.denmoth.cui.common.command;

import com.denmoth.cui.common.menu.TestMenu;
import com.mojang.brigadier.CommandDispatcher;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.SimpleMenuProvider;

public class CuiCommand {
    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        dispatcher.register(Commands.literal("cui_inv")
            .executes(context -> {
                ServerPlayer player = context.getSource().getPlayerOrException();
                
                // Server-side container opening
                player.openMenu(new SimpleMenuProvider(
                    (id, inv, p) -> new TestMenu(id, inv), 
                    Component.literal("CubeUI Inventory")
                ));
                
                return 1;
            })
        );
    }
}