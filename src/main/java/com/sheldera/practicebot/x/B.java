package com.sheldera.practicebot.x;

@FunctionalInterface
public interface B<R> {
   static B<long[]> aH() {
      return var0 -> var0;
   }

   static B<double[]> aI() {
      return var0 -> p(var0);
   }

   R map(long[] var1);

   static double[] p(long[] var0) {
      double[] var1 = new double[var0.length];

      for (int var2 = 0; var2 < var1.length; var2++) {
         var1[var2] = k0.g(var0[var2]);
      }

      return var1;
   }
}
