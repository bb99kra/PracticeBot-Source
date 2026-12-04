package com.sheldera.nexusnpc.api.gui;

import java.util.function.Consumer;
import java.util.function.Function;

public class PercentageSlotHandler implements Consumer<NexusInventoryClickEvent> {
   private int aCN;
   private final Function<Integer, String> aCO;

   public PercentageSlotHandler(Function<Integer, String> var1) {
      this(var1, 100);
   }

   public PercentageSlotHandler(Function<Integer, String> var1, int var2) {
      this.aCO = var1;
      this.aCN = var2;
   }

   public void a(NexusInventoryClickEvent var1) {
      int var2 = var1.isShiftClick() ? 1 : 10;
      if (var1.isRightClick()) {
         var2 *= -1;
      }

      this.aCN += var2;
      if (this.aCN < 0) {
         this.aCN = 0;
      } else if (this.aCN > 100) {
         this.aCN = 100;
      }

      var1.r1(this.aCO.apply(this.aCN));
      var1.setCancelled(true);
   }
}
