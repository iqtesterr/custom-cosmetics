package net.chiiblock.customcosmetics;

public abstract class CustomCosmetics {
    private static CustomCosmetics instance;
    protected CustomCosmeticsAPI api;
    protected Platform platform;

    public void load() {

    }

    public void enable() {
        instance = this;
    }

    public void onDisable() {

    }

    /**
     * @return the {@link CustomCosmetics} singleton instance
     */
    public static CustomCosmetics getInstance() {
        return instance;
    }

    /**
     * @return the platform the plugin is operating on
     */
    public Platform getPlatform() {
        return this.platform;
    }


}
