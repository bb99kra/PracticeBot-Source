package com.sheldera.practicebot.x;

import java.util.NoSuchElementException;

public class bH<T> implements af<T> {
   private final bR<T> hY;
   private final y hZ = new bI(this);
   private final aZ<T> ia;
   private final t<T> ib;
   w1<bJ> ic;
   w1<v<T>> ie;
   double limit = Double.POSITIVE_INFINITY;
   private k ig;
   private v<T> ih;
   private v<T> ii;
   private boolean fI = false;
   private int ij;
   private long[] gn;
   private double ik;

   bH(bR<T> var1, int var2, long[] var3, k var4) {
      this.ig = var4;
      this.hY = var1;
      int var5 = var1.bn();
      this.ic = w1.a((var0, var1x) -> var0.ar < var1x.ar, () -> new bJ(-1.0, null, new long[var5]));
      this.ie = w1.a((var0, var1x) -> var0.bb() < var1x.bb(), () -> new v<>(new long[var5], null, -1.0));
      this.ia = new aZ<>(var5, new long[var5]);
      this.ih = new v<>(new long[var5], null, 0.0);
      this.ii = new v<>(new long[var5], null, 0.0);
      this.ib = new t<>(new long[var5], null);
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
      aY var4 = this.hY.dd();
      if (var1 > 0 && var4 != null) {
         this.ic.clear();
         this.ie.clear();
         this.ic.n(this.a(0.0, var4, new long[this.hY.bn()]));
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

         bJ var2 = this.ic.V();
         this.ic.T();
         aY var3 = var2.hF;
         double var4 = var2.ar;
         if (!(var4 > this.limit) || this.ie.size() < this.ij) {
            this.ia.b(var3, this.hZ);
            this.ia.t(var2.im);

            while (this.ia.i(this.ib)) {
               if (this.ib.ba()) {
                  aY var6 = (aY)this.ib.az();
                  double var7 = this.n(this.ia.cR(), var6.bM() + 1);
                  if (var7 <= this.limit) {
                     this.ic.n(this.a(var7, var6, this.ia.cR()));
                  }
               } else {
                  double var12 = this.ig.a(this.gn, this.ib.ae());
                  if (var12 <= this.limit) {
                     this.ie.n(this.b(this.ib.ae(), this.ib.ag(), var12));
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

   private bJ a(double var1, aY var3, long[] var4) {
      bJ var5 = this.ic.X();
      var5.hF = var3;
      System.arraycopy(var4, 0, var5.im, 0, var5.im.length);
      var5.ar = var1;
      return var5;
   }
}
