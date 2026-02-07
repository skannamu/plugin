package com.skannamu.ability;

import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.potion.PotionEffect;

public class DebuffNullAbility implements AbilityExecutor {

    @Override
    public void execute(Player p, ItemStack item) {
        for (PotionEffect effect : p.getActivePotionEffects()) {
            p.removePotionEffect(effect.getType());
        }

        item.setAmount(item.getAmount() - 1);
    }
}
