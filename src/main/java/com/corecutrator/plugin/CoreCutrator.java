package com.corecutrator.plugin;

import net.luckperms.api.LuckPerms;
import net.luckperms.api.LuckPermsProvider;
import org.bukkit.plugin.java.JavaPlugin;

public final class CoreCutrator extends JavaPlugin {

    private static CoreCutrator instance;
    private LuckPerms luckPerms;

    @Override
    public void onEnable() {
        instance = this;
        saveDefaultConfig();

        if (getServer().getPluginManager().getPlugin("LuckPerms") != null) {
            this.luckPerms = LuckPermsProvider.get();
            getLogger().info("Hooked into LuckPerms.");
        } else {
            this.luckPerms = null;
            getLogger().warning("LuckPerms not found! Privilege granting will be disabled until it is installed.");
        }

        CuratorCommand curatorCommand = new CuratorCommand(this);
        if (getCommand("curator") != null) {
            getCommand("curator").setExecutor(curatorCommand);
            getCommand("curator").setTabCompleter(curatorCommand);
        }

        getServer().getPluginManager().registerEvents(new MenuListener(this), this);

        getLogger().info("CoreCutrator enabled.");
    }

    @Override
    public void onDisable() {
        getLogger().info("CoreCutrator disabled.");
    }

    public static CoreCutrator getInstance() {
        return instance;
    }

    public LuckPerms getLuckPerms() {
        return luckPerms;
    }
}
