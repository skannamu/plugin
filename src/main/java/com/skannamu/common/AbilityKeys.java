package com.skannamu.common;

import org.bukkit.NamespacedKey;
import org.bukkit.plugin.Plugin;

public final class AbilityKeys {
    public static NamespacedKey ABILITY;

    public static void init(Plugin plugin) {
        ABILITY = new NamespacedKey(plugin, "ability");
    }
}
