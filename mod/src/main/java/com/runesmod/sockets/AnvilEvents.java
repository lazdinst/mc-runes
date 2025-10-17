package com.runesmod.sockets;

import com.runesmod.RunesMod;
import com.runesmod.registry.ModItems;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SwordItem;
import net.minecraftforge.event.AnvilUpdateEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = RunesMod.MODID)
public class AnvilEvents {

    @SubscribeEvent
    public static void onAnvil(AnvilUpdateEvent e) {
        ItemStack left = e.getLeft(); // sword
        ItemStack right = e.getRight(); // rune item

        if (!(left.getItem() instanceof SwordItem))
            return;
        if (!SocketNbt.hasFreeSocket(left))
            return;

        String runeId = runeIdFor(right.getItem());
        if (runeId == null)
            return; // not a rune we handle

        // produce output: copy left and append the rune
        ItemStack out = left.copy();
        SocketNbt.addRune(out, runeId);

        e.setOutput(out);
        e.setCost(1); // XP levels (tweak later)
        e.setMaterialCost(1); // consume 1 rune item
    }

    private static String runeIdFor(Item item) {
        if (item == ModItems.RUNE_EL.get())
            return "el";
        if (safeHas(ModItems.RUNE_TIR, item))
            return "tir"; // optional if you've added it
        return null;
    }

    // Handles the case where RUNE_TIR may not exist in your code yet
    private static boolean safeHas(net.minecraftforge.registries.RegistryObject<Item> ro, Item item) {
        try {
            return ro != null && ro.isPresent() && ro.get() == item;
        } catch (Throwable t) {
            return false;
        }
    }
}
