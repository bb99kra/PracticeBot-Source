package com.sheldera.practicebot.x;

public class S {
   private static final int eD = 32;
   private static final int eE = 0;
   private static final int eF = 0;
   public static final double eG = 2.0;
   public static final int eH = 150;
   private Object[] eI;
   private int eJ = 0;
   long[] eK = null;
   private boolean eL = false;
   private byte eM = 0;
   private byte eN = 0;
   private aT<Object> eO = null;
   private static int eP = 0;
   private static int eQ = 0;

   private static final boolean au(int var0) {
      return var0 >= 150;
   }

   private static final boolean av(int var0) {
      return var0 <= 120;
   }

   static final int aw(int var0) {
      return var0;
   }

   private S() {
   }

   protected S(S var1) {
      if (var1.eI != null) {
         this.eI = E.a(var1.eI);
      }

      this.eJ = var1.eJ;
      this.eN = var1.eN;
      this.eL = var1.eL;
      this.eM = var1.eM;
      this.eN = var1.eN;
      if (var1.eO != null) {
         throw new UnsupportedOperationException();
      } else {
         if (var1.eK != null) {
            this.eK = R.m(var1.eK);
         }
      }
   }

   static S aZ() {
      return new S();
   }

   private void b(int var1, int var2, int var3) {
      this.eN = (byte)var1;
      this.eM = (byte)var2;
      this.eJ = 0;
      this.eO = null;
      this.eL = false;
      int var4 = this.e(2, var3);
      this.eK = R.v(var4);
      this.eI = E.am(2);
   }

   static S d(int var0, int var1, int var2) {
      S var3 = Z.cd();
      var3.b(var1, var2, var0);
      return var3;
   }

   static S a(S var0) {
      return new S(var0);
   }

   <T> t<T> g(long[] var1, T var2) {
      return new t<>(var1, (T)var2);
   }

   void bA() {
      R.o(this.eK, null);
      E.a(this.eI, null);
      this.eJ = 0;
      Z.c(this);
      this.eO = null;
   }

   int e(int var1, int var2) {
      int var3 = this.bJ();
      if (this.bE()) {
         var3 += (0 + var2 * this.eM) * (1 << var2);
      } else if (this.bF()) {
         var3 += 0;
      } else {
         var3 += var1 * (aw(var2) + var2 * this.eM);
      }

      return var3;
   }

   private int bB() {
      return this.bJ();
   }

   boolean a(int var1, long var2, long[] var4) {
      int var5 = this.a(var1, var2, var4.length);
      if (!this.i(var5, var4.length)) {
         return false;
      } else {
         long var6 = -1L << this.eM;

         for (int var8 = 0; var8 < var4.length; var8++) {
            var4[var8] = var6 & var4[var8] | R.g(this.eK, var5, this.eM);
            var5 += this.eM;
         }

         return true;
      }
   }

   void p(long[] var1, long[] var2) {
      if (this.s(var1)) {
         long var3 = -1L << this.eM;

         for (int var5 = 0; var5 < var2.length; var5++) {
            var2[var5] = var3 & var2[var5] | var1[var5];
         }
      }
   }

   Object a(long[] var1, Object var2, aM<?> var3) {
      long var4 = aq.a(var1, this.bM());
      if (this.bF()) {
         Object var13 = this.d(var4, var1, var2);
         if (var13 == null) {
            var3.cw();
         }

         return var13;
      } else {
         int var6 = this.d(var4, var1.length);
         if (var6 < 0) {
            var3.cw();
            this.a(var4, var6, var1, var2);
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

            if (var7 instanceof S) {
               S var14 = (S)var7;
               if (this.i(var8, var9)) {
                  long var11 = this.ax(var14.bM());
                  return this.a(var1, var2, var7, var6, var4, var3, var8, var11);
               } else {
                  return var7;
               }
            } else if (this.eM > 0) {
               long var10 = this.bC();
               return this.a(var1, var2, var7, var6, var4, var3, var8, var10);
            } else {
               this.eI[var6] = var2;
               return var7;
            }
         }
      }
   }

   Object a(long[] var1, boolean var2, S var3, long[] var4, int[] var5, aM<?> var6) {
      long var7 = aq.a(var1, this.bM());
      if (this.bF()) {
         if (var2) {
            return this.c(var7, var1);
         } else {
            Object var16 = this.a(var7, var1, var4, var5);
            if (var16 != null && !(var16 instanceof S)) {
               var6.cx();
               if (this.bG() == 1) {
                  this.a(var1, var3);
               }
            }

            return var16;
         }
      } else {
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

         if (var10 instanceof S) {
            S var17 = (S)var10;
            if (this.i(var11, var12)) {
               long var14 = this.ax(var17.bM());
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
   }

   private boolean a(int var1, long[] var2, long var3) {
      for (int var5 = 0; var5 < var2.length; var5++) {
         long var6 = R.g(this.eK, var1, this.eM);
         if (((var6 ^ var2[var5]) & var3) != 0L) {
            return false;
         }

         var1 += this.eM;
      }

      return true;
   }

   public long bC() {
      return ~(-1L << this.eM);
   }

   public long ax(int var1) {
      long var2 = ~(-1L << this.eM - var1 - 1);
      return var2 << var1 + 1;
   }

   private Object a(long[] var1, Object var2, Object var3, int var4, long var5, aM<?> var7, int var8, long var9) {
      long[] var11 = new long[var1.length];
      int var12 = this.a(var1, var8, var11, var9);
      if (var12 == 0) {
         if (!(var3 instanceof S)) {
            this.eI[var4] = var2;
         }

         return var3;
      } else {
         S var13 = this.a(var1, var2, var11, var3, var12);
         this.a(var4, var5, var1, var13);
         var7.cw();
         return null;
      }
   }

   public S a(long[] var1, Object var2, long[] var3, Object var4, int var5) {
      int var6 = this.eM - var5;
      int var7 = var5 - 1;
      S var8 = d(var1.length, var6, var7);
      long var9 = aq.a(var1, var7);
      long var11 = aq.a(var3, var7);
      if (var9 < var11) {
         var8.a(0, var9, var1, var2);
         var8.a(1, var11, var3, var4);
      } else {
         var8.a(0, var11, var3, var4);
         var8.a(1, var9, var1, var2);
      }

      var8.bI();
      var8.bI();
      return var8;
   }

   public static int b(long[] var0, long[] var1, long var2) {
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
         long var11 = R.g(var8, var9, this.eM);
         var6 |= var1[var10] ^ var11;
         var3[var10] = var11;
         var9 += this.eM;
      }

      return 64 - Long.numberOfLeadingZeros(var6 & var4);
   }

   private Object a(int var1, long var2, long[] var4, S var5, long[] var6, int[] var7, Object var8, aM<?> var9) {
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
            var12 = R.g(this.eK, var22, aw(var10));
            var14 = this.eI[var21];
         }

         long[] var23 = new long[var10];
         I.c(var4, 0, var23, 0, var4.length);
         long var16 = aq.a(var4, var5.bM());
         int var18 = var5.d(var16, var10);
         if (var14 instanceof S) {
            aq.a(var12, this.bM(), var23);
            this.a(var21, var12, var23);
            S var19 = (S)var14;
            int var20 = this.bL() + 1 + var19.bL();
            var19.az(var20);
            var5.a(var18, var16, var23, var19);
         } else {
            this.b(var21, var12, var23);
            var5.b(var18, var16, var23, var14);
         }

         this.bA();
         return var8;
      } else {
         return this.a(var2, var1, var10);
      }
   }

   private void a(long[] var1, S var2) {
      int var3 = var1.length;
      if (var2 != null && this.bG() <= 2) {
         h var4 = this.ba(var3);
         g var5 = var4.ar();
         long var6 = aq.a(var1, var2.bM());
         int var8 = var2.d(var6, var3);
         if (var5.ag() instanceof S) {
            long[] var9 = var5.af();
            S var10 = (S)var5.ag();
            int var11 = this.bL() + 1 + var10.bL();
            var10.az(var11);
            var2.a(var8, var6, var9, var10);
         } else {
            var2.b(var8, var6, var5.af(), var5.ag());
         }

         this.bA();
      }
   }

   Object b(int var1, long var2, long[] var4) {
      if (this.bF()) {
         return this.a(var2, var4, null);
      } else {
         aq.a(var2, this.eM, var4);
         Object var5 = this.eI[var1];
         if (var5 instanceof S) {
            this.a(var1, var2, var4);
         } else {
            int var6 = this.a(var1, var2, var4.length);
            long var7 = -1L << this.eM;

            for (int var9 = 0; var9 < var4.length; var9++) {
               var4[var9] &= var7;
               var4[var9] |= R.g(this.eK, var6, this.eM);
               var6 += this.eM;
            }
         }

         return var5;
      }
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
         aq.a(var2, this.eM, var4);
         if (var6 instanceof S) {
            this.a(var1, var2, var4);
         } else {
            int var7 = this.a(var1, var2, var4.length);
            long var8 = -1L << this.eM;

            for (int var10 = 0; var10 < var4.length; var10++) {
               var5[var10] = var4[var10] & var8 | R.g(this.eK, var7, this.eM);
               var7 += this.eM;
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
      long var3 = (var2 * this.eM + 0 + 32) * (1L << var2);
      long var5 = (long)(var2 * this.eM + aw(var2) + 32) * var1;
      return var2 <= 31 && var5 * 2.0 >= var3;
   }

   private void a(int var1, long var2, long[] var4, Object var5) {
      if (this.bF()) {
         this.d(var2, var4, var5);
      } else {
         int var6 = var4.length;
         int var7 = this.bJ();
         int var8;
         if (this.bE()) {
            this.eI[(int)var2] = var5;
            var8 = this.b(var2, var7, var6);
         } else {
            this.eI[var1] = var5;
            var8 = this.f(var1, var7, var6);
            R.c(this.eK, var8, aw(var6), var2);
            var8 += aw(var6);
         }

         if (var5 instanceof S) {
            int var9 = this.eM - ((S)var5).bM() - 1;
            ((S)var5).az(var9);
            this.a(var1, var2, var4, var9);
         } else if (this.eM > 0) {
            for (int var11 = 0; var11 < var4.length; var11++) {
               R.c(this.eK, var8, this.eM, var4[var11]);
               var8 += this.eM;
            }
         }
      }
   }

   private Object c(int var1, long var2, long[] var4) {
      int var5 = this.a(var1, var2, var4.length);

      for (int var6 = 0; var6 < var4.length; var6++) {
         R.c(this.eK, var5, this.eM, var4[var6]);
         var5 += this.eM;
      }

      return this.eI[var1];
   }

   void a(int var1, long var2, long[] var4, S var5) {
      if (this.bF()) {
         this.c(var2, var4, var5);
      } else {
         this.a(var1, var2, var4, var5.bL());
         this.eI[var1] = var5;
      }
   }

   void a(int var1, long var2, long[] var4, int var5) {
      if (this.bF()) {
         throw new IllegalStateException();
      } else {
         if (var5 > 0) {
            this.c(var1, var2, var4);
         }

         int var6 = var4.length;
         int var7 = this.a(var1, var2, var6) + var6 * this.eM - 1;
         this.j(this.eK, var7, var5);
      }
   }

   private void j(long[] var1, int var2, int var3) {
      boolean var4 = var3 != 0;
      R.a(var1, var2, var4);
   }

   private boolean i(int var1, int var2) {
      return R.d(this.eK, var1 + var2 * this.eM - 1);
   }

   boolean s(long[] var1) {
      return true;
   }

   void b(int var1, long var2, long[] var4, Object var5) {
      if (this.bF()) {
         this.c(var2, var4, var5);
      } else {
         this.eI[var1] = var5;
         this.c(var1, var2, var4);
      }
   }

   Object c(long var1, long[] var3, Object var4) {
      return aO.a(this.eO, var1, var3, var4, null);
   }

   Object d(long var1, long[] var3, Object var4) {
      return aO.a(this.eO, var1, var3, var4, this);
   }

   Object c(long var1, int var3) {
      return aO.a(this.eO, var1, var3, null, null, null, null);
   }

   Object a(long var1, long[] var3, long[] var4, int[] var5) {
      return aO.a(this.eO, var1, var3.length, var3, var4, var5, this);
   }

   Object a(long var1, long[] var3, long[] var4) {
      return aO.a(this.bN(), var1, var3, null, null);
   }

   Object c(long var1, long[] var3) {
      return aO.a(this.bN(), var1, null, var3, this);
   }

   int bD() {
      return this.bG();
   }

   private void j(int var1, int var2) {
      int var3 = this.bJ();
      int var4 = this.b(0L, var3, var2);
      this.g(true);
      long[] var5 = R.v(this.e(var1 + 1, var2));
      Object[] var6 = E.am(1 << var2);
      R.d(this.eK, 0, var5, 0, var3);
      int var7 = var2 * this.eM;

      for (int var8 = 0; var8 < var1; var8++) {
         int var9 = var3 + var8 * (aw(var2) + var7);
         int var10 = (int)R.g(this.eK, var9, aw(var2));
         R.d(this.eK, var9 + aw(var2), var5, var4 + var7 * var10, var7);
         var6[var10] = this.eI[var8];
      }

      this.eK = R.o(this.eK, var5);
      this.eI = E.a(this.eI, var6);
   }

   private Object a(int var1, int var2, long var3) {
      Object var5 = null;
      this.g(false);
      long[] var6 = R.v(this.e(var1 - 1, var2));
      Object[] var7 = E.am(var1 - 1);
      int var8 = this.bJ();
      int var9 = var8 + (1 << var2) * 0;
      R.d(this.eK, 0, var6, 0, var8);
      int var10 = var2 * this.eM;
      int var11 = 0;

      for (int var12 = 0; var12 < 1L << var2; var12++) {
         if (var12 == var3) {
            var5 = this.eI[var12];
         } else if (this.eI[var12] != null) {
            var7[var11] = this.eI[var12];
            int var13 = var8 + var11 * (aw(var2) + var10);
            R.c(var6, var13, aw(var2), var12);
            R.d(this.eK, var9 + var10 * var12, var6, var13 + aw(var2), var10);
            var11++;
         }
      }

      this.eK = R.o(this.eK, var6);
      this.eI = E.a(this.eI, var7);
      return var5;
   }

   void a(long var1, int var3, long[] var4, Object var5) {
      int var6 = var4.length;
      int var7 = this.bG();
      if (!this.bF() && au(var7)) {
         this.b(var7, var6, var4);
      }

      if (this.bF()) {
         this.d(var1, var4, var5);
      } else {
         if (!this.bE() && this.f(var7 + 1, var6)) {
            this.j(var7, var6);
         }

         this.bI();
         int var8 = this.bJ();
         if (this.bE()) {
            int var9 = this.b(var1, var8, var6);

            for (int var10 = 0; var10 < var4.length; var10++) {
               R.c(this.eK, var9 + this.eM * var10, this.eM, var4[var10]);
            }

            this.eI[(int)var1] = var5;
         } else {
            var3 = -(var3 + 1);
            this.eK = R.g(this.eK, this.e(var7 + 1, var6));
            long[] var13 = this.eK;
            int var14 = this.f(var3, var8, var6);
            R.c(var13, var14, aw(var6) + var6 * this.eM);
            R.c(var13, var14, aw(var6), var1);
            var14 += aw(var6);

            for (int var11 = 0; var11 < var4.length; var11++) {
               R.c(var13, var14, this.eM, var4[var11]);
               var14 += this.eM;
            }

            this.eI = E.a(this.eI, var3, var7 + 1);
            this.eI[var3] = var5;
         }
      }
   }

   void a(int var1, int var2, long[] var3, long var4, long[] var6, long var7) {
      for (int var9 = 0; var9 < var3.length; var9++) {
         var3[var9] = R.g(this.eK, var1, var2) | var6[var9] & var7;
         var1 += var2;
      }

      aq.a(var4, var2, var3);
   }

   void a(long[] var1, int var2, long[] var3, int var4) {
      for (int var5 = 0; var5 < var3.length; var5++) {
         R.c(var1, var2 + var4 * var5, var4, var3[var5]);
      }
   }

   void b(long[] var1, int var2, long[] var3, int var4) {
      for (int var5 = 0; var5 < var3.length; var5++) {
         R.c(var1, var2, this.eM, var3[var5]);
         var2 += this.eM;
      }

      int var6 = var2 - 1;
      this.j(var1, var6, var4);
   }

   aT<Object> ay(int var1) {
      return aT.bh(var1);
   }

   private void b(int var1, int var2, long[] var3) {
      if (this.eO == null && !this.bF()) {
         this.eO = this.ay(var2);
         long var4 = -1L << this.eM;
         if (this.bE()) {
            int var6 = this.bJ();
            int var7 = this.b(0L, var6, var2);
            int var8 = var2 * this.eM;
            long[] var9 = new long[var2];

            for (int var10 = 0; var10 < 1L << var2; var10++) {
               Object var11 = this.eI[var10];
               if (var11 != null) {
                  int var12 = var7 + var10 * var8;
                  this.a(var12, this.eM, var9, var10, var3, var4);
                  aO.a(this.eO, var10, var9, var11, null);
               }
            }
         } else {
            int var14 = this.bJ();
            int var15 = this.f(0, var14, var2);
            int var17 = var2 * this.eM;
            long[] var18 = new long[var2];

            for (int var19 = 0; var19 < var1; var19++) {
               long var20 = R.g(this.eK, var15, aw(var2));
               var15 += aw(var2);
               Object var13 = this.eI[var19];
               this.a(var15, this.eM, var18, var20, var3, var4);
               aO.a(this.eO, var20, var18, var13, null);
               var15 += var17;
            }
         }

         this.g(false);
         this.eK = R.i(this.eK, this.bB());
         this.eI = E.a(this.eI, null);
      } else {
         throw new IllegalStateException();
      }
   }

   private Object b(int var1, long var2) {
      if (this.eO != null && this.bF()) {
         int var4 = this.bD() - 1;
         this.bH();
         boolean var5 = this.h(var4, var1);
         this.g(var5);
         Object var6 = null;
         int var7 = this.bJ();
         long[] var8 = R.v(this.e(var4, var1));
         R.d(this.eK, 0, var8, 0, var7);
         int var9 = var1 * this.eM;
         if (var5) {
            Object[] var10 = E.am(1 << var1);
            int var11 = this.b(0L, var7, var1);
            h var12 = this.ba(var1);

            while (var12.hasNext()) {
               g var13 = var12.ar();
               long var14 = var13.ao();
               if (var14 == var2) {
                  var6 = var13.value();
                  var10[(int)var14] = null;
               } else {
                  int var16 = (int)var14;
                  int var17 = var11 + this.eM * var1 * var16;
                  if (var13.value() instanceof S) {
                     S var18 = (S)var13.value();
                     this.b(var8, var17, var13.af(), var18.bL());
                  } else {
                     this.a(var8, var17, var13.af(), this.eM);
                  }

                  var10[var16] = var13.value();
               }
            }

            this.eK = R.o(this.eK, var8);
            this.eI = E.a(this.eI, var10);
         } else {
            Object[] var19 = E.am(var4);
            int var20 = 0;
            h var21 = this.ba(var1);
            int var22 = var7;

            while (var21.hasNext()) {
               g var24 = var21.ar();
               long var15 = var24.ao();
               if (var15 == var2) {
                  var6 = var24.value();
               } else {
                  R.c(var8, var22, aw(var1), var15);
                  var22 += aw(var1);
                  var19[var20] = var24.value();
                  if (var24.value() instanceof S) {
                     S var25 = (S)var24.ag();
                     this.b(var8, var22, var24.af(), var25.bL());
                  } else {
                     this.a(var8, var22, var24.af(), this.eM);
                  }

                  var22 += var9;
                  var20++;
               }
            }

            this.eK = R.o(this.eK, var8);
            this.eI = E.a(this.eI, var19);
         }

         aW.b(this.eO);
         this.eO = null;
         return var6;
      } else {
         throw new IllegalStateException();
      }
   }

   Object a(int var1, long var2, long[] var4, long[] var5, long[] var6, long[] var7) {
      Object var8 = this.eI[var1];
      if (var8 == null) {
         return null;
      } else {
         aq.a(var2, this.eM, var4);
         if (var8 instanceof S) {
            return this.a(((S)var8).bL(), var1, var2, var4, var6, var7) ? var8 : null;
         } else {
            return this.b(var1, var2, var4, var5, var6, var7) ? var8 : null;
         }
      }
   }

   private boolean a(int var1, int var2, long var3, long[] var5, long[] var6, long[] var7) {
      int var8 = var5.length;
      int var9 = this.a(var2, var3, var8);
      if (!this.i(var9, var8)) {
         return true;
      } else {
         long var10 = -1L << this.eM;
         long var12 = -1L << this.eM - var1;

         for (int var14 = 0; var14 < var5.length; var14++) {
            long var15 = var5[var14] & var10 | R.g(this.eK, var9, this.eM);
            var15 &= var12;
            if (var15 > var7[var14] || (var15 | ~var12) < var6[var14]) {
               return false;
            }

            var5[var14] = var15;
            var9 += this.eM;
         }

         return true;
      }
   }

   boolean a(int var1, long[] var2, long[] var3, long[] var4, long[] var5) {
      if (!this.s(var2)) {
         return true;
      } else {
         long var6 = -1L << this.eM;
         long var8 = -1L << this.eM - var1;

         for (int var10 = 0; var10 < var3.length; var10++) {
            long var11 = var3[var10] & var6 | var2[var10];
            var11 &= var8;
            if (var11 > var5[var10] || var11 < (var4[var10] & var8)) {
               return false;
            }

            var3[var10] = var11;
         }

         return true;
      }
   }

   <T> boolean a(long var1, Object var3, t<T> var4, long[] var5, long[] var6, long[] var7) {
      aq.a(var1, this.eM, var5);
      if (var3 instanceof S) {
         S var8 = (S)var3;
         if (!this.a(var8.bL(), var4.ae(), var5, var6, var7)) {
            return false;
         }

         var4.i(var8);
      } else {
         long[] var12 = var4.ae();

         for (int var9 = 0; var9 < var12.length; var9++) {
            long var10 = var12[var9];
            if (var10 < var6[var9] || var10 > var7[var9]) {
               return false;
            }
         }

         var4.h(var3);
      }

      return true;
   }

   private boolean b(int var1, long var2, long[] var4, long[] var5, long[] var6, long[] var7) {
      long[] var8 = this.eK;
      int var9 = this.a(var1, var2, var6.length);
      long var10 = -1L << this.eM;

      for (int var12 = 0; var12 < var5.length; var12++) {
         long var13 = var4[var12] & var10 | R.g(var8, var9, this.eM);
         if (var13 < var6[var12] || var13 > var7[var12]) {
            return false;
         }

         var5[var12] = var13;
         var9 += this.eM;
      }

      return true;
   }

   Object a(long var1, int var3, int var4) {
      int var5 = this.bG();
      if (this.bF()) {
         if (av(var5)) {
            return this.b(var4, var1);
         } else {
            Object var10 = this.c(var1, var4);
            this.bH();
            return var10;
         }
      } else if (this.bE() && this.g(var5, var4)) {
         Object var9 = this.a(var5, var4, var1);
         this.bH();
         return var9;
      } else {
         int var6 = this.bJ();
         Object var7;
         if (this.bE()) {
            var7 = this.eI[(int)var1];
            this.eI[(int)var1] = null;
         } else {
            int var8 = this.f(var3, var6, var4);
            R.d(this.eK, var8, aw(var4) + var4 * this.eM);
            this.eK = R.i(this.eK, this.e(var5 - 1, var4));
            var7 = this.eI[var3];
            this.eI = E.b(this.eI, var3, var5 - 1);
         }

         this.bH();
         return var7;
      }
   }

   boolean bE() {
      return this.eL;
   }

   void g(boolean var1) {
      this.eL = var1;
   }

   boolean bF() {
      return this.eO != null;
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
      return var3 + 0 * (1 << var4) + this.eM * var4 * (int)var1;
   }

   private int e(int var1, int var2, int var3) {
      return var2 + (aw(var3) + this.eM * var3) * var1 + aw(var3);
   }

   int f(int var1, int var2, int var3) {
      return var2 + (aw(var3) + this.eM * var3) * var1;
   }

   int a(int var1, long var2, int var4) {
      int var5 = this.bJ();
      return this.bE() ? this.b(var2, var5, var4) : this.f(var1, var5, var4) + aw(var4);
   }

   int d(long var1, int var3) {
      if (this.bE()) {
         int var5 = (int)var1;
         return this.eI[var5] != null ? var5 : -var5 - 1;
      } else if (this.bF()) {
         return Integer.MAX_VALUE;
      } else {
         int var4 = this.bJ();
         return R.a(this.eK, var4, this.bG(), var1, aw(var3), var3 * this.eM);
      }
   }

   int bL() {
      return this.eN;
   }

   void az(int var1) {
      this.eN = (byte)var1;
   }

   public int bM() {
      return this.eM;
   }

   aT<Object> bN() {
      return this.eO;
   }

   h<Object> ba(int var1) {
      return new aR<Object>(var1).b(this.eO, Long.MIN_VALUE, Long.MAX_VALUE);
   }

   aP<Object> a(int var1, long var2, long var4) {
      return new aP<Object>(var1).a(this.eO, var2, var4);
   }

   Object[] bO() {
      return this.eI;
   }
}
