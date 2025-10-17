package com.runesmod.utils;

import com.runesmod.sockets.SocketNbt;
import com.runesmod.registry.ModItems;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.RegistryObject;
import net.minecraft.network.chat.Component;
import net.minecraft.ChatFormatting;
import java.util.List;

public class ItemUtils {

  /**
   * Renames the given item stack with the name of a matching runeword, if
   * applicable.
   * 
   * @param out      The item stack to rename.
   * @param baseItem The original item stack used as the base for the name.
   */
  public static void renameWithRuneword(ItemStack out, ItemStack baseItem) {
    int sockets = SocketNbt.getSockets(out);
    var runes = SocketNbt.getRunes(out);
    var word = com.runesmod.runewords.Runewords.matchExact(runes, sockets);

    if (word != null) {
      // Example: "Steel (Iron Sword)"
      String base = baseItem.getHoverName().getString();
      Component runewordName = Component.literal(word.displayName()).withStyle(ChatFormatting.GOLD,
          ChatFormatting.BOLD);
      Component baseName = Component.literal(" [" + base + "]").withStyle(ChatFormatting.GRAY);
      out.setHoverName(runewordName.copy().append(baseName));

    }
  }

  /**
   * Retrieves the rune ID for the given item, if it matches a known rune.
   * 
   * @param item The item to check for a rune ID.
   * @return The rune ID as a string, or null if the item is not a recognized
   *         rune.
   */
  public static String getRuneId(Item item) {
    if (item == ModItems.RUNE_EL.get())
      return "el";
    if (isItemInRegistry(ModItems.RUNE_TIR, item))
      return "tir";
    return null;
  }

  /**
   * Checks if the given item stack has a free socket.
   * 
   * @param stack The item stack to check.
   * @return True if the item stack has a free socket, false otherwise.
   */
  public static boolean hasFreeSocket(ItemStack stack) {
    return SocketNbt.hasFreeSocket(stack);
  }

  /**
   * Adds a rune to the given item stack.
   * 
   * @param stack  The item stack to modify.
   * @param runeId The ID of the rune to add.
   */
  public static void addRune(ItemStack stack, String runeId) {
    SocketNbt.addRune(stack, runeId);
  }

  /**
   * Adds socket and rune information to the tooltip of the given item stack.
   * 
   * @param stack   The item stack to check.
   * @param tooltip The list of tooltip components to modify.
   */
  public static void addSocketTooltip(ItemStack stack, List<Component> tooltip) {
    int sockets = SocketNbt.getSockets(stack);
    int usedSockets = SocketNbt.usedSockets(stack);
    List<String> runes = SocketNbt.getRunes(stack);

    if (sockets > 0) {
      tooltip.add(Component.literal("Sockets: " + usedSockets + "/" + sockets).withStyle(ChatFormatting.DARK_GRAY));
      if (!runes.isEmpty()) {
        tooltip.add(Component.literal("Runes:").withStyle(ChatFormatting.DARK_GRAY));
        for (String rune : runes) {
          tooltip.add(Component.literal("- " + rune).withStyle(ChatFormatting.GRAY));
        }
      }
    }
  }

  /**
   * Checks if the given item is present in the specified registry object.
   * 
   * @param ro   The registry object to check.
   * @param item The item to verify.
   * @return True if the item is present in the registry, false otherwise.
   */
  private static boolean isItemInRegistry(RegistryObject<Item> ro, Item item) {
    try {
      return ro != null && ro.isPresent() && ro.get() == item;
    } catch (Throwable t) {
      return false;
    }
  }

  public static boolean isRuneword(ItemStack stack) {
    int sockets = com.runesmod.sockets.SocketNbt.getSockets(stack);
    java.util.List<String> runes = com.runesmod.sockets.SocketNbt.getRunes(stack);
    return com.runesmod.runewords.Runewords.matchExact(runes, sockets) != null;
  }
}
