package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.nexusnpc.api.util.Placeholders;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.event.inventory.InventoryDragEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

final class fF implements Listener {
   private static final long ame = 120000000L;
   private final eZ amf;
   private final fu amg;
   private final Map<UUID, fG> amh = new ConcurrentHashMap<>();

   fF(eZ var1, fu var2) {
      this.amf = var1;
      this.amg = var2;
   }

   void fR() {
      lu.a(this::open);
   }

   void fQ() {
      lu.a(null);
      this.amh.clear();
   }

   private boolean open(ja var1, jj var2, Player var3) {
      if (var1 != null && var2 != null && var3 != null) {
         NexusCoreAPI.in().b(var3, () -> {
            if (var3.isOnline()) {
               fG var4 = new fG(var1, var2);
               this.amh.put(var3.getUniqueId(), var4);
               this.a(var3, var4, 0, true);
            }
         });
         return true;
      } else {
         return false;
      }
   }

   @EventHandler(
      priority = EventPriority.HIGHEST
   )
   public void onClick(InventoryClickEvent var1) {
      Inventory var2 = var1.getView().getTopInventory();
      if (var2.getHolder() instanceof fE) {
         var1.setCancelled(true);
         fE var3 = (fE)var2.getHolder();
         if (var1.getWhoClicked() instanceof Player && var3.gE().equals(var1.getWhoClicked().getUniqueId())) {
            Player var4 = (Player)var1.getWhoClicked();
            if (var1.getRawSlot() >= 0 && var1.getRawSlot() < var2.getSize() && !this.amf.a(var4, var2)) {
               fG var5 = this.amh.get(var4.getUniqueId());
               if (var5 != null && var5.amw.jx().equals(var3.hC()) && var5.QH == var3.gB() && this.a(var5)) {
                  int var6 = var1.getRawSlot();
                  int var7 = var5.amw.qN().getPreviousSlotIndex();
                  int var8 = var5.amw.qN().getNextSlotIndex();
                  if (var6 == var7 && var5.QH > 0) {
                     var5.amu = null;
                     this.a(var4, var5, var5.QH - 1, true);
                  } else if (var6 == var8 && var5.QH + 1 < var5.amw.qL().size()) {
                     var5.amu = null;
                     this.a(var4, var5, var5.QH + 1, true);
                  } else {
                     jc var9 = var5.amw.qL().get(var5.QH).aF(var6);
                     if (var9 != null && var9.ad(var4) != null) {
                        boolean var10 = var5.amu == var9;
                        var9.a(var5.amw, var5.storage, var4, var1.isShiftClick(), var10);
                        if (var9.qS() && !var10) {
                           var5.amu = var9;
                           this.a(var4, var5, var5.QH, false);
                        } else {
                           var5.amu = null;
                        }
                     }
                  }
               }
            }
         }
      }
   }

   @EventHandler(
      priority = EventPriority.HIGHEST
   )
   public void onDrag(InventoryDragEvent var1) {
      if (var1.getView().getTopInventory().getHolder() instanceof fE) {
         var1.setCancelled(true);
      }
   }

   @EventHandler(
      priority = EventPriority.MONITOR
   )
   public void onPurchase(jg var1) {
      Player var2 = var1.le();
      fG var3 = this.amh.get(var2.getUniqueId());
      if (var3 != null && var3.amw == var1.qZ()) {
         var3.amu = null;
         var2.playSound(var2.getLocation(), Sound.ENTITY_PLAYER_LEVELUP, 0.35F, 1.65F);
         NexusCoreAPI.in().a(var2, () -> {
            if (var2.isOnline() && var2.getOpenInventory().getTopInventory().getHolder() instanceof fE) {
               this.a(var2, var3, var3.QH, false);
            }
         }, 1L);
      }
   }

   @EventHandler(
      priority = EventPriority.MONITOR
   )
   public void onClose(InventoryCloseEvent var1) {
      if (var1.getInventory().getHolder() instanceof fE && var1.getPlayer() instanceof Player) {
         Player var2 = (Player)var1.getPlayer();
         this.amf.a(var2.getUniqueId(), var1.getInventory());
         NexusCoreAPI.in().a(var2, () -> {
            if (!(var2.getOpenInventory().getTopInventory().getHolder() instanceof fE)) {
               this.amh.remove(var2.getUniqueId());
               this.amf.a(var2);
            }
         }, 1L);
      }
   }

   @EventHandler
   public void onQuit(PlayerQuitEvent var1) {
      this.amh.remove(var1.getPlayer().getUniqueId());
      this.amf.a(var1.getPlayer().getUniqueId(), null);
   }

   private boolean a(fG var1) {
      long var2 = System.nanoTime();
      if (var2 - var1.amv < 120000000L) {
         return false;
      } else {
         var1.amv = var2;
         return true;
      }
   }

   private ItemStack a(jc var1, Player var2, boolean var3) {
      ItemStack var4 = var1.ad(var2);
      if (var4 != null && !var4.getType().isAir()) {
         var4 = var4.clone();
         ItemMeta var5 = var4.getItemMeta();
         if (var5 == null) {
            return var4;
         } else {
            ArrayList var6 = var5.hasLore() && var5.getLore() != null ? new ArrayList<>(var5.getLore()) : new ArrayList();
            if (!var1.qP().isEmpty() || !var1.qQ().isEmpty()) {
               var6.add("");
            }

            this.a(var6, ChatColor.RED + ami, var1.qP());
            this.a(var6, ChatColor.GREEN + amj, var1.qQ());
            var6.add("");
            if (var3) {
               var6.add(ChatColor.GOLD + amk);
               var5.addEnchant(Enchantment.UNBREAKING, 1, true);
               var5.addItemFlags(ItemFlag.HIDE_ENCHANTS);
            } else {
               var6.add(ChatColor.YELLOW + aml);
            }

            if (var1.qR()) {
               var6.add(ChatColor.DARK_GRAY + amm);
            }

            var5.setLore(var6);
            var4.setItemMeta(var5);
            return var4;
         }
      } else {
         return null;
      }
   }

   private void a(List<String> var1, String var2, List<jO> var3) {
      if (!var3.isEmpty()) {
         for (int var4 = 0; var4 < var3.size(); var4++) {
            String var5 = ((jO)var3.get(var4)).qF();
            var1.add((var4 == 0 ? var2 : ChatColor.DARK_GRAY + amn) + var5);
         }
      }
   }

   private ItemStack hD() {
      ItemStack var1 = new ItemStack(Material.BLACK_STAINED_GLASS_PANE);
      ItemMeta var2 = var1.getItemMeta();
      if (var2 != null) {
         var2.setHideTooltip(true);
         var1.setItemMeta(var2);
      }

      return var1;
   }

   private ItemStack b(Material var1, String var2, String var3) {
      ItemStack var4 = new ItemStack(var1);
      ItemMeta var5 = var4.getItemMeta();
      if (var5 != null) {
         var5.setDisplayName(ChatColor.AQUA + var2);
         ArrayList var6 = new ArrayList();
         var6.add(ChatColor.GRAY + var3);
         var5.setLore(var6);
         var4.setItemMeta(var5);
      }

      return var4;
   }

   private void a(Player var1, fG var2, int var3, boolean var4) {
      if (var2.amw.qL().isEmpty()) {
         var1.closeInventory();
         this.amg.a(var1, amo);
      } else {
         int var5 = Math.max(0, Math.min(var3, var2.amw.qL().size() - 1));
         var2.QH = var5;
         je var6 = var2.amw.qL().get(var5);
         int var7 = var2.amw.qN().getInventorySize();
         fE var8 = new fE(var1.getUniqueId(), var2.amw.jx(), var5);
         String var9 = var6.getTitle().isEmpty() ? var2.amw.getTitle() : var6.getTitle();
         String var10 = var9.isEmpty() ? amp : Placeholders.a(var9, var1);
         var10 = Messaging.H(var10);
         if (var10.length() > 32) {
            var10 = var10.substring(0, 32);
         }

         Inventory var11 = Bukkit.createInventory(var8, var7, var10);
         var8.a(var11);
         ItemStack var12 = this.hD();

         for (int var13 = 0; var13 < var7; var13++) {
            var11.setItem(var13, var12);
         }

         for (int var17 = 0; var17 < var7; var17++) {
            jc var14 = var6.aF(var17);
            if (var14 != null) {
               ItemStack var15 = this.a(var14, var1, var2.amu == var14);
               if (var15 != null) {
                  var11.setItem(var17, var15);
               }
            }
         }

         int var18 = var2.amw.qN().getPreviousSlotIndex();
         int var19 = var2.amw.qN().getNextSlotIndex();
         if (var5 > 0) {
            var11.setItem(var18, this.b(Material.ARROW, amq, amr + var5 + ams + var2.amw.qL().size()));
         }

         if (var5 + 1 < var2.amw.qL().size()) {
            var11.setItem(var19, this.b(Material.ARROW, amt, amr + (var5 + 2) + ams + var2.amw.qL().size()));
         }

         this.amf.a(var1, var11, var4);
      }
   }
}
