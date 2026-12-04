package com.sheldera.nexusnpc.api.gui;

import java.util.List;

public class InventoryMenuPattern {
   private final MenuPattern aCs;
   private final List<InventoryMenuSlot> aCt;
   private final List<InventoryMenuTransition> aCu;

   public InventoryMenuPattern(MenuPattern var1, List<InventoryMenuSlot> var2, List<InventoryMenuTransition> var3) {
      this.aCs = var1;
      this.aCt = var2;
      this.aCu = var3;
   }

   public String me() {
      return this.aCs.value();
   }

   public List<InventoryMenuSlot> mf() {
      return this.aCt;
   }

   public List<InventoryMenuTransition> mg() {
      return this.aCu;
   }
}
