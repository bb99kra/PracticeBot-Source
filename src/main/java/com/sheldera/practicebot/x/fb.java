package com.sheldera.practicebot.x;

import java.util.UUID;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;

final class fb implements InventoryHolder {
   private Inventory QE;
   private final UUID QG;
   private final int QH;
   private final fc QI;
   private final UUID QJ;

   fb(UUID var1, fc var2, UUID var3, int var4) {
      this.QJ = var1;
      this.QI = var2;
      this.QG = var3;
      this.QH = Math.max(0, var4);
   }

   @Override
   public Inventory getInventory() {
      return this.QE;
   }

   UUID gA() {
      return this.QG;
   }

   int gB() {
      return this.QH;
   }

   fc gC() {
      return this.QI;
   }

   void a(Inventory var1) {
      this.QE = var1;
   }

   UUID gE() {
      return this.QJ;
   }
}
