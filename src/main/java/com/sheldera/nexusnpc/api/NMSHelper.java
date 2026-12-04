package com.sheldera.nexusnpc.api;

import com.sheldera.nexusnpc.api.util.SpigotUtil$InventoryViewAPI;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.BlockCommandSender;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.meta.SkullMeta;

public interface NMSHelper {
   OfflinePlayer a(BlockCommandSender var1);

   String a(SkullMeta var1);

   SpigotUtil$InventoryViewAPI a(Player var1, Inventory var2, String var3);

   void a(String var1, SkullMeta var2);

   void updateInventoryTitle(Player var1, SpigotUtil$InventoryViewAPI var2, String var3);
}
