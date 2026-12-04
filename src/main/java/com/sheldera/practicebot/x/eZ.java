package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

final class eZ {
   private final Map<UUID, fa> Qv = new ConcurrentHashMap<>();
   private final fk Qw;

   eZ(fk var1) {
      this.Qw = var1;
   }

   void a(UUID var1, Inventory var2) {
      if (var1 != null) {
         fa var3 = this.Qv.get(var1);
         if (var3 != null && (var2 == null || var3.QE == var2)) {
            this.Qv.remove(var1, var3);
            if (var3.QF != null) {
               var3.QF.cancel();
            }
         }
      }
   }

   void fQ() {
      for (fa var2 : this.Qv.values()) {
         if (var2.QF != null) {
            var2.QF.cancel();
         }
      }

      this.Qv.clear();
   }

   boolean a(Player var1, Inventory var2) {
      fa var3 = var1 == null ? null : this.Qv.get(var1.getUniqueId());
      return var3 != null && var3.QE == var2;
   }

   void a(Player var1, Inventory var2, boolean var3) {
      if (var1 != null && var2 != null && var1.isOnline()) {
         InventoryHolder var4 = var1.getOpenInventory().getTopInventory().getHolder();
         boolean var5 = var4 instanceof fb || var4 instanceof fE;
         this.a(var1.getUniqueId(), null);
         boolean var6 = var5 ? this.Qw.gS() : this.Qw.gI();
         if (var3 && var6) {
            ItemStack[] var7 = this.a(var2.getContents());
            ItemStack var8 = var5 ? this.a(this.Qw.gW()) : null;
            TreeMap var9 = new TreeMap();

            for (int var10 = 0; var10 < var7.length; var10++) {
               ItemStack var11 = var7[var10];
               if (var11 != null && !var11.getType().isAir()) {
                  var2.setItem(var10, var8);
                  int var12 = var5 ? this.b(var10, var7.length, this.Qw.gT()) : this.a(var10, var7.length, this.Qw.gJ());
                  var9.computeIfAbsent(var12, var0 -> new ArrayList<>()).add(var10);
               } else {
                  var2.setItem(var10, null);
               }
            }

            var1.openInventory(var2);
            if (!var9.isEmpty()) {
               this.a(var1, var5 ? this.Qw.gY() : this.Qw.gM(), var5 ? this.Qw.gZ() : this.Qw.gN(), var5 ? this.Qw.ha() : this.Qw.gO());
               Object var18 = var5 ? this.a(var9.values(), this.Qw.gV()) : new ArrayList(var9.values());
               ItemStack var19 = this.a(var5 ? this.Qw.gX() : this.Qw.gL());
               fa var20 = new fa(var2);
               this.Qv.put(var1.getUniqueId(), var20);
               int[] var13 = new int[]{0};
               int[] var14 = new int[]{-1};
               boolean[] var15 = new boolean[]{false};
               long var16 = var5 ? this.Qw.gU() : this.Qw.gK();
               var20.QF = NexusCoreAPI.in().a(var1, () -> {
                  if (var1.isOnline() && var1.getOpenInventory().getTopInventory() == var2 && this.Qv.get(var1.getUniqueId()) == var20) {
                     if (var14[0] >= 0) {
                        for (Integer var12x : (List)var18.get(var14[0])) {
                           var2.setItem(var12x, var7[var12x]);
                        }

                        var14[0] = -1;
                     }

                     if (var13[0] >= var18.size()) {
                        this.Qv.remove(var1.getUniqueId(), var20);
                        if (!var5) {
                           this.a(var1, this.Qw.gP(), this.Qw.gQ(), this.Qw.gR());
                        }

                        if (var20.QF != null) {
                           var20.QF.cancel();
                        }
                     } else {
                        for (Integer var14x : (List)var18.get(var13[0])) {
                           var2.setItem(var14x, var19);
                        }

                        var14[0] = (int)(var13[0]++);
                        if (var5 && !var15[0] && (double)var13[0] / var18.size() >= this.Qw.he()) {
                           var15[0] = true;
                           this.a(var1, this.Qw.hb(), this.Qw.hc(), this.Qw.hd());
                        }
                     }
                  } else {
                     this.a(var1.getUniqueId(), var2);
                  }
               }, 1L, var16);
            }
         } else {
            var1.openInventory(var2);
            this.a(var1, var5 ? this.Qw.gY() : this.Qw.gM(), var5 ? this.Qw.gZ() : this.Qw.gN(), var5 ? this.Qw.ha() : this.Qw.gO());
         }
      }
   }

   void a(Player var1) {
      this.a(var1, this.Qw.hf(), this.Qw.hg(), this.Qw.hh());
   }

   private ItemStack[] a(ItemStack[] var1) {
      ItemStack[] var2 = new ItemStack[var1.length];

      for (int var3 = 0; var3 < var1.length; var3++) {
         var2[var3] = var1[var3] == null ? null : var1[var3].clone();
      }

      return var2;
   }

   private List<List<Integer>> a(Collection<List<Integer>> var1, int var2) {
      ArrayList var3 = new ArrayList(var1);
      if (var3.size() <= 1) {
         return var3;
      } else {
         int var4 = Math.max(1, Math.min(var2, var3.size()));
         ArrayList var5 = new ArrayList(var4);

         for (int var6 = 0; var6 < var4; var6++) {
            var5.add(new ArrayList());
         }

         for (int var8 = 0; var8 < var3.size(); var8++) {
            int var7 = Math.min(var4 - 1, var8 * var4 / var3.size());
            ((List)var5.get(var7)).addAll((Collection)var3.get(var8));
         }

         return var5;
      }
   }

   private int a(int var1, int var2, String var3) {
      String var4 = var3 == null ? Qx : var3.trim().toUpperCase(Locale.ROOT);
      if (!Qx.equals(var4)) {
         return this.b(var1, var2, var4);
      } else {
         int var5 = Math.max(1, var2 / 9);
         int var6 = var1 / 9;
         int var7 = var1 % 9;
         return Math.abs(var6 * 2 - (var5 - 1)) + Math.abs(var7 * 2 - 8);
      }
   }

   private ItemStack a(Material var1) {
      ItemStack var2 = new ItemStack(var1);
      ItemMeta var3 = var2.getItemMeta();
      if (var3 != null) {
         var3.setHideTooltip(true);
         var2.setItemMeta(var3);
      }

      return var2;
   }

   private void a(Player var1, Sound var2, float var3, float var4) {
      if (var2 != null && !(var3 <= 0.0F)) {
         var1.playSound(var1.getLocation(), var2, var3, var4);
      }
   }

   private int b(int var1, int var2, String var3) {
      int var4 = Math.max(1, var2 / 9);
      int var5 = var1 / 9;
      int var6 = var1 % 9;
      String var7 = var3 == null ? Qy : var3.trim().toUpperCase(Locale.ROOT);
      if (Qz.equals(var7)) {
         return 4 - Math.abs(var6 - 4);
      } else if (QA.equals(var7)) {
         return 8 - var6;
      } else if (QB.equals(var7)) {
         return var6;
      } else if (QC.equals(var7)) {
         return var5;
      } else {
         return QD.equals(var7) ? var4 - 1 - var5 : Math.abs(var6 - 4);
      }
   }
}
