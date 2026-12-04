package com.sheldera.practicebot.x;

public class j0 implements h1 {
   private final int cd;
   private final double ce;

   public j0(int var1, double var2) {
      this.cd = var1;
      this.ce = var2;
   }

   @Override
   public void a(double[] var1, double[] var2, long[] var3) {
      for (int var4 = 0; var4 < this.cd; var4++) {
         var3[var4] = k0.e(var1[var4] + this.ce);
         var3[var4 + this.cd] = k0.e(var2[var4] + this.ce);
      }
   }

   @Override
   public void a(double[] var1, int var2, double[] var3, int var4, long[] var5) {
      for (int var6 = 0; var6 < this.cd; var6++) {
         var5[var6] = k0.e(var1[var2 + var6] + this.ce);
         var5[var6 + this.cd] = k0.e(var3[var4 + var6] + this.ce);
      }
   }

   @Override
   public void a(long[] var1, double[] var2, double[] var3) {
      for (int var4 = 0; var4 < this.cd; var4++) {
         var2[var4] = k0.g(var1[var4]) - this.ce;
         var3[var4] = k0.g(var1[var4 + this.cd]) - this.ce;
      }
   }
}
