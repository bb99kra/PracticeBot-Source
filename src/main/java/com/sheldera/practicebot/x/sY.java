package com.sheldera.practicebot.x;

import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;

public class sY implements InventoryHolder {
   private final String did;

   public sY(String var1) {
      this.did = var1;
   }

   public String LF() {
      return this.did;
   }

   @Override
   public Inventory getInventory() {
      return null;
   }
}
