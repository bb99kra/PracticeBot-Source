package com.sheldera.practicebot.x;

public class cC<T> {
   private static final long kM = Long.MAX_VALUE;
   private static final long kN = -1L;
   private boolean eL;
   private long eV;
   private cz<T> kH;
   private cz<T> kI;
   private int eX;
   private int fn;
   private int fx = 0;
   private int fb;
   private long hn;
   private long hs;
   private long ht;
   private long hu;
   private long hv;

   private void a(cz<T> var1, long var2, long var4, long var6) {
      this.hn = var2;
      this.hu = var4;
      this.hv = var6;
      this.eV = -1L;
      this.kH = null;
      this.eX = 0;
      this.fx = 0;
      this.kI = var1;
      this.eL = var1.bE();
      this.fn = var1.bG();
      this.eX = var1.bJ();
      if (!this.eL) {
         this.fb = cz.bw(8) + 8 * var1.bM();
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
      return this.kH != null;
   }

   private boolean a(int var1, long var2, g<T> var4) {
      Object var5 = this.kI.bk(var1);
      if (var5 == null) {
         return false;
      } else {
         this.hn = this.kI.b(var1, var2, this.hn);
         if (var5 instanceof cz) {
            cz var6 = (cz)var5;
            long var7 = -1L << (var6.bM() + 1) * 8;
            if (this.hn < (this.hu & var7) || (this.hn & var7) > this.hv) {
               return false;
            }

            this.kH = var6;
         } else {
            if (this.hn < this.hu || this.hn > this.hv) {
               return false;
            }

            this.kH = null;
            this.kI.g(var1, var4.af());
            var4.c(var5 == cu.kl ? null : var5);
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
         long var2 = ct.g(this.kI.eK, this.eX, cz.bw(8));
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

   public cz<T> dB() {
      return this.kH;
   }

   public cz<T> dC() {
      return this.kI;
   }

   boolean a(long var1, long var3, long var5, boolean var7) {
      int var8 = this.kI.bM();
      if (var7) {
         this.hs = 0L;
         this.ht = 255L;
      } else {
         if ((var1 ^ var5) >> var8 == 0L) {
            this.hs = cz.e(var1, var8);
         } else {
            this.hs = 0L;
         }

         if ((var3 ^ var5) >> var8 == 0L) {
            this.ht = cz.e(var3, var8);
         } else {
            this.ht = 255L;
         }
      }

      if (this.hs > this.ht) {
         throw new IllegalStateException("localMin=" + this.hs + " / " + this.ht);
      } else {
         return true;
      }
   }

   void a(long var1, long var3, long var5, cz<T> var7, boolean var8) {
      this.kI = var7;
      this.a(var1, var3, var5, var8);
      this.a(var7, var5, var1, var3);
   }

   public long cJ() {
      return this.hn;
   }
}
