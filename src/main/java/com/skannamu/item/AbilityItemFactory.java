package com.skannamu.item;

import com.skannamu.common.*;
import org.bukkit.*;
import org.bukkit.inventory.*;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;

import java.util.List;

public final class AbilityItemFactory {

    public static ItemStack create(Material material, AbilityType type, int amount) {
        ItemStack item = new ItemStack(material, amount);
        ItemMeta meta = item.getItemMeta();

        if (meta == null) return item;

        // ✅ 아이템 이름 = 능력명
        meta.setDisplayName("§a" + type.display());

        // ✅ 툴팁
        meta.setLore(List.of(
                "§7능력 아이템",
                "§f우클릭하여 사용"
        ));

        // ✅ 능력 식별용 PDC (아주 잘함)
        meta.getPersistentDataContainer().set(
                AbilityKeys.ABILITY,
                PersistentDataType.STRING,
                type.name()
        );

        item.setItemMeta(meta);
        return item;
    }
}
