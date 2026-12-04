package com.sheldera.nexusnpc.api.gui;

import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import org.bukkit.Bukkit;
import org.bukkit.entity.HumanEntity;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.inventory.Inventory;

@Menu(
   mn = InventoryType.CHEST
)
class InputMenus$ChoiceInputMenu<T> extends InventoryMenuPage {
   private final Consumer<List<InputMenus$Choice<T>>> aBD;
   private final InputMenus$Choice<T>[] aBE;
   private final String title;
   private final InputMenus$Choice$Type aBF;

   public InputMenus$ChoiceInputMenu(String var1, InputMenus$Choice$Type var2, Consumer<List<InputMenus$Choice<T>>> var3, InputMenus$Choice<T>[] var4) {
      this.title = var1;
      this.aBD = var3;
      this.aBE = var4;
      this.aBF = var2;
   }

   @Override
   public Inventory q1(String var1) {
      return this.aBE.length <= 3
         ? Bukkit.createInventory(null, InventoryType.HOPPER, this.title)
         : Bukkit.createInventory(null, Math.min(54, this.aBE.length / 5 * 9 + 9), this.title);
   }

   @Override
   public void a(MenuContext var1) {
      for (int var2 = 0; var2 < this.aBE.length; var2++) {
         InputMenus$Choice var3 = this.aBE[var2];
         InventoryMenuSlot var4 = var1.K(var2 * 2);
         var4.c(var3.lZ());
         var4.b(var4x -> {
            var4x.setCancelled(true);
            boolean var5 = !var3.isActive();
            switch (this.aBF) {
               case PICKER:
                  for (int var6 = 0; var6 < this.aBE.length; var6++) {
                     this.aBE[var6].z(false);
                  }

                  var3.z(true);
                  var1.mq().mb();
                  break;
               case TOGGLE:
                  var3.z(var5);
                  var4.c(var3.lZ());
            }
         });
      }
   }

   @Override
   public void a(HumanEntity var1) {
      ArrayList var2 = Lists.newArrayListWithExpectedSize(this.aBE.length);

      for (InputMenus$Choice var6 : this.aBE) {
         if (var6.isActive()) {
            var2.add(var6);
         }
      }

      this.aBD.accept(var2);
   }
}
