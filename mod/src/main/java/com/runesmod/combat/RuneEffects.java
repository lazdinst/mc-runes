package com.runesmod.combat;

import com.runesmod.runewords.Runewords;
import com.runesmod.sockets.SocketNbt;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.entity.player.AttackEntityEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber
public class RuneEffects {

    @SubscribeEvent
    public static void onAttack(AttackEntityEvent event) {
        if (!(event.getTarget() instanceof LivingEntity target))
            return;

        Player player = event.getEntity();
        ItemStack weapon = player.getMainHandItem();
        if (!(weapon.getItem() instanceof SwordItem))
            return;

        var runes = SocketNbt.getRunes(weapon);
        int sockets = SocketNbt.getSockets(weapon);
        var word = com.runesmod.runewords.Runewords.matchExact(runes, sockets);
        if (word == null)
            return;

        switch (word.id()) {
            case "steel" -> {
                // +20 flat damage to the target
                target.hurt(target.damageSources().playerAttack(player), 50.0f);
                // +Speed I on the player for 5 seconds
                player.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 100, 0));
            }
        }
    }
}
