package com.sheldera.practicebot.x;

public class g0 implements f0 {
   private final double bW;
   private final double bX;

   public g0(double var1) {
      this.bW = var1;
      this.bX = 1.0 / var1;
   }

   @Override
   public void a(double[] var1, long[] var2) {
      for (int var3 = 0; var3 < var1.length; var3++) {
         var2[var3] = (long)(var1[var3] * this.bW);
      }
   }

   @Override
   public void a(long[] var1, double[] var2) {
      for (int var3 = 0; var3 < var1.length; var3++) {
         var2[var3] = var1[var3] * this.bX;
      }
   }

   @Override
   public long d(double var1) {
      return (long)(var1 * this.bW);
   }

   @Override
   public double f(long var1) {
      return var1 * this.bX;
   }
}
