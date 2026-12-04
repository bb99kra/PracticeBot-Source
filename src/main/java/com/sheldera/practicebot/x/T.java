package com.sheldera.practicebot.x;

public class T<T> {
   private static final long eR = Long.MAX_VALUE;
   private final int eS;
   private boolean eL;
   private boolean eT;
   private int eU;
   private long eV = -1L;
   private S eW;
   private int eX;
   private aR<Object> eY;
   private int eZ;
   private int fa = 0;
   private int fb;
   private final long[] fc;
   private y fd;
   private final long fe;

   public T(int var1, long[] var2) {
      this.eS = var1;
      this.fe = (1L << var1) - 1L;
      this.fc = var2;
   }

   private void a(S var1, y var2) {
      this.eV = -1L;
      this.fa = 0;
      this.fd = var2;
      this.eW = var1;
      this.eL = var1.bE();
      this.eT = var1.bF();
      this.eU = var1.bM();
      this.eZ = var1.bG();
      if (this.eT) {
         if (this.eY == null) {
            this.eY = new aR<>(this.eS);
         }

         this.eY.b(var1.bN(), 0L, Long.MAX_VALUE);
      } else {
         this.eX = var1.bJ();
         this.fb = S.aw(this.eS) + this.eS * this.eU;
      }
   }

   boolean i(t<T> var1) {
      this.j(var1);
      return this.eV != Long.MAX_VALUE;
   }

   private boolean a(int var1, long var2, t<T> var4) {
      long[] var5 = var4.ae();
      Object var6 = this.eW.a(var1, var2, this.fc, var5);
      if (var6 == null) {
         return false;
      } else {
         if (var6 instanceof S) {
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
      aq.a(var1, this.eU, this.fc);
      if (var4 instanceof S) {
         S var6 = (S)var4;
         this.eW.p(var3, this.fc);
         if (this.fd != null && !this.fd.a(var6.bM() + 1, this.fc)) {
            return false;
         }

         var5.i(var6);
      } else {
         long[] var10 = var5.ae();
         long var7 = -1L << this.eU;

         for (int var9 = 0; var9 < var10.length; var9++) {
            var10[var9] = this.fc[var9] & var7 | var3[var9];
         }

         if (this.fd != null && !this.fd.j(var10)) {
            return false;
         }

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
         if (++var2 > this.fe) {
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
            long var2 = R.g(this.eW.eK, this.eX, S.aw(this.eS));
            this.eX = this.eX + this.fb;
            if (!this.a(this.fa - 1, var2, var1)) {
               continue;
            }
         }

         return;
      }
   }

   private void m(t<T> var1) {
      while (this.eY.hasNext()) {
         g var2 = this.eY.ar();
         if (this.a(var2.ao(), var2.af(), var2.value(), var1)) {
            this.eV = var2.ao();
            return;
         }
      }

      this.eV = Long.MAX_VALUE;
   }

   void b(S var1, y var2) {
      this.a(var1, var2);
   }
}
