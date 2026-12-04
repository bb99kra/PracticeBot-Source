package com.sheldera.practicebot.x;

import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;

public class vv implements InventoryHolder {
   private final int dCx;

   public vv(int var1) {
      this.dCx = var1;
   }

   public int Fq() {
      return this.dCx;
   }

   @Override
   public Inventory getInventory() {
      return null;
   }
}
