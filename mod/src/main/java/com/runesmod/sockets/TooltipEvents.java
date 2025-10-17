package com.runesmod.sockets;

import com.runesmod.RunesMod;
import com.runesmod.runewords.Runewords;
import net.minecraft.ChatFormatting;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SwordItem;
import net.minecraftforge.event.entity.player.ItemTooltipEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.List;

@Mod.EventBusSubscriber(modid = RunesMod.MODID)
public class TooltipEvents {
    @SubscribeEvent
    public static void onTooltip(ItemTooltipEvent e) {
        ItemStack stack = e.getItemStack();
        if (!(stack.getItem() instanceof SwordItem))
            return;

        int sockets = SocketNbt.getSockets(stack);
        List<String> runes = SocketNbt.getRunes(stack); // <-- you were missing this

        // Show sockets/runes counts
        if (sockets > 0) {
            e.getToolTip().add(net.minecraft.network.chat.Component
                    .literal("Sockets: " + runes.size() + "/" + sockets)
                    .withStyle(ChatFormatting.GRAY));
        }

        // Display inserted runes
        if (!runes.isEmpty()) {
            e.getToolTip().add(net.minecraft.network.chat.Component
                    .literal("Runes: " + runes.stream()
                            .map(rune -> rune.substring(0, 1).toUpperCase() + rune.substring(1).toLowerCase())
                            .reduce((a, b) -> a + " - " + b)
                            .orElse(""))
                    .withStyle(ChatFormatting.DARK_AQUA));
        }

        // Show runeword only if the rune sequence EXACTLY fills all sockets
        var word = Runewords.matchExact(runes, sockets);
        if (word != null) {
            e.getToolTip().add(net.minecraft.network.chat.Component
                    .literal("Runeword: " + word.displayName())
                    .withStyle(ChatFormatting.GOLD));
            for (String line : word.effects()) {
                e.getToolTip().add(net.minecraft.network.chat.Component
                        .literal("  " + line)
                        .withStyle(ChatFormatting.DARK_GREEN));
            }
        }
    }
}
