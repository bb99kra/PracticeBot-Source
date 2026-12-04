package com.sheldera.practicebot.x;

public class aV<T> {
   private static final long hq = Long.MAX_VALUE;
   private static final long hr = -1L;
   private boolean eL;
   private long eV;
   private aT<T> hl;
   private aT<T> hm;
   private int eX;
   private int fn;
   private int fx = 0;
   private int fb;
   private long hn;
   private long hs;
   private long ht;
   private long hu;
   private long hv;

   private void a(aT<T> var1, long var2, long var4, long var6) {
      this.hn = var2;
      this.hu = var4;
      this.hv = var6;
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
   }

   boolean a(g<T> var1) {
      this.c(var1);
      return this.eV != Long.MAX_VALUE;
   }

   long cK() {
      return this.eV;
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
            if (this.hn < (this.hu & var7) || (this.hn & var7) > this.hv) {
               return false;
            }

            this.hl = var6;
         } else {
            if (this.hn < this.hu || this.hn > this.hv) {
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

   private void c(g<T> var1) {
      if (this.eL) {
         this.d(var1);
      } else {
         this.e(var1);
      }
   }

   private void d(g<T> var1) {
      for (long var2 = this.eV == -1L ? this.hs : this.eV + 1L; var2 <= this.ht; var2++) {
         if (this.a((int)var2, var2, var1)) {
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
         if (var2 <= this.ht) {
            if (!this.a(this.fx - 1, var2, var1)) {
               continue;
            }

            this.eV = var2;
            return;
         }
         break;
      }

      this.eV = Long.MAX_VALUE;
   }

   public aT<T> cH() {
      return this.hl;
   }

   public aT<T> cI() {
      return this.hm;
   }

   boolean a(long var1, long var3, long var5, boolean var7) {
      int var8 = this.hm.bM();
      if (var7) {
         this.hs = 0L;
         this.ht = 63L;
      } else {
         if ((var1 ^ var5) >> var8 == 0L) {
            this.hs = aT.e(var1, var8);
         } else {
            this.hs = 0L;
         }

         if ((var3 ^ var5) >> var8 == 0L) {
            this.ht = aT.e(var3, var8);
         } else {
            this.ht = 63L;
         }
      }

      if (this.hs > this.ht) {
         throw new IllegalStateException("localMin=" + this.hs + " / " + this.ht);
      } else {
         return true;
      }
   }

   void a(long var1, long var3, long var5, aT<T> var7, boolean var8) {
      this.hm = var7;
      this.a(var1, var3, var5, var8);
      this.a(var7, var5, var1, var3);
   }

   public long cJ() {
      return this.hn;
   }
}
