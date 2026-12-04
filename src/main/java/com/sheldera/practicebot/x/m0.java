package com.sheldera.practicebot.x;

public class m0 extends N {
   public static final long[] cz = new long[0];
   static final int cA = 6;
   static final int cB = 64;
   private static final int cC = 63;
   private static final long cD = -1L;
   private static final long cE = Long.MIN_VALUE;
   private static final int cF = 8;
   static int cu = 0;
   static int cv = 0;
   static int cw = 0;
   static int cx = 0;
   static int cG = 0;
   public static final m1 cH = new m1(aq.k0, aq.k1);

   public static int s(int var0) {
      int var1 = var0 + aq.i1 >>> 6;
      int var2 = aq.i0;
      return var1 / var2 * var2;
   }

   public static long[] f(long[] var0, int var1) {
      long[] var2 = cH.w(s(var1));
      if (var1 > 0) {
         System.arraycopy(var0, 0, var2, 0, var0.length);
      }

      cH.o(var0);
      cv++;
      return var2;
   }

   public static long[] v(int var0) {
      long[] var1 = cH.w(s(var0));
      cu++;
      return var1;
   }

   public static long[] o(long[] var0, long[] var1) {
      cH.o(var0);
      return var1;
   }

   public static long[] m(long[] var0) {
      long[] var1 = cH.w(var0.length);
      System.arraycopy(var0, 0, var1, 0, var0.length);
      cu++;
      return var1;
   }

   public static long[] g(long[] var0, int var1) {
      return h(var0, var1) ? var0 : f(var0, var1);
   }

   public static boolean h(long[] var0, int var1) {
      return var0.length * 64 >= var1;
   }

   public static long[] i(long[] var0, int var1) {
      int var2 = s(var1);
      if (var0.length == var2) {
         return var0;
      } else if (var2 == 0) {
         return cz;
      } else {
         long[] var3 = cH.w(var2);
         System.arraycopy(var0, 0, var3, 0, var2);
         cH.o(var0);
         cw++;
         return var3;
      }
   }

   public static int n(long[] var0) {
      return var0.length * 8;
   }

   public static int u(int var0) {
      return var0 * 8;
   }

   public static String i(long var0) {
      return b(var0, 64);
   }

   public static String b(long var0, int var2) {
      StringBuilder var3 = new StringBuilder();

      for (int var4 = 0; var4 < var2; var4++) {
         long var5 = 1L << (int)(var2 - var4 - 1);
         if ((var0 & var5) != 0L) {
            var3.append("1");
         } else {
            var3.append("0");
         }

         if ((var4 + 1) % 8 == 0 && var4 + 1 < var2) {
            var3.append('.');
         }

         var5 >>>= 1;
      }

      return var3.toString();
   }

   public static String e(long[] var0, int var1) {
      StringBuilder var2 = new StringBuilder();

      for (long var6 : var0) {
         var2.append(b(var6, var1));
         var2.append(", ");
      }

      return var2.toString();
   }

   public static String f(int[] var0, int var1) {
      StringBuilder var2 = new StringBuilder();
      int[] var3 = var0;
      int var4 = var0.length;

      for (int var5 = 0; var5 < var4; var5++) {
         long var6 = var3[var5];
         var2.append(b(var6, var1));
         var2.append(", ");
      }

      return var2.toString();
   }

   public static String l(long[] var0) {
      StringBuilder var1 = new StringBuilder();

      for (long var5 : var0) {
         var1.append(b(var5, 64));
         var1.append(", ");
      }

      return var1.toString();
   }

   public static String h(double[] var0) {
      StringBuilder var1 = new StringBuilder();

      for (double var5 : var0) {
         var1.append(b(k0.e(var5), 64));
         var1.append(", ");
      }

      return var1.toString();
   }

   public static String F() {
      return "Array create: " + k1.cu + "  exp:" + k1.cv + "  trm:" + k1.cw + "  oldRS:" + k1.cx + " / " + k1.cG;
   }
}
