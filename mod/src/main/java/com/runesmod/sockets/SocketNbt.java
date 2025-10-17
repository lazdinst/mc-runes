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

    public static int getSockets(ItemStack stack) {
        CompoundTag tag = stack.getTag();
        return tag == null ? 0 : tag.getInt(KEY_SOCKETS);
    }

    public static void setSockets(ItemStack stack, int sockets) {
        stack.getOrCreateTag().putInt(KEY_SOCKETS, Math.max(0, sockets));
    }

    public static int usedSockets(ItemStack stack) {
        CompoundTag tag = stack.getTag();
        if (tag == null)
            return 0;
        ListTag runes = tag.getList(KEY_RUNES, Tag.TAG_STRING);
        return runes.size();
    }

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

    public static void addRune(ItemStack stack, String runeId) {
        CompoundTag tag = stack.getOrCreateTag();
        ListTag list = tag.getList(KEY_RUNES, Tag.TAG_STRING);
        list.add(net.minecraft.nbt.StringTag.valueOf(runeId));
        tag.put(KEY_RUNES, list);
    }

    public static boolean hasFreeSocket(ItemStack stack) {
        return usedSockets(stack) < getSockets(stack);
    }

}
