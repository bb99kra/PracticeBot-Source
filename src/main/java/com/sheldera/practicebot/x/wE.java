package com.sheldera.practicebot.x;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class wE<V> implements Iterator<V> {
   private final long[] dLJ;
   private final long[] dLK;
   private final long[] dLL;
   private final int dLM;
   private final int dLN;
   private final int dLO;
   private final int dLP;
   private V dLl = (V)null;
   private long[] dLk = null;
   private final wC<V>[] dLQ;
   private static final byte dLR = 0;
   private static final byte dLS = 1;
   private static final byte dLT = 2;
   private final byte[] dLU;
   private int dLb = -1;

   public wE(wy<V> var1, long[] var2, long[] var3, int var4, int var5) {
      this.dLQ = (wC<V>[])(new Object[var4 * var5]);
      this.dLU = new byte[var4 * var5];
      this.dLJ = new long[var4];
      this.dLK = var2;
      this.dLL = var3;
      this.dLM = var4;
      this.dLN = 1 + 65537 / var4;
      this.dLO = var5;
      this.dLP = 64 - var5;
      if (wy.a(var1) != null) {
         this.h(wy.a(var1), 0, this.dLJ);
         this.n(this.dLJ, (V)wy.b(var1));
      } else if (wy.c(var1) != null) {
         wC var6 = wy.c(var1);
         this.b(var6, this.dLJ);
         if (var6.dLz <= 0 || this.v(this.dLJ, var6.dLz - 1)) {
            this.dLQ[++this.dLb] = wy.c(var1);
            this.l1();
         }
      }
   }

   private void l1() {
      while (this.dLb >= 0) {
         wC var1 = this.dLQ[this.dLb];
         if (this.dLU[this.dLb] == 0) {
            this.dLU[this.dLb] = 1;
            this.u(this.dLJ, var1.dLz);
            if (this.v(this.dLJ, var1.dLz)) {
               if (var1.dLv == null) {
                  this.b(var1.dLt, this.dLJ);
                  this.dLQ[++this.dLb] = var1.dLt;
                  this.dLU[this.dLb] = 0;
                  continue;
               }

               this.h(var1.dLv, var1.dLz + 1, this.dLJ);
               if (this.n(this.dLJ, var1.dLr)) {
                  return;
               }
            }
         }

         if (this.dLU[this.dLb] == 1) {
            this.dLU[this.dLb] = 2;
            this.t(this.dLJ, var1.dLz);
            if (this.v(this.dLJ, var1.dLz)) {
               if (var1.dLw == null) {
                  this.b(var1.dLu, this.dLJ);
                  this.dLQ[++this.dLb] = var1.dLu;
                  this.dLU[this.dLb] = 0;
                  continue;
               }

               this.h(var1.dLw, var1.dLz + 1, this.dLJ);
               if (this.n(this.dLJ, var1.dLs)) {
                  this.dLb--;
                  return;
               }
            }
         }

         this.dLb--;
      }

      this.dLk = null;
      this.dLl = null;
   }

   private void t(long[] var1, int var2) {
      int var3 = var2 % this.dLM;
      long var4 = Long.MIN_VALUE >>> var2 / this.dLM + this.dLP;
      var1[var3] |= var4;
   }

   private void u(long[] var1, int var2) {
      int var3 = var2 % this.dLM;
      long var4 = Long.MIN_VALUE >>> var2 / this.dLM + this.dLP;
      var1[var3] &= ~var4;
   }

   private boolean n(long[] var1, V var2) {
      for (int var3 = 0; var3 < this.dLM; var3++) {
         if (this.dLK[var3] > var1[var3] || var1[var3] > this.dLL[var3]) {
            return false;
         }
      }

      this.dLk = wy.ap(var1);
      this.dLl = (V)var2;
      return true;
   }

   private boolean v(long[] var1, int var2) {
      int var3 = (var2 + 1) / this.dLM;
      int var4 = this.dLO - var3;
      long var5 = -1L << var4;
      long var7 = ~var5;
      int var9 = var2 + 1 - this.dLM * var3;
      if (var9 == 0) {
         for (int var14 = 0; var14 < this.dLM; var14++) {
            if (this.dLK[var14] > (var1[var14] | var7) || (var1[var14] & var5) > this.dLL[var14]) {
               return false;
            }
         }

         return true;
      } else {
         for (int var10 = var9; var10 < this.dLM; var10++) {
            if (this.dLK[var10] > (var1[var10] | var7) || (var1[var10] & var5) > this.dLL[var10]) {
               return false;
            }
         }

         var7 >>>= 1;
         var5 = ~var7;

         for (int var13 = 0; var13 < var9; var13++) {
            if (this.dLK[var13] > (var1[var13] | var7) || (var1[var13] & var5) > this.dLL[var13]) {
               return false;
            }
         }

         return true;
      }
   }

   private <T> void b(wC<T> var1, long[] var2) {
      if (var1.dLx != null) {
         this.a(var1.dLx, var1.dLy, var1.dLz, var2);
      }
   }

   private void h(long[] var1, int var2, long[] var3) {
      int var4 = this.dLM * this.dLO;
      this.a(var1, var2, var4, var3);
   }

   private void a(long[] var1, int var2, long var3, long[] var5) {
      long var6 = Long.MIN_VALUE >>> (var2 & 63);
      int var8 = var2 % this.dLM;
      long var9 = Long.MIN_VALUE >>> this.dN(var2) + this.dLP;
      int var11 = 0;

      for (int var12 = var2; var12 < var3; var12++) {
         if ((var1[var11] & var6) == 0L) {
            var5[var8] &= ~var9;
         } else {
            var5[var8] |= var9;
         }

         if (++var8 >= this.dLM) {
            var8 = 0;
            var9 >>>= 1;
         }

         var6 >>>= 1;
         if (var6 == 0L) {
            var11++;
            var6 = Long.MIN_VALUE;
         }
      }
   }

   private int dN(int var1) {
      return var1 * this.dLN >>> 16;
   }

   @Override
   public boolean hasNext() {
      return this.dLk != null;
   }

   @Override
   public V next() {
      if (!this.hasNext()) {
         throw new NoSuchElementException();
      } else {
         Object var1 = this.dLl;
         this.l1();
         return (V)var1;
      }
   }

   public long[] ai() {
      if (!this.hasNext()) {
         throw new NoSuchElementException();
      } else {
         long[] var1 = this.dLk;
         this.l1();
         return var1;
      }
   }

   public wA<V> Se() {
      if (!this.hasNext()) {
         throw new NoSuchElementException();
      } else {
         wA var1 = new wA(this.dLk, this.dLl);
         this.l1();
         return var1;
      }
   }

   @Override
   public void remove() {
      throw new UnsupportedOperationException();
   }
}
