package com.runesmod.registry;

import com.runesmod.RunesMod;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModItems {
        // Register all items under our mod ID ("runesmod")
        public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS,
                        RunesMod.MODID);

        // First two test items (they won't do anything yet, just appear in Creative)
        public static final RegistryObject<Item> RUNE_EL = ITEMS.register("rune_el",
                        () -> new Item(new Item.Properties().stacksTo(64)));

        public static final RegistryObject<Item> RUNE_TIR = ITEMS.register("rune_tir",
                        () -> new Item(new Item.Properties().stacksTo(64)));

        public static final RegistryObject<Item> SOCKET_KIT = ITEMS.register("socket_kit",
                        () -> new Item(new Item.Properties().stacksTo(16)));
        // in your ModItems class
        public static final RegistryObject<Item> SOCKETING_TABLE = ITEMS.register("socketing_table",
                        () -> new BlockItem(ModBlocks.SOCKETING_TABLE.get(), new Item.Properties()));

}
