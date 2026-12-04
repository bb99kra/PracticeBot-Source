package com.sheldera.practicebot.x;

import java.util.Arrays;
import java.util.Iterator;
import java.util.NoSuchElementException;

public final class wF<V> implements Iterator<V> {
   private final wy<V> dLV;
   private final long[] dLW;
   private long[] dKU;
   private long[] dKV;
   private long[] dLk = null;
   private V dLl = (V)null;
   private final wC<V>[] dLX;
   private static final byte dLY = 0;
   private static final byte dLZ = 1;
   private static final byte dMa = 2;
   private final byte[] dMb;
   private int dLb = -1;
   private final long[] dMc;
   private final long[] dMd;
   private final long dMe;

   public wF(wy<V> var1, long[] var2, long[] var3, int var4) {
      this.dLV = var1;
      this.dLX = E.a(wC.class, wy.d(var1));
      this.dMb = new byte[wy.d(var1)];
      int var5 = wy.d(var1) + 63 >>> 6;
      this.dLW = new long[var5];
      this.dMc = new long[var5];
      this.dMd = new long[var5];
      this.dMe = ~(-1L << var4);
      this.l(var2, var3);
   }

   public void l(long[] var1, long[] var2) {
      this.dLb = -1;
      this.dLk = null;
      this.dKU = var1;
      this.dKV = var2;
      Arrays.fill(this.dMb, (byte)0);
      if (wy.a(this.dLV) != null) {
         this.a(wy.a(this.dLV), 0, (V)wy.b(this.dLV));
      } else if (wy.c(this.dLV) != null) {
         wC var3 = wy.c(this.dLV);
         wy.a(var3, this.dLW);
         if (this.l(this.dLW, 0, var3.dLz - 1)) {
            this.dLX[++this.dLb] = wy.c(this.dLV);
            this.l1();
         }
      }
   }

   private void l1() {
      while (this.dLb >= 0) {
         wC var1 = this.dLX[this.dLb];
         if (this.dMb[this.dLb] == 0) {
            this.dMb[this.dLb] = 1;
            if (this.r(this.dLW, var1.dLz)) {
               if (var1.dLv != null) {
                  wy.an(var1.dLv, this.dLW);
                  if (this.a(this.dLW, var1.dLz + 1, var1.dLr)) {
                     return;
                  }
               } else {
                  wy.a(var1.dLt, this.dLW);
                  if (this.l(this.dLW, var1.dLt.dLy, var1.dLt.dLz - 1)) {
                     this.dLX[++this.dLb] = var1.dLt;
                     this.dMb[this.dLb] = 0;
                     continue;
                  }
               }
            }
         }

         if (this.dMb[this.dLb] == 1) {
            this.dMb[this.dLb] = 2;
            if (this.s(this.dLW, var1.dLz)) {
               if (var1.dLw != null) {
                  wy.an(var1.dLw, this.dLW);
                  if (this.a(this.dLW, var1.dLz + 1, var1.dLs)) {
                     this.dLb--;
                     return;
                  }
               } else {
                  wy.a(var1.dLu, this.dLW);
                  if (this.l(this.dLW, var1.dLu.dLy, var1.dLu.dLz - 1)) {
                     this.dLX[++this.dLb] = var1.dLu;
                     this.dMb[this.dLb] = 0;
                     continue;
                  }
               }
            }
         }

         this.dLb--;
      }

      this.dLl = null;
      this.dLk = null;
   }

   private boolean a(long[] var1, int var2, V var3) {
      if (var2 >= var1.length * 64) {
         return true;
      } else {
         int var4 = var2 >>> 6;
         long var5 = var4 == 0 ? 0L : this.dMc[var4 - 1];
         long var7 = var4 == 0 ? 0L : this.dMd[var4 - 1];

         for (int var9 = var4; var9 < var1.length; var9++) {
            long var10 = var1[var9] ^ this.dKU[var9];
            long var12 = var1[var9] ^ this.dKV[var9];
            var5 |= var10 & ~this.dKU[var9];
            var7 |= var12 & this.dKV[var9];
            if ((var5 | var10) != var5 || (var7 | var12) != var7) {
               return false;
            }

            if ((var5 & this.dMe) == this.dMe && (var7 & this.dMe) == this.dMe) {
               break;
            }
         }

         this.dLl = (V)var3;
         this.dLk = wy.ap(var1);
         return true;
      }
   }

   private boolean l(long[] var1, int var2, int var3) {
      if (var3 < var2) {
         return true;
      } else if (var2 == var3) {
         return this.a(wx.d(var1, var2), var3);
      } else {
         int var5 = var2 >>> 6;
         long var6 = var5 == 0 ? 0L : this.dMc[var5 - 1];
         long var8 = var5 == 0 ? 0L : this.dMd[var5 - 1];

         int var4;
         for (var4 = var5; var4 < var3 + 1 >>> 6; var4++) {
            long var10 = var1[var4] ^ this.dKU[var4];
            long var12 = var1[var4] ^ this.dKV[var4];
            var6 |= var10 & ~this.dKU[var4];
            var8 |= var12 & this.dKV[var4];
            if ((var6 | var10) != var6 || (var8 | var12) != var8) {
               return false;
            }

            this.dMc[var4] = var6;
            this.dMd[var4] = var8;
            if ((var6 & this.dMe) == this.dMe && (var8 & this.dMe) == this.dMe) {
               while (var4 < var3 + 1 >>> 6) {
                  this.dMc[var4] = var6;
                  this.dMd[var4] = var8;
                  var4++;
               }

               return true;
            }
         }

         int var20 = var3 + 1 & 63;
         if (var20 != 0) {
            long var11 = ~(-1L >>> var20);
            long var13 = var1[var4] ^ this.dKU[var4];
            long var15 = var1[var4] ^ this.dKV[var4];
            var6 |= var13 & ~this.dKU[var4];
            var8 |= var15 & this.dKV[var4];
            boolean var17 = (((var6 | var13) ^ var6 | (var8 | var15) ^ var8) & var11) == 0L;
            if (var17) {
               this.dMc[var4] = var6 & var11;
               this.dMd[var4] = var8 & var11;
            }

            return var17;
         } else {
            return true;
         }
      }
   }

   private boolean a(boolean var1, int var2) {
      int var3 = var2 >>> 6;
      long var4 = var3 == 0 ? 0L : this.dMc[var3 - 1];
      long var6 = var3 == 0 ? 0L : this.dMd[var3 - 1];
      int var8 = var2 & 63;
      long var9 = Long.MIN_VALUE >>> var8;
      long var11 = var1 ? var9 : 0L;
      long var13 = (var11 ^ this.dKU[var3]) & var9;
      var4 |= var13 & ~this.dKU[var3];
      long var15 = (var11 ^ this.dKV[var3]) & var9;
      var6 |= var15 & this.dKV[var3];
      if ((var4 | var13) == var4 && (var6 | var15) == var6) {
         long var17 = ~(-1L >>> var8);
         this.dMc[var3] = var4 | this.dMc[var3] & var17;
         this.dMd[var3] = var6 | this.dMd[var3] & var17;
         return true;
      } else {
         return false;
      }
   }

   private boolean r(long[] var1, int var2) {
      int var3 = var2 >>> 6;
      long var4 = var3 == 0 ? 0L : this.dMc[var3 - 1];
      int var6 = var2 & 63;
      long var7 = Long.MIN_VALUE >>> var6;
      long var9 = this.dKU[var3] & var7;
      if ((var4 | var9) != var4) {
         return false;
      } else {
         var1[var3] &= ~var7;
         long var11 = this.dKV[var3] & var7;
         long var13 = var3 == 0 ? 0L : this.dMd[var3 - 1];
         var13 |= var11 & this.dKV[var3];
         long var15 = ~(-1L >>> var6);
         this.dMc[var3] = var4 | this.dMc[var3] & var15;
         this.dMd[var3] = var13 | this.dMd[var3] & var15;
         return true;
      }
   }

   private boolean s(long[] var1, int var2) {
      int var3 = var2 >>> 6;
      long var5 = var3 == 0 ? 0L : this.dMd[var3 - 1];
      int var7 = var2 & 63;
      long var8 = Long.MIN_VALUE >>> var7;
      long var10 = (var8 ^ this.dKV[var3]) & var8;
      if ((var5 | var10) != var5) {
         return false;
      } else {
         var1[var3] |= var8;
         long var12 = (var8 ^ this.dKU[var3]) & var8;
         long var14 = var3 == 0 ? 0L : this.dMc[var3 - 1];
         var14 |= var12 & ~this.dKU[var3];
         long var16 = ~(-1L >>> var7);
         this.dMc[var3] = var14 | this.dMc[var3] & var16;
         this.dMd[var3] = var5 | this.dMd[var3] & var16;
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
