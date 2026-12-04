package com.sheldera.practicebot.x;

public class N {
   private static final int ek = 6;
   private static final int el = 64;
   private static final int em = 63;
   private static final long en = -1L;
   private static final long eo = Long.MIN_VALUE;
   private static final int ep = 8;

   public static long f(long[] var0, int var1, int var2) {
      int var3 = var1 >>> 6;
      long var4 = var0[var3];
      int var6 = (var1 & 63) + var2;
      if (var6 <= 64) {
         var4 >>>= 64 - var6;
      } else {
         var6 -= 64;
         var4 <<= var6;
         var4 |= Long.rotateRight(var0[var3 + 1], var6);
      }

      return var2 == 64 ? var4 : var4 & ~(-1L << var2);
   }

   public static long g(long[] var0, int var1, int var2) {
      if (var2 == 0) {
         return 0L;
      } else {
         int var3 = var1 >>> 6;
         int var4 = var1 & 63;
         long var5 = -1L >>> var4;
         long var7 = var0[var3] & var5;
         int var9 = var1 + var2 - 1 & 63;
         var9++;
         if (var4 + var2 > 64) {
            var7 <<= var9;
            long var10 = -1L >>> var9;
            var7 |= Long.rotateLeft(var0[var3 + 1] & ~var10, var9);
         } else {
            var7 >>>= 64 - var9;
         }

         return var7;
      }
   }

   public static void c(long[] var0, int var1, int var2, long var3) {
      if (var2 != 0) {
         int var5 = var1 >>> 6;
         int var6 = var1 & 63;
         int var7 = var1 + var2 - 1;
         int var8 = var7 & 63;
         var8++;
         long var9 = -1L >>> var6;
         long var11 = var8 == 64 ? 0L : -1L >>> var8;
         if (var8 <= var6) {
            var0[var5] &= ~var9;
            var0[var5] |= var3 >>> var1 + var2 & var9;
            var0[var5 + 1] = var0[var5 + 1] & var11;
            var0[var5 + 1] = var0[var5 + 1] | Long.rotateRight(var3, var8) & ~var11;
         } else {
            long var13 = var9 & ~var11;
            var0[var5] &= ~var13;
            var0[var5] |= var3 << 64 - var8 & var13;
         }
      }
   }

   public static void h(long[] var0, int var1, int var2) {
      if (var2 != 0) {
         long var3 = System.currentTimeMillis();
         int var5 = var0.length * 64 - var1 - var2;

         for (int var6 = 0; var6 < var5; var6++) {
            int var7 = var0.length * 64 - var2 - var6 - 1;
            int var8 = var0.length * 64 - var6 - 1;
            a(var0, var8, d(var0, var7));
         }

         long var9 = System.currentTimeMillis();
      }
   }

   public static void c(long[] var0, int var1, int var2) {
      if (var2 != 0 && var1 + var2 < var0.length * 64) {
         int var3 = var1 >>> 6;
         int var4 = var1 & 63;
         int var5 = var1 + var2 >>> 6;
         int var6 = var1 + var2 & 63;
         int var7 = var2 & 63;
         int var8 = var2 >>> 6;
         if (var7 > 0) {
            for (int var9 = var0.length - 1; var9 > var5; var9--) {
               var0[var9] = var0[var9 - var8] >>> var7 | var0[var9 - var8 - 1] << -var7;
            }
         } else {
            for (int var15 = var0.length - 1; var15 > var5; var15--) {
               var0[var15] = var0[var15 - var8];
            }
         }

         long var16 = -1L >>> var6;
         if (var6 < var4) {
            long var11 = var0[var3 + 1];
            var0[var5] = var0[var5] & ~var16 | Long.rotateRight(var0[var3], var7) & var16;
            long var13 = var16 >>> -var4;
            var0[var5] = var0[var5] & ~var13 | var11 >>> var7 & var13;
         } else {
            var0[var5] = var0[var5] & ~var16 | Long.rotateRight(var0[var3], var7) & var16;
         }
      }
   }

   public static void d(long[] var0, int var1, int var2) {
      if (var2 != 0 && var1 + var2 < var0.length * 64) {
         int var3 = var1 + var2 >>> 6;
         int var4 = var1 + var2 & 63;
         int var5 = var1 >>> 6;
         int var6 = var1 & 63;
         int var7 = var2 & 63;
         long var8 = -1L >>> var6;
         if (var6 <= var4) {
            var0[var5] = (var0[var5] & ~var8 | Long.rotateLeft(var0[var3], var7) & var8) & -1L << var7;
         } else {
            var0[var5] = var0[var5] & ~var8 | Long.rotateLeft(var0[var3], var7) & var8;
            var0[++var5] = var0[var3] << var7;
            var0[var5] &= -1L << 64 - var6;
         }

         if (var7 > 0) {
            for (int var10 = var3 + 1; var10 < var0.length; var10++) {
               var0[var5] |= var0[var10] >>> -var7;
               var0[++var5] = var0[var10] << var7;
            }
         } else {
            for (int var11 = var3 + 1; var11 < var0.length; var11++) {
               var0[++var5] = var0[var11];
            }
         }
      }
   }

   public static void d(long[] var0, int var1, long[] var2, int var3, int var4) {
      if (var4 != 0) {
         int var5 = var1 >>> 6;
         int var6 = var1 & 63;
         int var7 = var3 >>> 6;
         int var8 = var3 & 63;
         if (var6 + var4 <= 64) {
            c(var2, var3, var4, var0[var5] >>> 64 - var4 - var6);
         } else if (var8 + var4 <= 64) {
            int var27 = 64 - var6;
            c(var2, var3, var27, var0[var5]);
            c(var2, var3 + var27, var4 - var27, var0[var5 + 1] >>> 64 - var4 + var27);
         } else if (var1 == var3) {
            if (var6 != 0) {
               long var25 = -1L >>> var6;
               var2[var7] = var2[var7] & ~var25 | var0[var5] & var25;
               var7++;
               var5++;
               var4 = var4 - 64 + var6;
            }

            int var26 = var4 >>> 6;
            System.arraycopy(var0, var5, var2, var7, var26);
            int var10 = var4 & 63;
            if (var10 > 0) {
               long var29 = -1L >>> var10;
               var7 += var26;
               var5 += var26;
               var2[var7] = var2[var7] & var29 | var0[var5] & ~var29;
            }
         } else {
            long var9 = -1L >>> var8;
            if (var8 < var6) {
               int var11 = var6 - var8;
               var2[var7] = var2[var7] & ~var9 | Long.rotateLeft(var0[var5], var11) & var9;
               var5++;
               int var12 = 64 - var6;
               var8 += var12;
               var6 = 0;
               var1 += var12;
               var3 += var12;
               var4 -= var12;
               var9 = -1L >>> var8;
            }

            int var28 = var8 - var6;
            var2[var7] = var2[var7] & ~var9 | Long.rotateRight(var0[var5], var28) & var9;
            var7++;
            int var30 = (var1 + var4 >>> 6) - 1;

            long var13;
            for (var13 = -1L >>> var28; var5 < var30; var7++) {
               var2[var7] = var2[var7] & var13 | Long.rotateRight(var0[var5], var28) & ~var13;
               var2[var7] = var2[var7] & ~var13 | Long.rotateRight(var0[++var5], var28) & var13;
            }

            if (var7 < var2.length) {
               int var15 = var3 + var4;
               if (var5 > var30) {
                  long var31 = -1L >>> (var15 & 63);
                  var2[var7] = var2[var7] & var31 | Long.rotateRight(var0[var5], var28) & ~var31;
               } else {
                  var2[var7] = var2[var7] & var13 | Long.rotateRight(var0[var5], var28) & ~var13;
                  if (++var5 * 64 <= var1 + var4 - 1) {
                     long var16 = -1L >>> (var15 & 63);
                     if (var7 < var15 - 1 >>> 6) {
                        var2[var7] = var2[var7] & ~var13 | Long.rotateRight(var0[var5], var28) & var13;
                        var2[++var7] = var2[var7] & var16 | Long.rotateRight(var0[var5], var28) & ~var16;
                     } else if (var16 != -1L) {
                        long var18 = ~var16 & var13;
                        var2[var7] = var2[var7] & ~var18 | Long.rotateRight(var0[var5], var28) & var18;
                     } else {
                        var2[var7] = var2[var7] & ~var13 | Long.rotateRight(var0[var5], var28) & var13;
                     }
                  }
               }
            }
         }
      }
   }

   public static boolean d(long[] var0, int var1) {
      int var2 = var1 >>> 6;
      var1 &= 63;
      return (var0[var2] & Long.MIN_VALUE >>> var1) != 0L;
   }

   public static long k(long[] var0, int var1) {
      int var2 = var1 >>> 6;
      var1 &= 63;
      return (var0[var2] & Long.MIN_VALUE >>> var1) != 0L ? 1L : 0L;
   }

   public static void a(long[] var0, int var1, boolean var2) {
      int var3 = var1 >>> 6;
      var1 &= 63;
      if (var2) {
         var0[var3] |= Long.MIN_VALUE >>> var1;
      } else {
         var0[var3] &= ~(Long.MIN_VALUE >>> var1);
      }
   }

   public static int i(long[] var0, int var1, int var2) {
      int var3 = var1 >>> 6;
      int var4 = var1 & 63;
      long var5 = var0[var3] << var4;
      if (var5 != 0L) {
         return Long.numberOfLeadingZeros(var5) + var4;
      } else {
         int var7 = var2 >>> 6;

         do {
            var3++;
         } while (var0[var3] == 0L && var3 < var7);

         int var8 = Long.numberOfLeadingZeros(var0[var3]);
         int var9 = var3 * 64 + var8;
         return var9 <= var2 ? var9 : -1;
      }
   }

   public static int a(long[] var0, int var1, int var2, long var3, int var5, int var6) {
      int var7 = var5 + var6;
      int var8 = 0;
      int var9 = var2 - 1;

      while (var8 <= var9) {
         int var10 = var8 + var9 >>> 1;
         long var11 = g(var0, var10 * var7 + var1, var5);
         if (var11 < var3) {
            var8 = var10 + 1;
         } else {
            if (var11 <= var3) {
               return var10;
            }

            var9 = var10 - 1;
         }
      }

      return -(var8 + 1);
   }

   public static boolean a(long var0, long var2, int var4) {
      int var5 = dq.l0(var4);
      long var6 = var5 == 63 ? -1L : ~(-1L << var5 + 1);
      long var8 = (var0 ^ var2) & var6;
      return var8 != 0L;
   }

   public static int b(long var0, long var2, int var4) {
      int var5 = dq.l0(var4);
      long var6 = var5 == 63 ? -1L : ~(-1L << var5 + 1);
      long var8 = (var0 ^ var2) & var6;
      return 64 - Long.numberOfLeadingZeros(var8);
   }

   public static int a(long var0, long var2, int var4, int var5) {
      int var6 = dq.l0(var5);
      long var7 = var6 == 63 ? -1L : ~(-1L << var6 + 1);
      long var9 = (var0 ^ var2) & var7;
      int var11 = 64 - Long.numberOfLeadingZeros(var9);
      return var11 > var4 ? var11 : 0;
   }

   public static boolean b(long var0, long var2, int var4, int var5) {
      int var6 = dq.l0(var5);
      long var7 = var6 == 63 ? -1L : ~(-1L << var6 + 1);
      long var9 = (var0 ^ var2) & var7;
      int var11 = 64 - Long.numberOfLeadingZeros(var9);
      return var11 > var4;
   }

   public static boolean d(long[] var0, long[] var1, long[] var2) {
      for (int var3 = 0; var3 < var0.length; var3++) {
         long var4 = var0[var3];
         if (var4 < var1[var3] || var4 > var2[var3]) {
            return false;
         }
      }

      return true;
   }

   public static boolean f(long[] var0, long[] var1, int var2) {
      if (var2 == 64) {
         return true;
      } else {
         long var3 = -1L << var2;

         for (int var5 = 0; var5 < var0.length; var5++) {
            if (((var0[var5] ^ var1[var5]) & var3) != 0L) {
               return false;
            }
         }

         return true;
      }
   }

   public static int s(int var0) {
      int var1 = var0 + aq.i1 >>> 6;
      int var2 = aq.i0;
      return var1 / var2 * var2;
   }

   public static int n(long[] var0) {
      return var0.length * 8;
   }

   public static int u(int var0) {
      return var0 * 8;
   }

   public static void c(long[] var0, int var1, long[] var2, int var3, int var4) {
      if (var4 < 10) {
         for (int var5 = 0; var5 < var4; var5++) {
            var2[var3 + var5] = var0[var1 + var5];
         }
      } else {
         System.arraycopy(var0, var1, var2, var3, var4);
      }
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
}
