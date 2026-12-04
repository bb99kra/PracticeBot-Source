package com.sheldera.practicebot.x;

public enum tV {
   UHC(false, 3),
   UHC_MLG(false, 64),
   CART(true, 4);

   final boolean avoidWater;
   final int maximumControlledDrop;

   private tV(boolean var3, int var4) {
      this.avoidWater = var3;
      this.maximumControlledDrop = var4;
   }
}
