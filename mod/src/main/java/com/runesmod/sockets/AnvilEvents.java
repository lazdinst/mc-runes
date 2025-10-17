package com.runesmod.sockets;

import com.runesmod.RunesMod;
import com.runesmod.utils.ItemUtils;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SwordItem;
import net.minecraftforge.event.AnvilUpdateEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = RunesMod.MODID)
public class AnvilEvents {

    @SubscribeEvent
    /**
     * Handles the AnvilUpdateEvent to allow adding runes to swords.
     * 
     * @param e The AnvilUpdateEvent containing the input items and output
     *          configuration.
     */
    public static void onAnvil(AnvilUpdateEvent e) {
        ItemStack left = e.getLeft(); // sword
        ItemStack right = e.getRight(); // rune item

        if (!(left.getItem() instanceof SwordItem))
            return;
        if (!ItemUtils.hasFreeSocket(left))
            return;

        String runeId = ItemUtils.getRuneId(right.getItem());
        if (runeId == null)
            return; // not a rune we handle

        // produce output: copy left and append the rune
        ItemStack out = left.copy();
        ItemUtils.addRune(out, runeId);

        // Refactored auto-rename logic
        ItemUtils.renameWithRuneword(out, left);

        e.setOutput(out);
        e.setCost(1); // XP levels (tweak later)
        e.setMaterialCost(1); // consume 1 rune item
    }
}
