package com.sheldera.practicebot.x;

public class aU<T> {
   private static final long hj = Long.MAX_VALUE;
   private static final long hk = -1L;
   private boolean eL;
   private long eV;
   private aT<T> hl;
   private aT<T> hm;
   private int eX;
   private int fn;
   private int fx = 0;
   private int fb;
   private long hn;
   private long fp;
   private long fq;
   private long ho;
   private long hp;
   private boolean fr;

   private void c(aT<T> var1, long var2) {
      this.hn = var2;
      this.eV = -1L;
      this.hl = null;
      this.eX = 0;
      this.fx = 0;
      this.hm = var1;
      this.eL = var1.bE();
      this.fn = var1.bG();
      this.eX = var1.bJ();
      if (!this.eL) {
         this.fb = aT.bf(6) + 6 * var1.bM();
      }

      this.fr = false;
      long var4 = 63L;
      int var6 = Long.bitCount(this.fp | ~this.fq & var4);
      long var7 = 1L << 6 - var6;
      if (this.eL) {
         this.fr = var7 < var4;
      } else {
         int var9 = 64 - Long.numberOfLeadingZeros(this.fn) + 1;
         this.fr = this.fn > (double)var7 * var9;
      }
   }

   boolean a(g<T> var1) {
      this.c(var1);
      return this.eV != Long.MAX_VALUE;
   }

   boolean cG() {
      return this.hl != null;
   }

   private boolean a(int var1, long var2, g<T> var4) {
      Object var5 = this.hm.bk(var1);
      if (var5 == null) {
         return false;
      } else {
         this.hn = this.hm.b(var1, var2, this.hn);
         if (var5 instanceof aT) {
            aT var6 = (aT)var5;
            long var7 = -1L << (var6.bM() + 1) * 6;
            if (((this.hn | this.ho) & this.hp & var7) != (this.hn & var7)) {
               return false;
            }

            this.hl = var6;
         } else {
            if (((this.hn | this.ho) & this.hp) != this.hn) {
               return false;
            }

            this.hl = null;
            this.hm.g(var1, var4.af());
            var4.c(var5 == aO.gG ? null : var5);
         }

         var4.e(this.hn);
         return true;
      }
   }

   private long b(g<T> var1) {
      long var2 = this.eV;

      int var4;
      do {
         if (var2 == -1L) {
            var2 = this.fp;
         } else {
            var2 = aO.a(var2, this.fp, this.fq);
            if (var2 <= this.fp) {
               return Long.MAX_VALUE;
            }
         }

         var4 = this.hm.d(var2, 6);
      } while (var4 < 0 || !this.a(var4, var2, var1));

      return var2;
   }

   private void c(g<T> var1) {
      if (this.fr) {
         this.eV = this.b(var1);
      } else if (this.eL) {
         this.d(var1);
      } else {
         this.e(var1);
      }
   }

   private void d(g<T> var1) {
      for (long var2 = this.eV == -1L ? this.fp : this.eV + 1L; var2 <= this.fq; var2++) {
         if (this.k(var2) && this.a((int)var2, var2, var1)) {
            this.eV = var2;
            return;
         }
      }

      this.eV = Long.MAX_VALUE;
   }

   private void e(g<T> var1) {
      while (++this.fx <= this.fn) {
         long var2 = aN.g(this.hm.eK, this.eX, aT.bf(6));
         this.eX = this.eX + this.fb;
         if (this.k(var2)) {
            if (this.a(this.fx - 1, var2, var1)) {
               this.eV = var2;
               return;
            }
         } else {
            if (var2 <= this.fq) {
               continue;
            }
            break;
         }
      }

      this.eV = Long.MAX_VALUE;
   }

   private boolean k(long var1) {
      return ((var1 | this.fp) & this.fq) == var1;
   }

   public aT<T> cH() {
      return this.hl;
   }

   public aT<T> cI() {
      return this.hm;
   }

   private void f(long var1, long var3) {
      int var5 = this.hm.bM();
      this.fp = aT.e(var1, var5);
      this.fq = aT.e(var3, var5);
      this.ho = var1;
      this.hp = var3;
   }

   boolean g(long var1, long var3) {
      this.f(var1, var3);
      if (this.eV >= this.fq) {
         return false;
      } else if (this.eV < this.fp) {
         this.eV = -1L;
         return true;
      } else {
         if (this.fr && !this.k(this.eV)) {
            long var5 = this.eV - 1L;

            while (!this.k(var5) && var5 > -1L) {
               var5--;
            }

            this.eV = var5;
         }

         return true;
      }
   }

   void a(long var1, long var3, long var5, aT<T> var7) {
      this.hm = var7;
      this.f(var1, var3);
      this.c(var7, var5);
   }

   boolean h(long var1, long var3) {
      long var5 = -1L << this.hm.bM() + 1;
      return (this.hn | ~var5) >= var1 && (this.hn & var5) <= var3;
   }

   public long cJ() {
      return this.hn;
   }
}
