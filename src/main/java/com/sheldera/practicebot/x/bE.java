package com.sheldera.practicebot.x;

public class bE<T> {
   private static final long hP = -1L;
   private final int hQ;
   private boolean eL;
   private long eV;
   private aY hF;
   private int eX;
   private int fn;
   private int fx = 0;
   private int fb;
   private final long[] hR;
   private long fp;
   private long fq;
   private long[] fj;
   private long[] fk;
   private boolean fr;
   private boolean fz;
   private y fd;

   public bE(int var1, long[] var2) {
      this.hQ = var1;
      this.hR = var2;
   }

   private void a(aY var1, long[] var2, long[] var3, y var4) {
      this.fj = var2;
      this.fk = var3;
      this.eV = -1L;
      this.eX = 0;
      this.fx = 0;
      this.fd = var4;
      this.hF = var1;
      this.eL = var1.bE();
      this.fn = var1.bG();
      if (!this.eL) {
         this.eX = var1.bJ();
         this.fb = aY.bm(this.hQ) + this.hQ * var1.cP();
      }

      this.fr = false;
      this.fz = false;
      if (this.hQ > 6) {
         this.bZ();
      }
   }

   private void bZ() {
      long var1 = ~(-1L << this.hQ);
      int var3 = Long.bitCount(this.fp | ~this.fq & var1);
      long var4 = 1L << this.hQ - var3;
      if (this.eL) {
         this.fr = var4 * 2L <= var1;
      } else {
         int var6 = 64 - Long.numberOfLeadingZeros(this.fn) + 1 + 1;
         this.fr = this.fn >= (double)(2L * var4) * var6;
      }
   }

   boolean i(t<T> var1) {
      return this.p(var1);
   }

   private boolean a(int var1, long var2, t<T> var4) {
      Object var5 = this.hF.a(var1, var2, this.hR, var4.ae(), this.fj, this.fk);
      if (var5 == null) {
         return false;
      } else if (var5 instanceof aY) {
         aY var6 = (aY)var5;
         if (this.fd != null && var6.bM() < 63 && !this.fd.a(var6.bM() + 1, this.hR)) {
            return false;
         } else {
            var4.i(var6);
            return true;
         }
      } else if (this.fd != null && !this.fd.j(var4.ae())) {
         return false;
      } else {
         var4.h(var5);
         return true;
      }
   }

   private boolean o(t<T> var1) {
      long var2 = this.eV;

      int var4;
      do {
         if (var2 == -1L) {
            var2 = this.fp;
         } else {
            var2 = bR.a(var2, this.fp, this.fq);
            if (var2 <= this.fp) {
               return false;
            }
         }

         var4 = this.hF.d(var2, this.hQ);
      } while (var4 < 0 || !this.a(var4, var2, var1));

      this.eV = var2;
      return true;
   }

   private boolean p(t<T> var1) {
      if (this.fr) {
         return this.o(var1);
      } else {
         return this.eL ? this.q(var1) : this.r(var1);
      }
   }

   private boolean q(t<T> var1) {
      long var2 = this.eV == -1L ? this.fp - 1L : this.eV;

      while (++var2 <= this.fq) {
         if (this.k(var2) && this.a((int)var2, var2, var1)) {
            this.eV = var2;
            return true;
         }
      }

      return false;
   }

   private boolean r(t<T> var1) {
      while (++this.fx <= this.fn) {
         long var2 = aX.g(this.hF.cQ(), this.eX, aY.bm(this.hQ));
         this.eX = this.eX + this.fb;
         if (this.k(var2)) {
            if (this.a(this.fx - 1, var2, var1)) {
               this.eV = var2;
               return true;
            }
         } else if (var2 > this.fq) {
            return false;
         }
      }

      return false;
   }

   private boolean k(long var1) {
      return ((var1 | this.fp) & this.fq) == var1;
   }

   public aY cU() {
      return this.hF;
   }

   private void q(long[] var1, long[] var2) {
      int var3 = this.hF.bM();
      long var4 = 1L << var3;
      long var6 = -1L << var3;
      long var8 = 0L;
      long var10 = 0L;
      if (var4 >= 0L) {
         for (int var12 = 0; var12 < this.hR.length; var12++) {
            var8 <<= 1;
            var10 <<= 1;
            long var13 = (this.hR[var12] | var4) & var6;
            if (var1[var12] >= var13) {
               var8 |= 1L;
            }

            if (var2[var12] >= var13) {
               var10 |= 1L;
            }
         }
      } else {
         for (int var15 = 0; var15 < this.hR.length; var15++) {
            var8 <<= 1;
            var10 <<= 1;
            if (var1[var15] < 0L) {
               var10 |= 1L;
            }

            if (var2[var15] < 0L) {
               var8 |= 1L;
            }
         }
      }

      this.fp = var8;
      this.fq = var10;
   }

   boolean r(long[] var1, long[] var2) {
      this.q(var1, var2);
      if (this.eV >= this.fq) {
         return false;
      } else if (this.eV < this.fp) {
         if (this.eL) {
            this.eX = this.hF.bJ();
            this.eV = -1L;
         } else {
            if (this.eV + 50L < this.fp) {
               int var5 = this.hF.d(this.fp, this.hQ);
               var5 = var5 >= 0 ? var5 : -(var5 + 1);
               this.eX = this.hF.f(var5, this.hF.bJ(), this.hQ);
               this.fx = var5;
            }

            this.eV = -1L;
         }

         return true;
      } else {
         if ((this.fr || this.fz) && !this.k(this.eV)) {
            long var3 = this.eV - 1L;

            while (!this.k(var3) && var3 > -1L) {
               var3--;
            }

            this.eV = var3;
         }

         return true;
      }
   }

   void a(long[] var1, long[] var2, aY var3, y var4) {
      this.hF = var3;
      this.q(var1, var2);
      this.a(var3, var1, var2, var4);
   }

   boolean cb() {
      long var1 = -1L << this.hF.bM() + 1;

      for (int var3 = 0; var3 < this.hR.length; var3++) {
         if ((this.hR[var3] | ~var1) < this.fj[var3] || (this.hR[var3] & var1) > this.fk[var3]) {
            return false;
         }
      }

      return true;
   }
}
