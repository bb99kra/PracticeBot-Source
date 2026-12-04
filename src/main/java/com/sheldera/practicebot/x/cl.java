package com.sheldera.practicebot.x;

import java.util.Arrays;
import java.util.NoSuchElementException;

public class cl<T> implements af<T> {
   private final int jM;
   private int fS;
   private cs<T> jn;
   private k fT;
   private int db = -1;
   private final long[] jN;
   private final long[] jO;
   private final bW<T, v<T>> jP;
   private final z jQ;
   private final cm<T> jR;
   private final bU<T> jS;
   private final long[] jT;

   public cl(cs<T> var1) {
      this.jM = var1.bn();
      this.jN = new long[this.jM];
      this.jO = new long[this.jM];
      this.jn = var1;
      this.jQ = new z();
      this.jR = new cm(this, this.jM);
      this.jP = new bW<>(this.jM, this.jR);
      this.jT = new long[this.jM];
      this.jS = new bU<>(this.jM, this.jT);
   }

   @Override
   public long[] ai() {
      return this.cn().ae();
   }

   @Override
   public T ak() {
      return this.cn().ag();
   }

   public v<T> cm() {
      return new v<>(this.cn());
   }

   public v<T> cn() {
      if (this.db >= this.jR.size()) {
         throw new NoSuchElementException();
      } else {
         return this.jR.bb(this.db++);
      }
   }

   @Override
   public boolean hasNext() {
      return this.db < this.jR.size();
   }

   @Override
   public T next() {
      return this.ak();
   }

   @Override
   public af<T> a(int var1, k var2, long... var3) {
      this.fT = var2 == null ? this.fT : var2;
      this.fS = var1;
      if (var1 > 0) {
         this.jR.e(var1, var3);
         this.l(var3, var1);
      } else {
         this.jR.clear();
      }

      this.db = 0;
      return this;
   }

   private double a(long[] var1, bT var2) {
      Object var3 = var2.a(var1, true, null, null, null, this.jn);
      if (var3 == null) {
         return this.b(var1, var2);
      } else if (var3 instanceof bT) {
         return this.a(var1, (bT)var3);
      } else {
         return this.fS == 1 ? 0.0 : this.b(var1, var2);
      }
   }

   private double b(long[] var1, bT var2) {
      if (var2.bM() <= 52) {
         return this.c(var1, var2);
      } else {
         long var3 = -1L << var2.bM() + 1;

         for (int var5 = 0; var5 < this.jM; var5++) {
            this.jT[var5] = var1[var5] & var3;
         }

         t var8 = new t(this.jT, null);
         this.jS.b(var2, null);

         while (this.jS.i(var8)) {
            if (!var8.ba()) {
               if (this.fS <= 1 || !Arrays.equals(var1, var8.ae())) {
                  double var6 = this.fT.a(var1, this.jT);
                  return var6 > 0.0 ? var6 : this.c(var1, var2);
               }
            } else {
               this.jS.b((bT)var8.az(), null);
            }
         }

         throw new IllegalStateException();
      }
   }

   private double c(long[] var1, bT var2) {
      long[] var3 = new long[this.jM];
      long[] var4 = new long[this.jM];
      long var5 = -1L << var2.bM() + 1;
      long var7 = ~var5;

      for (int var9 = 0; var9 < this.jM; var9++) {
         var3[var9] = var1[var9] & var5;
         var4[var9] = var1[var9] & var5 | var7;
      }

      double var11 = this.fT.a(var3, var4);
      return !(var11 <= 0.0) && !Double.isNaN(var11) ? var11 * 0.5 : 1.0;
   }

   private void l(long[] var1, int var2) {
      if (var2 == 1 && this.jn.c(var1)) {
         v var7 = this.jR.cr();
         var7.a(var1, this.jn.d(var1), 0.0);
         this.jQ.a(var1, this.fT, Double.MAX_VALUE);
         this.jR.w(var7);
      } else if (this.jn.size() <= var2) {
         ad var6 = this.jn.bm();

         while (var6.hasNext()) {
            t var4 = var6.bh();
            v var5 = this.jR.cr();
            var5.a(var4, this.fT.a(var1, var4.ae()));
            this.jQ.a(var1, this.fT, Double.MAX_VALUE);
            this.jR.w(var5);
         }
      } else {
         double var3 = this.a(var1, this.jn.du());

         while (!this.d(var3, var2, var1)) {
            var3 *= 10.0;
         }
      }
   }

   private final boolean d(double var1, int var3, long[] var4) {
      cm.a(this.jR, var1);
      this.jQ.a(var4, this.fT, var1);
      this.fT.a(var1, var4, this.jN, this.jO);
      this.jP.a(this.jn.du(), this.jN, this.jO, Integer.MAX_VALUE);
      return this.jR.size() >= var3;
   }
}
