package com.runesmod;

import com.runesmod.registry.ModMenuTypes;
import com.runesmod.sockets.SocketingScreen;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;

/**
 * Client-only setup hooks. Registered on the MOD event bus, CLIENT dist.
 */
@Mod.EventBusSubscriber(modid = RunesMod.MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public final class ClientSetup {
  private ClientSetup() {
  }

  @SubscribeEvent
  public static void onClientSetup(final FMLClientSetupEvent event) {
    // Register the screen for your custom menu
    event.enqueueWork(() -> {
      MenuScreens.register(ModMenuTypes.SOCKETING_MENU.get(), SocketingScreen::new);
    });
  }
}
