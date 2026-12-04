package com.sheldera.practicebot.x;

import java.util.UUID;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;

final class fE implements InventoryHolder {
   private Inventory QE;
   private final int amc;
   private final String shopName;
   private final UUID amd;

   fE(UUID var1, String var2, int var3) {
      this.amd = var1;
      this.shopName = var2;
      this.amc = var3;
   }

   @Override
   public Inventory getInventory() {
      return this.QE;
   }

   int gB() {
      return this.amc;
   }

   String hC() {
      return this.shopName;
   }

   void a(Inventory var1) {
      this.QE = var1;
   }

   UUID gE() {
      return this.amd;
   }
}
