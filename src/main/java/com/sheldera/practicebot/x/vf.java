package com.sheldera.practicebot.x;

import java.util.UUID;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;

record vf(UUID dBk, vb dBl) implements InventoryHolder {

   @Override
   public Inventory getInventory() {
      return null;
   }

   public UUID QG() {
      return this.dBk;
   }

   public vb QJ() {
      return this.dBl;
   }
}
