package com.skannamu.listener;

import com.skannamu.ability.LookDownAbility;
import org.bukkit.event.*;
import org.bukkit.event.player.PlayerMoveEvent;

public class LookDownListener implements Listener {

    @EventHandler
    public void onLook(PlayerMoveEvent e) {
        if (!LookDownAbility.isLocked(e.getPlayer())) return;

        var to = e.getTo();
        if (to == null) return;

        to.setPitch(90f);
        e.setTo(to);
    }
}
