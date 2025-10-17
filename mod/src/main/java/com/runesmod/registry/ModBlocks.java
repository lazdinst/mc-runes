package com.runesmod.registry;

import com.runesmod.RunesMod;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.material.MapColor;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModBlocks {
  public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, RunesMod.MODID);

  public static final RegistryObject<Block> SOCKETING_TABLE = BLOCKS.register("socketing_table",
      () -> new com.runesmod.sockets.SocketingTableBlock(
          BlockBehaviour.Properties.of()
              .mapColor(MapColor.METAL)
              .strength(5.0F, 1200.0F)
              .sound(SoundType.ANVIL)
              .requiresCorrectToolForDrops()));
}
