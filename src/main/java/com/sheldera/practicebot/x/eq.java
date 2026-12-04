package com.sheldera.practicebot.x;

import java.util.ArrayList;
import java.util.NoSuchElementException;

public class eq<T> implements af<T> {
   private final int pI;
   private int fS;
   private es<T> pw;
   private k fT;
   private final ArrayList<v<T>> pJ = new ArrayList<>();
   private int fV = 0;
   private int db = -1;
   private final long[] pK;
   private final long[] pL;
   private final em<T> pM;
   private final z pN;

   public eq(es<T> var1) {
      this.pI = var1.bn();
      this.pK = new long[this.pI];
      this.pL = new long[this.pI];
      this.pw = var1;
      this.pN = new z();
      this.pM = new em<>(var1, this.pN);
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
      if (this.db >= this.fV) {
         throw new NoSuchElementException();
      } else {
         return this.pJ.get(this.db++);
      }
   }

   @Override
   public boolean hasNext() {
      return this.db < this.fV;
   }

   @Override
   public T next() {
      return this.ak();
   }

   @Override
   public af<T> a(int var1, k var2, long... var3) {
      this.fT = var2 == null ? this.fT : var2;
      this.fS = var1;
      this.co();
      if (var1 > 0) {
         this.l(var3, var1);
      }

      this.db = 0;
      return this;
   }

   private void t(long[] var1, long[] var2) {
      this.a(var1, this.pw.fG(), var2);
   }

   private long[] a(long[] var1, ec<T> var2, long[] var3) {
      if (var2.bL() > 0) {
         long var4 = ~(-1L << var2.bL());
         int var6 = var2.bM() + 1;
         var4 = var6 == 64 ? 0L : var4 << var6;

         for (int var7 = 0; var7 < var1.length; var7++) {
            if (((var1[var7] ^ var2.t0(var7)) & var4) != 0L) {
               return this.a(var3, var1, var2);
            }
         }
      }

      long var10 = aq.a(var1, var2.bM());
      if (!var2.fa()) {
         ec var12 = var2.i(var10, this.pI);
         if (var12 != null) {
            return this.a(var1, var12, var3);
         } else {
            int var15 = var2.m(var10, this.pI);
            if (var15 >= 0 && this.fS == 1) {
               System.arraycopy(var1, 0, var3, 0, var1.length);
               var2.i(var10, var3);
               return var3;
            } else {
               return this.a(var3, var1, var2);
            }
         }
      } else {
         et var11 = var2.t(var10);
         if (var11 == null) {
            return this.a(var3, var1, var2);
         } else if (var11.oy != null) {
            return this.a(var1, var11.oy, var3);
         } else {
            if (this.fS > 1 && this.fT.a(var1, var11.ae()) == 0.0) {
               wJ var13 = var2.fg().Sg();
               wK var8 = var13.Si();

               while (var13.hasNext() && var8.ao() == var10) {
                  var8 = var13.Si();
               }

               var11 = (et)var8.value();
               if (var11.oy != null) {
                  return this.a(var1, var11.oy, var3);
               }
            }

            long[] var14 = var11.ae();
            System.arraycopy(var14, 0, var3, 0, var14.length);
            return var3;
         }
      }
   }

   private long[] a(long[] var1, long[] var2, ec<T> var3) {
      long var4 = -1L << var3.bM() + 1;

      for (int var6 = 0; var6 < this.pI; var6++) {
         var1[var6] = var2[var6] & var4;
      }

      ee var8 = new ee(this.pI, var1);
      var8.b(var3, null);

      while (var8.ft()) {
         if (!var8.cG()) {
            t var7 = var8.fu();
            if (this.fS <= 1 || this.fT.a(var2, var7.ae()) != 0.0) {
               System.arraycopy(var7.ae(), 0, var1, 0, var2.length);
               return var1;
            }
         } else {
            var8.b(var8.fr(), null);
         }
      }

      throw new IllegalStateException();
   }

   private void l(long[] var1, int var2) {
      if (var2 == 1 && this.pw.c(var1)) {
         this.a(new t<>(var1, this.pw.d(var1)), var1);
      } else if (this.pw.size() <= var2) {
         ad var6 = this.pw.bm();

         while (var6.hasNext()) {
            t var7 = var6.bh();
            this.a(var7, var1);
         }

         this.cp();
      } else {
         long[] var3 = new long[this.pI];
         this.t(var1, var3);
         double var4 = this.fT.a(var1, var3);

         while (!this.e(var4, var2, var1)) {
            var4 *= 10.0;
         }
      }
   }

   private final boolean e(double var1, int var3, long[] var4) {
      double var5 = this.pI * var1 / 2.2517998E15F;
      byte var7 = 10;
      this.co();
      this.pN.a(var4, this.fT, var1);
      this.fT.a(var1, var4, this.pK, this.pL);
      this.pM.ah(this.pK, this.pL);

      while (this.pM.hasNext() && this.fV < var3) {
         t var8 = this.pM.bh();
         this.a(var8, var4);
      }

      this.cp();
      if (this.fV < var3) {
         return false;
      } else if (!this.pM.hasNext()) {
         return true;
      } else {
         var1 = this.pJ.get(var3 - 1).bb();
         this.pN.a(var4, this.fT, var1);
         this.fT.a(var1, var4, this.pK, this.pL);
         int var11 = 0;

         while (this.pM.hasNext()) {
            t var9 = this.pM.bh();
            this.a(var9, var4);
            if (++var11 % 10 == 0) {
               var1 = this.a(var3, var5, var1);
               this.pN.a(var4, this.fT, var1);
               this.fT.a(var1, var4, this.pK, this.pL);
            }
         }

         this.a(var3, var5, var1);
         return true;
      }
   }

   private double a(int var1, double var2, double var4) {
      this.cp();
      double var6 = this.pJ.get(var1 - 1).bb();
      if (var6 < var4 + var2) {
         var4 = var6;

         for (int var8 = var1; var8 < this.fV; var8++) {
            if (this.pJ.get(var8).bb() + var2 > var4) {
               this.fV = var8;
               break;
            }
         }
      }

      return var4;
   }

   private void a(t<T> var1, long[] var2) {
      double var3 = this.fT.a(var2, var1.ae());
      if (this.fV < this.pJ.size()) {
         this.pJ.get(this.fV).a(var1, var3);
      } else {
         v var5 = new v(var1, var3);
         this.pJ.add(var5);
      }

      this.fV++;
   }

   private void co() {
      this.fV = 0;

      for (int var1 = 0; var1 < this.pJ.size(); var1++) {
         this.pJ.get(var1).b(Double.MAX_VALUE);
      }
   }

   private void cp() {
      this.pJ.sort(v.aq);
   }
}
