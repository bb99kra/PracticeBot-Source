package com.sheldera.practicebot.x;

import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;

public class qV implements InventoryHolder {
   private final int cMa;

   public qV(int var1) {
      this.cMa = var1;
   }

   public int Fq() {
      return this.cMa;
   }

   @Override
   public Inventory getInventory() {
      return null;
   }
}
