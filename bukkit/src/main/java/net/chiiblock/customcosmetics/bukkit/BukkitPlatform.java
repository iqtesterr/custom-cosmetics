package net.chiiblock.customcosmetics.bukkit;

import net.chiiblock.customcosmetics.Platform;

public class BukkitPlatform implements Platform {
    private BukkitCustomCosmetics plugin;

    public BukkitPlatform(BukkitCustomCosmetics plugin) {
        this.plugin = plugin;
    }

    @Override
    public String platform() {
        return "Bukkit";
    }
}
