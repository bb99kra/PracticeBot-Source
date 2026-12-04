package com.sheldera.nexusnpc.api.gui;

import com.google.common.collect.Lists;
import com.sheldera.nexusnpc.api.util.Messaging;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.EnumSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.function.Consumer;
import java.util.regex.Pattern;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.event.inventory.InventoryAction;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

public class InventoryMenuSlot {
   private Set<InventoryAction> aCv;
   private final List<Consumer<NexusInventoryClickEvent>> aCw = new ArrayList<>();
   private final int aCx;
   private final Inventory aCy;
   private static Pattern aCz = Pattern.compile(InventoryMenuSlot.aCC);

   InventoryMenuSlot(MenuContext var1, int var2) {
      this.aCy = var1.getInventory();
      this.aCx = var2;
   }

   public void a(Consumer<NexusInventoryClickEvent> var1) {
      this.aCw.add(var1);
   }

   public void clear() {
      this.aCw.clear();
      this.aCv = null;
      this.c(null);
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         InventoryMenuSlot var2 = (InventoryMenuSlot)var1;
         return this.aCx == var2.aCx && Objects.equals(this.aCy, var2.aCy);
      } else {
         return false;
      }
   }

   public List<Consumer<NexusInventoryClickEvent>> mh() {
      return this.aCw;
   }

   public ItemStack getCurrentItem() {
      return this.aCy.getItem(this.aCx);
   }

   public Collection<InventoryAction> mi() {
      return this.aCv;
   }

   @Override
   public int hashCode() {
      int var1 = 31 + this.aCx;
      return 31 * var1 + (this.aCy == null ? 0 : this.aCy.hashCode());
   }

   void a(MenuSlot var1) {
      ItemStack var2 = null;
      if (var1.mw().length > 1) {
         Material var3 = null;

         for (String var7 : var1.mw()) {
            var3 = Material.getMaterial(var7);
            if (var3 != null) {
               break;
            }
         }

         var2 = new ItemStack(var3, var1.mv());
      } else if (var1.my() != null) {
         var2 = new ItemStack(var1.my(), var1.mv());
      }

      if (var2 != null) {
         ItemMeta var8 = var2.getItemMeta();
         if (var8 != null) {
            var8.addItemFlags(ItemFlag.HIDE_ATTRIBUTES);
            if (!var1.mx().equals(aCA)) {
               var8.setLore(Arrays.asList(Messaging.H(Messaging.ab(var1.mx())).split(aCB)));
            }

            if (!var1.mm().equals(aCA)) {
               var8.setDisplayName(Messaging.H(Messaging.ab(var1.mm())));
            }

            var2.setItemMeta(var8);
         }
      }

      this.aCy.setItem(this.aCx, var2);
   }

   void c(NexusInventoryClickEvent var1) {
      if (this.aCv == null && this.aCw.isEmpty() || this.aCv != null && !this.aCv.contains(var1.getAction())) {
         var1.setCancelled(true);
      }

      for (Consumer var3 : Lists.newArrayList(this.aCw)) {
         var3.accept(var1);
      }
   }

   public void b(Consumer<NexusInventoryClickEvent> var1) {
      this.aCw.clear();
      this.aCw.add(var1);
   }

   public void setDescription(String var1) {
      ItemStack var2 = this.aCy.getItem(this.aCx);
      ItemMeta var3 = var2.getItemMeta();
      List var4 = Messaging.I(var1);
      var3.setDisplayName(ChatColor.RESET + (String)var4.get(0));
      var3.setLore(var4.subList(1, var4.size()));
      var3.addItemFlags(ItemFlag.HIDE_ATTRIBUTES);
      var2.setItemMeta(var3);
      this.aCy.setItem(this.aCx, var2);
   }

   public void d(Collection<InventoryAction> var1) {
      this.aCv = var1 != null && !var1.isEmpty() ? EnumSet.copyOf(var1) : EnumSet.allOf(InventoryAction.class);
   }

   public void c(ItemStack var1) {
      this.aCy.setItem(this.aCx, var1);
   }

   public void a(ItemStack var1, String var2) {
      this.a(var1, var2, null);
   }

   public void a(ItemStack var1, String var2, String var3) {
      ItemMeta var4 = var1.getItemMeta();
      var4.setDisplayName(ChatColor.RESET + Messaging.H(var2));
      if (var3 != null) {
         var4.setLore(Arrays.asList(aCz.split(Messaging.H(var3))));
      }

      var4.addItemFlags(ItemFlag.HIDE_ATTRIBUTES);
      var1.setItemMeta(var4);
      this.aCy.setItem(this.aCx, var1);
   }
}
