package com.skannamu.listener;

import com.skannamu.ability.AbilityExecutor;
import com.skannamu.common.*;
import com.skannamu.registry.AbilityRegistry;
import org.bukkit.event.*;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;

public class AbilityUseListener implements Listener {

    @EventHandler
    public void onUse(PlayerInteractEvent e) {
        if (e.getItem() == null) return;
        if (e.getAction() != Action.RIGHT_CLICK_AIR &&
                e.getAction() != Action.RIGHT_CLICK_BLOCK) return;

        ItemStack item = e.getItem();
        ItemMeta meta = item.getItemMeta();
        if (meta == null) return;

        String typeName = meta.getPersistentDataContainer()
                .get(AbilityKeys.ABILITY, PersistentDataType.STRING);

        if (typeName == null) return;

        AbilityType type = AbilityType.valueOf(typeName);

        // 기본 아이템 사용 자체를 차단 -> 이래야 준커스텀아이템으로 제작가능
        e.setCancelled(true);

        AbilityExecutor executor = AbilityRegistry.get(type);
        if (executor != null) {
            executor.execute(e.getPlayer(), item);
        }
    }

}
