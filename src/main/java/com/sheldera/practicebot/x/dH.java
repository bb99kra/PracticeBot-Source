package com.sheldera.practicebot.x;

class dH<T> {
   private final dA<T>[] nh;
   private int size;

   dH(dG var1) {
      this.ni = var1;
      this.size = 0;
      this.nh = (dA<T>[])E.a(dA.class, 64);
   }

   public boolean isEmpty() {
      return this.size == 0;
   }

   public dA<T> d(dr var1, long[] var2) {
      dA var3 = this.nh[this.size++];
      if (var3 == null) {
         var3 = new dA(dG.a(this.ni));
         this.nh[this.size - 1] = var3;
      }

      var3.a(dG.b(this.ni), dG.c(this.ni), var1, dG.d(this.ni), var2);
      return var3;
   }

   public dA<T> eD() {
      return this.nh[this.size - 1];
   }

   public dA<T> eE() {
      return this.nh[--this.size];
   }
}
