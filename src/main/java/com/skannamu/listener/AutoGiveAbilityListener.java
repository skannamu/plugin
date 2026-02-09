package com.skannamu.listener;

import com.skannamu.common.AbilityType;
import com.skannamu.item.AbilityItemFactory;
import org.bukkit.Material;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.inventory.PlayerInventory;

public class AutoGiveAbilityListener implements Listener {

    @EventHandler
    public void onJoin(PlayerJoinEvent event) {
        PlayerInventory inv = event.getPlayer().getInventory();

        inv.addItem(
                AbilityItemFactory.create(
                        Material.WHITE_WOOL,
                        AbilityType.WOOL,
                        1
                )
        );

        inv.addItem(
                AbilityItemFactory.create(
                        Material.COAL,
                        AbilityType.TIMESTOP,
                        1
                )
        );

        inv.addItem(
                AbilityItemFactory.create(
                        Material.ENDER_EYE,
                        AbilityType.LOOK_DOWN,
                        1
                )
        );

        inv.addItem(
                AbilityItemFactory.create(
                        Material.MILK_BUCKET,
                        AbilityType.DEBUFF_NULL,
                        3
                )
        );

        inv.addItem(
                AbilityItemFactory.create(
                        Material.ORANGE_DYE,
                        AbilityType.TRAP,
                        1
                )
        );
    }
}
