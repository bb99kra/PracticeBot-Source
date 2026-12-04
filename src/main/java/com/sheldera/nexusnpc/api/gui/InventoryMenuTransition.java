package com.sheldera.nexusnpc.api.gui;

public class InventoryMenuTransition {
   private final InventoryMenuSlot aCD;
   private final Class<? extends InventoryMenuPage> aCE;

   public InventoryMenuTransition(InventoryMenuSlot var1, Class<? extends InventoryMenuPage> var2) {
      this.aCD = var1;
      this.aCE = var2;
   }

   Class<? extends InventoryMenuPage> a(InventoryMenuSlot var1) {
      return var1.equals(this.aCD) ? this.aCE : null;
   }

   public InventoryMenuSlot mj() {
      return this.aCD;
   }
}
