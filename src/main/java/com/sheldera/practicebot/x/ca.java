package com.sheldera.practicebot.x;

public class ca<T> {
   private static final long jg = -1L;
   private final int jh;
   private boolean eL;
   private boolean eT;
   private long eV;
   private bT iS;
   private int eX;
   private cv<Object> jc;
   private int fn;
   private int fx = 0;
   private int fb;
   private final long[] ji;
   private long fp;
   private long fq;
   private long[] fj;
   private long[] fk;
   private boolean fr;
   private boolean fz;
   private y fd;

   public ca(int var1, long[] var2) {
      this.jh = var1;
      this.ji = var2;
   }

   private void a(bT var1, long[] var2, long[] var3, y var4) {
      this.fj = var2;
      this.fk = var3;
      this.eV = -1L;
      this.eX = 0;
      this.fx = 0;
      this.fd = var4;
      this.iS = var1;
      this.eL = var1.bE();
      this.eT = var1.bF();
      this.fn = var1.bG();
      if (!this.eL) {
         this.eX = var1.bJ();
         this.fb = bT.bs(this.jh) + this.jh * var1.cP();
      }

      this.fr = false;
      this.fz = false;
      if (this.jh > 6) {
         this.bZ();
      }

      if (this.eT && !this.fz) {
         if (this.jc == null) {
            this.jc = new cv<>(this.jh);
         }

         this.jc.a(var1.dj(), this.fp, this.fq);
      }
   }

   private void bZ() {
      long var1 = ~(-1L << this.jh);
      int var3 = Long.bitCount(this.fp | ~this.fq & var1);
      long var4 = 1L << this.jh - var3;
      if (this.eT) {
         int var6 = this.iS.bD();
         int var7 = 64 - Long.numberOfLeadingZeros(var6);
         boolean var8 = var6 > (double)var4 * var7 * 2.0;
         if (var8 && this.jh < 50) {
            this.fz = true;
         } else {
            this.fz = false;
         }
      } else if (this.eL) {
         this.fr = var4 * 2L <= var1;
      } else {
         int var9 = 64 - Long.numberOfLeadingZeros(this.fn) + 1 + 1;
         this.fr = this.fn >= (double)(2L * var4) * var9;
      }
   }

   boolean i(t<T> var1) {
      return this.p(var1);
   }

   private boolean a(int var1, long var2, t<T> var4) {
      Object var5 = this.iS.a(var1, var2, this.ji, var4.ae(), this.fj, this.fk);
      if (var5 == null) {
         return false;
      } else if (var5 instanceof bT) {
         bT var6 = (bT)var5;
         if (this.fd != null && var6.bM() < 63 && !this.fd.a(var6.bM() + 1, this.ji)) {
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

   private boolean b(long var1, Object var3, t<T> var4) {
      if (!this.iS.a(var1, var3, var4, this.ji, this.fj, this.fk)) {
         return false;
      } else if (var3 instanceof bT) {
         bT var5 = (bT)var3;
         return this.fd == null || var5.bM() >= 63 || this.fd.a(var5.bM() + 1, this.ji);
      } else {
         return this.fd == null || this.fd.j(var4.ae());
      }
   }

   private boolean o(t<T> var1) {
      long var2 = this.eV;

      int var4;
      do {
         if (var2 == -1L) {
            var2 = this.fp;
         } else {
            var2 = cs.a(var2, this.fp, this.fq);
            if (var2 <= this.fp) {
               return false;
            }
         }

         var4 = this.iS.d(var2, this.jh);
      } while (var4 < 0 || !this.a(var4, var2, var1));

      this.eV = var2;
      return true;
   }

   private boolean p(t<T> var1) {
      if (this.eT) {
         return this.s(var1);
      } else if (this.fr) {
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
         long var2 = bS.g(this.iS.cQ(), this.eX, bT.bs(this.jh));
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

   private boolean s(t<T> var1) {
      return this.fz ? this.u(var1) : this.t(var1);
   }

   private boolean t(t<T> var1) {
      while (this.jc.hasNext()) {
         g var2 = this.jc.ar();
         System.arraycopy(var2.af(), 0, var1.ae(), 0, this.jh);
         if (this.b(var2.ao(), var2.value(), var1)) {
            this.eV = var2.an();
            return true;
         }
      }

      return false;
   }

   private boolean u(t<T> var1) {
      long var2 = this.eV;

      while (var2 == -1L || var2 < this.fq) {
         if (var2 == -1L) {
            var2 = this.fp;
         } else {
            var2 = cs.a(var2, this.fp, this.fq);
            if (var2 <= this.fp) {
               break;
            }
         }

         Object var4 = this.iS.a(var2, var1.ae(), this.ji);
         if (var4 != null) {
            this.eV = var2;
            if (this.b(var2, var4, var1)) {
               return true;
            }
         }
      }

      return false;
   }

   private boolean k(long var1) {
      return ((var1 | this.fp) & this.fq) == var1;
   }

   public bT dm() {
      return this.iS;
   }

   private void q(long[] var1, long[] var2) {
      int var3 = this.iS.bM();
      long var4 = 1L << var3;
      long var6 = -1L << var3;
      long var8 = 0L;
      long var10 = 0L;
      if (var4 >= 0L) {
         for (int var12 = 0; var12 < this.ji.length; var12++) {
            var8 <<= 1;
            var10 <<= 1;
            long var13 = (this.ji[var12] | var4) & var6;
            if (var1[var12] >= var13) {
               var8 |= 1L;
            }

            if (var2[var12] >= var13) {
               var10 |= 1L;
            }
         }
      } else {
         for (int var15 = 0; var15 < this.ji.length; var15++) {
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
            this.eX = this.iS.bJ();
            this.eV = -1L;
         } else if (this.eT) {
            if (!this.fz) {
               this.jc.d(this.fp, this.fq);
            } else {
               this.eV = -1L;
            }
         } else {
            if (this.eV + 50L < this.fp) {
               int var5 = this.iS.d(this.fp, this.jh);
               var5 = var5 >= 0 ? var5 : -(var5 + 1);
               this.eX = this.iS.f(var5, this.iS.bJ(), this.jh);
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

   void a(long[] var1, long[] var2, bT var3, y var4) {
      this.iS = var3;
      this.q(var1, var2);
      this.a(var3, var1, var2, var4);
   }

   boolean cb() {
      long var1 = -1L << this.iS.bM() + 1;

      for (int var3 = 0; var3 < this.ji.length; var3++) {
         if ((this.ji[var3] | ~var1) < this.fj[var3] || (this.ji[var3] & var1) > this.fk[var3]) {
            return false;
         }
      }

      return true;
   }
}
