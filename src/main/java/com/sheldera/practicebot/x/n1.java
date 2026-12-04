package com.sheldera.practicebot.x;

public class n1 {
   private static final int cT = 4;
   private static final int cU = 16;
   private static final int cV = 15;
   private static final long cW = 65535L;
   private static final long cX = -65536L;
   private static final int cY = 2;
   static int cu = 0;
   static int cv = 0;
   static int cw = 0;
   static int cx = 0;
   static long cy = 0L;

   public static long a(short[] var0, int var1, int var2) {
      int var3 = var1 >>> 4;
      int var4 = 16 - (var1 & 15);
      long var5 = 0L;

      for (int var7 = 0; var7 < var2; var3++) {
         long var8 = (1L << var4) - 1L;
         if (var7 + var4 > var2) {
            int var10 = var7 + var4 - var2;
            long var11 = (1L << var10) - 1L;
            var8 &= ~var11;
            var7 += 100000;
            var5 <<= 16 - var10;
            var5 |= (var0[var3] & var8) >>> var10;
         } else {
            var7 += var4;
            var5 <<= 16;
            var5 |= var0[var3] & var8;
         }

         var4 = 16;
      }

      return var5;
   }

   public static void a(short[] var0, int var1, int var2, long var3) {
      int var5 = var1 >>> 4;
      int var6 = 16 - (var1 & 15);

      for (int var7 = 0; var7 < var2; var5++) {
         long var8 = (1L << var6) - 1L;
         int var10 = var6;
         if (var7 + var6 > var2) {
            int var11 = var7 + var6 - var2;
            long var12 = (1L << var11) - 1L;
            var8 &= ~var12;
            var10 = var6 - var11;
         }

         var0[var5] &= (short)(~var8);
         int var16 = var2 - (var7 + var6);
         long var17 = var16 > 0 ? var3 >>> var16 : var3 << -var16;
         long var14 = (1L << var6) - 1L;
         var17 &= var14;
         var0[var5] |= (short)var17;
         var7 += var10;
         var6 = 16;
      }
   }

   public static void b(short[] var0, int var1, int var2) {
      if (var2 != 0) {
         if (var2 < 0) {
            throw new IllegalArgumentException();
         } else {
            cx++;
            long var3 = System.currentTimeMillis();
            int var5 = var0.length * 16 - var1 - var2;

            for (int var6 = 0; var6 < var5; var6++) {
               int var7 = var0.length * 16 - var2 - var6 - 1;
               int var8 = var0.length * 16 - var6 - 1;
               a(var0, var8, a(var0, var7));
            }

            long var9 = System.currentTimeMillis();
            cy += var9 - var3;
         }
      }
   }

   public static void c(short[] var0, int var1, int var2) {
      if (var2 != 0) {
         if (var2 < 0) {
            throw new IllegalArgumentException();
         } else {
            cx++;
            long var3 = System.currentTimeMillis();
            int var5 = (int)Math.ceil(var2 / 16.0);
            int var6 = var1 >> 4;
            int var7 = var0.length - (var6 + var5);
            short var8 = var0[var0.length - var5];
            if (var7 != 0) {
               System.arraycopy(var0, var6, var0, var6 + var5, var7);
               int var9 = var5 * 16 - var2;
               d(var0, var1 + var2, var9);
               int var10 = 16 - var9;
               a(new short[]{var8}, 0, var0, (var0.length - 1) * 16 + var10, var9);
            } else {
               int var12 = var1 & 15;
               if (var1 + var2 < var0.length * 16) {
                  int var14 = var1 + var2 & 15;
                  int var11 = 16 - var14;
                  a(new short[]{var8}, var12, var0, (var0.length - 1) * 16 + var14, var11);
               }
            }

            long var13 = System.currentTimeMillis();
            cy += var13 - var3;
         }
      }
   }

   public static void d(short[] var0, int var1, int var2) {
      if (var2 != 0) {
         if (var2 < 0) {
            throw new IllegalArgumentException("nBits = " + var2);
         } else {
            a(var0, var1 + var2, var0, var1, var0.length * 16 - var1 - var2);
         }
      }
   }

   public static void a(short[] var0, int var1, short[] var2, int var3) {
      int var4 = var0.length * 16 - var1;
      a(var0, var1, var2, var3, var4);
   }

   public static void a(short[] var0, int var1, short[] var2, int var3, int var4) {
      if (var4 != 0) {
         boolean var5 = false;
         if (var1 >= 0 && var3 >= 0) {
            if (var1 + var4 <= var0.length * 16 && var3 + var4 <= var2.length * 16) {
               long var6 = 0L;
               int var8 = var1 >>> 4;
               long var9 = (long)(16 - (var1 & 15));
               int var10 = var3 >>> 4;
               int var11 = var3 & 15;
               int var12 = 16 - (var3 & 15);
               long var13 = (long)0;
               long var14 = var4;
               long var15 = (long)0;
               long var16 = (long)0;
               if (var9 != 16) {
                  long var17 = (1L << var9) - 1L;
                  var6 |= var0[var8] & var17;
                  var13 = var9;
                  var15 = var9;
                  var8++;
                  if (var9 > var4) {
                     var6 >>>= var9 - var4;
                     var15 = var4;
                     var13 = var4;
                  }
               }

               long var26 = (1L << var12) - 1L;
               var26 = ~var26;
               long var19 = (long)Math.min(var12, (int)var4);
               boolean var20 = false;
               boolean var21 = false;

               while (!var20 || !var21) {
                  if (var15 < var14) {
                     var6 <<= 16;
                     var6 |= var0[var8] & 65535L;
                     var15 += 16;
                     var13 += 16;
                     if (var15 >= var14) {
                        var20 = true;
                        if (var15 > var14) {
                           long var22 = var15 - var14;
                           var6 >>>= var22;
                           var15 -= var22;
                           var13 -= var22;
                        }
                     }
                  } else {
                     var20 = true;
                  }

                  if (var11 + var13 < 16) {
                     break;
                  }

                  long var30 = var6 >>> var13 - var19;
                  if (var19 > var13) {
                     var30 = var6 << var19 - var13;
                     var26 = ~(-1L << var19 - var13);
                  }

                  var2[var10] &= (short)var26;
                  var30 &= 65535L;
                  var12 = 16;
                  var2[var10] |= (short)var30;
                  var26 = 0L;
                  var16 += var19;
                  var13 -= var19;
                  var19 = (long)16;
                  var8++;
                  var10++;
                  if (var14 - var16 <= 16) {
                     var21 = true;
                  }
               }

               if (var16 < var14) {
                  long var32 = var14 - var16;
                  if (var16 == 0) {
                     var26 = 65535L >>> var32 | -65536L;
                     var26 >>>= 16 - var12;
                     var6 <<= var12 - var32;
                  } else {
                     var26 = 65535L >>> var32;
                     var6 <<= 16 - var32;
                  }

                  var2[var10] &= (short)var26;
                  var2[var10] |= (short)var6;
               }
            } else {
               throw new IllegalArgumentException(
                  "s=" + var1 + " t=" + var3 + " len=" + var4 + "  srcLen/trgLen = " + var0.length + " / " + var2.length + " // " + 16
               );
            }
         } else {
            throw new IllegalArgumentException("s=" + var1 + " t=" + var3);
         }
      }
   }

   public static void b(short[] var0, int var1, short[] var2, int var3, int var4) {
      if (var4 != 0) {
         boolean var5 = false;
         if (var1 >= 0 && var3 >= 0) {
            if (var1 + var4 <= var0.length * 16 && var3 + var4 <= var2.length * 16) {
               long var6 = 0L;
               int var8 = 16 - (var1 & 15);
               int var9 = var3 & 15;
               int var10 = 16 - (var3 & 15);
               boolean var11 = false;
               boolean var13 = false;
               boolean var14 = false;
               int var15 = var1 + var4 - 1 >>> 4;
               int var16 = var3 + var4 - 1 >>> 4;
               int var17 = var1 + var4 - 1 & 15;
               int var18 = var3 + var4 - 1 & 15;
               if (var17 != 15 && var17 + 1 - var4 >= 0) {
                  var6 = var0[var15] & 65535L;
                  long var19 = 65535L >>> var4 | -65536L;
                  var19 >>>= var18 + 1 - var4;
                  var6 >>>= var18 - var17;
                  var6 &= ~var19;
                  var2[var16] &= (short)var19;
                  var2[var16] |= (short)var6;
               } else {
                  throw new RuntimeException();
               }
            } else {
               throw new IllegalArgumentException("s=" + var1 + " t=" + var3 + " len=" + var4);
            }
         } else {
            throw new IllegalArgumentException("s=" + var1 + " t=" + var3);
         }
      }
   }

   public static boolean a(short[] var0, int var1) {
      int var2 = var1 >>> 4;
      var1 &= 15;
      return (var0[var2] & 1L << 15 - var1) != 0L;
   }

   public static void a(short[] var0, int var1, boolean var2) {
      int var3 = var1 >>> 4;
      var1 &= 15;
      if (var2) {
         var0[var3] |= (short)(1L << 15 - var1);
      } else {
         var0[var3] &= (short)(~(1L << 15 - var1));
      }
   }

   public static int a(short[] var0, int var1, int var2, int var3, int var4) {
      int var5 = 0;
      int var6 = var2 - 1;

      while (var5 <= var6) {
         int var7 = var5 + var6 >>> 1;
         long var8 = a(var0, var7 * var4 + var1, var4);
         if (var8 < var3) {
            var5 = var7 + 1;
         } else {
            if (var8 <= var3) {
               return var7;
            }

            var6 = var7 - 1;
         }
      }

      return -(var5 + 1);
   }

   public static int s(int var0) {
      int var1 = var0 >>> 3;
      var1 >>>= 3;
      if (var1 * 8 * 8 < var0) {
         var1++;
      }

      var1 <<= 3;
      return var1 >>> 1;
   }

   public static short[] b(short[] var0, int var1) {
      short[] var2 = new short[s(var1)];
      System.arraycopy(var0, 0, var2, 0, var0.length);
      cv++;
      return var2;
   }

   public static short[] x(int var0) {
      short[] var1 = new short[s(var0)];
      cu++;
      return var1;
   }

   public static short[] c(short[] var0, int var1) {
      return d(var0, var1) ? var0 : b(var0, var1);
   }

   public static boolean d(short[] var0, int var1) {
      return var0.length * 16 >= var1;
   }

   public static short[] e(short[] var0, int var1) {
      int var2 = s(var1);
      if (var0.length == var2) {
         return var0;
      } else if (var0.length < var2) {
         throw new IllegalStateException();
      } else {
         short[] var3 = new short[var2];
         System.arraycopy(var0, 0, var3, 0, var2);
         cw++;
         return var3;
      }
   }

   public static int a(short[] var0) {
      return var0.length * 2;
   }

   public static int u(int var0) {
      return var0 * 2;
   }

   public static String i(long var0) {
      return b(var0, 32);
   }

   public static String b(long var0, int var2) {
      StringBuilder var3 = new StringBuilder();

      for (int var4 = 0; var4 < var2; var4++) {
         long var5 = 1L << var2 - var4 - 1;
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

   public static String b(short[] var0) {
      StringBuilder var1 = new StringBuilder();

      for (short var5 : var0) {
         var1.append(b(var5, 16));
         var1.append(", ");
      }

      return var1.toString();
   }
}
