package com.sheldera.practicebot.x;

import java.util.function.BiFunction;

public class aY {
   private static final int hx = 32;
   private static final int hy = 0;
   private static final int hz = 0;
   public static final double hA = 2.0;
   private Object[] eI;
   private int eJ = 0;
   private long[] eK = null;
   private boolean eL = false;
   private byte hB = 0;
   private byte hC = 0;
   private static int eP = 0;
   private static int eQ = 0;

   static final int bm(int var0) {
      return var0;
   }

   private aY() {
   }

   protected aY(aY var1, bR<?> var2) {
      if (var1.eI != null) {
         this.eI = var2.df().a(var1.eI);
      }

      this.eJ = var1.eJ;
      this.eL = var1.eL;
      this.hB = var1.hB;
      this.hC = var1.hC;
      if (var1.eK != null) {
         this.eK = var2.dg().m(var1.eK);
      }
   }

   static aY cM() {
      return new aY();
   }

   private void a(int var1, int var2, int var3, bR<?> var4) {
      this.hC = (byte)(var1 + 1);
      this.hB = (byte)(var2 + 1);
      this.eJ = 0;
      this.eL = false;
      int var5 = this.e(2, var3);
      this.eK = var4.dg().v(var5);
      this.eI = var4.df().am(2);
   }

   static aY b(int var0, int var1, int var2, bR<?> var3) {
      aY var4 = var3.de().get();
      var4.a(var1, var2, var0, var3);
      return var4;
   }

   private void a(bR<?> var1) {
      var1.dg().o(this.eK, null);
      var1.df().a(this.eI, null);
      this.eJ = 0;
      var1.de().p(this);
   }

   int e(int var1, int var2) {
      int var3 = this.bJ();
      if (this.bE()) {
         var3 += (0 + var2 * this.cP()) * (1 << var2);
      } else {
         var3 += var1 * (bm(var2) + var2 * this.cP());
      }

      return var3;
   }

   private boolean a(int var1, long var2, long[] var4) {
      int var5 = this.a(var1, var2, var4.length);
      if (!this.i(var5, var4.length)) {
         this.g(var2, var4);
         return false;
      } else {
         long var6 = bn(this.cP());

         for (int var8 = 0; var8 < var4.length; var8++) {
            var4[var8] = var6 & var4[var8] | aX.g(this.eK, var5, this.cP());
            var5 += this.cP();
         }

         return true;
      }
   }

   Object a(long[] var1, Object var2, bR<?> var3) {
      long var4 = aq.a(var1, this.bM());
      int var6 = this.d(var4, var1.length);
      if (var6 < 0) {
         var3.cw();
         this.a(var4, var6, var1, var2, var3);
         return null;
      } else {
         int var9 = var1.length;
         Object var7;
         int var8;
         if (this.bE()) {
            var7 = this.eI[(int)var4];
            var8 = this.b(var4, this.bJ(), var9);
         } else {
            var7 = this.eI[var6];
            var8 = this.e(var6, this.bJ(), var9);
         }

         if (var7 instanceof aY) {
            aY var13 = (aY)var7;
            if (this.i(var8, var9)) {
               long var11 = this.ax(var13.bM());
               return this.a(var1, var2, var7, var6, var4, var3, var8, var11);
            } else {
               return var7;
            }
         } else if (this.bM() > 0) {
            long var10 = this.bC();
            return this.a(var1, var2, var7, var6, var4, var3, var8, var10);
         } else {
            this.eI[var6] = var2;
            return var7;
         }
      }
   }

   Object a(long[] var1, boolean var2, aY var3, long[] var4, int[] var5, bR<?> var6) {
      long var7 = aq.a(var1, this.bM());
      int var12 = var1.length;
      int var9;
      Object var10;
      int var11;
      if (this.bE()) {
         var10 = this.eI[(int)var7];
         if (var10 == null) {
            return null;
         }

         var9 = (int)var7;
         var11 = this.b(var7, this.bJ(), var12);
      } else {
         var9 = this.d(var7, var1.length);
         if (var9 < 0) {
            return null;
         }

         var10 = this.eI[var9];
         var11 = this.e(var9, this.bJ(), var12);
      }

      if (var10 instanceof aY) {
         aY var16 = (aY)var10;
         if (this.i(var11, var12)) {
            long var14 = this.ax(var16.bM());
            if (!this.a(var11, var1, var14)) {
               return null;
            }
         }

         return var10;
      } else {
         long var13 = this.bC();
         if (!this.a(var11, var1, var13)) {
            return null;
         } else {
            return var2 ? var10 : this.a(var9, var7, var1, var3, var4, var5, var10, var6);
         }
      }
   }

   <T> Object a(long[] var1, boolean var2, aY var3, bR<?> var4, BiFunction<long[], ? super T, ? extends T> var5) {
      long var6 = aq.a(var1, this.bM());
      int var8 = this.d(var6, var1.length);
      if (var8 < 0) {
         if (var2) {
            Object var15 = var5.apply(var1, null);
            if (var15 != null) {
               var4.cw();
               this.a(var6, var8, var1, var15, var4);
            }

            return var15;
         } else {
            return null;
         }
      } else {
         int var11 = var1.length;
         Object var9;
         int var10;
         if (this.bE()) {
            var9 = this.eI[(int)var6];
            var10 = this.b(var6, this.bJ(), var11);
         } else {
            var9 = this.eI[var8];
            var10 = this.e(var8, this.bJ(), var11);
         }

         if (var9 instanceof aY) {
            aY var17 = (aY)var9;
            if (this.i(var10, var11)) {
               long var13 = this.ax(var17.bM());
               return this.a(var1, var9, var2, var3, var8, var6, var4, var10, var13, var5);
            } else {
               return var9;
            }
         } else if (this.bM() > 0) {
            long var16 = this.bC();
            return this.a(var1, var9, var2, var3, var8, var6, var4, var10, var16, var5);
         } else {
            Object var12 = var5.apply(var1, aq.k(var9));
            if (var12 == null) {
               this.a(var8, var6, var1, var3, null, null, var9, var4);
            } else {
               this.eI[var8] = var12;
            }

            return var12;
         }
      }
   }

   private boolean a(int var1, long[] var2, long var3) {
      for (int var5 = 0; var5 < var2.length; var5++) {
         long var6 = aX.g(this.eK, var1, this.cP());
         if (((var6 ^ var2[var5]) & var3) != 0L) {
            return false;
         }

         var1 += this.cP();
      }

      return true;
   }

   private long bC() {
      return ~(-1L << this.bM());
   }

   private long ax(int var1) {
      long var2 = ~(-1L << this.bM() - var1 - 1);
      return var2 << var1 + 1;
   }

   private Object a(long[] var1, Object var2, Object var3, int var4, long var5, bR<?> var7, int var8, long var9) {
      long[] var11 = var7.dg().w(var1.length);
      int var12 = this.a(var1, var8, var11, var9);
      if (var12 == 0) {
         if (!(var3 instanceof aY)) {
            this.eI[var4] = var2;
         }

         var7.dg().o(var11);
         return var3;
      } else {
         aY var13 = this.a(var1, var2, var11, var3, var12, var7);
         var7.dg().o(var11);
         this.a(var4, var5, var1, var13, var7);
         var7.cw();
         return null;
      }
   }

   private <T> Object a(
      long[] var1, Object var2, boolean var3, aY var4, int var5, long var6, bR<?> var8, int var9, long var10, BiFunction<long[], ? super T, ? extends T> var12
   ) {
      long[] var13 = var8.dg().w(var1.length);
      int var14 = this.a(var1, var9, var13, var10);
      if (var14 == 0) {
         var8.dg().o(var13);
         if (var2 instanceof aY) {
            return var2;
         } else {
            Object var17 = var12.apply(var1, aq.k(var2));
            if (var17 != null) {
               this.eI[var5] = var17;
               return var17;
            } else {
               this.a(var5, var6, var1, var4, null, null, null, var8);
               return null;
            }
         }
      } else if (!var3) {
         var8.dg().o(var13);
         return null;
      } else {
         Object var15 = var12.apply(var1, null);
         if (var15 == null) {
            var8.dg().o(var13);
            return null;
         } else {
            aY var16 = this.a(var1, var15, var13, var2, var14, var8);
            var8.dg().o(var13);
            this.a(var5, var6, var1, var16, var8);
            var8.cw();
            return var15;
         }
      }
   }

   public aY a(long[] var1, Object var2, long[] var3, Object var4, int var5, bR<?> var6) {
      int var7 = this.bM() - var5;
      int var8 = var5 - 1;
      aY var9 = b(var1.length, var7, var8, var6);
      long var10 = aq.a(var1, var8);
      long var12 = aq.a(var3, var8);
      if (var10 < var12) {
         var9.a(0, var10, var1, var2, var6);
         var9.a(1, var12, var3, var4, var6);
      } else {
         var9.a(0, var12, var3, var4, var6);
         var9.a(1, var10, var1, var2, var6);
      }

      var9.bI();
      var9.bI();
      return var9;
   }

   private static int b(long[] var0, long[] var1, long var2) {
      long var4 = 0L;

      for (int var6 = 0; var6 < var0.length; var6++) {
         var4 |= var0[var6] ^ var1[var6];
      }

      return 64 - Long.numberOfLeadingZeros(var4 & var2);
   }

   private int a(long[] var1, int var2, long[] var3, long var4) {
      long var6 = 0L;
      long[] var8 = this.eK;
      int var9 = var2;

      for (int var10 = 0; var10 < var1.length; var10++) {
         long var11 = aX.g(var8, var9, this.cP());
         var6 |= var1[var10] ^ var11;
         var3[var10] = var11;
         var9 += this.cP();
      }

      return 64 - Long.numberOfLeadingZeros(var6 & var4);
   }

   private Object a(int var1, long var2, long[] var4, aY var5, long[] var6, int[] var7, Object var8, bR<?> var9) {
      int var10 = var4.length;
      if (var6 != null) {
         int var11 = b(var4, var6, -1L);
         if (var11 <= this.bM()) {
            return this.c(var1, var2, var6);
         }

         var7[0] = var11;
      }

      var9.cx();
      if (var5 != null && this.bG() <= 2) {
         int var21 = -1;
         long var12 = -1L;
         Object var14 = null;
         if (this.bE()) {
            for (int var15 = 0; var15 < 1 << var4.length; var15++) {
               if (this.eI[var15] != null && var15 != var1) {
                  var21 = var15;
                  var12 = var15;
                  var14 = this.eI[var15];
                  break;
               }
            }
         } else {
            var21 = var1 == 0 ? 1 : 0;
            int var22 = this.f(var21, this.bJ(), var10);
            var12 = aX.g(this.eK, var22, bm(var10));
            var14 = this.eI[var21];
         }

         long[] var23 = new long[var10];
         aX.c(var4, 0, var23, 0, var4.length);
         long var16 = aq.a(var4, var5.bM());
         int var18 = var5.d(var16, var10);
         if (var14 instanceof aY) {
            this.a(var21, var12, var23);
            aY var19 = (aY)var14;
            int var20 = this.bL() + 1 + var19.bL();
            var19.az(var20);
            var5.a(var18, var16, var23, var19, var9);
         } else {
            this.b(var21, var12, var23);
            var5.b(var18, var16, var23, var14, var9);
         }

         this.a(var9);
         return var8;
      } else {
         return this.a(var2, var1, var10, var9);
      }
   }

   private Object b(int var1, long var2, long[] var4) {
      Object var5 = this.eI[var1];
      if (var5 instanceof aY) {
         this.a(var1, var2, var4);
      } else {
         int var6 = this.a(var1, var2, var4.length);
         long var7 = bn(this.cP());

         for (int var9 = 0; var9 < var4.length; var9++) {
            var4[var9] &= var7;
            var4[var9] |= aX.g(this.eK, var6, this.cP());
            var6 += this.cP();
         }
      }

      return var5;
   }

   Object b(long var1, long[] var3) {
      int var4 = this.d(var1, var3.length);
      return var4 < 0 ? null : this.b(var4, var1, var3);
   }

   Object a(int var1, long var2, long[] var4, long[] var5) {
      Object var6 = this.eI[var1];
      if (var6 == null) {
         return null;
      } else {
         if (var6 instanceof aY) {
            this.a(var1, var2, var4);
         } else {
            int var7 = this.a(var1, var2, var4.length);
            long var8 = bn(this.cP());

            for (int var10 = 0; var10 < var4.length; var10++) {
               var5[var10] = var4[var10] & var8 | aX.g(this.eK, var7, this.cP());
               var7 += this.cP();
            }
         }

         return var6;
      }
   }

   private boolean f(int var1, int var2) {
      return this.h(var1, var2);
   }

   private boolean g(int var1, int var2) {
      return !this.h(var1 + 2, var2);
   }

   private boolean h(int var1, int var2) {
      long var3 = (var2 * this.cP() + 0 + 32) * (1L << var2);
      long var5 = (long)(var2 * this.cP() + bm(var2) + 32) * var1;
      return var2 <= 31 && var5 * 2.0 >= var3;
   }

   private void a(int var1, long var2, long[] var4, Object var5, bR<?> var6) {
      int var7 = var4.length;
      int var8 = this.bJ();
      int var9;
      if (this.bE()) {
         this.eI[(int)var2] = var5;
         var9 = this.b(var2, var8, var7);
      } else {
         this.eI[var1] = var5;
         var9 = this.f(var1, var8, var7);
         aX.c(this.eK, var9, bm(var7), var2);
         var9 += bm(var7);
      }

      if (var5 instanceof aY) {
         aY var10 = (aY)var5;
         int var11 = this.cP() - var10.cP() - 1;
         var10.az(var11);
         this.a(var1, var2, var4, var10.cN());
      } else if (this.cP() > 0) {
         for (int var13 = 0; var13 < var4.length; var13++) {
            aX.c(this.eK, var9, this.cP(), var4[var13]);
            var9 += this.cP();
         }
      }
   }

   private Object c(int var1, long var2, long[] var4) {
      int var5 = this.a(var1, var2, var4.length);

      for (int var6 = 0; var6 < var4.length; var6++) {
         aX.c(this.eK, var5, this.cP(), var4[var6]);
         var5 += this.cP();
      }

      return this.eI[var1];
   }

   private void a(int var1, long var2, long[] var4, aY var5, bR<?> var6) {
      this.a(var1, var2, var4, var5.cN());
      this.eI[var1] = var5;
   }

   private void a(int var1, long var2, long[] var4, boolean var5) {
      this.c(var1, var2, var4);
      int var6 = var4.length;
      int var7 = this.a(var1, var2, var6) + var6 * this.cP() - 1;
      this.b(this.eK, var7, var5);
   }

   private void b(long[] var1, int var2, boolean var3) {
      aX.a(var1, var2, var3);
   }

   private boolean i(int var1, int var2) {
      return aX.d(this.eK, var1 + var2 * this.cP() - 1);
   }

   private void b(int var1, long var2, long[] var4, Object var5, bR<?> var6) {
      this.eI[var1] = var5;
      this.c(var1, var2, var4);
   }

   private void a(int var1, int var2, bR<?> var3) {
      int var4 = this.bJ();
      int var5 = this.b(0L, var4, var2);
      this.g(true);
      long[] var6 = var3.dg().v(this.e(var1 + 1, var2));
      Object[] var7 = var3.df().am(1 << var2);
      aX.d(this.eK, 0, var6, 0, var4);
      int var8 = var2 * this.cP();

      for (int var9 = 0; var9 < var1; var9++) {
         int var10 = var4 + var9 * (bm(var2) + var8);
         int var11 = (int)aX.g(this.eK, var10, bm(var2));
         aX.d(this.eK, var10 + bm(var2), var6, var5 + var8 * var11, var8);
         var7[var11] = this.eI[var9];
      }

      this.eK = var3.dg().o(this.eK, var6);
      this.eI = var3.df().a(this.eI, var7);
   }

   private Object a(int var1, int var2, long var3, bR<?> var5) {
      Object var6 = null;
      this.g(false);
      long[] var7 = var5.dg().v(this.e(var1 - 1, var2));
      Object[] var8 = var5.df().am(var1 - 1);
      int var9 = this.bJ();
      int var10 = var9 + (1 << var2) * 0;
      aX.d(this.eK, 0, var7, 0, var9);
      int var11 = var2 * this.cP();
      int var12 = 0;

      for (int var13 = 0; var13 < 1L << var2; var13++) {
         if (var13 == var3) {
            var6 = this.eI[var13];
         } else if (this.eI[var13] != null) {
            var8[var12] = this.eI[var13];
            int var14 = var9 + var12 * (bm(var2) + var11);
            aX.c(var7, var14, bm(var2), var13);
            aX.d(this.eK, var10 + var11 * var13, var7, var14 + bm(var2), var11);
            var12++;
         }
      }

      this.eK = var5.dg().o(this.eK, var7);
      this.eI = var5.df().a(this.eI, var8);
      return var6;
   }

   void a(long var1, int var3, long[] var4, Object var5, bR<?> var6) {
      int var7 = var4.length;
      int var8 = this.bG();
      if (!this.bE() && this.f(var8 + 1, var7)) {
         this.a(var8, var7, var6);
      }

      this.bI();
      int var9 = this.bJ();
      if (this.bE()) {
         int var10 = this.b(var1, var9, var7);

         for (int var11 = 0; var11 < var4.length; var11++) {
            aX.c(this.eK, var10 + this.cP() * var11, this.cP(), var4[var11]);
         }

         this.eI[(int)var1] = var5;
      } else {
         var3 = -(var3 + 1);
         this.eK = var6.dg().g(this.eK, this.e(var8 + 1, var7));
         long[] var14 = this.eK;
         int var15 = this.f(var3, var9, var7);
         aX.c(var14, var15, bm(var7) + var7 * this.hB);
         aX.c(var14, var15, bm(var7), var1);
         var15 += bm(var7);

         for (int var12 = 0; var12 < var4.length; var12++) {
            aX.c(var14, var15, this.cP(), var4[var12]);
            var15 += this.cP();
         }

         this.eI = var6.df().a(this.eI, var3, var8 + 1);
         this.eI[var3] = var5;
      }
   }

   Object a(int var1, long var2, long[] var4, long[] var5, long[] var6, long[] var7) {
      Object var8 = this.eI[var1];
      if (var8 == null) {
         return null;
      } else if (var8 instanceof aY) {
         return this.a(((aY)var8).bL(), var1, var2, var4, var6, var7) ? var8 : null;
      } else {
         return this.b(var1, var2, var4, var5, var6, var7) ? var8 : null;
      }
   }

   private boolean a(int var1, int var2, long var3, long[] var5, long[] var6, long[] var7) {
      int var8 = var5.length;
      int var9 = this.a(var2, var3, var8);
      if (!this.i(var9, var8)) {
         this.g(var3, var5);
         return true;
      } else {
         long var10 = bn(this.cP());
         long var12 = bn(this.cP() - var1);

         for (int var14 = 0; var14 < var5.length; var14++) {
            long var15 = var5[var14] & var10 | aX.g(this.eK, var9, this.cP());
            long var17 = var15 & var12;
            if (var17 > var7[var14] || (var17 | ~var12) < var6[var14]) {
               return false;
            }

            var5[var14] = var15;
            var9 += this.cP();
         }

         return true;
      }
   }

   private static long bn(int var0) {
      return var0 == 64 ? 0L : -1L << var0;
   }

   private void g(long var1, long[] var3) {
      aq.a(var1, this.bM(), var3);
   }

   private boolean b(int var1, long var2, long[] var4, long[] var5, long[] var6, long[] var7) {
      long[] var8 = this.eK;
      int var9 = this.a(var1, var2, var6.length);
      long var10 = bn(this.cP());

      for (int var12 = 0; var12 < var5.length; var12++) {
         long var13 = var4[var12] & var10 | aX.g(var8, var9, this.cP());
         if (var13 < var6[var12] || var13 > var7[var12]) {
            return false;
         }

         var5[var12] = var13;
         var9 += this.cP();
      }

      return true;
   }

   private Object a(long var1, int var3, int var4, bR<?> var5) {
      int var6 = this.bG();
      if (this.bE() && this.g(var6, var4)) {
         Object var10 = this.a(var6, var4, var1, var5);
         this.bH();
         return var10;
      } else {
         int var7 = this.bJ();
         Object var8;
         if (this.bE()) {
            var8 = this.eI[(int)var1];
            this.eI[(int)var1] = null;
         } else {
            int var9 = this.f(var3, var7, var4);
            aX.d(this.eK, var9, bm(var4) + var4 * this.cP());
            this.eK = var5.dg().i(this.eK, this.e(var6 - 1, var4));
            var8 = this.eI[var3];
            this.eI = var5.df().b(this.eI, var3, var6 - 1);
         }

         this.bH();
         return var8;
      }
   }

   boolean bE() {
      return this.eL;
   }

   void g(boolean var1) {
      this.eL = var1;
   }

   public int bG() {
      return this.eJ;
   }

   public void bH() {
      this.eJ--;
   }

   public void bI() {
      this.eJ++;
   }

   int bJ() {
      return this.bK();
   }

   private int bK() {
      return 0;
   }

   private int b(long var1, int var3, int var4) {
      return var3 + 0 * (1 << var4) + this.cP() * var4 * (int)var1;
   }

   private int e(int var1, int var2, int var3) {
      return var2 + (bm(var3) + this.cP() * var3) * var1 + bm(var3);
   }

   int f(int var1, int var2, int var3) {
      return var2 + (bm(var3) + this.cP() * var3) * var1;
   }

   private int a(int var1, long var2, int var4) {
      int var5 = this.bJ();
      return this.bE() ? this.b(var2, var5, var4) : this.f(var1, var5, var4) + bm(var4);
   }

   int d(long var1, int var3) {
      if (this.bE()) {
         int var5 = (int)var1;
         return this.eI[var5] != null ? var5 : -var5 - 1;
      } else {
         int var4 = this.bJ();
         return aX.a(this.eK, var4, this.bG(), var1, bm(var3), var3 * this.cP());
      }
   }

   int bL() {
      return this.cO() - 1;
   }

   private boolean cN() {
      return this.bL() > 0;
   }

   private int cO() {
      return this.hC;
   }

   void az(int var1) {
      this.hC = (byte)(var1 + 1);
   }

   public int bM() {
      return this.hB - 1;
   }

   public int cP() {
      return this.hB;
   }

   Object[] bO() {
      return this.eI;
   }

   long[] cQ() {
      return this.eK;
   }
}
