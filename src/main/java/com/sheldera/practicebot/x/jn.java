package com.sheldera.practicebot.x;

public enum jn {
   CHEST_1X9(9, 7, 6, 8),
   CHEST_2X9(18),
   CHEST_3X9(27),
   CHEST_4X9(36),
   DEFAULT(45),
   TRADER(45);

   final int editSlotIndex;
   final int inventorySize;
   final int nextSlotIndex;
   final int prevSlotIndex;

   private jn(int var3) {
      this(var3, var3 - 9 + 3, var3 - 9 + 4, var3 - 9 + 5);
   }

   private jn(int var3, int var4, int var5, int var6) {
      this.inventorySize = var3;
      this.prevSlotIndex = var4;
      this.editSlotIndex = var5;
      this.nextSlotIndex = var6;
   }

   public int getInventorySize() {
      return this.inventorySize;
   }

   public int getNextSlotIndex() {
      return this.nextSlotIndex;
   }

   public int getPreviousSlotIndex() {
      return this.prevSlotIndex;
   }
}
