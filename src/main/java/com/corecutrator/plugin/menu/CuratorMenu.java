package com.corecutrator.plugin.menu;

import com.corecutrator.plugin.CoreCutrator;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.List;

public class CuratorMenu {

    public static final int SIZE = 27;
    // slots where privilege icons are placed, in display order
    public static final int[] SLOTS = {10, 11, 12, 13, 14, 15, 16, 19, 20, 21, 22, 23};

    public static void open(CoreCutrator plugin, Player viewer, OfflinePlayer target) {
        String titlePrefix = plugin.getConfig().getString("menu-title", "&8Curator &7» &f");
        String title = ChatColor.translateAlternateColorCodes('&', titlePrefix + target.getName());

        CuratorHolder holder = new CuratorHolder(target);
        Inventory inv = Bukkit.createInventory(holder, SIZE, title);
        holder.setInventory(inv);

        Privilege[] privileges = Privilege.values();
        for (int i = 0; i < privileges.length && i < SLOTS.length; i++) {
            inv.setItem(SLOTS[i], buildIcon(privileges[i]));
        }

        viewer.openInventory(inv);
    }

    private static ItemStack buildIcon(Privilege privilege) {
        ItemStack item = new ItemStack(privilege.getIcon());
        ItemMeta meta = item.getItemMeta();
        if (meta != null) {
            meta.setDisplayName(ChatColor.translateAlternateColorCodes('&', privilege.getDisplayName()));
            meta.setLore(List.of(
                    ChatColor.GRAY + "Группа: " + ChatColor.WHITE + privilege.getGroupName(),
                    "",
                    ChatColor.YELLOW + "Нажмите, чтобы выдать"
            ));
            item.setItemMeta(meta);
        }
        return item;
    }

    public static Privilege getPrivilegeBySlot(int slot) {
        Privilege[] privileges = Privilege.values();
        for (int i = 0; i < SLOTS.length; i++) {
            if (SLOTS[i] == slot && i < privileges.length) {
                return privileges[i];
            }
        }
        return null;
    }
}
