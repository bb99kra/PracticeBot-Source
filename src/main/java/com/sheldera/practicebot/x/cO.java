package com.sheldera.practicebot.x;

public class cO<T> {
   private cF ll;
   private final dk lm = new dk();
   private long fp;
   private long fq;
   private long[] fj;
   private long[] fk;
   private y fd;

   public cO(int var1) {
   }

   private void a(cF var1, long[] var2, long[] var3, y var4) {
      this.fj = var2;
      this.fk = var3;
      this.fd = var4;
      this.ll = var1;
      this.lm.a(var1.dE(), this.fp, this.fq, var1.bG());
   }

   boolean i(t<T> var1) {
      while (this.lm.dX()) {
         cG var2 = this.lm.dY();
         if (this.a(var2, var1)) {
            return true;
         }
      }

      return false;
   }

   private boolean a(cG var1, t<T> var2) {
      if (!this.ll.a(var1, var2, this.fj, this.fk)) {
         return false;
      } else if (var1.ag() instanceof cF) {
         cF var3 = (cF)var1.ag();
         return this.fd == null || var3.bM() >= 63 || this.fd.a(var3.bM() + 1, var1.af());
      } else {
         return this.fd == null || this.fd.j(var1.af());
      }
   }

   private void e(long[] var1, long[] var2, long[] var3) {
      int var4 = this.ll.bM();
      long var5 = 1L << var4;
      long var7 = -1L << var4;
      long var9 = 0L;
      long var11 = 0L;
      if (var5 >= 0L) {
         for (int var13 = 0; var13 < var1.length; var13++) {
            var9 <<= 1;
            var11 <<= 1;
            long var14 = (var3[var13] | var5) & var7;
            if (var1[var13] >= var14) {
               var9 |= 1L;
            }

            if (var2[var13] >= var14) {
               var11 |= 1L;
            }
         }
      } else {
         for (int var16 = 0; var16 < var1.length; var16++) {
            var9 <<= 1;
            var11 <<= 1;
            if (var1[var16] < 0L) {
               var11 |= 1L;
            }

            if (var2[var16] < 0L) {
               var9 |= 1L;
            }
         }
      }

      this.fp = var9;
      this.fq = var11;
   }

   void a(long[] var1, long[] var2, cF var3, y var4, long[] var5) {
      this.ll = var3;
      this.e(var1, var2, var5);
      this.a(var3, var1, var2, var4);
   }
}
