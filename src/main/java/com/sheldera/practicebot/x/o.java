package com.sheldera.practicebot.x;

public class o implements k {
   public static final o af = new o();

   @Override
   public double a(long[] var1, long[] var2) {
      double var3 = 0.0;

      for (int var5 = 0; var5 < var1.length - 1; var5++) {
         double var6 = k0.g(var1[var5]) - k0.g(var2[var5]);
         var3 += var6 * var6;
      }

      return Math.sqrt(var3);
   }

   @Override
   public void a(double var1, long[] var3, long[] var4, long[] var5) {
      for (int var6 = 0; var6 < var3.length - 1; var6++) {
         double var7 = k0.g(var3[var6]);
         var4[var6] = k0.e(var7 - var1);
         var5[var6] = k0.e(var7 + var1);
      }

      var4[var4.length - 1] = Long.MIN_VALUE;
      var5[var5.length - 1] = Long.MAX_VALUE;
   }

   @Override
   public String toString() {
      return this.getClass().getSimpleName();
   }
}
