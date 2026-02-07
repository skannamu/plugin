package com.skannamu.registry;

import com.skannamu.ability.*;
import com.skannamu.common.AbilityType;
import org.bukkit.inventory.ItemStack;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;

import java.util.*;

public final class AbilityRegistry {

    private static final Map<AbilityType, AbilityExecutor> MAP =
            new EnumMap<>(AbilityType.class);

    private static TimeStopAbility timeStop;

    public static void registerAll(Plugin plugin) {
        MAP.put(AbilityType.WOOL, new WoolAbility(plugin));
        timeStop = new TimeStopAbility(plugin);
        MAP.put(AbilityType.TIMESTOP, timeStop);
        MAP.put(AbilityType.DEBUFF_NULL, new DebuffNullAbility());
    }

    public static void execute(
            AbilityType type,
            Player player,
            ItemStack item
    ) {
        AbilityExecutor ability = MAP.get(type);
        if (ability != null) {
            ability.execute(player, item);
        }
    }

    public static TimeStopAbility timeStop() {
        return timeStop;
    }
    public static AbilityExecutor get(AbilityType type) {
        return MAP.get(type);
    }

}
