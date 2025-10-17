package com.runesmod.sockets;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.world.item.ItemStack;

public final class SocketNbt {
    private SocketNbt() {
    }

    public static final String KEY_SOCKETS = "Sockets";
    public static final String KEY_RUNES = "Runes";

    /**
     * Retrieves the number of sockets available on the given item stack.
     * 
     * @param stack The item stack to check.
     * @return The number of sockets available on the item stack.
     */
    public static int getSockets(ItemStack stack) {
        CompoundTag tag = stack.getTag();
        return tag == null ? 0 : tag.getInt(KEY_SOCKETS);
    }

    /**
     * Sets the number of sockets on the given item stack.
     * 
     * @param stack   The item stack to modify.
     * @param sockets The number of sockets to set.
     */
    public static void setSockets(ItemStack stack, int sockets) {
        stack.getOrCreateTag().putInt(KEY_SOCKETS, Math.max(0, sockets));
    }

    /**
     * Retrieves the number of used sockets on the given item stack.
     * 
     * @param stack The item stack to check.
     * @return The number of used sockets on the item stack.
     */
    public static int usedSockets(ItemStack stack) {
        CompoundTag tag = stack.getTag();
        if (tag == null)
            return 0;
        ListTag runes = tag.getList(KEY_RUNES, Tag.TAG_STRING);
        return runes.size();
    }

    /**
     * Retrieves the list of runes currently applied to the given item stack.
     * 
     * @param stack The item stack to check.
     * @return A list of rune IDs applied to the item stack.
     */
    public static java.util.List<String> getRunes(ItemStack stack) {
        java.util.List<String> out = new java.util.ArrayList<>();
        CompoundTag tag = stack.getTag();
        if (tag == null)
            return out;
        ListTag list = tag.getList(KEY_RUNES, Tag.TAG_STRING);
        for (int i = 0; i < list.size(); i++)
            out.add(list.getString(i));
        return out;
    }

    /**
     * Adds a rune to the given item stack.
     * 
     * @param stack  The item stack to modify.
     * @param runeId The ID of the rune to add.
     */
    public static void addRune(ItemStack stack, String runeId) {
        CompoundTag tag = stack.getOrCreateTag();
        ListTag list = tag.getList(KEY_RUNES, Tag.TAG_STRING);
        list.add(net.minecraft.nbt.StringTag.valueOf(runeId));
        tag.put(KEY_RUNES, list);
    }

    /**
     * Checks if the given item stack has a free socket available.
     * 
     * @param stack The item stack to check.
     * @return True if the item stack has a free socket, false otherwise.
     */
    public static boolean hasFreeSocket(ItemStack stack) {
        return usedSockets(stack) < getSockets(stack);
    }

}
