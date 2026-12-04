package com.sheldera.practicebot.x;

final class W<T, R> {
   private S eW;
   private aP<Object> fm;
   private int fn;
   private int fo;
   private long fp;
   private long fq;
   private boolean fr;

   private W(U var1) {
      this.fs = var1;
      this.fo = 0;
   }

   void a(S var1, long var2, long var4) {
      this.eW = var1;
      boolean var6 = var1.bF();
      this.fm = null;
      this.fn = var1.bG();
      this.fo = 0;
      this.fp = var2;
      this.fq = var4;
      this.fr = false;
      if (var6 && this.fm == null) {
         this.fm = var1.a(U.a(this.fs), this.fp, this.fq);
      }

      if (U.a(this.fs) > 6) {
         this.h(var6);
      }

      this.bQ();
   }

   private void h(boolean var1) {
      long var2 = ~(-1L << U.a(this.fs));
      int var4 = Long.bitCount(this.fp | ~this.fq & var2);
      long var5 = 1L << U.a(this.fs) - var4;
      if (var1) {
         int var7 = this.eW.bD();
         int var8 = 64 - Long.numberOfLeadingZeros(var7);
         this.fr = U.a(this.fs) < 50 && var7 > (double)var5 * var8 * 2.0;
         if (!this.fr) {
            this.fm.a(this.eW.bN(), this.fp, this.fq);
         }
      } else if (this.eW.bE()) {
         this.fr = var5 < var2;
      } else {
         int var9 = 64 - Long.numberOfLeadingZeros(this.fn) + 1;
         this.fr = this.fn > (double)var5 * var9;
      }
   }

   private void n(t<T> var1) {
      U.b(this.fs).w(var1);
   }

   private void a(S var1, t<T> var2) {
      if (var2 != null) {
         U.b(this.fs).v(var2);
      }

      if (U.b(this.fs).m(U.c(this.fs), var1.bM() + 1)) {
         this.fs.b(var1);
      }
   }

   private void c(int var1, long var2) {
      t var4 = U.b(this.fs).ct();
      long[] var5 = var4.ae();
      Object var6 = this.eW.a(var1, var2, U.c(this.fs), var5, U.d(this.fs), U.e(this.fs));
      if (var6 == null) {
         U.b(this.fs).v(var4);
      } else if (var6 instanceof S) {
         this.a((S)var6, var4);
      } else {
         var4.c(var6);
         this.n(var4);
      }
   }

   private void a(long var1, Object var3, t<T> var4) {
      if (this.eW.a(var1, var3, var4, U.c(this.fs), U.d(this.fs), U.e(this.fs))) {
         this.n(var4);
      }
   }

   private void bP() {
      long var1 = this.fp;

      do {
         int var3 = this.eW.d(var1, U.a(this.fs));
         if (var3 >= 0) {
            this.c(var3, var1);
         }

         var1 = aM.a(var1, this.fp, this.fq);
      } while (var1 > this.fp && U.b(this.fs).size() < U.f(this.fs));
   }

   private void bQ() {
      if (this.eW.bF()) {
         this.bT();
      } else {
         if (this.fr) {
            this.bP();
         } else if (this.eW.bE()) {
            this.bR();
         } else {
            this.bS();
         }
      }
   }

   private void bR() {
      long var1 = this.fp;

      while (U.b(this.fs).size() < U.f(this.fs)) {
         if (this.k(var1)) {
            this.c((int)var1, var1);
         }

         if (++var1 > this.fq) {
            break;
         }
      }
   }

   private void bS() {
      int var1 = this.eW.bJ();
      int var2 = S.aw(U.a(this.fs)) + U.a(this.fs) * this.eW.bM();

      while (U.b(this.fs).size() < U.f(this.fs) && ++this.fo <= this.fn) {
         long var3 = R.g(this.eW.eK, var1, S.aw(U.a(this.fs)));
         var1 += var2;
         if (!this.k(var3)) {
            if (var3 > this.fq) {
               break;
            }
         } else {
            this.c(this.fo - 1, var3);
         }
      }
   }

   private void bT() {
      if (this.fr) {
         this.bV();
      } else {
         this.bU();
      }
   }

   private void bU() {
      while (this.fm.hasNext() && U.b(this.fs).size() < U.f(this.fs)) {
         g var1 = this.fm.ar();
         Object var2 = var1.value();
         if (var2 instanceof S) {
            S var4 = (S)var2;
            aq.a(var1.ao(), this.eW.bM(), U.c(this.fs));
            if (this.eW.a(var4.bL(), var1.af(), U.c(this.fs), U.d(this.fs), U.e(this.fs))) {
               this.a(var4, null);
            }
         } else {
            t var3 = U.b(this.fs).ct();
            System.arraycopy(var1.af(), 0, var3.ae(), 0, U.a(this.fs));
            this.a(var1.ao(), var2, var3);
         }
      }
   }

   private void bV() {
      long var1 = this.fp;

      while (U.b(this.fs).size() < U.f(this.fs)) {
         t var3 = U.b(this.fs).ct();
         Object var4 = this.eW.a(var1, var3.ae(), U.c(this.fs));
         if (var4 instanceof S) {
            S var5 = (S)var4;
            aq.a(var1, this.eW.bM(), U.c(this.fs));
            if (this.eW.a(var5.bL(), var3.ae(), U.c(this.fs), U.d(this.fs), U.e(this.fs))) {
               this.a(var5, var3);
            }
         } else if (var4 != null) {
            this.a(var1, var4, var3);
         }

         var1 = aM.a(var1, this.fp, this.fq);
         if (var1 <= this.fp) {
            break;
         }
      }
   }

   private boolean k(long var1) {
      return ((var1 | this.fp) & this.fq) == var1;
   }
}
