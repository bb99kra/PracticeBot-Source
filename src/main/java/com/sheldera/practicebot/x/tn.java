package com.sheldera.practicebot.x;

import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;

public class tn implements InventoryHolder {
   private final int djN;

   public tn(int var1) {
      this.djN = var1;
   }

   public int Fq() {
      return this.djN;
   }

   @Override
   public Inventory getInventory() {
      return null;
   }
}
