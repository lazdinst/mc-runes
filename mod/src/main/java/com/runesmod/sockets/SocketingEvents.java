package com.runesmod.sockets;

import com.runesmod.RunesMod;
import com.runesmod.registry.ModItems;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SwordItem;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = RunesMod.MODID)
public class SocketingEvents {
    private static final int MAX_SOCKETS = 3; // tweak later

    @SubscribeEvent
    public static void onRightClick(PlayerInteractEvent.RightClickItem e) {
        ItemStack used = e.getItemStack();
        if (used.getItem() != ModItems.SOCKET_KIT.get())
            return;

        Player p = e.getEntity();
        ItemStack main = p.getMainHandItem();
        if (!(main.getItem() instanceof SwordItem))
            return;

        int sockets = SocketNbt.getSockets(main);
        if (sockets >= MAX_SOCKETS) {
            p.displayClientMessage(Component.literal("No more sockets can be added."), true);
            return;
        }

        SocketNbt.setSockets(main, sockets + 1);
        if (!p.getAbilities().instabuild)
            used.shrink(1);

        p.displayClientMessage(
                Component.literal("Added a socket (" + (sockets + 1) + "/" + MAX_SOCKETS + ")"),
                true);

        e.setCancellationResult(InteractionResult.SUCCESS);
        e.setCanceled(true);
    }
}
