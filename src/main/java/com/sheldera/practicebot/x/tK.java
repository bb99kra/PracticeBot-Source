package com.sheldera.practicebot.x;

import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;

public class tK implements InventoryHolder {
   private final int dlw;

   public tK(int var1) {
      this.dlw = var1;
   }

   public int Fq() {
      return this.dlw;
   }

   @Override
   public Inventory getInventory() {
      return null;
   }
}
