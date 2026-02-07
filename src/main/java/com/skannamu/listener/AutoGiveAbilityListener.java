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

        // 테스트용: 접속 시 능력 아이템 자동 지급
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
                        3 // 3회 면역
                )
        );

    }
}
