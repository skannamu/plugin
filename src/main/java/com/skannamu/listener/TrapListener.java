package com.skannamu.listener;

import com.skannamu.registry.AbilityRegistry;
import org.bukkit.*;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.potion.*;

import java.util.UUID;

public class TrapListener implements Listener {

    @EventHandler
    public void onMove(PlayerMoveEvent e) {

        Player player = e.getPlayer();
        Location loc = player.getLocation().getBlock().getLocation();

        var trap = AbilityRegistry.trap();

        if (!trap.isTrap(loc)) return;

        player.sendMessage("§c지뢰를 밟았습니다!!");

        player.addPotionEffect(
                new PotionEffect(PotionEffectType.SLOWNESS, 60, 10)
        );
        player.addPotionEffect(
                new PotionEffect(PotionEffectType.JUMP_BOOST, 60, 200)
        );

        UUID owner = trap.getOwner(loc);
        Player ownerPlayer = Bukkit.getPlayer(owner);

        if (ownerPlayer != null) {
            ownerPlayer.sendBlockChange(
                    loc,
                    Material.AIR.createBlockData()
            );
        }

        trap.removeTrap(loc);
    }
}
