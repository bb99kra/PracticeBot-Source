package com.sheldera.practicebot.x;

class bG<T> {
   private final aZ<T>[] hW;
   private int size;

   bG(bF var1) {
      this.hX = var1;
      this.size = 0;
      this.hW = (aZ<T>[])E.a(aZ.class, 64);
   }

   public boolean isEmpty() {
      return this.size == 0;
   }

   public aZ<T> b(aY var1) {
      aZ var2 = this.hW[this.size++];
      if (var2 == null) {
         var2 = new aZ(bF.a(this.hX), bF.b(this.hX));
         this.hW[this.size - 1] = var2;
      }

      var2.b(var1, bF.c(this.hX));
      return var2;
   }

   public aZ<T> cX() {
      return this.hW[this.size - 1];
   }

   public aZ<T> cY() {
      return this.hW[--this.size];
   }
}
