package com.sheldera.practicebot.x;

import java.util.List;

public class aO<T> implements f {
   static final boolean gE = true;
   static final boolean gF = true;
   public static final Object gG = new Object();
   private static int gH = 0;
   protected final y0 gI = new y0(0);
   private final int gJ;
   private aT<T> gK = null;

   private aO(int var1) {
      if (var1 >= 1 && var1 <= 64) {
         this.gJ = var1;
         this.gK = aT.bh(this.w());
      } else {
         throw new UnsupportedOperationException("keyBitWidth=" + var1);
      }
   }

   public static <T> aO<T> be(int var0) {
      return new aO<>(var0);
   }

   private static <T> T a(aT<T> var0, long var1, long[] var3, Object var4, y0 var5) {
      Object var6 = a(var0, var1, var3, var4, (S)null);
      if (var6 == null) {
         var5.aB();
      }

      return (T)var6;
   }

   public static <T> T a(aT<T> var0, long var1, long[] var3, Object var4, S var5) {
      aT var6 = var0;

      while (true) {
         long var7 = aT.e(var1, var6.bM());
         int var9 = var6.d(var7, 6);
         if (var9 < 0) {
            var6.a(var9, var7, var1, var3, var4);
            g(var5);
            return null;
         }

         Object var10 = var6.bk(var9);
         boolean var11 = var10 instanceof aT;
         aT var15 = null;
         long var12;
         int var14;
         if (var11) {
            var15 = (aT)var10;
            if (var6.bM() - var15.bM() > 1) {
               var12 = var6.d(var9, var7);
               var14 = aT.c(var1, var12, var6.bM(), var15.bM());
            } else {
               var12 = 0L;
               var14 = 0;
            }
         } else {
            var12 = var6.e(var9, var7);
            var14 = aT.c(var1, var12, var6.bM());
         }

         if (var14 != 0) {
            int var24 = var14 - 1;
            aT var25 = aT.k(var24, var3.length);
            var6.a(var9, var7, var1, var25);
            long var18 = aT.e(var1, var24);
            long var20 = aT.e(var12, var24);
            var25.a(var18, var1, var3, var4);
            long[] var22 = new long[var3.length];
            var6.h(var9, var22);
            var25.a(var20, var12, var22, var10);
            g(var5);
            return null;
         }

         if (!var11) {
            if (var5 == null) {
               return (T)var6.a(var9, var3, var4);
            }

            if (var10 instanceof S) {
               S var23 = (S)var10;
               long var17 = var5.ax(var23.bM());
               return (T)a(var3, var4, var10, var9, var17, var6, var5);
            }

            if (var5.bM() > 0) {
               long var16 = var5.bC();
               return (T)a(var3, var4, var10, var9, var16, var6, var5);
            }

            var6.d(var9, var4);
            return (T)var4;
         }

         var6 = var15;
      }
   }

   private static void g(S var0) {
      if (var0 != null) {
         var0.bI();
      }
   }

   private static Object a(long[] var0, Object var1, Object var2, int var3, long var4, aT<?> var6, S var7) {
      long[] var8 = new long[var0.length];
      var6.h(var3, var8);
      int var9 = S.b(var0, var8, var4);
      if (var9 == 0) {
         if (!(var2 instanceof S)) {
            var6.d(var3, var1);
         }

         return var2;
      } else {
         S var10 = var7.a(var0, var1, var8, var2, var9);
         var6.a(var3, var0, var10);
         return null;
      }
   }

   public static <T> Object a(aT<T> var0, long var1, int var3, y0 var4) {
      Object var5 = a(var0, var1, var3, null, null, null, (S)null);
      if (var5 != null) {
         var4.aC();
      }

      return var5;
   }

   public static <T> Object a(aT<T> var0, long var1, int var3, long[] var4, long[] var5, int[] var6, S var7) {
      aT var8 = null;
      int var9 = -1;
      long var10 = -1L;
      aT var12 = var0;

      while (true) {
         long var13 = aT.e(var1, var12.bM());
         int var15 = var12.d(var13, 6);
         if (var15 < 0) {
            return null;
         }

         Object var16 = var12.bk(var15);
         boolean var17 = var16 instanceof aT;
         aT var21 = null;
         boolean var20;
         if (var17) {
            var21 = (aT)var16;
            if (var12.bM() - var21.bM() > 1) {
               long var18 = var12.d(var15, var13);
               var20 = aT.d(var1, var18, var12.bM(), var21.bM());
            } else {
               var20 = false;
            }
         } else {
            long var33 = var12.e(var15, var13);
            var20 = aT.d(var1, var33, var12.bM());
         }

         if (var20) {
            return null;
         }

         if (!var17) {
            if (var7 != null) {
               Object var22 = a(var4, var12, var15, var16, var7);
               if (var22 instanceof S) {
                  return var22;
               }

               if (var22 == null) {
                  return null;
               }

               if (var5 != null) {
                  int var23 = S.b(var4, var5, -1L);
                  if (var23 <= var7.bM()) {
                     return var12.b(var15, var5, var16);
                  }

                  var6[0] = var23;
               }

               var7.bH();
            }

            Object var34 = var12.a(var13, var15, var3, 6);
            if (var8 != null && var12.bG() == 1) {
               int var35 = var12.bl(6);
               long var24 = var12.bj(var35);
               Object var26 = var12.bk(var35);
               int var27 = var12.bM() * 6;
               long var28 = var27 + 6 == 64 ? 0L : -1L << var27 + 6;
               long var30 = var1 & var28;
               var30 |= var24 << var27;
               if (var26 instanceof aT) {
                  var30 |= var12.d(var35, var24);
               } else {
                  var30 |= var12.e(var35, var24);
               }

               var8.a(var9, var10, var30, 6);
               long[] var32 = new long[var3];
               var12.h(var35, var32);
               var8.a(var9, var32, var26);
               var12.bA();
            }

            return var34;
         }

         var8 = var12;
         var9 = var15;
         var10 = var13;
         var12 = var21;
      }
   }

   private static Object a(long[] var0, aT<?> var1, int var2, Object var3, S var4) {
      if (var3 instanceof S) {
         S var8 = (S)var3;
         long var6 = var4.ax(var8.bM());
         return !var1.b(var2, var0, var6) ? null : var3;
      } else {
         long var5 = var4.bC();
         return !var1.b(var2, var0, var5) ? null : var3;
      }
   }

   public static <T> Object a(aT<T> var0, long var1, long[] var3, long[] var4, S var5) {
      aT var6 = var0;

      while (true) {
         long var7 = aT.e(var1, var6.bM());
         int var9 = var6.d(var7, 6);
         if (var9 < 0) {
            return null;
         }

         Object var10;
         if (var3 != null) {
            var10 = var6.f(var9, var3);
         } else {
            var10 = var6.bk(var9);
         }

         boolean var11 = var10 instanceof aT;
         aT var15 = null;
         boolean var14;
         if (var11) {
            var15 = (aT)var10;
            if (var6.bM() - var15.bM() > 1) {
               long var12 = var6.d(var9, var7);
               var14 = aT.d(var1, var12, var6.bM(), var15.bM());
            } else {
               var14 = false;
            }
         } else {
            long var16 = var6.e(var9, var7);
            var14 = aT.d(var1, var16, var6.bM());
         }

         if (var14) {
            return null;
         }

         if (!var11) {
            if (var4 != null && a(var4, var6, var9, var10, var5) == null) {
               return null;
            }

            return var10;
         }

         var6 = var15;
      }
   }

   public static <T> T a(aT<T> var0, long var1, Object var3) {
      aT var4 = var0;

      while (true) {
         long var5 = aT.e(var1, var4.bM());
         int var7 = var4.d(var5, 6);
         if (var7 < 0) {
            throw new IllegalArgumentException();
         }

         Object var8 = var4.bk(var7);
         boolean var9 = var8 instanceof aT;
         aT var13 = null;
         int var12;
         if (var9) {
            var13 = (aT)var8;
            if (var4.bM() - var13.bM() > 1) {
               long var10 = var4.d(var7, var5);
               var12 = aT.c(var1, var10, var4.bM(), var13.bM());
            } else {
               var12 = 0;
            }
         } else {
            long var14 = var4.e(var7, var5);
            var12 = aT.c(var1, var14, var4.bM());
         }

         if (var12 != 0) {
            throw new IllegalArgumentException();
         }

         if (!var9) {
            return (T)var4.d(var7, var3);
         }

         var4 = var13;
      }
   }

   static long a(long var0, long var2, long var4) {
      long var6 = var0 | ~var4;
      return ++var6 & var4 | var2;
   }

   @Override
   public int size() {
      return this.gI.aD();
   }

   void cw() {
      this.gI.aB();
   }

   void cx() {
      this.gI.aC();
   }

   @Override
   public int w() {
      return this.gJ;
   }

   public aT<T> cz() {
      return this.gK;
   }

   public T e(long var1, long[] var3, T var4) {
      return a(this.gK, var1, var3, var4 == null ? gG : var4, this.gI);
   }

   public boolean d(long var1, long[] var3) {
      return a(this.gK, var1, var3, gG, this.gI) != null;
   }

   public boolean e(long var1, long[] var3) {
      return a(this.gK, var1, var3, null, null) != null;
   }

   public T f(long var1, long[] var3) {
      Object var4 = a(this.gK, var1, var3, null, null);
      return (T)(var4 == gG ? null : var4);
   }

   public T c(long var1) {
      Object var3 = a(this.gK, var1, this.w(), this.gI);
      return (T)(var3 == gG ? null : var3);
   }

   public boolean l(long var1) {
      Object var3 = a(this.gK, var1, this.w(), this.gI);
      return var3 != null;
   }

   public String u() {
      K var1 = new K();
      this.a(var1, this.gK);
      return var1.toString();
   }

   private void a(K var1, aT<T> var2) {
      int var3 = aT.bi(this.w()) - var2.bM();
      String var4 = "";

      for (int var5 = 0; var5 < var3; var5++) {
         var4 = var4 + "-";
      }

      var1.b(var4 + "pl=" + var2.bM());
      var1.b(";ec=" + var2.bG());
      var1.c("; ID=" + var2);
      long[] var9 = new long[this.w()];

      for (int var6 = 0; var6 < 64; var6++) {
         int var7 = var2.d((long)var6, 6);
         if (var7 >= 0) {
            Object var8 = var2.f(var7, var9);
            if (var8 instanceof aT) {
               var1.b(var4 + var6 + " ");
               this.a(var1, (aT<T>)var8);
            } else {
               var1.c(var4 + var6 + " " + R.l(var9) + " v=" + var8);
            }
         }
      }
   }

   public aP<T> c(long var1, long var3) {
      aP var5 = new aP(this.w());
      var5.a(this.gK, var1, var3);
      return var5;
   }

   public h<T> b(long var1, long var3) {
      aR var5 = new aR(this.w());
      var5.b(this.gK, var1, var3);
      return var5;
   }

   public h<T> ac() {
      aR var1 = new aR(this.w());
      var1.b(this.gK, Long.MIN_VALUE, Long.MAX_VALUE);
      return var1;
   }

   public boolean ad() {
      System.err.println("Not implemented: checkTree()");
      return true;
   }

   public static void a(aT<?> var0, D var1, int var2, List<Object> var3) {
      byte var4 = 4;
      var1.dH++;
      var1.dK = var1.dK + aq.i(28);
      int var5 = 0;

      for (Object var9 : var0.bO()) {
         if (var9 != null) {
            var5++;
            if (var9 instanceof aT) {
               a((aT<?>)var9, var1, var2, var3);
            } else {
               var3.add(var9);
            }
         }
      }

      if (var5 != var0.bG()) {
         System.err.println("WARNING: entry count mismatch: found/ntec=" + var5 + "/" + var0.bG());
      }

      var1.dK = var1.dK + (16 + aq.i(var0.eK.length * 8));
      var1.dK = var1.dK + (16 + aq.i(var0.bO().length * 4));
      var1.dK = var1.dK + (16 + aq.i(var0.cF().length * 8));
      if (var2 <= 31 && var0.bG() > 1L << var2) {
         System.err.println("WARNING: Over-populated node found: ntec=" + var0.bG());
      }

      int var10 = var0.e(var0.bG(), var2);
      var10 = R.s(var10);
      if (var10 < var0.eK.length) {
         System.err.println("Array too large in NT(" + ++gH + "): " + var0.eK.length + " - " + var10 + " = " + (var0.eK.length - var10));
      }
   }
}
