package com.sheldera.practicebot.x;

import com.mojang.authlib.GameProfile;
import com.sheldera.nexusnpc.api.NMSHelper;
import com.sheldera.nexusnpc.api.util.SpigotUtil$InventoryViewAPI;
import java.util.UUID;
import org.bukkit.OfflinePlayer;
import org.bukkit.command.BlockCommandSender;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.meta.SkullMeta;

class gi implements NMSHelper {
   private boolean aTg = false;

   gi(gh var1) {
      try {
         SkullMeta.class.getMethod(aTh);
         this.aTg = true;
      } catch (Exception var3) {
      }
   }

   @Override
   public OfflinePlayer a(BlockCommandSender var1) {
      Entity var2 = lc.getSource(var1);
      return var2 instanceof OfflinePlayer ? (OfflinePlayer)var2 : null;
   }

   @Override
   public String a(SkullMeta var1) {
      ln var2 = ln.aw(lc.getProfile(var1));
      return var2 == null ? null : var2.bMB;
   }

   @Override
   public SpigotUtil$InventoryViewAPI a(Player var1, Inventory var2, String var3) {
      return new SpigotUtil$InventoryViewAPI(lc.openAnvilInventory(var1, var2, var3));
   }

   @Override
   public void a(String var1, SkullMeta var2) {
      GameProfile var3 = lc.getProfile(var2);
      if (var3 == null) {
         if (this.aTg) {
            var3 = new GameProfile(var2.getOwnerProfile().getUniqueId(), var2.getOwnerProfile().getName());
         } else {
            var3 = new GameProfile(UUID.randomUUID(), null);
         }
      }

      lc.setProfile(var2, new ln(aTi, var1, null).ap(var3));
   }

   @Override
   public void updateInventoryTitle(Player var1, SpigotUtil$InventoryViewAPI var2, String var3) {
      Inventory var4 = var2.oH();
      if (var4.getType() != InventoryType.CRAFTING && var4.getType() != InventoryType.CREATIVE && var4.getType() != InventoryType.PLAYER) {
         lc.updateInventoryTitle(var1, var2, var3);
      }
   }
}
