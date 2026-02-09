package com.skannamu.ability;

import org.bukkit.*;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;

import java.util.*;

public class TrapAbility implements AbilityExecutor {

    private final Plugin plugin;

    private final Map<UUID, Long> cooldown = new HashMap<>();

    private final Map<Location, UUID> traps = new HashMap<>();

    private static final long COOLDOWN = 15_000; // 15초

    public TrapAbility(Plugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public void execute(Player player, ItemStack item) {

        long now = System.currentTimeMillis();
        UUID uuid = player.getUniqueId();

        if (cooldown.containsKey(uuid)) {
            long last = cooldown.get(uuid);
            long remain = (COOLDOWN - (now - last)) / 1000;

            if (remain > 0) {
                player.sendMessage(
                        "§c아직 쿨타임입니다! (남은 시간: " + remain + "초)"
                );
                return;
            }
        }

        Block target = player.getTargetBlockExact(5);
        if (target == null) return;
        if (target.getType().isAir()) return;
        if (!target.getType().isSolid()) return;

        Location loc = target.getLocation().add(0, 1, 0);

        if (traps.containsKey(loc)) {
            player.sendMessage("§c이미 지뢰가 설치된 위치입니다.");
            return;
        }
        player.sendBlockChange(
                loc,
                Material.STONE_PRESSURE_PLATE.createBlockData()
        );

        traps.put(loc, uuid);
        cooldown.put(uuid, now);

        player.sendMessage("§a지뢰를 설치했습니다!!");
    }


    public boolean isTrap(Location loc) {
        return traps.containsKey(loc);
    }

    public UUID getOwner(Location loc) {
        return traps.get(loc);
    }

    public void removeTrap(Location loc) {
        traps.remove(loc);
    }
}
