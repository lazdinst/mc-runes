package com.runesmod.sockets;

import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraftforge.network.NetworkHooks;

public class SocketingTableBlock extends Block {
  private static final Component TITLE = Component.translatable("container.runesmod.sockets");

  public SocketingTableBlock(Properties props) {
    super(props);
  }

  @Override
  public InteractionResult use(BlockState state, Level level, BlockPos pos,
      Player player, InteractionHand hand, BlockHitResult hit) {
    if (level.isClientSide)
      return InteractionResult.SUCCESS;

    MenuProvider provider = new SimpleMenuProvider(
        (id, inv, ply) -> new SocketingMenu(id, inv),
        TITLE);
    NetworkHooks.openScreen((net.minecraft.server.level.ServerPlayer) player, provider, pos);
    return InteractionResult.CONSUME;
  }
}
