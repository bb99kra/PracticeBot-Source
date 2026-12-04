package com.sheldera.practicebot.x;

import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;

public class tm implements InventoryHolder {
   private final int djM;

   public tm(int var1) {
      this.djM = var1;
   }

   public int Fq() {
      return this.djM;
   }

   @Override
   public Inventory getInventory() {
      return null;
   }
}
