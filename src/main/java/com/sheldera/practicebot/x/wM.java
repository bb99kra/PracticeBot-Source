package com.sheldera.practicebot.x;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class wM<V> implements Iterator<V> {
   private long dMx;
   private long dMy;
   private long dMj = 0L;
   private V dLl = (V)null;
   private boolean dMk = true;
   private final wL<V>[] dMz;
   private static final byte dMA = 0;
   private static final byte dMB = 1;
   private static final byte dMC = 2;
   private final byte[] dMD;
   private final long[] dME;
   private int dLb = -1;

   public wM() {
      this.dMz = (wL<V>[])(new Object[64]);
      this.dMD = new byte[64];
      this.dME = new long[64];
   }

   public wM<V> a(wH<V> var1, long var2, long var4) {
      this.dLb = -1;
      this.dMk = true;
      this.dMD[0] = 0;
      wI var6 = var1.dMg;
      this.dMx = var2;
      this.dMy = var4;
      if (var6.size == 0) {
         this.dMk = false;
         return this;
      } else if (var6.size == 1) {
         this.dMk = this.b(var6.dMi, var6.dKO);
         return this;
      } else {
         wL var7 = var6.dMh;
         if (!this.u(var6.dMi, var7.dMw - 1)) {
            this.dMk = false;
            return this;
         } else {
            this.dMz[++this.dLb] = var6.dMh;
            this.dME[this.dLb] = var6.dMi;
            this.l1();
            return this;
         }
      }
   }

   private void l1() {
      while (this.dLb >= 0) {
         wL var1 = this.dMz[this.dLb];
         if (this.dMD[this.dLb] == 0) {
            this.dMD[this.dLb] = 1;
            long var2 = wx.s(this.dME[this.dLb], var1.dMw);
            if (this.u(var2, var1.dMw)) {
               if (var1.dMs != null) {
                  this.dMz[++this.dLb] = var1.dMs;
                  this.dME[this.dLb] = var1.dMu;
                  this.dMD[this.dLb] = 0;
                  continue;
               }

               if (this.b(var1.dMu, var1.dLr)) {
                  return;
               }
            }
         }

         if (this.dMD[this.dLb] == 1) {
            this.dMD[this.dLb] = 2;
            long var4 = wx.r(this.dME[this.dLb], var1.dMw);
            if (this.u(var4, var1.dMw)) {
               if (var1.dMt != null) {
                  this.dMz[++this.dLb] = var1.dMt;
                  this.dME[this.dLb] = var1.dMv;
                  this.dMD[this.dLb] = 0;
                  continue;
               }

               if (this.b(var1.dMv, var1.dLs)) {
                  this.dLb--;
                  return;
               }
            }
         }

         this.dLb--;
      }

      this.dLl = null;
      this.dMj = 0L;
      this.dMk = false;
   }

   private boolean b(long var1, V var3) {
      if (this.dMx <= var1 && var1 <= this.dMy) {
         this.dLl = (V)var3;
         this.dMj = var1;
         return true;
      } else {
         return false;
      }
   }

   private boolean u(long var1, int var3) {
      int var4 = 63 - var3;
      long var5 = -1L << var4;
      return (this.dMx & var5) > (var1 & var5) ? false : (var1 & var5) <= (this.dMy & var5);
   }

   @Override
   public boolean hasNext() {
      return this.dMk;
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

   public long ap() {
      if (!this.hasNext()) {
         throw new NoSuchElementException();
      } else {
         long var1 = this.dMj;
         this.l1();
         return var1;
      }
   }

   public wK<V> Si() {
      if (!this.hasNext()) {
         throw new NoSuchElementException();
      } else {
         wK var1 = new wK(this.dMj, this.dLl);
         this.l1();
         return var1;
      }
   }

   @Override
   public void remove() {
      throw new UnsupportedOperationException();
   }
}
