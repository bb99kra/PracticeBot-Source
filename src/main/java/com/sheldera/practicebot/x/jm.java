package com.sheldera.practicebot.x;

import com.google.common.collect.Lists;
import com.sheldera.nexusnpc.api.util.Messaging;
import java.lang.invoke.MethodHandle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.event.inventory.InventoryEvent;
import org.bukkit.event.inventory.TradeSelectEvent;
import org.bukkit.event.inventory.InventoryType.SlotType;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.Merchant;
import org.bukkit.inventory.MerchantRecipe;
import org.bukkit.inventory.meta.ItemMeta;

public class jm implements Listener {
   private int bsb = -1;
   private final Player bsc;
   private int bsd = -1;
   private final ja bse;
   private final jj bsf;
   private final Map<Integer, jc> bsg;
   private final Object bsh;
   private static final MethodHandle bsi = lc.a(InventoryEvent.class, jm.bsm, true);

   public jm(ja var1, jj var2, Player var3) {
      this.bse = var1;
      this.bsc = var3;
      this.bsf = var2;
      HashMap var4 = new HashMap();
      Merchant var5 = Bukkit.createMerchant(var1.getTitle());
      ArrayList var6 = new ArrayList();

      for (je var8 : var1.pages) {
         for (jc var10 : var8.items.values()) {
            ItemStack var11 = var10.ad(var3);
            if (var11 != null) {
               MerchantRecipe var12 = new MerchantRecipe(var11.clone(), 100000000);

               for (jO var14 : var10.cost) {
                  if (var14 instanceof jJ var15) {
                     for (ItemStack var17 : var15.items) {
                        var17 = var17.clone();
                        if (var15.metaFilter.size() > 0) {
                           ItemMeta var18 = var17.getItemMeta();

                           for (NamespacedKey var20 : Lists.newArrayList(var18.getPersistentDataContainer().getKeys())) {
                              var18.getPersistentDataContainer().remove(var20);
                           }

                           lc.a(var18);
                           var17.setItemMeta(var18);
                        }

                        var12.addIngredient(var17);
                        if (var12.getIngredients().size() == 2) {
                           break;
                        }
                     }
                  }
               }

               if (var12.getIngredients().size() != 0) {
                  var4.put(var6.size(), var10);
                  var6.add(var12);
               }
            }
         }
      }

      var5.setRecipes(var6);
      this.bsg = var4;
      this.bsh = var3.openMerchant(var5, true);
   }

   private int l(ItemStack var1) {
      ArrayList var2 = new ArrayList();

      for (Entry var4 : this.bsg.entrySet()) {
         ItemStack var5 = ((jc)var4.getValue()).ad(this.bsc).clone();
         if (var1.isSimilar(var5)) {
            var2.add((Integer)var4.getKey());
         }
      }

      return var2.size() == 1 ? (Integer)var2.get(0) : -1;
   }

   @EventHandler
   public void onInventoryClick(InventoryClickEvent var1) {
      try {
         if (!(Object)bsi.invoke((InventoryClickEvent)var1).equals(this.bsh) || var1.getSlotType() != SlotType.RESULT) {
            return;
         }
      } catch (Throwable var4) {
         var4.printStackTrace();
         return;
      }

      var1.setCancelled(true);
      if (var1.getCurrentItem() != null && var1.getCurrentItem().getType() != Material.AIR) {
         int var2 = this.l(var1.getCurrentItem());
         if (var2 != -1 && var2 != this.bsd) {
            this.bsd = var2;
            this.bsb = -1;
         }
      }

      if (this.bsd != -1) {
         if (!this.bsg.containsKey(this.bsd)) {
            Messaging.f(bsj, this.bsd, bsk, var1.getWhoClicked());
         } else if (var1.getAction().name().contains(bsl) && (var1.getCursor() == null || var1.getCursor().getType() == Material.AIR)) {
            Inventory var5 = Bukkit.createInventory(null, 9);
            var5.setItem(0, var1.getClickedInventory().getItem(0));
            var5.setItem(1, var1.getClickedInventory().getItem(1));
            kZ var3 = new kZ(this.bsc.getInventory(), var5);
            this.bsg.get(this.bsd).a(this.bse, this.bsf, this.bsc, var3, var1.getClick().isShiftClick(), this.bsb == this.bsd);
            var1.getClickedInventory().setItem(0, var5.getItem(0));
            var1.getClickedInventory().setItem(1, var5.getItem(1));
            this.bsb = this.bsd;
         }
      }
   }

   @EventHandler
   public void onInventoryClose(InventoryCloseEvent var1) {
      if (var1.getPlayer().equals(this.bsc)) {
         HandlerList.unregisterAll(this);
      }
   }

   @EventHandler
   public void onTradeSelect(TradeSelectEvent var1) {
      try {
         if (!(Object)bsi.invoke((TradeSelectEvent)var1).equals(this.bsh)) {
            return;
         }
      } catch (Throwable var3) {
         var3.printStackTrace();
         return;
      }

      this.bsd = var1.getIndex();
      this.bsb = -1;
   }
}
