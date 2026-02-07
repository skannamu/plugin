package com.skannamu.ability;

import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

public interface AbilityExecutor {
    void execute(Player player, ItemStack item);
}
