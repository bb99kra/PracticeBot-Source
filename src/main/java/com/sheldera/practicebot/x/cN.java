package com.sheldera.practicebot.x;

class cN<T, R> {
   private final cM<T, R>[] lj;
   private int size;

   private cN(cK var1) {
      this.lk = var1;
      this.lj = E.a((Class<cM<T, R>>)cM.class, 64);
      this.size = 0;
   }

   cM<T, R> dK() {
      cM var1 = this.lj[this.size++];
      if (var1 == null) {
         var1 = new cM(this.lk, null);
         this.lj[this.size - 1] = var1;
      }

      return var1;
   }

   cM<T, R> dL() {
      return this.lj[--this.size];
   }
}
