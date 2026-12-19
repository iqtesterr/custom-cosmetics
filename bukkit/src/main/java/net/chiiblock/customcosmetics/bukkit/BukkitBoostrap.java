package net.chiiblock.customcosmetics.bukkit;

import net.chiiblock.customcosmetics.CustomCosmetics;
import org.bukkit.plugin.java.JavaPlugin;

public class BukkitBoostrap extends JavaPlugin {
    private CustomCosmetics plugin;

    @Override
    public void onLoad() {
        this.plugin = new BukkitCustomCosmetics(this);
        this.plugin.load();
    }

    @Override
    public void onEnable() {
        this.plugin.enable();
    }

    @Override
    public void onDisable() {
        this.plugin.onDisable();
    }
}
