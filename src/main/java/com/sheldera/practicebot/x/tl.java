package com.sheldera.practicebot.x;

import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;

public class tl implements InventoryHolder {
   private final int djL;

   public tl(int var1) {
      this.djL = var1;
   }

   public int Fq() {
      return this.djL;
   }

   @Override
   public Inventory getInventory() {
      return null;
   }
}
