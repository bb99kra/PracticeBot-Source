package com.sheldera.practicebot.x;

import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;

public class to implements InventoryHolder {
   private final tp djO;

   public to() {
      this(tp.SPAWN);
   }

   public to(tp var1) {
      this.djO = var1 == null ? tp.SPAWN : var1;
   }

   public boolean Nd() {
      return this.djO == tp.TRIM;
   }

   @Override
   public Inventory getInventory() {
      return null;
   }
}
