package com.runesmod.registry;

import com.runesmod.RunesMod;
import com.runesmod.sockets.SocketingMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraftforge.common.extensions.IForgeMenuType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModMenuTypes {
  public static final DeferredRegister<MenuType<?>> MENUS = DeferredRegister.create(ForgeRegistries.MENU_TYPES,
      RunesMod.MODID);

  public static final RegistryObject<MenuType<SocketingMenu>> SOCKETING_MENU = MENUS.register("socketing_menu",
      () -> IForgeMenuType.create((windowId, inv, buf) -> new SocketingMenu(windowId, inv, buf)));

  public static void register(net.minecraftforge.eventbus.api.IEventBus bus) {
    MENUS.register(bus);
  }
}
