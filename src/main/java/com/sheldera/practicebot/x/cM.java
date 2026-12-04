package com.sheldera.practicebot.x;

final class cM<T, R> {
   private final dk lh;
   private long fp;
   private long fq;

   private cM(cK var1) {
      this.li = var1;
      this.lh = new dk();
   }

   void b(cF var1, long[] var2) {
      this.a(var1, cK.a(this.li), cK.b(this.li), var2);
      this.lh.a(var1.dE(), this.fp, this.fq, var1.bG());
      this.bQ();
   }

   private void c(cF var1, long[] var2) {
      if (cK.c(this.li).m(var2, var1.bM() + 1)) {
         cK.a(this.li, var1, var2);
      }
   }

   private void a(cG var1) {
      t var2 = cK.c(this.li).ct();
      var2.h(var1.af());
      var2.h(var1.ag());
      cK.c(this.li).w(var2);
   }

   private void b(cG var1) {
      Object var2 = var1.ag();
      if (var2 instanceof cF) {
         this.c((cF)var2, var1.af());
      } else if (var2 != null) {
         this.a(var1);
      }
   }

   private void bQ() {
      this.bT();
   }

   private void bT() {
      this.bU();
   }

   private void bU() {
      while (this.lh.dX() && cK.c(this.li).size() < cK.d(this.li)) {
         cG var1 = this.lh.dY();
         this.b(var1);
      }
   }

   private void a(cF var1, long[] var2, long[] var3, long[] var4) {
      long var5 = 1L << var1.bM();
      long var7 = -1L << var1.bM();
      long var9 = 0L;
      long var11 = 0L;
      if (var5 >= 0L) {
         for (int var13 = 0; var13 < var2.length; var13++) {
            var9 <<= 1;
            var11 <<= 1;
            long var14 = (var4[var13] | var5) & var7;
            if (var2[var13] >= var14) {
               var9 |= 1L;
            }

            if (var3[var13] >= var14) {
               var11 |= 1L;
            }
         }
      } else {
         for (int var16 = 0; var16 < var2.length; var16++) {
            var9 <<= 1;
            var11 <<= 1;
            if (var2[var16] < 0L) {
               var11 |= 1L;
            }

            if (var3[var16] < 0L) {
               var9 |= 1L;
            }
         }
      }

      this.fp = var9;
      this.fq = var11;
   }
}
