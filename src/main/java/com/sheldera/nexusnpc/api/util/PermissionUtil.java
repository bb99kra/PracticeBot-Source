/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.milkbowl.vault.permission.Permission
 *  org.bukkit.Bukkit
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.Player
 */
package com.sheldera.nexusnpc.api.util;

import java.util.Collection;
import java.util.Set;
import net.milkbowl.vault.permission.Permission;
import org.bukkit.Bukkit;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;

public class PermissionUtil {
    private static boolean aLK = true;

    public static boolean b(Set<String> set, Entity entity) {
        return set.stream().anyMatch(string -> entity.hasPermission(string));
    }

    public static Boolean a(Collection<String> collection, Player player) {
        if (!aLK) {
            return null;
        }
        try {
            Permission permission = (Permission)Bukkit.getServicesManager().getRegistration(Permission.class).getProvider();
            return collection.stream().anyMatch(string -> permission.playerInGroup(player, string));
        }
        catch (Throwable throwable) {
            aLK = false;
            return null;
        }
    }
}

