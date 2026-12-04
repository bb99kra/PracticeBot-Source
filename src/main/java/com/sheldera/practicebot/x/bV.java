package com.sheldera.practicebot.x;

public class bV<T> {
   private final int iW;
   private bT iS;
   private cx<Object> iT;
   private long[] im;
   private final long iX;

   public bV(int var1) {
      this.iW = var1;
      this.iX = (1L << var1) - 1L;
   }

   private void a(bT var1, ci<T> var2, long[] var3) {
      this.iS = var1;
      this.im = var3;
      this.a(var2);
   }

   private void a(int var1, long var2, ci<T> var4) {
      if (this.iS.bO()[var1] != null) {
         v var5 = var4.cs();
         long[] var6 = var5.ae();
         System.arraycopy(this.im, 0, var6, 0, this.im.length);
         Object var7 = this.iS.a(var1, var2, var6, var6);
         if (var7 == null) {
            throw new IllegalStateException();
         } else {
            if (var7 instanceof bT) {
               var5.i(var7);
            } else {
               var5.h(var7);
            }

            var4.w(var5);
         }
      }
   }

   private void a(long[] var1, Object var2, ci<T> var3) {
      v var4 = var3.cs();
      if (var2 instanceof bT) {
         bT var5 = (bT)var2;
         System.arraycopy(var1, 0, var4.ae(), 0, var1.length);
         var4.i(var5);
      } else {
         System.arraycopy(var1, 0, var4.ae(), 0, var1.length);
         var4.h(var2);
      }

      var3.w(var4);
   }

   private void a(ci<T> var1) {
      if (this.iS.bF()) {
         this.d(var1);
      } else if (this.iS.bE()) {
         this.b(var1);
      } else {
         this.c(var1);
      }
   }

   private void b(ci<T> var1) {
      long var2 = 0L;

      do {
         this.a((int)var2, var2, var1);
      } while (++var2 <= this.iX);
   }

   private void c(ci<T> var1) {
      int var2 = this.iS.bJ();
      int var3 = bT.bs(this.iW) + this.iW * this.iS.cP();
      int var6 = 0;
      int var7 = this.iS.bG();

      while (var6 < var7) {
         var6++;
         long var4 = bS.g(this.iS.cQ(), var2, bT.bs(this.iW));
         var2 += var3;
         this.a(var6 - 1, var4, var1);
      }
   }

   private void d(ci<T> var1) {
      if (this.iT == null) {
         this.iT = new cx<>(this.iW);
      }

      this.iT.b(this.iS.dj(), 0L, Long.MAX_VALUE);

      while (this.iT.hasNext()) {
         g var2 = this.iT.ar();
         this.a(var2.af(), var2.value(), var1);
      }
   }

   void b(bT var1, ci<T> var2, long[] var3) {
      this.a(var1, var2, var3);
   }
}
