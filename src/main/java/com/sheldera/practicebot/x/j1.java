package com.sheldera.practicebot.x;

public class j1 implements h1 {
   private final int cf;
   private final double cg;
   private final double ch;
   private final double ci;

   public j1(int var1, double var2, double var4) {
      this.cf = var1;
      this.cg = var2;
      this.ch = 1.0 / var2;
      this.ci = var4;
   }

   @Override
   public void a(double[] var1, double[] var2, long[] var3) {
      for (int var4 = 0; var4 < this.cf; var4++) {
         var3[var4] = (long)((var1[var4] + this.ci) * this.cg);
         var3[var4 + this.cf] = (long)((var2[var4] + this.ci) * this.cg);
      }
   }

   @Override
   public void a(double[] var1, int var2, double[] var3, int var4, long[] var5) {
      for (int var6 = 0; var6 < this.cf; var6++) {
         var5[var6] = (long)((var1[var2 + var6] + this.ci) * this.cg);
         var5[var6 + this.cf] = (long)((var3[var4 + var6] + this.ci) * this.cg);
      }
   }

   @Override
   public void a(long[] var1, double[] var2, double[] var3) {
      for (int var4 = 0; var4 < this.cf; var4++) {
         var2[var4] = var1[var4] * this.ch - this.ci;
         var3[var4] = var1[var4 + this.cf] * this.ch - this.ci;
      }
   }
}
