package com.sheldera.nexusnpc.api.gui;

import java.util.function.Function;
import java.util.function.Supplier;
import org.bukkit.Material;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

@Menu(
   mn = InventoryType.ANVIL
)
class InputMenus$StringInputMenu extends InventoryMenuPage {
   private final Function<String, Boolean> aBG;
   private MenuContext aBH;
   @MenuSlot(
      lX = {0, 0},
      my = Material.PAPER,
      mv = 1
   )
   private InventoryMenuSlot aBI;
   private final Supplier<String> aBJ;
   private final String aBK;

   public InputMenus$StringInputMenu(String var1, Supplier<String> var2, Function<String, Boolean> var3) {
      this.aBK = var1;
      this.aBJ = var2;
      this.aBG = var3;
   }

   @ClickHandler(
      lX = {0, 0}
   )
   public void a(InventoryMenuSlot var1, NexusInventoryClickEvent var2) {
      var2.setCancelled(true);
      this.aBH.mq().mb();
   }

   @Override
   public void a(MenuContext var1) {
      this.aBH = var1;
      var1.setTitle(this.aBK);
      ItemStack var2 = this.aBI.getCurrentItem();
      ItemMeta var3 = var2.getItemMeta();
      String var4 = this.aBJ.get();
      var3.setDisplayName(var4 == null ? aBL : var4);
      var2.setItemMeta(var3);
   }

   @ClickHandler(
      lX = {0, 2}
   )
   public void b(InventoryMenuSlot var1, NexusInventoryClickEvent var2) {
      var2.setCancelled(true);
      String var3 = var1.getCurrentItem() != null && var1.getCurrentItem().getItemMeta() != null ? var1.getCurrentItem().getItemMeta().getDisplayName() : null;
      if (var3 != null && (var3.isEmpty() || var3.equalsIgnoreCase(aBL) || var3.equalsIgnoreCase(aBM))) {
         var3 = null;
      }

      if (this.aBG.apply(var3)) {
         this.aBH.mq().mb();
      }
   }
}
