package com.sheldera.practicebot.x;

final class dy<T, R> {
   private final dW mL;
   private final long[] mM;
   private final long[] mN;

   private dy(dw var1, int var2) {
      this.mO = var1;
      this.mL = new dW();
      this.mM = dq.m1(var2);
      this.mN = dq.m1(var2);
   }

   void b(dr var1, long[] var2) {
      this.a(var1, dw.b(this.mO), dw.c(this.mO), var2);
      this.mL.a(var1.et(), this.mM, this.mN);
      this.bQ();
   }

   private void c(dr var1, long[] var2) {
      if (dw.d(this.mO).m(var2, var1.bM() + 1)) {
         dw.a(this.mO, var1, var2);
      }
   }

   private void a(ds var1) {
      t var2 = dw.d(this.mO).ct();
      var2.h(var1.af());
      var2.h(var1.ag());
      dw.d(this.mO).w(var2);
   }

   private void b(ds var1) {
      Object var2 = var1.ag();
      if (var2 instanceof dr) {
         this.c((dr)var2, var1.af());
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
      while (this.mL.dX() && dw.d(this.mO).size() < dw.e(this.mO)) {
         ds var1 = this.mL.eI();
         this.b(var1);
      }
   }

   private void a(dr var1, long[] var2, long[] var3, long[] var4) {
      if (var4 == null) {
         var4 = var2;
      }

      int var5 = var1.bM();
      long var6 = 1L << var5;
      long var8 = -1L << var5;
      long[] var10 = this.mM;
      long[] var11 = this.mN;
      dq.v(var10);
      dq.v(var11);
      int var12 = 0;
      long var13 = 1L << dq.l1(var4.length) - 1;
      if (var6 >= 0L) {
         for (int var15 = 0; var15 < var4.length; var15++) {
            long var16 = (var4[var15] | var6) & var8;
            if (var2[var15] >= var16) {
               var10[var12] |= var13;
            }

            if (var3[var15] >= var16) {
               var11[var12] |= var13;
            }

            if ((var13 >>>= 1) == 0L) {
               var13 = Long.MIN_VALUE;
               var12++;
            }
         }
      } else {
         for (int var18 = 0; var18 < var4.length; var18++) {
            if (var2[var18] < 0L) {
               var11[var12] |= var13;
            }

            if (var3[var18] < 0L) {
               var10[var12] |= var13;
            }

            if ((var13 >>>= 1) == 0L) {
               var13 = Long.MIN_VALUE;
               var12++;
            }
         }
      }
   }
}
