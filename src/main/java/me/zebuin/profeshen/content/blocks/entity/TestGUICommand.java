package me.zebuin.profeshen.content.blocks.entity;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.CommandDispatcher;
import me.zebuin.profeshen.content.blocks.ProfessionBlockMenu;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;

public class TestGUICommand {
    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {
        dispatcher.register(Commands.literal("testgui")
                .executes(context -> {
                    ServerPlayer player = context.getSource().getPlayer();
                    if (player != null) {
                        // ОТКРЫТИЕ GUI ЗДЕСЬ
                        player.openMenu(new SimpleMenuProvider(
                                (id, inv, p) -> new ProfessionBlockMenu(id, inv),
                                Component.literal("")
                        ));
                    }
                    return 1;
                })
        );
    }
}