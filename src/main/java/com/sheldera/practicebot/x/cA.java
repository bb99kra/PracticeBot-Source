package com.sheldera.practicebot.x;

public class cA<T> {
   private static final long kF = Long.MAX_VALUE;
   private static final long kG = -1L;
   private boolean eL;
   private long eV;
   private cz<T> kH;
   private cz<T> kI;
   private int eX;
   private int fn;
   private int fx = 0;
   private int fb;
   private long hn;
   private final long kJ = 255L;

   private void c(cz<T> var1, long var2) {
      this.kI = var1;
      this.hn = var2;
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
            this.kH = var6;
         } else {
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
      for (long var2 = this.eV == -1L ? 0L : this.eV + 1L; var2 <= this.kJ; var2++) {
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
         if (var2 <= this.kJ) {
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

   void a(long var1, cz<T> var3) {
      this.c(var3, var1);
   }

   public long cJ() {
      return this.hn;
   }
}
