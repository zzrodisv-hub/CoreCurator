package com.corecutrator.plugin;

import com.corecutrator.plugin.menu.CuratorMenu;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class CuratorCommand implements CommandExecutor, TabCompleter {

    private final CoreCutrator plugin;

    public CuratorCommand(CoreCutrator plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player viewer)) {
            sender.sendMessage("Эту команду можно использовать только в игре.");
            return true;
        }

        if (!viewer.hasPermission("corecutrator.use")) {
            viewer.sendMessage(color(plugin.getConfig().getString("messages.no-permission",
                    "&cУ вас нет прав на использование этой команды.")));
            return true;
        }

        if (args.length < 1) {
            viewer.sendMessage(color(plugin.getConfig().getString("messages.usage",
                    "&cИспользование: /curator <ник>")));
            return true;
        }

        OfflinePlayer target = Bukkit.getOfflinePlayer(args[0]);
        if (!target.hasPlayedBefore() && !target.isOnline()) {
            viewer.sendMessage(color(plugin.getConfig().getString("messages.player-not-found",
                    "&cИгрок с таким ником не найден.")));
            return true;
        }

        CuratorMenu.open(plugin, viewer, target);
        return true;
    }

    @Override
    public List<String> onTabComplete(CommandSender sender, Command command, String alias, String[] args) {
        if (args.length == 1) {
            String partial = args[0].toLowerCase();
            return Bukkit.getOnlinePlayers().stream()
                    .map(Player::getName)
                    .filter(name -> name.toLowerCase().startsWith(partial))
                    .collect(Collectors.toList());
        }
        return Collections.emptyList();
    }

    private String color(String s) {
        return ChatColor.translateAlternateColorCodes('&', s == null ? "" : s);
    }
}
