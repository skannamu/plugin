package com.skannamu;

import com.skannamu.common.AbilityKeys;
import com.skannamu.registry.AbilityRegistry;
import com.skannamu.listener.*;
import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;

public class BloodPressurePlugin extends JavaPlugin {

    @Override
    public void onEnable() {
        AbilityKeys.init(this);
        AbilityRegistry.registerAll(this);

        Bukkit.getPluginManager().registerEvents(
                new AbilityUseListener(), this
        );
        Bukkit.getPluginManager().registerEvents(
                new TimeStopListener(), this
        );
        Bukkit.getPluginManager().registerEvents(
                new LookDownListener(), this
        );
        Bukkit.getPluginManager().registerEvents(
                new AutoGiveAbilityListener(), this
        );
        Bukkit.getPluginManager().registerEvents(
                new TrapListener(), this
        );

    }
}
