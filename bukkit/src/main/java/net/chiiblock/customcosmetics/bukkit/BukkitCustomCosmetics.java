package net.chiiblock.customcosmetics.bukkit;

import net.chiiblock.customcosmetics.CustomCosmetics;
import net.chiiblock.customcosmetics.CustomCosmeticsAPI;
import net.chiiblock.customcosmetics.bukkit.listener.ExampleListener;
import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;

public class BukkitCustomCosmetics extends CustomCosmetics {
    private static BukkitCustomCosmetics instance;
    private final JavaPlugin boostrap;

    public BukkitCustomCosmetics(JavaPlugin boostrap) {
        this.boostrap = boostrap;
    }

    @Override
    public void load() {}

    @Override
    public void enable() {
        System.out.println("CustomCosmetics Enabled!");
        this.platform = new BukkitPlatform(this);
        this.api = new CustomCosmeticsAPI(this);
        Bukkit.getServer().getPluginManager().registerEvents(new ExampleListener(), boostrap);

        instance = this;
        super.enable();
    }

    public JavaPlugin getBoostrap() {
        return boostrap;
    }

    public static BukkitCustomCosmetics getInstance() {
        return instance;
    }
}
