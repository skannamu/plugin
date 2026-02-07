package com.skannamu.ability;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;

import java.util.*;

public class TimeStopAbility implements AbilityExecutor {

    private final Plugin plugin;
    private final Map<UUID, Long> cooldown = new HashMap<>();
    private final Map<UUID, Location> frozenPlayers = new HashMap<>();

    private static final long COOLDOWN = 20_000; // 20초
    private static final long DURATION = 5_000;  // 5초

    public TimeStopAbility(Plugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public void execute(Player player, ItemStack item) {
        long now = System.currentTimeMillis();

        if (cooldown.containsKey(player.getUniqueId())) {
            long last = cooldown.get(player.getUniqueId());
            long left = COOLDOWN - (now - last);

            if (left > 0) {
                player.sendMessage("§c쿨타임: " + (left / 1000) + "초");
                return;
            }
        }

        cooldown.put(player.getUniqueId(), now);

        Bukkit.broadcastMessage(
                "§f[" + player.getName() + "]§c가 타임스톱을 사용했습니다!!"
        );

        for (Player target : Bukkit.getOnlinePlayers()) {
            if (target.equals(player)) continue;

            frozenPlayers.put(
                    target.getUniqueId(),
                    target.getLocation().clone()
            );
        }

        // ⏱ 타임스톱 해제
        Bukkit.getScheduler().runTaskLater(
                plugin,
                frozenPlayers::clear,
                DURATION / 50
        );
    }

    public boolean isFrozen(Player player) {
        return frozenPlayers.containsKey(player.getUniqueId());
    }

    public Location getFrozenLocation(Player player) {
        return frozenPlayers.get(player.getUniqueId());
    }
}
