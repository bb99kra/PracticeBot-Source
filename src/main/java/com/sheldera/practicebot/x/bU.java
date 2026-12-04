package com.sheldera.practicebot.x;

public class bU<T> {
   private static final long iQ = Long.MAX_VALUE;
   private final int iR;
   private boolean eL;
   private boolean eT;
   private long eV = -1L;
   private bT iS;
   private int eX;
   private cx<Object> iT;
   private int eZ;
   private int fa = 0;
   private int fb;
   private final long[] iU;
   private y fd;
   private final long iV;

   public bU(int var1, long[] var2) {
      this.iR = var1;
      this.iV = (1L << var1) - 1L;
      this.iU = var2;
   }

   private void a(bT var1, y var2) {
      this.eV = -1L;
      this.fa = 0;
      this.fd = var2;
      this.iS = var1;
      this.eL = var1.bE();
      this.eT = var1.bF();
      this.eZ = var1.bG();
      if (this.eT) {
         if (this.iT == null) {
            this.iT = new cx<>(this.iR);
         }

         this.iT.b(var1.dj(), 0L, Long.MAX_VALUE);
      } else {
         this.eX = var1.bJ();
         this.fb = bT.bs(this.iR) + this.iR * var1.cP();
      }
   }

   boolean i(t<T> var1) {
      this.j(var1);
      return this.eV != Long.MAX_VALUE;
   }

   private boolean a(int var1, long var2, t<T> var4) {
      long[] var5 = var4.ae();
      Object var6 = this.iS.a(var1, var2, this.iU, var5);
      if (var6 == null) {
         return false;
      } else {
         if (var6 instanceof bT) {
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
      if (var4 instanceof bT) {
         bT var6 = (bT)var4;
         if (this.fd != null && !this.fd.a(var6.cP() + 1, var3)) {
            return false;
         }

         System.arraycopy(var3, 0, this.iU, 0, var3.length);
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
      if (this.eT) {
         this.m(var1);
      } else {
         if (this.eL) {
            this.k(var1);
         } else {
            this.l(var1);
         }
      }
   }

   private void k(t<T> var1) {
      long var2 = this.eV;

      do {
         if (++var2 > this.iV) {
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
            long var2 = bS.g(this.iS.cQ(), this.eX, bT.bs(this.iR));
            this.eX = this.eX + this.fb;
            if (!this.a(this.fa - 1, var2, var1)) {
               continue;
            }
         }

         return;
      }
   }

   private void m(t<T> var1) {
      while (this.iT.hasNext()) {
         g var2 = this.iT.ar();
         if (this.a(var2.ao(), var2.af(), var2.value(), var1)) {
            this.eV = var2.ao();
            return;
         }
      }

      this.eV = Long.MAX_VALUE;
   }

   void b(bT var1, y var2) {
      this.a(var1, var2);
   }
}
