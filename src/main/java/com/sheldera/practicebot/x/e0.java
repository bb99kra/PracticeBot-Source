package com.sheldera.practicebot.x;

import java.util.Arrays;

public class e0 implements f0 {
   private double[] bV;

   public e0(double[] var1) {
      this.bV = Arrays.copyOf(var1, var1.length);
   }

   @Override
   public void a(double[] var1, long[] var2) {
      for (int var3 = 0; var3 < var1.length; var3++) {
         var2[var3] = k0.e(var1[var3] + this.bV[var3]);
      }
   }

   @Override
   public void a(long[] var1, double[] var2) {
      for (int var3 = 0; var3 < var1.length; var3++) {
         var2[var3] = k0.g(var1[var3]) - this.bV[var3];
      }
   }

   public double r(int var1) {
      if (var1 >= 0 && var1 < this.bV.length) {
         return this.bV[var1];
      } else {
         throw new IllegalArgumentException("Supplied dim is out of bounds");
      }
   }

   @Override
   public long d(double var1) {
      throw new UnsupportedOperationException();
   }

   @Override
   public double f(long var1) {
      throw new UnsupportedOperationException();
   }
}
