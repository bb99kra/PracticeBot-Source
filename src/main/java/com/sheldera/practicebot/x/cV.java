package com.sheldera.practicebot.x;

class cV<T> {
   private final cO<T>[] lz;
   private int size;

   cV(cU var1) {
      this.lA = var1;
      this.size = 0;
      this.lz = (cO<T>[])E.a(cO.class, 64);
   }

   public boolean isEmpty() {
      return this.size == 0;
   }

   public cO<T> d(cF var1, long[] var2) {
      cO var3 = this.lz[this.size++];
      if (var3 == null) {
         var3 = new cO(cU.a(this.lA));
         this.lz[this.size - 1] = var3;
      }

      var3.a(cU.b(this.lA), cU.c(this.lA), var1, cU.d(this.lA), var2);
      return var3;
   }

   public cO<T> dQ() {
      return this.lz[this.size - 1];
   }

   public cO<T> dR() {
      return this.lz[--this.size];
   }
}
