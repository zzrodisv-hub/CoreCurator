package com.corecutrator.plugin.menu;

import org.bukkit.Material;

/**
 * One entry per privilege the menu can grant.
 * groupName is the LuckPerms group the player gets added to -
 * make sure a group with the exact same name exists in LuckPerms,
 * or change getGroupName() usage in MenuListener if you'd rather
 * grant raw permission nodes instead of groups.
 */
public enum Privilege {

    HELPER("helper", "&a&lHelper", Material.LIME_DYE),
    ML_MODER("ml.moder", "&b&lML Moder", Material.LIGHT_BLUE_DYE),
    MODER("moder", "&9&lModer", Material.BLUE_DYE),
    ST_MODER("st.moder", "&3&lSt.Moder", Material.CYAN_DYE),
    GL_MODER("gl.moder", "&d&lGl.Moder", Material.MAGENTA_DYE),
    YT_PLUS("yt+", "&c&lYT+", Material.REDSTONE),
    YT("yt", "&4&lYT", Material.RED_DYE),
    MEDIA("media", "&6&lMedia", Material.ORANGE_DYE),
    MEDIA_PLUS("media+", "&6&lMedia+", Material.GOLD_INGOT),
    ADMIN("admin", "&4&lAdmin", Material.NETHER_STAR),
    ML_ADMIN("ml.admin", "&c&lML Admin", Material.BLAZE_POWDER),
    AUTHOR("author", "&5&l&nAuthor", Material.NETHER_STAR);

    private final String groupName;
    private final String displayName;
    private final Material icon;

    Privilege(String groupName, String displayName, Material icon) {
        this.groupName = groupName;
        this.displayName = displayName;
        this.icon = icon;
    }

    public String getGroupName() {
        return groupName;
    }

    public String getDisplayName() {
        return displayName;
    }

    public Material getIcon() {
        return icon;
    }
}
