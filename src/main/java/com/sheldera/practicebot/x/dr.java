package com.sheldera.practicebot.x;

import java.util.List;

public class dr {
   public byte kP;
   public byte kQ;
   private int eJ = 0;
   private byte hB = 0;
   private byte hC = 0;
   private dZ mC;
   private static int eP = 0;
   private static int eQ = 0;
   public static int kS = 0;
   public static int kT = 0;

   dr() {
   }

   static dr es() {
      return new dr();
   }

   private void a(int var1, int var2, int var3, dT<?> var4) {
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

      this.mC = this.b(var4);
   }

   public static dr b(int var0, int var1, int var2, dT<?> var3) {
      dr var4 = var3.de().get();
      var4.a(var1, var2, var0, var3);
      return var4;
   }

   private void a(dT<?> var1) {
      this.eJ = 0;
      this.et().eP();
      var1.eH().e(this.mC);
      this.mC = null;
      var1.de().p(this);
   }

   Object a(long[] var1, Object var2, dT<?> var3, long[] var4) {
      ar.a(var1, this.bM(), var4);
      Object var5 = this.a(var4, var1, var2, var3);
      if (var5 == null) {
         var3.cw();
      }

      return var5;
   }

   Object a(long[] var1, boolean var2, dr var3, dU var4, dT<?> var5, long[] var6) {
      ar.a(var1, this.bM(), var6);
      if (var2) {
         ds var8 = this.ad(var6, var1);
         return var8 != null ? var8.ag() : null;
      } else {
         Object var7 = this.b(var6, var1, var4, var5);
         if (var7 != null && !(var7 instanceof dr)) {
            var5.cx();
            if (this.bG() == 1) {
               this.a(var1, var3, var5);
            }
         }

         return var7;
      }
   }

   private long ax(int var1) {
      return -1L << var1 + 1;
   }

   public dr a(long[] var1, Object var2, long[] var3, Object var4, int var5, dT<?> var6) {
      int var7 = this.bM() - var5;
      int var8 = var5 - 1;
      dr var9 = b(var1.length, var7, var8, var6);
      long[] var10 = dq.m1(var1.length);
      ar.a(var1, var8, var10);
      long[] var11 = dq.m1(var3.length);
      ar.a(var3, var8, var11);
      if (dq.aa(var10, var11)) {
         var9.a(0, var10, var1, var2, var6);
         var9.a(1, var11, var3, var4, var6);
      } else {
         var9.a(0, var11, var3, var4, var6);
         var9.a(1, var10, var1, var2, var6);
      }

      return var9;
   }

   private static int b(long[] var0, long[] var1, long var2) {
      long var4 = 0L;

      for (int var6 = 0; var6 < var0.length; var6++) {
         var4 |= var0[var6] ^ var1[var6];
      }

      return 64 - Long.numberOfLeadingZeros(var4 & var2);
   }

   private void a(long[] var1, dr var2, dT<?> var3) {
      if (var2 != null && this.bG() <= 2) {
         ds var4 = this.mC.eQ();
         long[] var5 = dq.m1(var1.length);
         ar.a(var1, var2.bM(), var5);
         if (var4.ag() instanceof dr) {
            long[] var6 = var4.af();
            dr var7 = (dr)var4.ag();
            int var8 = this.bL() + 1 + var7.bL();
            var7.az(var8);
            var2.g(var5, var6, var7);
         } else {
            var2.g(var5, var4.af(), var4.ag());
         }

         this.a(var3);
      }
   }

   private void a(int var1, long[] var2, long[] var3, Object var4, dT<?> var5) {
      if (var4 instanceof dr) {
         dr var6 = (dr)var4;
         int var7 = this.cP() - var6.cP() - 1;
         var6.az(var7);
      }

      this.a(var2, var3, var4, var5);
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

   <T> boolean a(ds var1, t<T> var2, long[] var3, long[] var4) {
      Object var5 = var1.ag();
      if (var5 instanceof dr) {
         dr var6 = (dr)var5;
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

   public void bI() {
      this.eJ++;
   }

   int bL() {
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

   private dZ b(dT<?> var1) {
      return this.a(null, true, null, var1);
   }

   public final ds a(long[] var1, dT<?> var2) {
      dZ var3 = this.et();
      if (var3.el()) {
         ds var6 = var3.a(var1, null, -1, this);
         if (var6.af() == null && var6.ag() instanceof dZ) {
            dZ var5 = (dZ)var6.ag();
            this.mC = dZ.a(this, null, var3, var5, var2);
            var6.c(null);
         }

         return var6;
      } else {
         Object var4 = var3;

         while (var4 instanceof dZ && !((dZ)var4).el()) {
            var4 = ((dZ)var4).a(var1, this);
         }

         return (ds)var4;
      }
   }

   public ds a(long[] var1, long[] var2, dU var3, dT<?> var4) {
      dZ var5 = this.et();
      if (var5.el()) {
         return var5.b(var1, var2, this, var3);
      } else {
         ds var6 = var5.a(var1, var2, this, var3);
         if (var5.ee() == 0) {
            this.mC = var5.eR();
            var4.eH().e(var5);
         }

         return var6;
      }
   }

   public ds y(long[] var1) {
      dZ var2 = this.et();

      while (var2 != null && !var2.el()) {
         var2 = var2.ab(var1);
      }

      return var2 == null ? null : var2.ac(var1);
   }

   public dZ a(dZ var1, boolean var2, dZ var3, dT<?> var4) {
      return dZ.b(this, var1, var2, var3, var4);
   }

   public dZ et() {
      return this.mC;
   }

   public void a(dZ var1) {
      this.mC = var1;
   }

   public String u() {
      K var1 = new K();
      if (this.mC != null) {
         this.mC.a(var1, "");
      }

      return var1.toString();
   }

   public dV eu() {
      return new dV().b(this.et());
   }

   public dt ev() {
      dt var1 = new dt();
      if (this.mC != null) {
         this.mC.a(var1);
      }

      return var1;
   }

   public int dH() {
      return this.kP;
   }

   public int dI() {
      return this.kQ;
   }

   Object a(long[] var1, long[] var2, Object var3, dT<?> var4) {
      ds var5 = this.a(var1, var4);
      if (var5.af() == null) {
         var5.a(var1, var2, var3);
         return null;
      } else {
         return this.a(var5, var2, var3, var4);
      }
   }

   private Object a(ds var1, long[] var2, Object var3, dT<?> var4) {
      Object var5 = var1.ag();
      if (var5 instanceof dr) {
         dr var6 = (dr)var5;
         if (var6.bL() > 0) {
            long var7 = this.ax(var6.bM());
            return this.a(var1, var2, var3, var7, var4);
         } else {
            return var5;
         }
      } else if (this.bM() > 0) {
         return this.a(var1, var2, var3, -1L, var4);
      } else {
         var1.a(var1.ae(), var2, var3);
         return var5;
      }
   }

   private Object a(ds var1, long[] var2, Object var3, long var4, dT<?> var6) {
      if (var4 == 0L) {
         return var1.ag();
      } else {
         long[] var7 = var1.af();
         Object var8 = var1.ag();
         int var9 = b(var2, var7, var4);
         if (var9 == 0) {
            if (!(var8 instanceof dr)) {
               var1.a(var1.ae(), var2, var3);
            }

            return var8;
         } else {
            dr var10 = this.a(var2, var3, var7, var8, var9, var6);
            var1.a(var1.ae(), var6.dg().m(var7), var10);
            return null;
         }
      }
   }

   private void g(long[] var1, long[] var2, Object var3) {
      ds var4 = this.y(var1);
      var4.a(var1, var2, var3);
   }

   private Object b(long[] var1, long[] var2, dU var3, dT<?> var4) {
      ds var5 = this.a(var1, var2, var3, var4);
      return var5 == null ? null : var5.ag();
   }

   public du a(ds var1, long[] var2, dU var3) {
      if (this.a(var1, var2)) {
         if (var1.ag() instanceof dr) {
            return du.mE;
         } else {
            if (var3 != null) {
               int var4 = b(var2, var3.mg, -1L);
               if (var4 <= this.bM()) {
                  var1.a(var1.ae(), var3.mg, var1.ag());
                  return du.mE;
               }

               var3.mh = var4;
            }

            return du.mD;
         }
      } else {
         return du.mF;
      }
   }

   private ds ad(long[] var1, long[] var2) {
      ds var3 = this.y(var1);
      if (var3 == null) {
         return null;
      } else {
         return var2 != null && !this.a(var3, var2) ? null : var3;
      }
   }

   private boolean a(ds var1, long[] var2) {
      if (var1.ag() instanceof dr) {
         dr var3 = (dr)var1.ag();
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

   void a(D var1, List<ds> var2) {
      dV var3 = this.eu();

      while (var3.dX()) {
         var2.add(var3.eI());
      }

      dt var4 = this.ev();
      var1.dG = var1.dG + var4.kU;
      var1.dI = var1.dI + var4.kV;
      var1.dH = var1.dH + var4.kX;
   }
}
