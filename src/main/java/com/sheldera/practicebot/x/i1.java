package com.sheldera.practicebot.x;

public class i1 implements h1 {
   private final int bZ;
   private final double ca;
   private final double cc;

   public i1(int var1, double var2) {
      this.bZ = var1;
      this.ca = var2;
      this.cc = 1.0 / var2;
   }

   @Override
   public void a(double[] var1, double[] var2, long[] var3) {
      for (int var4 = 0; var4 < this.bZ; var4++) {
         var3[var4] = (long)(var1[var4] * this.ca);
         var3[var4 + this.bZ] = (long)(var2[var4] * this.ca);
      }
   }

   @Override
   public void a(double[] var1, int var2, double[] var3, int var4, long[] var5) {
      for (int var6 = 0; var6 < this.bZ; var6++) {
         var5[var6] = (long)(var1[var2 + var6] * this.ca);
         var5[var6 + this.bZ] = (long)(var3[var4 + var6] * this.ca);
      }
   }

   @Override
   public void a(long[] var1, double[] var2, double[] var3) {
      for (int var4 = 0; var4 < this.bZ; var4++) {
         var2[var4] = var1[var4] * this.cc;
         var3[var4] = var1[var4 + this.bZ] * this.cc;
      }
   }
}
