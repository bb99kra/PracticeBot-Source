package com.sheldera.practicebot.x;

public class i0 implements h1 {
   private final int bY;

   public i0(int var1) {
      this.bY = var1;
   }

   @Override
   public void a(double[] var1, double[] var2, long[] var3) {
      int var4 = var1.length;

      for (int var5 = 0; var5 < var4; var5++) {
         var3[var5] = k0.e(var1[var5]);
         var3[var5 + var4] = k0.e(var2[var5]);
      }
   }

   @Override
   public void a(double[] var1, int var2, double[] var3, int var4, long[] var5) {
      for (int var6 = 0; var6 < this.bY; var6++) {
         var5[var6] = k0.e(var1[var2 + var6]);
         var5[var6 + this.bY] = k0.e(var3[var4 + var6]);
      }
   }

   @Override
   public void a(long[] var1, double[] var2, double[] var3) {
      int var4 = var2.length;

      for (int var5 = 0; var5 < var4; var5++) {
         var2[var5] = k0.g(var1[var5]);
         var3[var5] = k0.g(var1[var5 + var4]);
      }
   }
}
