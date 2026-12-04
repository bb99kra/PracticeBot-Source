package com.sheldera.practicebot.x;

final class bC<T, R> {
   private aY hF;
   private int fn;
   private int fo;
   private long fp;
   private long fq;
   private boolean fr;

   private bC(bA var1) {
      this.hM = var1;
      this.fo = 0;
   }

   void a(aY var1, long var2, long var4) {
      this.hF = var1;
      this.fn = var1.bG();
      this.fo = 0;
      this.fp = var2;
      this.fq = var4;
      this.fr = false;
      if (bA.a(this.hM) > 6) {
         this.bZ();
      }

      this.bQ();
   }

   private void bZ() {
      long var1 = ~(-1L << bA.a(this.hM));
      int var3 = Long.bitCount(this.fp | ~this.fq & var1);
      long var4 = 1L << bA.a(this.hM) - var3;
      if (this.hF.bE()) {
         this.fr = var4 < var1;
      } else {
         int var6 = 64 - Long.numberOfLeadingZeros(this.fn) + 1;
         this.fr = this.fn > (double)var4 * var6;
      }
   }

   private void n(t<T> var1) {
      bA.b(this.hM).w(var1);
   }

   private void a(aY var1, t<T> var2) {
      if (var2 != null) {
         bA.b(this.hM).v(var2);
      }

      if (bA.b(this.hM).m(bA.c(this.hM), var1.bM() + 1)) {
         bA.a(this.hM, var1);
      }
   }

   private void c(int var1, long var2) {
      t var4 = bA.b(this.hM).ct();
      long[] var5 = var4.ae();
      Object var6 = this.hF.a(var1, var2, bA.c(this.hM), var5, bA.d(this.hM), bA.e(this.hM));
      if (var6 == null) {
         bA.b(this.hM).v(var4);
      } else if (var6 instanceof aY) {
         this.a((aY)var6, var4);
      } else {
         var4.c(var6);
         this.n(var4);
      }
   }

   private void bP() {
      long var1 = this.fp;

      do {
         int var3 = this.hF.d(var1, bA.a(this.hM));
         if (var3 >= 0) {
            this.c(var3, var1);
         }

         var1 = bR.a(var1, this.fp, this.fq);
      } while (var1 > this.fp && bA.b(this.hM).size() < bA.f(this.hM));
   }

   private void bQ() {
      if (this.fr) {
         this.bP();
      } else if (this.hF.bE()) {
         this.bR();
      } else {
         this.bS();
      }
   }

   private void bR() {
      long var1 = this.fp;

      while (bA.b(this.hM).size() < bA.f(this.hM)) {
         if (this.k(var1)) {
            this.c((int)var1, var1);
         }

         if (++var1 > this.fq) {
            break;
         }
      }
   }

   private void bS() {
      int var1 = this.hF.bJ();
      int var2 = aY.bm(bA.a(this.hM)) + bA.a(this.hM) * this.hF.cP();

      while (bA.b(this.hM).size() < bA.f(this.hM) && ++this.fo <= this.fn) {
         long var3 = aX.g(this.hF.cQ(), var1, aY.bm(bA.a(this.hM)));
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

   private boolean k(long var1) {
      return ((var1 | this.fp) & this.fq) == var1;
   }
}
