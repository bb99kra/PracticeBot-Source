package com.sheldera.practicebot.x;

public enum jt {
   ADD_OR_MODIFY(0),
   REMOVE(1),
   UPDATE(2);

   private final int value;

   private jt(int var3) {
      this.value = var3;
   }

   public int getValue() {
      return this.value;
   }
}
