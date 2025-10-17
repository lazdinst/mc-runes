package com.runesmod.loot;

import com.mojang.serialization.Codec;
import com.runesmod.RunesMod;
import net.minecraftforge.common.loot.IGlobalLootModifier;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

/**
 * Registers Global Loot Modifier codecs for this mod.
 */
public class ModLootModifiers {
    public static final DeferredRegister<Codec<? extends IGlobalLootModifier>> GLM =
            DeferredRegister.create(ForgeRegistries.Keys.GLOBAL_LOOT_MODIFIER_SERIALIZERS, RunesMod.MODID);

    public static final RegistryObject<Codec<RuneDropModifier>> RUNE_DROP =
            GLM.register("rune_drop", () -> RuneDropModifier.CODEC);

    public static void register(IEventBus modBus) {
        GLM.register(modBus);
    }
}
