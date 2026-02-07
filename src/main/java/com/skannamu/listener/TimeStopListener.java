package com.skannamu.listener;

import com.skannamu.registry.AbilityRegistry;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerMoveEvent;

public class TimeStopListener implements Listener {

    @EventHandler
    public void onMove(PlayerMoveEvent e) {
        Player p = e.getPlayer();
        var timeStop = AbilityRegistry.timeStop();

        if (!timeStop.isFrozen(p)) return;

        Location from = e.getFrom();
        Location to = e.getTo();
        if (to == null) return;

        if (from.getX() != to.getX()
                || from.getY() != to.getY()
                || from.getZ() != to.getZ()) {

            e.setTo(timeStop.getFrozenLocation(p));
        }
    }
}
