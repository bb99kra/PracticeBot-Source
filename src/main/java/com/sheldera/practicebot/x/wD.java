package com.sheldera.practicebot.x;

import java.util.Arrays;
import java.util.Iterator;
import java.util.NoSuchElementException;

public class wD<V> implements Iterator<V> {
   private final wy<V> dLA;
   private final long[] dLB;
   private long[] dKU;
   private long[] dKV;
   private long[] dLk = null;
   private V dLl = (V)null;
   private final wC<V>[] dLC;
   private static final byte dLD = 0;
   private static final byte dLE = 1;
   private static final byte dLF = 2;
   private final byte[] dLG;
   private int dLb = -1;
   private final boolean[] dLH;
   private final boolean[] dLI;

   wD(wy<V> var1, long[] var2, long[] var3) {
      this.dLA = var1;
      this.dLC = (wC<V>[])(new Object[wy.d(var1)]);
      this.dLG = new byte[wy.d(var1)];
      int var4 = wy.d(var1) + 63 >>> 6;
      this.dLB = new long[var4];
      this.dLH = new boolean[var4];
      this.dLI = new boolean[var4];
      this.l(var2, var3);
   }

   public void l(long[] var1, long[] var2) {
      this.dLb = -1;
      this.dLk = null;
      this.dKU = var1;
      this.dKV = var2;
      Arrays.fill(this.dLG, (byte)0);
      if (wy.a(this.dLA) != null) {
         this.a(wy.a(this.dLA), 0, (V)wy.b(this.dLA));
      } else if (wy.c(this.dLA) != null) {
         wC var3 = wy.c(this.dLA);
         wy.a(var3, this.dLB);
         if (this.l(this.dLB, 0, var3.dLz - 1)) {
            this.dLC[++this.dLb] = wy.c(this.dLA);
            this.l1();
         }
      }
   }

   private void l1() {
      while (this.dLb >= 0) {
         wC var1 = this.dLC[this.dLb];
         if (this.dLG[this.dLb] == 0) {
            this.dLG[this.dLb] = 1;
            wx.a(this.dLB, var1.dLz, false);
            if (this.l(this.dLB, var1.dLy, var1.dLz)) {
               if (var1.dLv == null) {
                  wy.a(var1.dLt, this.dLB);
                  this.dLC[++this.dLb] = var1.dLt;
                  this.dLG[this.dLb] = 0;
                  continue;
               }

               wy.an(var1.dLv, this.dLB);
               if (this.a(this.dLB, var1.dLz + 1, var1.dLr)) {
                  return;
               }
            }
         }

         if (this.dLG[this.dLb] == 1) {
            this.dLG[this.dLb] = 2;
            wx.a(this.dLB, var1.dLz, true);
            if (this.l(this.dLB, var1.dLy, var1.dLz)) {
               if (var1.dLw == null) {
                  wy.a(var1.dLu, this.dLB);
                  this.dLC[++this.dLb] = var1.dLu;
                  this.dLG[this.dLb] = 0;
                  continue;
               }

               wy.an(var1.dLw, this.dLB);
               if (this.a(this.dLB, var1.dLz + 1, var1.dLs)) {
                  this.dLb--;
                  return;
               }
            }
         }

         this.dLb--;
      }

      this.dLl = null;
      this.dLk = null;
   }

   private boolean a(long[] var1, int var2, V var3) {
      int var4 = var2 >>> 6;
      boolean var5 = var4 == 0 ? false : this.dLH[var4 - 1];
      boolean var6 = var4 == 0 ? false : this.dLI[var4 - 1];

      for (int var7 = var4; var7 < var1.length; var7++) {
         if (!var5 && this.dKU[var7] > var1[var7] || !var6 && var1[var7] > this.dKV[var7]) {
            return false;
         }

         if (this.dKU[var7] < var1[var7]) {
            var5 = true;
            if (var5 && var6) {
               break;
            }
         }

         if (var1[var7] < this.dKV[var7]) {
            var6 = true;
            if (var5 && var6) {
               break;
            }
         }
      }

      this.dLl = (V)var3;
      this.dLk = wy.ap(var1);
      return true;
   }

   private boolean l(long[] var1, int var2, int var3) {
      int var5 = var2 >>> 6;
      boolean var6 = var5 == 0 ? false : this.dLH[var5 - 1];
      boolean var7 = var5 == 0 ? false : this.dLI[var5 - 1];

      int var4;
      for (var4 = var5; var4 < var3 + 1 >>> 6; var4++) {
         if (!var6 && this.dKU[var4] > var1[var4] || !var7 && var1[var4] > this.dKV[var4]) {
            return false;
         }

         if (this.dKU[var4] < var1[var4]) {
            var6 = true;
            if (var6 && var7) {
               break;
            }
         }

         if (var1[var4] < this.dKV[var4]) {
            var7 = true;
            if (var6 && var7) {
               break;
            }
         }

         this.dLH[var4] = var6;
         this.dLI[var4] = var7;
      }

      if (var6 && var7) {
         while (var4 < var3 + 1 >>> 6) {
            this.dLH[var4] = var6;
            this.dLI[var4] = var7;
            var4++;
         }

         return true;
      } else {
         int var8 = var3 + 1 & 63;
         if (var8 != 0) {
            long var9 = ~(-1L >>> var8);
            if (!var6 && (this.dKU[var4] & var9) > (var1[var4] & var9)) {
               return false;
            }

            if (!var7 && (var1[var4] & var9) > (this.dKV[var4] & var9)) {
               return false;
            }
         }

         return true;
      }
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
