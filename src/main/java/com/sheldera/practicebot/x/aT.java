package com.sheldera.practicebot.x;

public class aT<T> {
   public static final int hb = 6;
   private static final long hc = 63L;
   private static final int hd = 32;
   static final int he = 0;
   static final int hf = 0;
   private Object[] eI;
   private short hg = 0;
   long[] eK = null;
   private long[] hh = null;
   private boolean hi = false;
   private byte eM = 0;

   static final int bf(int var0) {
      return var0;
   }

   static final int bg(int var0) {
      return var0 * 64;
   }

   protected aT(aT<T> var1) {
      this.eI = E.a(var1.eI);
      this.hg = var1.hg;
      this.hi = var1.hi;
      this.eM = var1.eM;
      this.eK = aN.m(var1.eK);
      this.hh = I.m(var1.hh);
   }

   private aT() {
   }

   static <T> aT<T> a(aT<T> var0) {
      return new aT<>(var0);
   }

   public static <T> aT<T> bh(int var0) {
      aT var1 = aW.cL();
      var1.l(bi(var0) - 1, var0);
      return var1;
   }

   static <T> aT<T> k(int var0, int var1) {
      aT var2 = aW.cL();
      var2.l(var0, var1);
      return var2;
   }

   static <T> aT<T> cE() {
      return new aT<>();
   }

   void l(int var1, int var2) {
      this.eM = (byte)var1;
      this.hg = 0;
      this.hi = false;
      int var3 = this.e(2, 6);
      this.eK = aN.v(var3);
      this.hh = I.v(this.g(2, 6, var2));
      this.eI = E.am(2);
   }

   void bA() {
      aN.o(this.eK, null);
      I.o(this.hh, null);
      E.a(this.eI, null);
      aW.b(this);
   }

   int e(int var1, int var2) {
      int var3 = this.bJ();
      if (this.bE()) {
         var3 += (0 + var2 * this.eM) * (1 << var2);
      } else {
         var3 += var1 * (bf(var2) + var2 * this.eM);
      }

      return var3;
   }

   int g(int var1, int var2, int var3) {
      return this.bE() ? var3 * (1 << var2) : var3 * var1;
   }

   static int bi(int var0) {
      return (var0 - 1) / 6 + 1;
   }

   static long e(long var0, int var2) {
      return var0 >>> var2 * 6 & 63L;
   }

   static long f(long var0, int var2) {
      return var0 >> var2 * 6;
   }

   long d(int var1, long var2) {
      int var4 = this.bM() * 6;
      int var5 = this.a(var1, var2, 6);
      return aN.g(this.eK, var5, var4);
   }

   long e(int var1, long var2) {
      int var4 = this.bM() * 6;
      int var5 = this.a(var1, var2, 6);
      return aN.g(this.eK, var5, var4);
   }

   long b(int var1, long var2, long var4) {
      int var6 = this.bM() * 6;
      int var7 = this.a(var1, var2, 6);
      long var8 = aN.g(this.eK, var7, var6);
      long var10 = -1L << var6;
      var10 <<= 6;
      return var4 & var10 | var2 << var6 | var8;
   }

   long bj(int var1) {
      if (this.bE()) {
         return var1;
      } else {
         int var2 = this.f(var1, this.bJ(), 6);
         return aN.g(this.eK, var2, 6);
      }
   }

   void a(long var1, long var3, long[] var5, Object var6) {
      int var7 = this.d(var1, 6);
      this.a(var7, var1, var3, var5, var6);
   }

   void a(int var1, long var2, long var4, long[] var6, Object var7) {
      this.a(var2, var1, var4, var6, var7, 6);
   }

   void a(int var1, long var2, long var4, aT<T> var6) {
      int var7 = this.bM() * 6;
      int var8 = this.a(var1, var2, 6);
      aN.c(this.eK, var8, var7, var4);
      this.a(var1, var6);
   }

   Object a(int var1, long[] var2, Object var3) {
      return this.b(var1, var2, var3);
   }

   Object d(int var1, Object var2) {
      Object var3 = this.eI[var1];
      this.eI[var1] = var2;
      return var3;
   }

   static int c(long var0, long var2, int var4) {
      if (var4 == 0) {
         return 0;
      } else {
         int var5 = var4 * 6 - 1;
         int var6 = aN.b(var0, var2, var5);
         return (var6 + 6 - 1) / 6;
      }
   }

   static boolean d(long var0, long var2, int var4) {
      if (var4 == 0) {
         return false;
      } else {
         int var5 = var4 * 6 - 1;
         return aN.a(var0, var2, var5);
      }
   }

   static int c(long var0, long var2, int var4, int var5) {
      int var6 = var4 - var5 - 1;
      if (var6 == 0) {
         return 0;
      } else {
         int var7 = (var5 + 1) * 6;
         int var8 = var4 * 6 - 1;
         int var9 = aN.a(var0, var2, var7, var8);
         return (var9 + 6 - 1) / 6;
      }
   }

   static boolean d(long var0, long var2, int var4, int var5) {
      int var6 = var4 - var5 - 1;
      if (var6 == 0) {
         return false;
      } else {
         int var7 = (var5 + 1) * 6;
         int var8 = var4 * 6 - 1;
         return aN.b(var0, var2, var7, var8);
      }
   }

   static long a(long var0, int var2, long var3) {
      long var5 = 63L;
      int var7 = var2 * 6;
      var5 = ~(var5 << var7);
      return var3 & var5 | var0 << var7;
   }

   long e(long var1, long var3) {
      long var5 = 63L;
      int var7 = this.eM * 6;
      var5 = ~(var5 << var7);
      return var3 & var5 | var1 << var7;
   }

   static long b(long var0, int var2, long var3) {
      int var5 = var2 * 6;
      long var6 = ~(-1L << var5);
      return var3 & var6 | var0;
   }

   static long a(long var0, long var2, int var4, long var5) {
      int var7 = var4 * 6;
      long var8 = ~(-1L << var7);
      var8 <<= 6;
      return var5 & var8 | var0 << var7 | var2;
   }

   Object bk(int var1) {
      return this.eI[var1];
   }

   Object f(int var1, long[] var2) {
      I.e(this.hh, this.n(var1, var2.length), var2);
      return this.eI[var1];
   }

   void g(int var1, long[] var2) {
      I.e(this.hh, this.n(var1, var2.length), var2);
   }

   private boolean h(int var1, int var2, int var3) {
      return this.j(var1, var2, var3);
   }

   private boolean i(int var1, int var2, int var3) {
      return !this.j(var1 + 2, var2, var3);
   }

   private boolean j(int var1, int var2, int var3) {
      long var4 = (var2 * this.eM + 0 + 32 + bg(var3)) * (1L << var2);
      long var6 = (long)(var2 * this.eM + bf(var2) + 32 + bg(var3)) * var1;
      return var2 <= 31 && var6 * 1.5 >= var4;
   }

   void a(int var1, long var2, long var4, int var6) {
      int var7 = this.a(var1, var2, var6);
      aN.c(this.eK, var7, this.eM * var6, var4);
   }

   void a(int var1, aT<T> var2) {
      this.eI[var1] = var2;
   }

   Object b(int var1, long[] var2, Object var3) {
      Object var4 = this.eI[var1];
      I.d(var2, this.hh, this.n(var1, var2.length));
      this.eI[var1] = var3;
      return var4;
   }

   void h(int var1, long[] var2) {
      I.e(this.hh, var1 * var2.length, var2);
   }

   boolean b(int var1, long[] var2, long var3) {
      int var5 = var1 * var2.length;

      for (int var6 = 0; var6 < var2.length; var6++) {
         if (((this.hh[var5++] ^ var2[var6]) & var3) != 0L) {
            return false;
         }
      }

      return true;
   }

   private void k(int var1, int var2, int var3) {
      int var4 = this.bJ();
      int var5 = this.b(0L, var4, var2);
      this.g(true);
      long[] var6 = aN.v(this.e(var1 + 1, var2));
      long[] var7 = I.v(this.g(var1 + 1, var2, var3));
      Object[] var8 = E.am(1 << var2);
      aN.d(this.eK, 0, var6, 0, var4);
      int var9 = var2 * this.eM;

      for (int var10 = 0; var10 < var1; var10++) {
         int var11 = var4 + var10 * (bf(var2) + var9);
         int var12 = (int)aN.g(this.eK, var11, bf(var2));
         aN.d(this.eK, var11 + bf(var2), var6, var5 + var9 * var12, var9);
         int var13 = this.m(var10, var3);
         int var14 = this.g(var12, var3);
         I.b(this.hh, var13, var7, var14, var3);
         var8[var12] = this.eI[var10];
      }

      this.eK = aN.o(this.eK, var6);
      this.hh = I.o(this.hh, var7);
      this.eI = E.a(this.eI, var8);
   }

   private Object a(int var1, int var2, int var3, long var4) {
      Object var6 = null;
      this.g(false);
      long[] var7 = aN.v(this.e(var1 - 1, var2));
      long[] var8 = I.v(this.g(var1 - 1, var2, var3));
      Object[] var9 = E.am(var1 - 1);
      int var10 = this.bJ();
      int var11 = var10 + (1 << var2) * 0;
      aN.d(this.eK, 0, var7, 0, var10);
      int var12 = var2 * this.eM;
      int var13 = 0;

      for (int var14 = 0; var14 < 1L << var2; var14++) {
         if (var14 == var4) {
            var6 = this.eI[var14];
         } else if (this.eI[var14] != null) {
            var9[var13] = this.eI[var14];
            int var15 = var10 + var13 * (bf(var2) + var12);
            aN.c(var7, var15, bf(var2), var14);
            aN.d(this.eK, var11 + var12 * var14, var7, var15 + bf(var2), var12);
            int var16 = this.g(var14, var3);
            int var17 = this.m(var13, var3);
            I.b(this.hh, var16, var8, var17, var3);
            var13++;
         }
      }

      this.eK = aN.o(this.eK, var7);
      this.hh = I.o(this.hh, var8);
      this.eI = E.a(this.eI, var9);
      return var6;
   }

   void a(long var1, int var3, long var4, long[] var6, Object var7, int var8) {
      int var9 = this.bG();
      int var10 = var6.length;
      if (!this.bE() && this.h(var9 + 1, var8, var6.length)) {
         this.k(var9, var8, var6.length);
      }

      this.bI();
      int var11 = this.bJ();
      if (this.bE()) {
         int var12 = this.b(var1, var11, var8);
         aN.c(this.eK, var12, this.eM * var8, var4);
         int var13 = this.g(var1, var10);
         I.d(var6, this.hh, var13);
         this.eI[(int)var1] = var7;
      } else {
         int var16 = -(var3 + 1);
         this.eK = aN.g(this.eK, this.e(var9 + 1, var8));
         long[] var17 = this.eK;
         int var14 = this.f(var16, var11, var8);
         aN.c(var17, var14, bf(var8) + var8 * this.eM);
         aN.c(var17, var14, bf(var8), var1);
         int var15 = this.m(var16, var10);
         this.hh = I.e(this.hh, var6, var15);
         var14 += bf(var8);
         aN.c(var17, var14, this.eM * var8, var4);
         this.eI = E.a(this.eI, var16, var9 + 1);
         this.eI[var16] = var7;
      }
   }

   void d(int var1, long var2, long[] var4) {
      long[] var5 = this.eK;
      int var6 = this.a(var1, var2, var4.length);
      long var7 = -1L << this.eM;

      for (int var9 = 0; var9 < var4.length; var9++) {
         var4[var9] &= var7;
         var4[var9] |= aN.g(var5, var6, this.eM);
         var6 += this.eM;
      }
   }

   Object a(long var1, int var3, int var4, int var5) {
      int var6 = this.bG();
      if (this.bE() && this.i(var6, var5, var4)) {
         Object var11 = this.a(var6, var5, var4, var1);
         this.bH();
         return var11;
      } else {
         int var8 = this.bJ();
         Object var7;
         if (this.bE()) {
            var7 = this.eI[(int)var1];
            this.eI[(int)var1] = null;
         } else {
            int var9 = this.f(var3, var8, var5);
            aN.d(this.eK, var9, bf(var5) + var5 * this.eM);
            this.eK = aN.i(this.eK, this.e(var6 - 1, var5));
            var7 = this.eI[var3];
            this.eI = E.b(this.eI, var3, var6 - 1);
            int var10 = this.m(var3, var4);
            this.hh = I.e(this.hh, var10, var4);
         }

         this.bH();
         return var7;
      }
   }

   boolean bE() {
      return this.hi;
   }

   void g(boolean var1) {
      this.hi = var1;
   }

   int bG() {
      return this.hg;
   }

   private void bH() {
      this.hg--;
   }

   private void bI() {
      this.hg++;
   }

   int bJ() {
      return this.bK();
   }

   int bK() {
      return 0;
   }

   private int b(long var1, int var3, int var4) {
      return var3 + 0 * (1 << var4) + this.eM * var4 * (int)var1;
   }

   int f(int var1, int var2, int var3) {
      return var2 + (bf(var3) + this.eM * var3) * var1;
   }

   int a(int var1, long var2, int var4) {
      int var5 = this.bJ();
      return this.bE() ? this.b(var2, var5, var4) : this.f(var1, var5, var4) + bf(var4);
   }

   private int g(long var1, int var3) {
      return (int)(var1 * var3);
   }

   private int m(int var1, int var2) {
      return var1 * var2;
   }

   private int n(int var1, int var2) {
      return var1 * var2;
   }

   int d(long var1, int var3) {
      int var4 = this.bJ();
      if (this.bE()) {
         int var5 = (int)var1;
         return this.eI[var5] != null ? var5 : -var5 - 1;
      } else {
         return aN.a(this.eK, var4, this.bG(), var1, bf(var3), var3 * this.eM);
      }
   }

   int bl(int var1) {
      if (this.bE()) {
         for (int var2 = 0; var2 < 1L << var1; var2++) {
            if (this.eI[var2] != null) {
               return var2;
            }
         }

         return -1;
      } else {
         return 0;
      }
   }

   int bM() {
      return this.eM;
   }

   Object[] bO() {
      return this.eI;
   }

   long[] cF() {
      return this.hh;
   }
}
