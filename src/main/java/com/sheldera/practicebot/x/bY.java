package com.sheldera.practicebot.x;

final class bY<T, R> {
   private bT iS;
   private cv<Object> jc;
   private int fn;
   private int fo;
   private long fp;
   private long fq;
   private boolean fr;

   private bY(bW var1) {
      this.jd = var1;
      this.fo = 0;
   }

   void a(bT var1, long var2, long var4) {
      this.iS = var1;
      boolean var6 = var1.bF();
      this.fn = var1.bG();
      this.fo = 0;
      this.fp = var2;
      this.fq = var4;
      this.fr = false;
      if (var6) {
         if (this.jc == null) {
            this.jc = var1.c(bW.a(this.jd), this.fp, this.fq);
         } else {
            this.jc.a(var1.dj(), this.fp, this.fq);
         }
      }

      if (bW.a(this.jd) > 6) {
         this.h(var6);
      }

      this.bQ();
   }

   private void h(boolean var1) {
      long var2 = ~(-1L << bW.a(this.jd));
      int var4 = Long.bitCount(this.fp | ~this.fq & var2);
      long var5 = 1L << bW.a(this.jd) - var4;
      if (var1) {
         int var7 = this.iS.bD();
         int var8 = 64 - Long.numberOfLeadingZeros(var7);
         this.fr = bW.a(this.jd) < 50 && var7 > (double)var5 * var8 * 2.0;
         if (!this.fr) {
            this.jc.a(this.iS.dj(), this.fp, this.fq);
         }
      } else if (this.iS.bE()) {
         this.fr = var5 < var2;
      } else {
         int var9 = 64 - Long.numberOfLeadingZeros(this.fn) + 1;
         this.fr = this.fn > (double)var5 * var9;
      }
   }

   private void n(t<T> var1) {
      bW.b(this.jd).w(var1);
   }

   private void a(bT var1, t<T> var2) {
      if (var2 != null) {
         bW.b(this.jd).v(var2);
      }

      if (bW.b(this.jd).m(bW.c(this.jd), var1.bM() + 1)) {
         bW.a(this.jd, var1);
      }
   }

   private void c(int var1, long var2) {
      t var4 = bW.b(this.jd).ct();
      long[] var5 = var4.ae();
      Object var6 = this.iS.a(var1, var2, bW.c(this.jd), var5, bW.d(this.jd), bW.e(this.jd));
      if (var6 == null) {
         bW.b(this.jd).v(var4);
      } else if (var6 instanceof bT) {
         this.a((bT)var6, var4);
      } else {
         var4.c(var6);
         this.n(var4);
      }
   }

   private void a(long var1, Object var3, t<T> var4) {
      if (this.iS.a(var1, var3, var4, bW.c(this.jd), bW.d(this.jd), bW.e(this.jd))) {
         this.n(var4);
      }
   }

   private void bP() {
      long var1 = this.fp;

      do {
         int var3 = this.iS.d(var1, bW.a(this.jd));
         if (var3 >= 0) {
            this.c(var3, var1);
         }

         var1 = cs.a(var1, this.fp, this.fq);
      } while (var1 > this.fp && bW.b(this.jd).size() < bW.f(this.jd));
   }

   private void bQ() {
      if (this.iS.bF()) {
         this.bT();
      } else {
         if (this.fr) {
            this.bP();
         } else if (this.iS.bE()) {
            this.bR();
         } else {
            this.bS();
         }
      }
   }

   private void bR() {
      long var1 = this.fp;

      while (bW.b(this.jd).size() < bW.f(this.jd)) {
         if (this.k(var1)) {
            this.c((int)var1, var1);
         }

         if (++var1 > this.fq) {
            break;
         }
      }
   }

   private void bS() {
      int var1 = this.iS.bJ();
      int var2 = bT.bs(bW.a(this.jd)) + bW.a(this.jd) * this.iS.cP();

      while (bW.b(this.jd).size() < bW.f(this.jd) && ++this.fo <= this.fn) {
         long var3 = bS.g(this.iS.cQ(), var1, bT.bs(bW.a(this.jd)));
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
      while (this.jc.hasNext() && bW.b(this.jd).size() < bW.f(this.jd)) {
         g var1 = this.jc.ar();
         Object var2 = var1.value();
         if (var2 instanceof bT) {
            bT var4 = (bT)var2;
            if (this.iS.a(var4.bL(), var1.af(), bW.c(this.jd), bW.d(this.jd), bW.e(this.jd))) {
               this.a(var4, null);
            }
         } else {
            t var3 = bW.b(this.jd).ct();
            System.arraycopy(var1.af(), 0, var3.ae(), 0, bW.a(this.jd));
            this.a(var1.ao(), var2, var3);
         }
      }
   }

   private void bV() {
      long var1 = this.fp;

      while (bW.b(this.jd).size() < bW.f(this.jd)) {
         t var3 = bW.b(this.jd).ct();
         Object var4 = this.iS.a(var1, var3.ae(), bW.c(this.jd));
         if (var4 instanceof bT) {
            bT var5 = (bT)var4;
            if (this.iS.a(var5.bL(), var3.ae(), bW.c(this.jd), bW.d(this.jd), bW.e(this.jd))) {
               this.a(var5, var3);
            }
         } else if (var4 != null) {
            this.a(var1, var4, var3);
         }

         var1 = cs.a(var1, this.fp, this.fq);
         if (var1 <= this.fp) {
            break;
         }
      }
   }

   private boolean k(long var1) {
      return ((var1 | this.fp) & this.fq) == var1;
   }
}
