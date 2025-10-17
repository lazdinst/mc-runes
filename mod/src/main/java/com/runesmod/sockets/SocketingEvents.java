package com.runesmod.sockets;

import com.runesmod.RunesMod;
import com.runesmod.registry.ModItems;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import com.runesmod.utils.ItemUtils;
import net.minecraft.world.item.SwordItem;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = RunesMod.MODID)
public class SocketingEvents {
    private static final int MAX_SOCKETS = 3; // tweak later

    @SubscribeEvent
    public static void onRightClick(PlayerInteractEvent.RightClickItem e) {
        ItemStack offhand = e.getItemStack();
        if (offhand.getItem() != ModItems.SOCKET_KIT.get())
            return;

        Player p = e.getEntity();
        ItemStack mainHand = p.getMainHandItem();
        // Validate the main hand item is a sword
        // TODO: expand to other item types later
        if (!(mainHand.getItem() instanceof SwordItem))
            return;

        // Check if the item is already a runeword
        if (ItemUtils.isRuneword(mainHand)) {
            p.displayClientMessage(Component.literal("This item already has a runeword."), true);
            e.setCancellationResult(InteractionResult.FAIL);
            e.setCanceled(true);
            return;
        }

        // Get the current number of sockets on the item
        int sockets = SocketNbt.getSockets(mainHand);
        boolean canSocket = sockets < MAX_SOCKETS;

        if (!canSocket) {
            p.displayClientMessage(Component.literal("No more sockets can be added."), true);
            return;
        }

        SocketNbt.setSockets(mainHand, sockets + 1);
        if (!p.getAbilities().instabuild)
            offhand.shrink(1);

        p.displayClientMessage(
                Component.literal("Added a socket (" + (sockets + 1) + "/" + MAX_SOCKETS + ")"),
                true);

        e.setCancellationResult(InteractionResult.SUCCESS);
        e.setCanceled(true);
    }
}
