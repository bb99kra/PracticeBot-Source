package com.sheldera.practicebot.x;

final class sp {
   static final long cWF = 1000L;
   static final int cWG = 20;

   private sp() {
   }

   static long r(qQ var0) {
      long var1 = var0 == null ? 1000L : var0.HG();
      return Math.max(1000L, var1);
   }

   static sr s(qQ var0) {
      if (var0 == null) {
         return KV();
      } else {
         return switch (var0.Hs()) {
            case EASY -> KU();
            case MEDIUM -> KV();
            case HARD -> KW();
            case PRO -> KX();
            case CUSTOM -> at(var0.Hv());
         };
      }
   }

   private static sr KU() {
      return new sr(11.5, 0.35, 1.05, 52.0F, 34.0F, 6.0F, 16.0, 20.0, 35);
   }

   private static sr KV() {
      return new sr(9.0, 0.58, 0.62, 74.0F, 48.0F, 4.5F, 18.0, 15.0, 55);
   }

   private static sr KW() {
      return new sr(7.5, 0.82, 0.28, 102.0F, 68.0F, 3.0F, 20.0, 10.0, 75);
   }

   private static sr KX() {
      return new sr(6.5, 1.0, 0.08, 138.0F, 88.0F, 1.75F, 22.0, 7.5, 90);
   }

   private static sr at(double var0) {
      double var2 = d((var0 - 0.5) / 2.0, 0.0, 1.0);
      sr var4 = KU();
      sr var5 = KX();
      return new sr(
         h(var4.KY(), var5.KY(), var2),
         h(var4.KZ(), var5.KZ(), var2),
         h(var4.La(), var5.La(), var2),
         (float)h(var4.Lb(), var5.Lb(), var2),
         (float)h(var4.Lc(), var5.Lc(), var2),
         (float)h(var4.Ld(), var5.Ld(), var2),
         h(var4.Le(), var5.Le(), var2),
         h(var4.Lf(), var5.Lf(), var2),
         (int)Math.round(h(var4.Lg(), var5.Lg(), var2))
      );
   }

   private static double h(double var0, double var2, double var4) {
      return var0 + (var2 - var0) * var4;
   }

   private static double d(double var0, double var2, double var4) {
      return Math.max(var2, Math.min(var4, var0));
   }
}
