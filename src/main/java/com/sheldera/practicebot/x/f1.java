package com.sheldera.practicebot.x;

public class f1 implements f0 {
   @Override
   public void a(double[] var1, long[] var2) {
      for (int var3 = 0; var3 < var1.length; var3++) {
         var2[var3] = k0.e(var1[var3]);
      }
   }

   @Override
   public void a(long[] var1, double[] var2) {
      for (int var3 = 0; var3 < var2.length; var3++) {
         var2[var3] = k0.g(var1[var3]);
      }
   }

   @Override
   public long d(double var1) {
      return k0.e(var1);
   }

   @Override
   public double f(long var1) {
      return k0.g(var1);
   }
}
