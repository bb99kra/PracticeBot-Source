package com.sheldera.practicebot.x;

import com.google.common.base.Joiner;
import com.sheldera.nexusnpc.api.gui.ClickHandler;
import com.sheldera.nexusnpc.api.gui.InputMenus;
import com.sheldera.nexusnpc.api.gui.InventoryMenuPage;
import com.sheldera.nexusnpc.api.gui.InventoryMenuPattern;
import com.sheldera.nexusnpc.api.gui.InventoryMenuSlot;
import com.sheldera.nexusnpc.api.gui.Menu;
import com.sheldera.nexusnpc.api.gui.MenuContext;
import com.sheldera.nexusnpc.api.gui.MenuPattern;
import com.sheldera.nexusnpc.api.gui.MenuSlot;
import com.sheldera.nexusnpc.api.gui.NexusInventoryClickEvent;
import com.sheldera.nexusnpc.api.util.Messaging;
import java.util.ArrayList;
import java.util.function.Consumer;
import java.util.function.Function;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.entity.HumanEntity;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

@Menu(
   mm = "NPC Shop Item Editor",
   mn = InventoryType.CHEST,
   mk = {6, 9}
)
public class jd extends InventoryMenuPage {
   @MenuPattern(
      mr = {0, 6},
      ms = {@MenuSlot(
         mz = 'x',
         my = Material.AIR
      )},
      value = "xxx\nxxx\nxxx"
   )
   private InventoryMenuPattern bqs;
   private jc bqt;
   private final Consumer<jc> bqu;
   @MenuPattern(
      mr = {0, 0},
      ms = {@MenuSlot(
         mz = 'x',
         my = Material.AIR
      )},
      value = "xxx\nxxx\nxxx"
   )
   private InventoryMenuPattern bqv;
   private MenuContext aBH;
   private final jc bqw;

   public jd(jc var1, Consumer<jc> var2) {
      this.bqt = var1;
      this.bqw = this.bqt.qO();
      this.bqu = var2;
   }

   private ItemStack a(ItemStack var1, Function<String, String> var2) {
      ItemMeta var3 = var1.getItemMeta();
      var3.setDisplayName((String)var2.apply(var3.hasDisplayName() ? var3.getDisplayName() : ""));
      var1.setItemMeta(var3);
      return var1;
   }

   @Override
   public void a(MenuContext var1) {
      this.aBH = var1;
      if (this.bqw.display != null) {
         var1.K(40).c(this.bqw.ad(null));
      }

      var1.K(43).a(new ItemStack(Material.APPLE), bqx, this.bqw.purchases.size() + bqy);
      var1.K(43).b(var2x -> {
         this.bqw.qT();
         var1.K(43).setDescription(this.bqw.purchases.size() + bqy);
      });
      var1.K(33).a(new ItemStack(Material.EGG), bqz, bqA + this.bqw.timesPurchasable + (this.bqw.timesPurchasable == 0 ? bqB : ""));
      var1.K(33).b(var2x -> var1.mq().a(InputMenus.a(() -> String.valueOf(this.bqw.timesPurchasable), var2xx -> {
         this.bqw.timesPurchasable = Integer.parseInt(var2xx);
         var1.K(38).setDescription(bqA + this.bqw.timesPurchasable + (this.bqw.timesPurchasable == 0 ? bqB : ""));
      })));
      var1.K(42).a(new ItemStack(Material.EGG), bqC, bqA + this.bqw.globalTimesPurchasable + (this.bqw.globalTimesPurchasable == 0 ? bqB : ""));
      var1.K(42).b(var2x -> var1.mq().a(InputMenus.a(() -> String.valueOf(this.bqw.globalTimesPurchasable), var2xx -> {
         this.bqw.globalTimesPurchasable = Integer.parseInt(var2xx);
         var1.K(38).setDescription(bqA + this.bqw.globalTimesPurchasable + (this.bqw.globalTimesPurchasable == 0 ? bqB : ""));
      })));
      var1.K(38).a(new ItemStack(lp.c(bqD, bqE)), bqF, this.bqw.alreadyPurchasedMessage == null ? bqG : this.bqw.alreadyPurchasedMessage);
      var1.K(38).b(var2x -> InputMenus.a(var1.mq(), var2x, bre + this.bqw.alreadyPurchasedMessage, var2xx -> {
         this.bqw.alreadyPurchasedMessage = var2xx;
         var1.K(38).setDescription(this.bqw.alreadyPurchasedMessage);
      }));
      var1.K(30).a(new ItemStack(lp.c(bqH, bqI, bqD, bqE)), bqJ, this.bqw.resultMessage == null ? bqG : this.bqw.resultMessage);
      var1.K(30).b(var2x -> InputMenus.a(var1.mq(), var2x, brd + this.bqw.resultMessage, var2xx -> {
         this.bqw.resultMessage = var2xx;
         var1.K(30).setDescription(this.bqw.resultMessage);
      }));
      var1.K(29).a(new ItemStack(lp.c(bqK, bqD, bqE)), bqL, this.bqw.costMessage == null ? bqG : this.bqw.costMessage);
      var1.K(29).b(var2x -> InputMenus.a(var1.mq(), var2x, brc + this.bqw.costMessage, var2xx -> {
         this.bqw.costMessage = var2xx;
         var1.K(33).setDescription(this.bqw.costMessage);
      }));
      var1.K(32).a(new ItemStack(lp.c(bqM, bqD, bqE)), bqN, bqO + (this.bqw.clickToConfirmMessage == null ? bqG : this.bqw.clickToConfirmMessage));
      var1.K(32).b(var2x -> InputMenus.a(var1.mq(), var2x, brb + this.bqw.clickToConfirmMessage, var2xx -> {
         this.bqw.clickToConfirmMessage = var2xx;
         var1.K(32).setDescription(this.bqw.clickToConfirmMessage);
      }));
      var1.K(31).a(new ItemStack(Material.REDSTONE), bqP, bqQ + this.bqw.maxRepeatsOnShiftClick);
      var1.K(31).b(InputMenus.a(var1x -> this.bqw.maxRepeatsOnShiftClick = var1x, this.bqw.maxRepeatsOnShiftClick));
      var1.K(29).a(new ItemStack(Material.BEACON), bqR, bqQ + this.bqw.isVisibleExpression);
      var1.K(29).b(var2x -> InputMenus.a(var1.mq(), var2x, bra + this.bqw.isVisibleExpression, var2xx -> {
         this.bqw.isVisibleExpression = var2xx;
         var1.K(29).setDescription(this.bqw.isVisibleExpression);
      }));
      var1.K(38).a(new ItemStack(Material.ANVIL), bqS, bqQ + this.bqw.isClickableExpression);
      var1.K(38).b(var2x -> InputMenus.a(var1.mq(), var2x, bqZ + this.bqw.isClickableExpression, var2xx -> {
         this.bqw.isClickableExpression = var2xx;
         var1.K(38).setDescription(this.bqw.isClickableExpression);
      }));
      int var2 = 0;

      for (jP var4 : jO.rw()) {
         if (var4.a(null) != null) {
            jO var5 = this.bqw.cost.stream().filter(var4::b).findFirst().orElse(null);
            this.bqv.mf().get(var2).c(this.a(var4.a(var5), var0 -> var0 + bqY));
            this.bqv.mf().get(var2).b(var4x -> {
               if (!var4x.getWhoClicked().hasPermission(bqV) && !var4.f(var4x.getWhoClicked())) {
                  var4x.setCancelled(true);
                  Messaging.b(var4x.getWhoClicked(), bqW);
               } else {
                  var1.mq().a(var4.a(var5, var2xx -> this.bqw.a(var4::b, var2xx)));
               }
            });
            jO var6 = this.bqw.result.stream().filter(var4::b).findFirst().orElse(null);
            this.bqs.mf().get(var2).c(this.a(var4.a(var6), var0 -> var0 + bqX));
            this.bqs.mf().get(var2).b(var4x -> {
               if (!var4x.getWhoClicked().hasPermission(bqV) && !var4.f(var4x.getWhoClicked())) {
                  var4x.setCancelled(true);
                  Messaging.b(var4x.getWhoClicked(), bqW);
               } else {
                  var1.mq().a(var4.a(var6, var2xx -> this.bqw.b(var4::b, var2xx)));
               }
            });
            var2++;
         }
      }
   }

   @MenuSlot(
      lX = {5, 3},
      my = Material.REDSTONE_BLOCK,
      mv = 1,
      mm = "<7>Cancel"
   )
   public void e(InventoryMenuSlot var1, NexusInventoryClickEvent var2) {
      this.aBH.mq().mb();
   }

   @Override
   public void a(HumanEntity var1) {
      if (this.bqt != null && this.bqt.display == null) {
         this.bqt = null;
      }

      this.bqu.accept(this.bqt);
   }

   @MenuSlot(
      lX = {4, 5},
      my = Material.BOOK,
      mv = 1,
      mm = "<f>Set description"
   )
   public void f(InventoryMenuSlot var1, NexusInventoryClickEvent var2) {
      var2.setCancelled(true);
      if (this.bqw.display != null) {
         InputMenus.a(
            this.aBH.mq(),
            var2,
            bqT + (this.bqw.display.getItemMeta().hasLore() ? Joiner.on(bqU).skipNulls().join(this.bqw.display.getItemMeta().getLore()) : bqG),
            var1x -> {
               ItemMeta var2x = this.bqw.display.getItemMeta();
               if (var1x.isEmpty()) {
                  var2x.setLore(new ArrayList<>());
               } else {
                  var2x.setLore(Messaging.I(var1x));
               }

               this.bqw.display.setItemMeta(var2x);
            }
         );
      }
   }

   @MenuSlot(
      lX = {4, 3},
      my = Material.NAME_TAG,
      mv = 1,
      mm = "<f>Set name"
   )
   public void g(InventoryMenuSlot var1, NexusInventoryClickEvent var2) {
      var2.setCancelled(true);
      if (this.bqw.display != null) {
         this.aBH.mq().a(InputMenus.a(this.bqw.display.getItemMeta()::getDisplayName, var1x -> {
            ItemMeta var2x = this.bqw.display.getItemMeta();
            var2x.setDisplayName(ChatColor.RESET + Messaging.H(var1x));
            this.bqw.display.setItemMeta(var2x);
         }));
      }
   }

   @ClickHandler(
      lX = {4, 4}
   )
   public void h(InventoryMenuSlot var1, NexusInventoryClickEvent var2) {
      var2.setCancelled(true);
      if (var2.getCursor() != null) {
         var2.setCurrentItem(var2.getCursor());
         this.bqw.j(var2.getCursor());
      } else {
         var2.setCurrentItem(null);
         this.bqw.j(null);
      }
   }

   @MenuSlot(
      lX = {5, 4},
      my = Material.TNT,
      mv = 1,
      mm = "<c>Remove"
   )
   public void i(InventoryMenuSlot var1, NexusInventoryClickEvent var2) {
      this.bqt = null;
      this.aBH.mq().mb();
   }

   @MenuSlot(
      lX = {5, 5},
      my = Material.EMERALD_BLOCK,
      mv = 1,
      mm = "<a>Save"
   )
   public void j(InventoryMenuSlot var1, NexusInventoryClickEvent var2) {
      this.bqt = this.bqw;
      this.aBH.mq().mb();
   }
}
