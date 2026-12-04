package com.sheldera.practicebot.x;

import com.google.common.base.Joiner;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Iterables;
import com.google.common.collect.Lists;
import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.expr.CompiledExpression;
import com.sheldera.nexusnpc.api.expr.ExpressionEngine$ExpressionCompileException;
import com.sheldera.nexusnpc.api.expr.ExpressionScope;
import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.nexusnpc.api.util.Placeholders;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.function.Function;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.bukkit.Bukkit;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

public class jc implements Cloneable {
   @Persist
   String alreadyPurchasedMessage;
   @Persist
   String clickToConfirmMessage;
   @Persist
   List<jO> cost = new ArrayList<>();
   @Persist
   String costMessage;
   private List<String> bpV = ImmutableList.of();
   private String bpW;
   @Persist
   ItemStack display;
   @Persist
   int globalTimesPurchasable;
   @Persist
   String isClickableExpression;
   @Persist
   String isVisibleExpression;
   @Persist
   boolean maxRepeatsOnShiftClick;
   @Persist
   private int npurchases;
   @Persist(
      nF = UUID.class
   )
   final Map<UUID, Integer> purchases = new HashMap<>();
   @Persist
   List<jO> result = new ArrayList<>();
   @Persist
   String resultMessage;
   @Persist
   int timesPurchasable;
   private static final Pattern bpX = Pattern.compile(jc.bqr, 2);

   public jc() {
      ConfigurationSection var1 = gw.SHOP_DEFAULT_ITEM_SETTINGS.asSection();
      this.alreadyPurchasedMessage = !var1.getString(bpY, "").isEmpty() ? Messaging.H(var1.getString(bpY)) : null;
      this.clickToConfirmMessage = !var1.getString(bpZ, "").isEmpty() ? Messaging.H(var1.getString(bpZ, "")) : null;
      this.costMessage = !var1.getString(bqa, "").isEmpty() ? Messaging.H(var1.getString(bqa)) : null;
      this.resultMessage = !var1.getString(bqb, "").isEmpty() ? Messaging.H(var1.getString(bqb)) : null;
      this.maxRepeatsOnShiftClick = var1.getBoolean(bqc, false);
      this.timesPurchasable = var1.getInt(bqd, 0);
      this.globalTimesPurchasable = var1.getInt(bqe, 0);
      if (!var1.getString(bqf, "").isEmpty()) {
         this.bpV = Messaging.I(var1.getString(bqf));
      }

      if (!var1.getString(bqg, "").isEmpty()) {
         this.bpW = Messaging.H(var1.getString(""));
      }
   }

   private List<jQ> a(List<jO> var1, Function<jO, jQ> var2) {
      ArrayList var3 = new ArrayList();

      for (jO var5 : var1) {
         jQ var6 = (jQ)var2.apply(var5);
         if (!var6.rx()) {
            var3.forEach(jQ::ry);
            return null;
         }

         var6.run();
         var3.add(var6);
      }

      return var3;
   }

   private void a(List<jO> var1, Function<jO, Boolean> var2, jO var3) {
      for (int var4 = 0; var4 < var1.size(); var4++) {
         if ((Boolean)var2.apply((jO)var1.get(var4))) {
            if (var3 == null) {
               var1.remove(var4);
            } else {
               var1.set(var4, var3);
            }

            return;
         }
      }

      if (var3 != null) {
         var1.add(var3);
      }
   }

   void a(Function<jO, Boolean> var1, jO var2) {
      this.a(this.cost, var1, var2);
   }

   void b(Function<jO, Boolean> var1, jO var2) {
      this.a(this.result, var1, var2);
   }

   public jc qO() {
      try {
         jc var1 = (jc)super.clone();
         var1.cost = new ArrayList<>();

         for (jO var3 : this.cost) {
            var1.cost.add(var3.rv());
         }

         var1.result = new ArrayList<>();

         for (jO var6 : this.result) {
            var1.result.add(var6.rv());
         }

         return var1;
      } catch (CloneNotSupportedException var4) {
         throw new Error(var4);
      }
   }

   public List<jO> qP() {
      return this.cost;
   }

   public ItemStack ad(Player var1) {
      if (this.display == null) {
         return null;
      } else {
         if (this.isVisibleExpression != null) {
            try {
               CompiledExpression var2 = NexusCoreAPI.ig().i1(this.isVisibleExpression);
               ExpressionScope var3 = ExpressionScope.p(var1);
               if (!var2.b(var3)) {
                  return null;
               }
            } catch (ExpressionEngine$ExpressionCompileException var5) {
               var5.printStackTrace();
            }
         }

         ItemStack var6 = this.display.clone();
         ItemMeta var7 = var6.getItemMeta();
         if (var7.hasDisplayName()) {
            var7.setDisplayName(this.c(var7.getDisplayName(), var1));
         }

         if (gw.SHOP_USE_DEFAULT_DESCRIPTION.asBoolean() && !var7.hasLore()) {
            ArrayList var4 = new ArrayList();
            this.cost.forEach(var1x -> var4.add(var1x.qF()));
            this.result.forEach(var1x -> {
               if (!(var1x instanceof jC)) {
                  var4.add(var1x.qF());
               }
            });
            if (this.timesPurchasable > 0) {
               var4.add(bqh + this.timesPurchasable);
            }

            var7.setLore(var4);
         }

         if (var7.hasLore()) {
            var7.setLore(Lists.transform(var7.getLore(), var2x -> this.c(var2x, var1)));
         }

         var6.setItemMeta(var7);
         return var6;
      }
   }

   public List<jO> qQ() {
      return this.result;
   }

   public boolean qR() {
      return this.maxRepeatsOnShiftClick;
   }

   public boolean qS() {
      return this.clickToConfirmMessage != null;
   }

   public void a(ja var1, jj var2, Player var3, boolean var4, boolean var5) {
      this.a(var1, var2, var3, new kZ(var3.getInventory()), var4, var5);
   }

   void a(ja var1, jj var2, Player var3, kZ var4, boolean var5, boolean var6) {
      if (this.isClickableExpression != null) {
         try {
            CompiledExpression var7 = NexusCoreAPI.ig().i1(this.isClickableExpression);
            ExpressionScope var8 = ExpressionScope.p(var3);
            if (!var7.b(var8)) {
               return;
            }
         } catch (ExpressionEngine$ExpressionCompileException var11) {
            var11.printStackTrace();
         }
      }

      if (this.globalTimesPurchasable <= 0 || this.npurchases < this.globalTimesPurchasable) {
         if (this.timesPurchasable > 0 && this.purchases.getOrDefault(var3.getUniqueId(), 0) >= this.timesPurchasable) {
            if (this.alreadyPurchasedMessage != null) {
               Messaging.b(var3, this.c(this.alreadyPurchasedMessage, var3));
            }
         } else if (this.clickToConfirmMessage != null && !var6) {
            Messaging.b(var3, this.c(this.clickToConfirmMessage, var3));
         } else {
            int var12 = Integer.MAX_VALUE;
            if (this.maxRepeatsOnShiftClick && var5) {
               for (jO var9 : this.cost) {
                  int var10 = var9.a(var3, var4);
                  if (var10 != -1) {
                     var12 = Math.min(var12, var10);
                  }
               }

               if (var12 == 0) {
                  return;
               }
            }

            int var14 = var12 == Integer.MAX_VALUE ? 1 : var12;
            List var15 = this.a(this.cost, var4x -> var4x.b(var2, var3, var4, var14));
            if (var15 == null) {
               if (this.costMessage != null) {
                  Messaging.b(var3, this.c(this.costMessage, var3));
               }
            } else if (this.a(this.result, var4x -> var4x.a(var2, var3, var4, var14)) == null) {
               var15.forEach(jQ::ry);
            } else {
               if (this.resultMessage != null) {
                  Messaging.b(var3, this.c(this.resultMessage, var3));
               }

               if (this.timesPurchasable > 0) {
                  this.purchases.put(var3.getUniqueId(), this.purchases.getOrDefault(var3.getUniqueId(), 0) + 1);
               }

               if (this.globalTimesPurchasable > 0) {
                  this.npurchases++;
               }

               if (jg.brl.getRegisteredListeners().length > 0) {
                  Bukkit.getPluginManager().callEvent(new jg(var3, var1, this));
               }
            }
         }
      }
   }

   private String c(String var1, Player var2) {
      var1 = Placeholders.a(var1, var2);
      StringBuffer var3 = new StringBuffer();
      Matcher var4 = bpX.matcher(var1);

      while (var4.find()) {
         if (var4.group(1).equalsIgnoreCase(bqi)) {
            var4.appendReplacement(var3, Integer.toString(this.timesPurchasable));
         } else if ((var4.group(1).equalsIgnoreCase(bqj) ? this.cost : this.result).isEmpty()) {
            var4.appendReplacement(var3, "");
         } else {
            var4.appendReplacement(
               var3,
               Joiner.on(bqk)
                  .join(Iterables.transform(var4.group(1).equalsIgnoreCase(bqj) ? this.cost : this.result, jO::qF))
                  .replace(bql, bqm)
                  .replace(bqn, bqo)
            );
         }
      }

      var4.appendTail(var3);
      return var3.toString();
   }

   public void qT() {
      this.purchases.clear();
   }

   public void p(UUID var1) {
      this.purchases.remove(var1);
   }

   public void j(ItemStack var1) {
      this.display = var1 == null ? null : var1.clone();
      if (this.display != null) {
         if (this.bpW != null) {
            ItemMeta var2 = this.display.getItemMeta();
            var2.setDisplayName(this.bpW.replace(bqp, var2.getItemName()));
            this.display.setItemMeta(var2);
         }

         if (!this.bpV.isEmpty()) {
            ArrayList var6 = new ArrayList();
            ItemMeta var3 = this.display.getItemMeta();

            for (String var5 : this.bpV) {
               if (var5.trim().equals(bqq)) {
                  var6.addAll(var3.getLore());
               } else {
                  var6.add(var5);
               }
            }

            var3.setLore(var6);
            this.display.setItemMeta(var3);
         }
      }
   }
}
