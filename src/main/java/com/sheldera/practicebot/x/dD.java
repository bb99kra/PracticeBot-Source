package com.sheldera.practicebot.x;

import java.util.NoSuchElementException;

public class dD<T> implements af<T> {
   private final dT<T> mZ;
   private final y na = new dE(this);
   private final dv<T> nb;
   private final t<T> nc;
   w1<dF> ic = w1.a((var0, var1x) -> var0.ar < var1x.ar, () -> new dF(null));
   w1<v<T>> ie;
   double limit = Double.POSITIVE_INFINITY;
   private k ig;
   private v<T> ih;
   private v<T> ii;
   private boolean fI = false;
   private int ij;
   private long[] gn;
   private double ik;

   dD(dT<T> var1, int var2, long[] var3, k var4) {
      this.ig = var4;
      this.mZ = var1;
      this.ie = w1.a((var0, var1x) -> var0.bb() < var1x.bb(), () -> new v<>(new long[var1.bn()], null, 0.0));
      this.nb = new dv<>();
      this.ih = new v<>(new long[var1.bn()], null, 0.0);
      this.ii = new v<>(new long[var1.bn()], null, 0.0);
      this.nc = new t<>(new long[var1.bn()], null);
      this.a(var2, var4, var3);
   }

   @Override
   public af<T> a(int var1, k var2, long... var3) {
      this.gn = var3;
      this.ig = var2 == null ? this.ig : var2;
      this.ik = Double.MAX_VALUE;
      this.ij = var1;
      this.limit = Double.POSITIVE_INFINITY;
      this.fI = false;
      dr var4 = this.mZ.eG();
      if (var1 > 0 && var4 != null) {
         this.ic.clear();
         this.ie.clear();
         this.ic.n(this.a(0.0, var4));
         this.cg();
         return this;
      } else {
         this.fI = true;
         return this;
      }
   }

   @Override
   public long[] ai() {
      return (long[])this.cn().ae().clone();
   }

   @Override
   public T ak() {
      return this.cn().ag();
   }

   public v<T> cm() {
      return new v<>(this.cn());
   }

   public v<T> cn() {
      if (!this.hasNext()) {
         throw new NoSuchElementException();
      } else {
         v var1 = this.ii;
         this.cg();
         return var1;
      }
   }

   @Override
   public boolean hasNext() {
      return !this.fI;
   }

   @Override
   public T next() {
      return this.ak();
   }

   public double cZ() {
      return this.ik;
   }

   private void cg() {
      while (this.ij > 0 && (!this.ic.isEmpty() || !this.ie.isEmpty())) {
         boolean var1 = !this.ie.isEmpty();
         if (var1 && !this.ic.isEmpty()) {
            var1 = this.ie.V().bb() <= this.ic.V().ar;
         }

         if (var1) {
            v var10 = this.ie.V();
            this.ie.T();
            this.ij--;
            v var11 = this.ih;
            this.ih = this.ii;
            this.ii = var11;
            this.ii.a(var10.ae(), (T)var10.ag(), var10.bb());
            this.ik = var10.bb();
            return;
         }

         dF var2 = this.ic.V();
         this.ic.T();
         dr var3 = var2.mR;
         double var4 = var2.ar;
         if (!(var4 > this.limit) || this.ie.size() < this.ij) {
            this.nb.a(var3, this.na);

            while (this.nb.i(this.nc)) {
               if (this.nc.ba()) {
                  dr var6 = (dr)this.nc.az();
                  double var7 = this.n(this.nc.ae(), var6.bM() + 1);
                  if (var7 <= this.limit) {
                     this.ic.n(this.a(var7, var6));
                  }
               } else {
                  double var12 = this.ig.a(this.gn, this.nc.ae());
                  if (var12 <= this.limit) {
                     this.ie.n(this.b(this.nc.ae(), this.nc.ag(), var12));
                     if (this.ie.size() >= this.ij) {
                        if (this.ie.size() > this.ij) {
                           this.ie.Z();
                        }

                        double var8 = this.ie.aA().bb();
                        this.limit = Math.min(this.limit, var8);
                     }
                  }
               }
            }
         }
      }

      this.fI = true;
      this.ik = Double.MAX_VALUE;
   }

   private double n(long[] var1, int var2) {
      long var3 = -1L << var2;
      long var5 = ~var3;
      long[] var7 = new long[var1.length];

      for (int var8 = 0; var8 < var7.length; var8++) {
         long var9 = var1[var8] & var3;
         long var11 = var1[var8] | var5;
         var7[var8] = var9 > this.gn[var8] ? var9 : Math.min(var11, this.gn[var8]);
      }

      return this.ig.a(this.gn, var7);
   }

   private v<T> b(long[] var1, T var2, double var3) {
      v var5 = this.ie.X();
      var5.a(var1, var2, var3);
      return var5;
   }

   private dF a(double var1, dr var3) {
      dF var4 = this.ic.X();
      var4.mR = var3;
      var4.ar = var1;
      return var4;
   }
}
