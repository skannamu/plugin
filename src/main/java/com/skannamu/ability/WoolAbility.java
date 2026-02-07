package com.skannamu.ability;

import org.bukkit.*;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.Plugin;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class WoolAbility implements AbilityExecutor {

    private static final long COOLDOWN_MS = 15_000; // 15초
    private static final Map<UUID, Long> cooldowns = new HashMap<>();

    private final Plugin plugin;

    public WoolAbility(Plugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public void execute(Player p, ItemStack item) {

        long now = System.currentTimeMillis();
        UUID uuid = p.getUniqueId();

        // ⛔ 쿨타임 체크
        if (cooldowns.containsKey(uuid)) {
            long last = cooldowns.get(uuid);
            long remain = (COOLDOWN_MS - (now - last)) / 1000;

            if (remain > 0) {
                p.sendMessage(ChatColor.RED +
                        "아직 쿨타임입니다! (남은 시간: " + remain + "초)");
                return;
            }
        }

        // ✅ 쿨타임 등록
        cooldowns.put(uuid, now);

        // 📢 서버 전체 알림
        Bukkit.broadcastMessage(ChatColor.YELLOW +
                p.getName() + "가 양털뿌리기를 사용했습니다!!");

        Location base = p.getLocation();

        for (int i = 0; i < 20; i++) {
            Location loc = base.clone().add(
                    random(-3, 3),
                    random(0, 2),
                    random(-3, 3)
            );

            Block block = loc.getBlock();
            if (!block.getType().isAir()) continue;

            block.setType(Material.WHITE_WOOL);

            Bukkit.getScheduler().runTaskLater(
                    plugin,
                    () -> {
                        if (block.getType() == Material.WHITE_WOOL) {
                            block.setType(Material.AIR);
                        }
                    },
                    5 * 20L
            );
        }
    }

    private int random(int min, int max) {
        return (int) (Math.random() * (max - min + 1)) + min;
    }
}
