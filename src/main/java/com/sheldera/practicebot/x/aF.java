package com.sheldera.practicebot.x;

import java.util.Arrays;
import java.util.NoSuchElementException;

public class aF<T> implements af<T> {
   private final int ga;
   private int fS;
   private aM<T> fF;
   private k fT;
   private int db = -1;
   private final long[] gb;
   private final long[] gc;
   private final U<T, v<T>> gd;
   private final z ge;
   private final aG<T> gf;
   private final T<T> gg;
   private final long[] gh;

   public aF(aM<T> var1) {
      this.ga = var1.bn();
      this.gb = new long[this.ga];
      this.gc = new long[this.ga];
      this.fF = var1;
      this.ge = new z();
      this.gf = new aG(this, this.ga);
      this.gd = new U<>(this.ga, this.gf);
      this.gh = new long[this.ga];
      this.gg = new T<>(this.ga, this.gh);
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
      if (this.db >= this.gf.size()) {
         throw new NoSuchElementException();
      } else {
         return this.gf.bb(this.db++);
      }
   }

   @Override
   public boolean hasNext() {
      return this.db < this.gf.size();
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
         this.gf.e(var1, var3);
         this.l(var3, var1);
      } else {
         this.gf.clear();
      }

      this.db = 0;
      return this;
   }

   private double b(long[] var1, S var2) {
      Object var3 = var2.a(var1, true, null, null, null, this.fF);
      if (var3 == null) {
         return this.c(var1, var2);
      } else if (var3 instanceof S) {
         return this.b(var1, (S)var3);
      } else {
         return this.fS == 1 ? 0.0 : this.c(var1, var2);
      }
   }

   private double c(long[] var1, S var2) {
      if (var2.bM() <= 52) {
         return this.d(var1, var2);
      } else {
         long var3 = -1L << var2.bM() + 1;

         for (int var5 = 0; var5 < this.ga; var5++) {
            this.gh[var5] = var1[var5] & var3;
         }

         t var8 = new t(this.gh, null);
         this.gg.b(var2, null);

         while (this.gg.i(var8)) {
            if (!var8.ba()) {
               if (this.fS <= 1 || !Arrays.equals(var1, var8.ae())) {
                  double var6 = this.fT.a(var1, this.gh);
                  return var6 > 0.0 ? var6 : this.d(var1, var2);
               }
            } else {
               this.gg.b((S)var8.az(), null);
            }
         }

         throw new IllegalStateException();
      }
   }

   private double d(long[] var1, S var2) {
      long[] var3 = new long[this.ga];
      long[] var4 = new long[this.ga];
      long var5 = -1L << var2.bM() + 1;
      long var7 = ~var5;

      for (int var9 = 0; var9 < this.ga; var9++) {
         var3[var9] = var1[var9] & var5;
         var4[var9] = var1[var9] & var5 | var7;
      }

      double var11 = this.fT.a(var3, var4);
      return !(var11 <= 0.0) && !Double.isNaN(var11) ? var11 * 0.5 : 1.0;
   }

   private void l(long[] var1, int var2) {
      if (var2 == 1 && this.fF.c(var1)) {
         v var7 = this.gf.cr();
         var7.a(var1, this.fF.d(var1), 0.0);
         this.ge.a(var1, this.fT, Double.MAX_VALUE);
         this.gf.w(var7);
      } else if (this.fF.size() <= var2) {
         ad var6 = this.fF.bm();

         while (var6.hasNext()) {
            t var4 = var6.bh();
            v var5 = this.gf.cr();
            var5.a(var4, this.fT.a(var1, var4.ae()));
            this.ge.a(var1, this.fT, Double.MAX_VALUE);
            this.gf.w(var5);
         }
      } else {
         double var3 = this.b(var1, this.fF.cv());

         while (!this.b(var3, var2, var1)) {
            var3 *= 10.0;
         }
      }
   }

   private final boolean b(double var1, int var3, long[] var4) {
      aG.a(this.gf, var1);
      this.ge.a(var4, this.fT, var1);
      this.fT.a(var1, var4, this.gb, this.gc);
      this.gd.a(this.fF.cv(), this.gb, this.gc, Integer.MAX_VALUE);
      return this.gf.size() >= var3;
   }
}
