package me.pizza.skpizza;

import ch.njol.skript.Skript;

import java.io.IOException;

import org.bukkit.plugin.java.JavaPlugin;

public final class SkPizza extends JavaPlugin {

    @Override
    public void onEnable() {
        try {
            Skript.registerAddon(this).loadClasses("me.pizza.skpizza", "elements");
        } catch (IOException e) {
            getLogger().severe("A severe error occurred while trying to load the addon. Disabling...");
            getLogger().severe(e.toString());
            getServer().getPluginManager().disablePlugin(this);
        }
    }
}
