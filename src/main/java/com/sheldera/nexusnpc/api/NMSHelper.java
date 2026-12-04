/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.OfflinePlayer
 *  org.bukkit.command.BlockCommandSender
 *  org.bukkit.entity.Player
 *  org.bukkit.inventory.Inventory
 *  org.bukkit.inventory.meta.SkullMeta
 */
package com.sheldera.nexusnpc.api;

import com.sheldera.nexusnpc.api.util.SpigotUtil$InventoryViewAPI;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.BlockCommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.meta.SkullMeta;

public interface NMSHelper {
    public OfflinePlayer a(BlockCommandSender var1);

    public String a(SkullMeta var1);

    public SpigotUtil$InventoryViewAPI a(Player var1, Inventory var2, String var3);

    public void a(String var1, SkullMeta var2);

    public void updateInventoryTitle(Player var1, SpigotUtil$InventoryViewAPI var2, String var3);
}

