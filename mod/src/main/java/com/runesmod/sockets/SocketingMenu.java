package com.runesmod.sockets;

import com.runesmod.registry.ModMenuTypes;
import com.runesmod.utils.ItemUtils;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ItemCombinerMenu;
import net.minecraft.world.inventory.ItemCombinerMenuSlotDefinition;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.inventory.ContainerLevelAccess;

public class SocketingMenu extends ItemCombinerMenu {

  private final ContainerLevelAccess access;

  public SocketingMenu(int id, Inventory inv, ContainerLevelAccess access) {
    super(ModMenuTypes.SOCKETING_MENU.get(), id, inv, access);
    this.access = access;
  }

  public SocketingMenu(int id, Inventory inv, FriendlyByteBuf buf) {
    this(id, inv,
        (buf != null && buf.readableBytes() >= 8)
            ? ContainerLevelAccess.create(inv.player.level(), buf.readBlockPos())
            : ContainerLevelAccess.NULL);
  }

  public SocketingMenu(int id, Inventory inv) {
    this(id, inv, ContainerLevelAccess.NULL);
  }

  @Override
  protected ItemCombinerMenuSlotDefinition createInputSlotDefinitions() {
    return ItemCombinerMenuSlotDefinition.create()
        .withSlot(0, 27, 47, stack -> stack.getItem() instanceof SwordItem) // left: base
        .withSlot(1, 76, 47, stack -> ItemUtils.getRuneId(stack.getItem()) != null) // right: rune
        .withResultSlot(2, 134, 47) // output
        .build();
  }

  @Override
  public boolean mayPickup(Player player, boolean hasItem) {
    // allow taking if an output exists
    return !this.resultSlots.getItem(0).isEmpty();
  }

  @Override
  public void onTake(Player player, ItemStack crafted) {
    // consume one rune from right slot
    ItemStack right = this.inputSlots.getItem(1);
    if (!right.isEmpty())
      right.shrink(1);

    // clear left input (we crafted a modified copy)
    this.inputSlots.setItem(0, ItemStack.EMPTY);

    // do NOT call super.onTake(...) — it's abstract in this mapping/version
  }

  @Override
  public void createResult() {
    ItemStack left = this.inputSlots.getItem(0); // base weapon
    ItemStack right = this.inputSlots.getItem(1); // rune

    if (left.isEmpty() || right.isEmpty()
        || !(left.getItem() instanceof SwordItem)
        || !ItemUtils.hasFreeSocket(left)) {
      this.resultSlots.setItem(0, ItemStack.EMPTY);
      return;
    }

    String runeId = ItemUtils.getRuneId(right.getItem());
    if (runeId == null) {
      this.resultSlots.setItem(0, ItemStack.EMPTY);
      return;
    }

    ItemStack out = left.copy();
    ItemUtils.addRune(out, runeId);
    ItemUtils.renameWithRuneword(out, left);

    this.resultSlots.setItem(0, out);
    this.broadcastChanges();
  }

  @Override
  protected boolean isValidBlock(BlockState state) {
    return true; // or restrict to your socketing table block
  }
}
