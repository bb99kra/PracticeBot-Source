package com.sheldera.practicebot.x;

import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;

public class pA implements InventoryHolder {
   private final int cEE;

   public pA(int var1) {
      this.cEE = var1;
   }

   public int Fq() {
      return this.cEE;
   }

   @Override
   public Inventory getInventory() {
      return null;
   }
}
