package com.skannamu.ability;

import org.bukkit.*;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;

import java.util.*;

public class LookDownAbility {

    private static final Set<UUID> locked = new HashSet<>();

    public static void apply(Player p, Plugin plugin) {
        locked.add(p.getUniqueId());

        Bukkit.getScheduler().runTaskLater(
                plugin,
                () -> locked.remove(p.getUniqueId()),
                140L
        );
    }

    public static boolean isLocked(Player p) {
        return locked.contains(p.getUniqueId());
    }
}
