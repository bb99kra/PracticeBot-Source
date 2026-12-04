package com.sheldera.practicebot.x;

class bD<T, R> {
   private final bC<T, R>[] hN;
   private int size;

   private bD(bA var1) {
      this.hO = var1;
      this.hN = E.a((Class<bC<T, R>>)bC.class, 64);
      this.size = 0;
   }

   bC<T, R> cS() {
      bC var1 = this.hN[this.size++];
      if (var1 == null) {
         var1 = new bC(this.hO, null);
         this.hN[this.size - 1] = var1;
      }

      return var1;
   }

   bC<T, R> cT() {
      return this.hN[--this.size];
   }
}
