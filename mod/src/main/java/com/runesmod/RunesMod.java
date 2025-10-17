package com.runesmod;

import com.runesmod.registry.ModItems;
import com.runesmod.registry.ModMenuTypes;

import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import com.runesmod.loot.ModLootModifiers;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(RunesMod.MODID)
public class RunesMod {
    public static final String MODID = "runesmod";

    public RunesMod() {
        IEventBus modBus = FMLJavaModLoadingContext.get().getModEventBus();

        // Register our items when we add them later
        ModItems.ITEMS.register(modBus);

        // ModMenuTypes.MENUS.register(modBus);

        // Register for Forge events later (like right-click, anvil, tooltips)
        MinecraftForge.EVENT_BUS.register(this);

        // Register loot modifiers
        ModLootModifiers.register(FMLJavaModLoadingContext.get().getModEventBus());

        // ModMenuTypes.register(FMLJavaModLoadingContext.get().getModEventBus());

    }
}
