package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.nexusnpc.api.util.SpigotUtil;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import nexus.libs.kyori.adventure.platform.bukkit.BukkitComponentSerializer;
import nexus.libs.kyori.adventure.text.Component;
import org.bukkit.Material;
import org.bukkit.entity.Entity;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.Damageable;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.Repairable;

public class jJ extends jO {
   @Persist
   public List<ItemStack> items = new ArrayList<>();
   @Persist
   public List<String> metaFilter = new ArrayList<>();
   @Persist
   public boolean requireUndamaged = true;
   private static boolean bsU = true;

   public jJ() {
   }

   public jJ(ItemStack... var1) {
      this(Arrays.asList(var1));
   }

   public jJ(List<ItemStack> var1) {
      this.m(var1);
   }

   private Boolean a(kZ var1, int var2) {
      ItemStack[] var3 = var1.rd();
      int var4 = 0;

      for (ItemStack var8 : var3) {
         if (var8 == null || var8.getType() == Material.AIR) {
            var4++;
         }
      }

      return var4 >= this.items.size() * var2;
   }

   @Override
   public String qF() {
      if (this.items.size() == 1) {
         return this.m(this.items.get(0));
      } else {
         String var1 = this.items.size() + bsV;

         for (int var2 = 0; var2 < this.items.size(); var2++) {
            ItemStack var3 = this.items.get(var2);
            var1 = var1 + bsW + this.m(var3);
            if (var2 == 3) {
               var1 = var1 + bsX;
               break;
            }
         }

         return var1;
      }
   }

   @Override
   public int a(Entity var1, kZ var2) {
      ItemStack[] var3 = var2.rd();
      List var4 = this.items.stream().map(ItemStack::getAmount).collect(Collectors.toList());
      List var5 = this.items.stream().map(var0 -> 0).collect(Collectors.toList());

      for (int var6 = 0; var6 < var3.length; var6++) {
         ItemStack var7 = var3[var6];
         if (var7 != null && var7.getType() != Material.AIR && !this.n(var7)) {
            for (int var8 = 0; var8 < this.items.size(); var8++) {
               if (this.a(this.items.get(var8), var7)) {
                  var5.set(var8, (Integer)var5.get(var8) + var7.getAmount());
                  break;
               }
            }
         }
      }

      return IntStream.range(0, var4.size())
         .map(var2x -> var4.get(var2x) == 0 ? 0 : (Integer)var5.get(var2x) / (Integer)var4.get(var2x))
         .reduce(Math::min)
         .orElse(0);
   }

   private void a(ItemStack[] var1, int var2) {
      for (int var3 = 0; var3 < var2; var3++) {
         List var4 = this.items.stream().map(ItemStack::clone).collect(Collectors.toList());

         for (int var5 = 0; var5 < var1.length; var5++) {
            if (var4.isEmpty()) {
               return;
            }

            if (var1[var5] != null) {
               ItemStack var6 = (ItemStack)var4.get(var4.size() - 1);
               if (var1[var5].isSimilar(var6) && var1[var5].getAmount() < var1[var5].getMaxStackSize()) {
                  int var7 = var1[var5].getMaxStackSize() - var1[var5].getAmount();
                  if (var7 >= var6.getAmount()) {
                     var1[var5].setAmount(var1[var5].getAmount() + var6.getAmount());
                     var4.remove(var4.size() - 1);
                  } else {
                     var1[var5].setAmount(var1[var5].getAmount() + var7);
                     var6.setAmount(var6.getAmount() - var7);
                  }
               }
            }
         }

         for (int var8 = 0; var8 < var1.length && !var4.isEmpty(); var8++) {
            if (var1[var8] == null || var1[var8].getType() == Material.AIR) {
               var1[var8] = (ItemStack)var4.remove(var4.size() - 1);
            }
         }
      }
   }

   @Override
   public jQ a(jj var1, Entity var2, kZ var3, int var4) {
      return jQ.a(() -> (var1.rf() || this.a(var1.rd(), var4, false)) && this.a(var3, var4), () -> {
         var1.e(var2xx -> this.a(var2xx, var4, true));
         var3.e(var2xx -> this.a(var2xx, var4));
      }, () -> {
         var1.a(var2xx -> this.a(var2xx, var4), this.items.size() * var4);
         var3.e(var2xx -> this.a(var2xx, var4, true));
      });
   }

   private boolean a(ItemStack var1, ItemStack var2) {
      if (this.metaFilter.size() > 0) {
         var2.setItemMeta(var2.getItemMeta());
      }

      if (Messaging.ow()) {
         Messaging.d(bsY + var1 + bsZ + var2 + bta + this.metaFilter + btb + var1.isSimilar(var2));
      }

      if (var1.getType() == var2.getType() && (this.metaFilter.size() <= 0 || this.a(var1, var2, this.metaFilter))) {
         if (this.metaFilter.size() == 0) {
            if (!this.requireUndamaged && var1.getItemMeta() instanceof Repairable && var2.getItemMeta() instanceof Repairable) {
               var1 = var1.clone();
               var2 = var2.clone();
               ItemMeta var3 = var1.getItemMeta();
               ((Repairable)var3).setRepairCost(0);
               var1.setItemMeta(var3);
               var3 = var2.getItemMeta();
               ((Repairable)var3).setRepairCost(0);
               var2.setItemMeta(var3);
            }

            if (!var1.isSimilar(var2)) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   private boolean a(ItemStack var1, ItemStack var2, List<String> var3) {
      Map var4 = lc.getComponentMap(var1);
      Map var5 = lc.getComponentMap(var2);

      for (String var7 : var3) {
         String[] var8 = var7.split(btc);
         Object var9 = var4;
         Object var10 = var5;

         for (int var11 = 0; var11 < var8.length; var11++) {
            if (var9 == null || var10 == null) {
               return false;
            }

            if (var11 < var8.length - 1 && !(var9 instanceof Map)) {
               return false;
            }

            if (var11 < var8.length - 1 && !(var10 instanceof Map)) {
               return false;
            }

            Map var12 = (Map)var9;
            Map var13 = (Map)var10;
            if (!var12.containsKey(var8[var11])) {
               Messaging.g(btd + this.metaFilter + bte + var4);
               return false;
            }

            if (!var13.containsKey(var8[var11])) {
               return false;
            }

            var9 = var12.get(var8[var11]);
            var10 = var13.get(var8[var11]);
            if (var11 == var8.length - 1 && !var9.equals(var10)) {
               return false;
            }
         }
      }

      return true;
   }

   void m(List<ItemStack> var1) {
      this.items = var1;
      if (this.metaFilter.size() != 0) {
         for (ItemStack var3 : var1) {
            this.a(var3, var3, this.metaFilter);
         }
      }
   }

   private String m(ItemStack var1) {
      if (bsU) {
         try {
            return BukkitComponentSerializer.legacy()
               .serialize(Component.text(var1.getAmount() + btf).append(Component.translatable().key(var1.getTranslationKey())));
         } catch (NullPointerException var3) {
         }
      }

      return var1.getAmount() + btf + lp.a(var1.getType());
   }

   @Override
   public jQ b(jj var1, Entity var2, kZ var3, int var4) {
      return jQ.a(() -> (var1.rf() || var1.aH(this.items.size() * var4)) && this.a(var3.rd(), var4, false), () -> {
         var1.a(var2xx -> this.a(var2xx, var4), this.items.size() * var4);
         var3.e(var2xx -> this.a(var2xx, var4, true));
      }, () -> {
         var1.e(var2xx -> this.a(var2xx, var4, true));
         var3.e(var2xx -> this.a(var2xx, var4));
      });
   }

   private boolean a(ItemStack[] var1, int var2, boolean var3) {
      List var4 = this.items.stream().map(var1x -> var1x.getAmount() * var2).collect(Collectors.toList());

      for (int var5 = 0; var5 < var1.length; var5++) {
         ItemStack var6 = var1[var5];
         if (var6 != null && var6.getType() != Material.AIR && !this.n(var6)) {
            var6 = var6.clone();

            for (int var7 = 0; var7 < this.items.size() && var6 != null; var7++) {
               ItemStack var8 = this.items.get(var7);
               if ((Integer)var4.get(var7) > 0 && this.a(var8, var6)) {
                  int var9 = (Integer)var4.get(var7);
                  int var10 = var6.getAmount() > var9 ? var9 : var6.getAmount();
                  if (var6.getAmount() == var10) {
                     var6 = null;
                  } else {
                     var6.setAmount(var6.getAmount() - var10);
                  }

                  if (var3) {
                     if (var6 == null) {
                        var1[var5] = null;
                     } else {
                        var1[var5] = var6.clone();
                     }
                  }

                  var4.set(var7, var9 - var10);
               }
            }
         }
      }

      return var4.stream().collect(Collectors.summingInt(var0 -> var0)) <= 0;
   }

   private boolean n(ItemStack var1) {
      if (!this.requireUndamaged) {
         return false;
      } else {
         return SpigotUtil.oG()
            ? var1.getItemMeta() instanceof Damageable && ((Damageable)var1.getItemMeta()).getDamage() != 0
            : var1.getType().getMaxDurability() != 0 && var1.getDurability() != 0;
      }
   }

   static {
      try {
         Class.forName(btg);
      } catch (ClassNotFoundException var1) {
         bsU = false;
      }
   }
}
