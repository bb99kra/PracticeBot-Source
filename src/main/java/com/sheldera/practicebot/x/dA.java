package com.sheldera.practicebot.x;

public class dA<T> {
   private dr mR;
   private final dW mS;
   private final long[] mT;
   private final long[] mU;
   private long[] fj;
   private long[] fk;
   private y fd;

   public dA(int var1) {
      this.mT = dq.m1(var1);
      this.mU = dq.m1(var1);
      this.mS = new dW();
   }

   private void a(dr var1, long[] var2, long[] var3, y var4) {
      this.fj = var2;
      this.fk = var3;
      this.fd = var4;
      this.mR = var1;
      this.mS.a(var1.et(), this.mT, this.mU);
   }

   boolean i(t<T> var1) {
      while (this.mS.dX()) {
         ds var2 = this.mS.eI();
         if (this.a(var2, var1)) {
            return true;
         }
      }

      return false;
   }

   private boolean a(ds var1, t<T> var2) {
      if (!this.mR.a(var1, var2, this.fj, this.fk)) {
         return false;
      } else if (var1.ag() instanceof dr) {
         dr var3 = (dr)var1.ag();
         return this.fd == null || var3.bM() >= 63 || this.fd.a(var3.bM() + 1, var1.af());
      } else {
         return this.fd == null || this.fd.j(var1.af());
      }
   }

   private void e(long[] var1, long[] var2, long[] var3) {
      if (var3 == null) {
         var3 = var1;
      }

      int var4 = this.mR.bM();
      long var5 = 1L << var4;
      long var7 = -1L << var4;
      long[] var9 = this.mT;
      long[] var10 = this.mU;
      dq.v(var9);
      dq.v(var10);
      int var11 = 0;
      long var12 = 1L << dq.l1(var3.length) - 1;
      if (var5 >= 0L) {
         for (int var14 = 0; var14 < var3.length; var14++) {
            long var15 = (var3[var14] | var5) & var7;
            if (var1[var14] >= var15) {
               var9[var11] |= var12;
            }

            if (var2[var14] >= var15) {
               var10[var11] |= var12;
            }

            if ((var12 >>>= 1) == 0L) {
               var12 = Long.MIN_VALUE;
               var11++;
            }
         }
      } else {
         for (int var17 = 0; var17 < var3.length; var17++) {
            if (var1[var17] < 0L) {
               var10[var11] |= var12;
            }

            if (var2[var17] < 0L) {
               var9[var11] |= var12;
            }

            if ((var12 >>>= 1) == 0L) {
               var12 = Long.MIN_VALUE;
               var11++;
            }
         }
      }
   }

   void a(long[] var1, long[] var2, dr var3, y var4, long[] var5) {
      this.mR = var3;
      this.e(var1, var2, var5);
      this.a(var3, var1, var2, var4);
   }
}
