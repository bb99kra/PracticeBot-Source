package com.sheldera.practicebot.x;

import java.util.List;
import java.util.function.BiFunction;

public class cF {
   private byte kP;
   private byte kQ;
   private int eJ = 0;
   private byte hB = 0;
   private byte hC = 0;
   private dn kR;
   private static int eP = 0;
   private static int eQ = 0;
   public static int kS = 0;
   public static int kT = 0;

   cF() {
   }

   private void a(int var1, int var2, int var3, dh<?> var4) {
      this.hC = (byte)(var1 + 1);
      this.hB = (byte)(var2 + 1);
      this.eJ = 0;
      switch (var3) {
         case 1:
            this.kP = 2;
            this.kQ = 3;
            break;
         case 2:
            this.kP = 4;
            this.kQ = 3;
            break;
         case 3:
            this.kP = 8;
            this.kQ = 3;
            break;
         case 4:
            this.kP = 16;
            this.kQ = 3;
            break;
         case 5:
            this.kP = 16;
            this.kQ = 5;
            break;
         case 6:
            this.kP = 16;
            this.kQ = 7;
            break;
         case 7:
            this.kP = 16;
            this.kQ = 11;
            break;
         case 8:
            this.kP = 16;
            this.kQ = 21;
            break;
         case 9:
            this.kP = 32;
            this.kQ = 21;
            break;
         case 10:
            this.kP = 32;
            this.kQ = 36;
            break;
         case 11:
            this.kP = 32;
            this.kQ = 71;
            break;
         case 12:
            this.kP = 64;
            this.kQ = 71;
            break;
         default:
            this.kP = 100;
            this.kQ = 100;
      }

      this.kR = this.d(var4);
   }

   public static cF b(int var0, int var1, int var2, dh<?> var3) {
      cF var4 = var3.de().get();
      var4.a(var1, var2, var0, var3);
      return var4;
   }

   private void a(dh<?> var1) {
      this.eJ = 0;
      this.dE().ek();
      var1.dU().f(this.kR);
      this.kR = null;
      var1.de().p(this);
   }

   Object a(long[] var1, Object var2, dh<?> var3) {
      long var4 = aq.a(var1, this.bM());
      Object var6 = this.b(var4, var1, var2, var3);
      if (var6 == null) {
         var3.cw();
      }

      return var6;
   }

   Object a(long[] var1, boolean var2, cF var3, di var4, dh<?> var5) {
      long var6 = aq.a(var1, this.bM());
      if (var2) {
         cG var9 = this.h(var6, var1);
         return var9 != null ? var9.ag() : null;
      } else {
         Object var8 = this.b(var6, var1, var4, var5);
         if (var8 != null && !(var8 instanceof cF)) {
            var5.cx();
            if (this.bG() == 1) {
               this.a(var1, var3, var5);
            }
         }

         return var8;
      }
   }

   private long ax(int var1) {
      return -1L << var1 + 1;
   }

   public cF a(long[] var1, Object var2, long[] var3, Object var4, int var5, dh<?> var6) {
      int var7 = this.bM() - var5;
      int var8 = var5 - 1;
      cF var9 = b(var1.length, var7, var8, var6);
      long var10 = aq.a(var1, var8);
      long var12 = aq.a(var3, var8);
      cG var14 = var9.a(var10, var1, var2, var6);
      cG var15 = var9.a(var12, var3, var4, var6);
      if (var10 < var12) {
         var9.kR.a(var14, var15);
      } else {
         var9.kR.a(var15, var14);
      }

      var9.eJ = 2;
      return var9;
   }

   private cG a(long var1, long[] var3, Object var4, dh<?> var5) {
      if (var4 instanceof cF) {
         cF var6 = (cF)var4;
         int var7 = this.cP() - var6.cP() - 1;
         var6.az(var7);
      }

      cG var8 = var5.dU().eb();
      var8.b(var1, var3, var4);
      return var8;
   }

   private static int b(long[] var0, long[] var1, long var2) {
      long var4 = 0L;

      for (int var6 = 0; var6 < var0.length; var6++) {
         var4 |= var0[var6] ^ var1[var6];
      }

      return 64 - Long.numberOfLeadingZeros(var4 & var2);
   }

   public static int w(long[] var0, long[] var1) {
      long var2 = 0L;

      for (int var4 = 0; var4 < var0.length; var4++) {
         var2 |= var0[var4] ^ var1[var4];
      }

      return 64 - Long.numberOfLeadingZeros(var2);
   }

   private void a(long[] var1, cF var2, dh<?> var3) {
      if (var2 != null && this.bG() <= 2) {
         cG var4 = this.kR.em();
         long var5 = aq.a(var1, var2.bM());
         if (var4.ag() instanceof cF) {
            long[] var7 = var4.af();
            cF var8 = (cF)var4.ag();
            int var9 = this.bL() + 1 + var8.bL();
            var8.az(var9);
            var2.f(var5, var7, var8);
         } else {
            var2.f(var5, var4.af(), var4.ag());
         }

         this.a(var3);
      }
   }

   private boolean a(int var1, long[] var2, long[] var3, long[] var4) {
      if (var1 == 0) {
         return true;
      } else {
         long var5 = bn(this.cP() - var1);

         for (int var7 = 0; var7 < var2.length; var7++) {
            long var8 = var2[var7] & var5;
            if (var8 > var4[var7] || var8 < (var3[var7] & var5)) {
               return false;
            }
         }

         return true;
      }
   }

   private static long bn(int var0) {
      return var0 == 64 ? 0L : -1L << var0;
   }

   <T> boolean a(cG var1, t<T> var2, long[] var3, long[] var4) {
      Object var5 = var1.ag();
      if (var5 instanceof cF) {
         cF var6 = (cF)var5;
         if (!this.a(var6.bL(), var1.af(), var3, var4)) {
            return false;
         } else {
            var2.h(var1.af());
            var2.i(var6);
            return true;
         }
      } else if (N.d(var1.af(), var3, var4)) {
         var2.h(var1.af());
         var2.h(var5);
         return true;
      } else {
         return false;
      }
   }

   public int bG() {
      return this.eJ;
   }

   public void bH() {
      this.eJ--;
   }

   public void b(dh<?> var1) {
      this.eJ--;
      var1.cx();
   }

   public void bI() {
      this.eJ++;
   }

   public static void c(dh<?> var0) {
      var0.cw();
   }

   public int bL() {
      return this.cO() - 1;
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

   int cP() {
      return this.hB;
   }

   private dn d(dh<?> var1) {
      return this.a(null, true, null, var1);
   }

   public final cG a(long var1, dh<?> var3) {
      dn var4 = this.dE();
      if (var4.el()) {
         cG var7 = var4.a(var1, null, -1, this);
         if (var7.af() == null && var7.ag() instanceof dn) {
            dn var6 = (dn)var7.ag();
            this.kR = dn.a(this, null, var4, var6, var3);
            var7.c(null);
         }

         return var7;
      } else {
         Object var5 = var4;

         while (var5 instanceof dn && !((dn)var5).el()) {
            var5 = ((dn)var5).a(var1, this);
         }

         return (cG)var5;
      }
   }

   public final void a(dn var1) {
      this.kR = var1;
   }

   public cG a(long var1, long[] var3, di var4, dh<?> var5) {
      dn var6 = this.dE();
      if (var6.el()) {
         return var6.b(var1, var3, this, var4);
      } else {
         cG var7 = var6.a(var1, var3, this, var4);
         if (var6.ee() == 0) {
            this.kR = var6.en();
            this.kR.g(null);
            var5.dU().f(var6);
         }

         return var7;
      }
   }

   public <T> Object a(long var1, long[] var3, dh<?> var4, boolean var5, BiFunction<long[], ? super T, ? extends T> var6) {
      dn var7 = this.dE();

      int var8;
      for (var8 = -1; !var7.el(); var7 = var7.eo()[var8]) {
         var8 = var7.q(var1);
      }

      Object var9 = var7.a(var1, var3, var8, this, var5, var6);
      dn var10 = this.dE();
      if (!var10.el() && var10.ee() == 0) {
         this.kR = var10.en();
         this.kR.g(null);
         var4.dU().f(var10);
      }

      return var9;
   }

   public cG m(long var1) {
      dn var3 = this.dE();

      while (var3 != null && !var3.el()) {
         var3 = var3.o(var1);
      }

      return var3 == null ? null : var3.p(var1);
   }

   public dn a(dn var1, boolean var2, dn var3, dh<?> var4) {
      return dn.b(this, var1, var2, var3, var4);
   }

   public dn dE() {
      return this.kR;
   }

   public void b(dn var1) {
      this.kR = var1;
   }

   public String u() {
      K var1 = new K();
      if (this.kR != null) {
         this.kR.a(var1, "");
      }

      return var1.toString();
   }

   public dj dF() {
      return new dj().c(this.dE());
   }

   public cH dG() {
      cH var1 = new cH();
      if (this.kR != null) {
         this.kR.a(var1);
      }

      return var1;
   }

   public int dH() {
      return this.kP;
   }

   public int dI() {
      return this.kQ;
   }

   Object b(long var1, long[] var3, Object var4, dh<?> var5) {
      cG var6 = this.a(var1, var5);
      if (var6.af() == null) {
         var6.b(var1, var3, var4);
         return null;
      } else {
         return this.a(var6, var3, var4, var5);
      }
   }

   private Object a(cG var1, long[] var2, Object var3, dh<?> var4) {
      Object var5 = var1.ag();
      if (var5 instanceof cF) {
         cF var6 = (cF)var5;
         if (var6.bL() > 0) {
            long var7 = this.ax(var6.bM());
            return this.a(var1, var2, var3, var7, var4);
         } else {
            return var5;
         }
      } else if (this.bM() > 0) {
         return this.a(var1, var2, var3, -1L, var4);
      } else {
         var1.b(var1.an(), var2, var3);
         return var5;
      }
   }

   private Object a(cG var1, long[] var2, Object var3, long var4, dh<?> var6) {
      if (var4 == 0L) {
         return var1.ag();
      } else {
         long[] var7 = var1.af();
         Object var8 = var1.ag();
         int var9 = b(var2, var7, var4);
         if (var9 == 0) {
            if (!(var8 instanceof cF)) {
               var1.b(var1.an(), var2, var3);
            }

            return var8;
         } else {
            cF var10 = this.a(var2, var3, var7, var8, var9, var6);
            var1.b(var1.an(), var6.dg().m(var7), var10);
            return null;
         }
      }
   }

   private void f(long var1, long[] var3, Object var4) {
      cG var5 = this.m(var1);
      var5.b(var1, var3, var4);
   }

   Object a(long var1, long[] var3, cF var4, dh<?> var5) {
      Object var6 = this.b(var1, var3, (di)null, var5);
      if (var6 != null && !(var6 instanceof cF)) {
         var5.cx();
         if (this.bG() == 1) {
            this.a(var3, var4, var5);
         }
      }

      return var6;
   }

   <T> Object a(long var1, long[] var3, cF var4, dh<?> var5, boolean var6, BiFunction<long[], ? super T, ? extends T> var7) {
      Object var8 = this.a(var1, var3, var5, var6, var7);
      if (this.bG() == 1) {
         this.a(var3, var4, var5);
      }

      return var8;
   }

   private Object b(long var1, long[] var3, di var4, dh<?> var5) {
      cG var6 = this.a(var1, var3, var4, var5);
      return var6 == null ? null : var6.ag();
   }

   public cI a(cG var1, long[] var2, di var3) {
      if (this.a(var1, var2)) {
         if (var1.ag() instanceof cF) {
            return cI.lb;
         } else {
            if (var3 != null) {
               int var4 = b(var2, var3.mg, -1L);
               if (var4 <= this.bM()) {
                  var1.b(var1.an(), var3.mg, var1.ag());
                  return cI.lb;
               }

               var3.mh = var4;
            }

            return cI.la;
         }
      } else {
         return cI.lc;
      }
   }

   cG h(long var1, long[] var3) {
      cG var4 = this.m(var1);
      if (var4 == null) {
         return null;
      } else {
         return var3 != null && !this.a(var4, var3) ? null : var4;
      }
   }

   public boolean a(cG var1, long[] var2) {
      if (var1.ag() instanceof cF) {
         cF var3 = (cF)var1.ag();
         if (var3.bL() > 0) {
            long var4 = this.ax(var3.bM());
            return c(var1.af(), var2, var4);
         } else {
            return true;
         }
      } else {
         return x(var1.af(), var2);
      }
   }

   private static boolean c(long[] var0, long[] var1, long var2) {
      for (int var4 = 0; var4 < var1.length; var4++) {
         if (((var0[var4] ^ var1[var4]) & var2) != 0L) {
            return false;
         }
      }

      return true;
   }

   private static boolean x(long[] var0, long[] var1) {
      for (int var2 = 0; var2 < var1.length; var2++) {
         if ((var0[var2] ^ var1[var2]) != 0L) {
            return false;
         }
      }

      return true;
   }

   void a(D var1, List<cG> var2) {
      dj var3 = this.dF();

      while (var3.dX()) {
         var2.add(var3.dY());
      }

      cH var4 = this.dG();
      var1.dG = var1.dG + var4.kU;
      var1.dI = var1.dI + var4.kV;
      var1.dH = var1.dH + var4.kX;
   }
}
