package com.sheldera.practicebot.x;

public class aZ<T> {
   private static final long hD = Long.MAX_VALUE;
   private final int hE;
   private boolean eL;
   private long eV = -1L;
   private aY hF;
   private int eX;
   private int eZ;
   private int fa = 0;
   private int fb;
   private final long[] hG;
   private y fd;
   private final long hH;

   public aZ(int var1, long[] var2) {
      this.hE = var1;
      this.hH = (1L << var1) - 1L;
      this.hG = var2;
   }

   private void a(aY var1, y var2) {
      this.eV = -1L;
      this.fa = 0;
      this.fd = var2;
      this.hF = var1;
      this.eL = var1.bE();
      this.eZ = var1.bG();
      this.eX = var1.bJ();
      this.fb = aY.bm(this.hE) + this.hE * var1.cP();
   }

   boolean i(t<T> var1) {
      this.j(var1);
      return this.eV != Long.MAX_VALUE;
   }

   private boolean a(int var1, long var2, t<T> var4) {
      long[] var5 = var4.ae();
      Object var6 = this.hF.a(var1, var2, this.hG, var5);
      if (var6 == null) {
         return false;
      } else {
         if (var6 instanceof aY) {
            var4.i(var6);
         } else {
            if (this.fd != null && !this.fd.j(var5)) {
               return false;
            }

            var4.h(var6);
         }

         this.eV = var2;
         return true;
      }
   }

   private boolean a(long var1, long[] var3, Object var4, t<T> var5) {
      if (var4 instanceof aY) {
         aY var6 = (aY)var4;
         if (this.fd != null && !this.fd.a(var6.cP() + 1, var3)) {
            return false;
         }

         System.arraycopy(var3, 0, this.hG, 0, var3.length);
         var5.i(var6);
      } else {
         if (this.fd != null && !this.fd.j(var3)) {
            return false;
         }

         System.arraycopy(var3, 0, var5.ae(), 0, var3.length);
         var5.h(var4);
      }

      return true;
   }

   private void j(t<T> var1) {
      if (this.eL) {
         this.k(var1);
      } else {
         this.l(var1);
      }
   }

   private void k(t<T> var1) {
      long var2 = this.eV;

      do {
         if (++var2 > this.hH) {
            this.eV = Long.MAX_VALUE;
            break;
         }
      } while (!this.a((int)var2, var2, var1));
   }

   private void l(t<T> var1) {
      while (true) {
         if (++this.fa > this.eZ) {
            this.eV = Long.MAX_VALUE;
         } else {
            long var2 = aX.g(this.hF.cQ(), this.eX, aY.bm(this.hE));
            this.eX = this.eX + this.fb;
            if (!this.a(this.fa - 1, var2, var1)) {
               continue;
            }
         }

         return;
      }
   }

   void b(aY var1, y var2) {
      this.a(var1, var2);
   }

   long[] cR() {
      return this.hG;
   }

   void t(long[] var1) {
      System.arraycopy(var1, 0, this.hG, 0, this.hG.length);
   }
}
