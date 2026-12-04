package com.sheldera.practicebot.x;

import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;

public class tk implements InventoryHolder {
   private final nN djK;

   public tk(nN var1) {
      this.djK = var1 == null ? nN.NORMAL : var1;
   }

   public nN tp() {
      return this.djK;
   }

   @Override
   public Inventory getInventory() {
      return null;
   }
}
