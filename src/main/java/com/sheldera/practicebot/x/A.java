package com.sheldera.practicebot.x;

public interface A<T, R> extends z1<T, R> {
   static <T> A<T, long[]> aF() {
      return var0 -> var0.ae();
   }

   static <T> A<T, double[]> aG() {
      return var0 -> p(var0.ae());
   }

   static double[] p(long[] var0) {
      double[] var1 = new double[var0.length];

      for (int var2 = 0; var2 < var1.length; var2++) {
         var1[var2] = k0.g(var0[var2]);
      }

      return var1;
   }
}
