package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.gui.InputMenus;
import com.sheldera.nexusnpc.api.gui.InputMenus$Choice;
import com.sheldera.nexusnpc.api.gui.InventoryMenuPage;
import com.sheldera.nexusnpc.api.gui.InventoryMenuSlot;
import com.sheldera.nexusnpc.api.gui.Menu;
import com.sheldera.nexusnpc.api.gui.MenuContext;
import com.sheldera.nexusnpc.api.gui.MenuSlot;
import com.sheldera.nexusnpc.api.gui.NexusInventoryClickEvent;
import com.sheldera.nexusnpc.api.util.Messaging;
import com.sheldera.nexusnpc.core.trait.ShopTrait;
import net.milkbowl.vault.economy.Economy;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.inventory.ItemStack;

@Menu(
   mm = "NPC Shop Editor",
   mn = InventoryType.CHEST,
   mk = {2, 9}
)
public class jh extends InventoryMenuPage {
   MenuContext aBH;
   private final ja brm;
   final jj brn;
   private final ShopTrait bro;

   public jh(ShopTrait var1, ja var2) {
      this.bro = var1;
      this.brm = var2;
      this.brn = var1 != null && var1.storage != null ? var1.storage : var2.storage;
   }

   @Override
   public void a(MenuContext var1) {
      this.aBH = var1;
      var1.K(0).setDescription(brp + this.brm.qM());
      var1.K(4).setDescription(brq + this.brm.getTitle());
      if (this.bro != null) {
         var1.K(6).setDescription(brr + this.brm.jx().equals(this.bro.rightClickShop));
         var1.K(8).setDescription(brs + this.brm.qN());
      }

      boolean var2 = false;

      try {
         if (Bukkit.getServicesManager().getRegistration(Economy.class).getProvider() != null) {
            var2 = true;
         }
      } catch (Throwable var4) {
      }

      if (var2) {
         var1.K(12).c(new ItemStack(Material.EMERALD, 1));
         var1.K(12).setDescription(brt + this.brn.rc() + bru);
      }
   }

   @MenuSlot(
      lX = {1, 3}
   )
   public void m(InventoryMenuSlot var1, NexusInventoryClickEvent var2) {
      try {
         if (Bukkit.getServicesManager().getRegistration(Economy.class).getProvider() == null) {
            return;
         }
      } catch (Throwable var4) {
         return;
      }

      new ji(this, var2);
   }

   @MenuSlot(
      lX = {0, 2},
      my = Material.FEATHER,
      mv = 1,
      mm = "<f>Edit shop items"
   )
   public void n(InventoryMenuSlot var1, NexusInventoryClickEvent var2) {
      this.aBH.mq().a(new jb(this.brm));
   }

   @MenuSlot(
      lX = {0, 0},
      mw = {"OAK_SIGN", "SIGN"},
      mv = 1
   )
   public void o(InventoryMenuSlot var1, NexusInventoryClickEvent var2) {
      this.aBH.mq().a(InputMenus.a(this.brm::qM, this.brm::aO));
   }

   @MenuSlot(
      lX = {0, 8},
      my = Material.CHEST,
      mv = 1,
      mm = "<f>Set shop type"
   )
   public void p(InventoryMenuSlot var1, NexusInventoryClickEvent var2) {
      if (!var2.getWhoClicked().hasPermission(brv) && !var2.getWhoClicked().hasPermission(brw)) {
         var2.setCancelled(true);
         Messaging.b(var2.getWhoClicked(), brx);
      } else {
         this.aBH
            .mq()
            .a(
               InputMenus.a(
                  bry,
                  var1x -> this.brm.a((jn)var1x.ag()),
                  InputMenus$Choice.a(jn.DEFAULT, Material.CHEST, brz, this.brm.qN() == jn.DEFAULT),
                  InputMenus$Choice.a(jn.CHEST_4X9, Material.CHEST, brA, this.brm.qN() == jn.CHEST_4X9),
                  InputMenus$Choice.a(jn.CHEST_3X9, Material.CHEST, brB, this.brm.qN() == jn.CHEST_3X9),
                  InputMenus$Choice.a(jn.CHEST_2X9, Material.CHEST, brC, this.brm.qN() == jn.CHEST_2X9),
                  InputMenus$Choice.a(jn.CHEST_1X9, Material.CHEST, brD, this.brm.qN() == jn.CHEST_1X9),
                  InputMenus$Choice.a(jn.TRADER, Material.EMERALD, brE, this.brm.qN() == jn.TRADER)
               )
            );
      }
   }

   @MenuSlot(
      lX = {0, 4},
      my = Material.NAME_TAG,
      mv = 1
   )
   public void q(InventoryMenuSlot var1, NexusInventoryClickEvent var2) {
      this.aBH.mq().a(InputMenus.a(this.brm::getTitle, this.brm::setTitle));
   }

   @MenuSlot(
      lX = {0, 6},
      mw = {"COMMAND_BLOCK", "COMMAND"},
      mv = 1
   )
   public void r(InventoryMenuSlot var1, NexusInventoryClickEvent var2) {
      if (!var2.getWhoClicked().hasPermission(brv) && !var2.getWhoClicked().hasPermission(brF)) {
         var2.setCancelled(true);
         Messaging.b(var2.getWhoClicked(), brx);
      } else {
         var2.setCancelled(true);
         if (this.bro != null) {
            if (this.brm.jx().equals(this.bro.rightClickShop)) {
               this.bro.rightClickShop = null;
            } else {
               this.bro.rightClickShop = this.brm.name;
            }

            this.aBH.K(6).setDescription(brr + this.brm.jx().equals(this.bro.rightClickShop));
         }
      }
   }

   @MenuSlot(
      lX = {1, 1},
      my = Material.ENDER_CHEST,
      mv = 1,
      mm = "<f>View inventory"
   )
   public void s(InventoryMenuSlot var1, NexusInventoryClickEvent var2) {
      this.aBH.mq().a(this.brn.e(var2.getWhoClicked()));
   }
}
