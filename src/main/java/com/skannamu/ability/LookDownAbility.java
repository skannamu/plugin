package com.skannamu.ability;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

public class LookDownAbility implements AbilityExecutor {

    private final Plugin plugin;
    private static final Set<UUID> locked = new HashSet<>();

    public LookDownAbility(Plugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public void execute(Player player, ItemStack item) {
        apply(player);
    }

    private void apply(Player p) {
        Location loc = p.getLocation();
        loc.setPitch(90f);
        p.teleport(loc);

        locked.add(p.getUniqueId());

        Bukkit.getScheduler().runTaskLater(plugin, () -> {
            locked.remove(p.getUniqueId());

            Location restore = p.getLocation();
            restore.setPitch(p.getPitch()); // 현재 입력값 반영
            p.teleport(restore);

        }, 140L);
    }

    public static boolean isLocked(Player p) {
        return locked.contains(p.getUniqueId());
    }
}
