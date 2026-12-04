package com.corecutrator.plugin;

import com.corecutrator.plugin.menu.CuratorHolder;
import com.corecutrator.plugin.menu.CuratorMenu;
import com.corecutrator.plugin.menu.Privilege;
import net.luckperms.api.LuckPerms;
import net.luckperms.api.node.types.InheritanceNode;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.InventoryHolder;

public class MenuListener implements Listener {

    private final CoreCutrator plugin;

    public MenuListener(CoreCutrator plugin) {
        this.plugin = plugin;
    }

    @EventHandler
    public void onClick(InventoryClickEvent event) {
        InventoryHolder rawHolder = event.getInventory().getHolder();
        if (!(rawHolder instanceof CuratorHolder holder)) {
            return;
        }

        // cancel every click in this menu so items can't be taken out
        event.setCancelled(true);

        if (!(event.getWhoClicked() instanceof Player viewer)) {
            return;
        }

        // ignore clicks in the player's own inventory at the bottom of the screen
        if (event.getClickedInventory() == null || event.getClickedInventory().getHolder() != holder) {
            return;
        }

        Privilege privilege = CuratorMenu.getPrivilegeBySlot(event.getSlot());
        if (privilege == null) {
            return;
        }

        if (!viewer.hasPermission("corecutrator.grant." + privilege.getGroupName())
                && !viewer.hasPermission("corecutrator.grant.*")) {
            viewer.sendMessage(color(plugin.getConfig().getString("messages.no-permission-grant",
                    "&cУ вас нет прав на выдачу этой привилегии.")));
            return;
        }

        grantPrivilege(viewer, holder.getTarget(), privilege);
        viewer.closeInventory();
    }

    private void grantPrivilege(Player viewer, OfflinePlayer target, Privilege privilege) {
        LuckPerms luckPerms = plugin.getLuckPerms();
        if (luckPerms == null) {
            viewer.sendMessage(color(plugin.getConfig().getString("messages.no-luckperms",
                    "&cLuckPerms не найден на сервере, выдача невозможна.")));
            return;
        }

        String displayName = color(privilege.getDisplayName());

        luckPerms.getUserManager().modifyUser(target.getUniqueId(), user ->
                user.data().add(InheritanceNode.builder(privilege.getGroupName()).build())
        ).thenRun(() -> Bukkit.getScheduler().runTask(plugin, () -> {
            String toStaff = plugin.getConfig().getString("messages.granted-to-staff",
                            "&aВы выдали &f%player% &aпривилегию %privilege%&a.")
                    .replace("%player%", target.getName() == null ? "?" : target.getName())
                    .replace("%privilege%", displayName);
            viewer.sendMessage(color(toStaff));

            Player targetPlayer = target.getPlayer();
            if (targetPlayer != null) {
                String toTarget = plugin.getConfig().getString("messages.granted-to-target",
                                "&aВам выдана привилегия %privilege%&a!")
                        .replace("%privilege%", displayName);
                targetPlayer.sendMessage(color(toTarget));
            }
        }));
    }

    private String color(String s) {
        return ChatColor.translateAlternateColorCodes('&', s == null ? "" : s);
    }
}
