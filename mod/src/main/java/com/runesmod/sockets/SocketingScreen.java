package com.runesmod.sockets;

import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.player.Inventory;

public class SocketingScreen extends AbstractContainerScreen<SocketingMenu> {

  private static final ResourceLocation TEXTURE = new ResourceLocation("minecraft", "textures/gui/container/anvil.png");

  public SocketingScreen(SocketingMenu menu, Inventory inv, Component title) {
    super(menu, inv, title);
    this.imageWidth = 176;
    this.imageHeight = 166;
  }

  @Override
  protected void renderBg(GuiGraphics gg, float partialTicks, int mouseX, int mouseY) {
    gg.blit(TEXTURE, this.leftPos, this.topPos, 0, 0, this.imageWidth, this.imageHeight);
  }

  @Override
  public void render(GuiGraphics gg, int mouseX, int mouseY, float partialTicks) {
    this.renderBackground(gg);
    super.render(gg, mouseX, mouseY, partialTicks);
    this.renderTooltip(gg, mouseX, mouseY);
  }
}
