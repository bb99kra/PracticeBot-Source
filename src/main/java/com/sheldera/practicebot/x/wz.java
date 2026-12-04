package com.sheldera.practicebot.x;

import java.util.Arrays;

public class wz {
   private final wy<?> dKS;
   private final long[] dKT;
   private long[] dKU;
   private long[] dKV;
   private final wC<?>[] dKW;
   private static final byte dKX = 0;
   private static final byte dKY = 1;
   private static final byte dKZ = 2;
   private final byte[] dLa;
   private int dLb = -1;
   private final long[] dLc;
   private final long[] dLd;
   private final long dLe;
   private boolean dLf;
   private boolean dLg;

   public wz(wy<?> var1, int var2) {
      this.dKS = var1;
      this.dKW = (wC<?>[])(new Object[wy.d(var1)]);
      this.dLa = new byte[wy.d(var1)];
      int var3 = wy.d(var1) + 63 >>> 6;
      this.dKT = new long[var3];
      this.dLc = new long[var3];
      this.dLd = new long[var3];
      this.dLe = ~(-1L << var2);
   }

   public boolean a(long[] var1, long[] var2, boolean var3) {
      this.dLf = var3;
      this.dKU = var1;
      this.dKV = var2;
      Arrays.fill(this.dLa, (byte)0);
      this.dLg = false;
      if (wy.a(this.dKS) != null) {
         return !this.q(wy.a(this.dKS), 0);
      } else if (wy.c(this.dKS) == null) {
         return true;
      } else {
         wC var4 = wy.c(this.dKS);
         wy.a(var4, this.dKT);
         return !this.l(this.dKT, 0, var4.dLz - 1) ? true : this.Sd();
      }
   }

   private boolean Sd() {
      int var1 = -1;
      this.dKW[++var1] = wy.c(this.dKS);

      while (var1 >= 0) {
         wC var2 = this.dKW[var1];
         if (this.dLa[var1] == 0) {
            this.dLa[var1] = 1;
            if (this.r(this.dKT, var2.dLz)) {
               if (var2.dLv != null) {
                  wy.an(var2.dLv, this.dKT);
                  if (this.q(this.dKT, var2.dLz + 1)) {
                     return false;
                  }
               } else {
                  wy.a(var2.dLt, this.dKT);
                  if (this.l(this.dKT, var2.dLt.dLy, var2.dLt.dLz - 1)) {
                     if (this.dLg) {
                        return false;
                     }

                     this.dKW[++var1] = var2.dLt;
                     this.dLa[var1] = 0;
                     continue;
                  }
               }
            }
         }

         if (this.dLa[var1] == 1) {
            this.dLa[var1] = 2;
            if (this.s(this.dKT, var2.dLz)) {
               if (var2.dLw != null) {
                  wy.an(var2.dLw, this.dKT);
                  if (this.q(this.dKT, var2.dLz + 1)) {
                     return false;
                  }
               } else {
                  wy.a(var2.dLu, this.dKT);
                  if (this.l(this.dKT, var2.dLu.dLy, var2.dLu.dLz - 1)) {
                     if (this.dLg) {
                        return false;
                     }

                     this.dKW[++var1] = var2.dLu;
                     this.dLa[var1] = 0;
                     continue;
                  }
               }
            }
         }

         var1--;
      }

      return true;
   }

   private boolean q(long[] var1, int var2) {
      int var3 = var2 >>> 6;
      long var4 = var3 == 0 ? 0L : this.dLc[var3 - 1];
      long var6 = var3 == 0 ? 0L : this.dLd[var3 - 1];
      if (var4 == this.dLe && var6 == this.dLe) {
         this.dLg = true;
         return true;
      } else if (var2 >= var1.length * 64) {
         if (this.dLf && var6 == 0L && var1[var1.length - 1] == this.dKV[this.dKV.length - 1]) {
            throw new IllegalStateException();
         } else {
            return true;
         }
      } else {
         for (int var8 = var3; var8 < var1.length; var8++) {
            long var9 = var1[var8] ^ this.dKU[var8];
            long var11 = var1[var8] ^ this.dKV[var8];
            var4 |= var9 & ~this.dKU[var8];
            var6 |= var11 & this.dKV[var8];
            if ((var4 | var9) != var4 || (var6 | var11) != var6) {
               return false;
            }

            if (var4 == this.dLe && var6 == this.dLe) {
               this.dLg = true;
               return true;
            }
         }

         if (this.dLf && var6 == 0L && var1[var1.length - 1] == this.dKV[this.dKV.length - 1]) {
            return false;
         } else {
            this.dLg = true;
            return true;
         }
      }
   }

   private boolean l(long[] var1, int var2, int var3) {
      if (var3 < var2) {
         return true;
      } else if (var2 == var3) {
         return this.a(wx.d(var1, var2), var3);
      } else {
         int var5 = var2 >>> 6;
         long var6 = var5 == 0 ? 0L : this.dLc[var5 - 1];
         long var8 = var5 == 0 ? 0L : this.dLd[var5 - 1];
         if (var6 == this.dLe && var8 == this.dLe) {
            this.dLg = true;
            return true;
         } else {
            int var4;
            for (var4 = var5; var4 < var3 + 1 >>> 6; var4++) {
               long var10 = var1[var4] ^ this.dKU[var4];
               long var12 = var1[var4] ^ this.dKV[var4];
               var6 |= var10 & ~this.dKU[var4];
               var8 |= var12 & this.dKV[var4];
               if ((var6 | var10) != var6 || (var8 | var12) != var8) {
                  return false;
               }

               this.dLc[var4] = var6;
               this.dLd[var4] = var8;
               if (var6 == this.dLe && var8 == this.dLe) {
                  this.dLg = true;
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
                  this.dLc[var4] = var6;
                  this.dLd[var4] = var8;
               }

               return var17;
            } else if (var6 == this.dLe && var8 == this.dLe) {
               throw new IllegalStateException();
            } else {
               return true;
            }
         }
      }
   }

   private boolean a(boolean var1, int var2) {
      int var3 = var2 >>> 6;
      long var4 = var3 == 0 ? 0L : this.dLc[var3 - 1];
      long var6 = var3 == 0 ? 0L : this.dLd[var3 - 1];
      int var8 = var2 & 63;
      long var9 = Long.MIN_VALUE >>> var8;
      long var11 = var1 ? var9 : 0L;
      long var13 = (var11 ^ this.dKU[var3]) & var9;
      var4 |= var13 & ~this.dKU[var3];
      long var15 = (var11 ^ this.dKV[var3]) & var9;
      var6 |= var15 & this.dKV[var3];
      if ((var4 | var13) == var4 && (var6 | var15) == var6) {
         long var17 = ~(-1L >>> var8);
         this.dLc[var3] = var4 | this.dLc[var3] & var17;
         this.dLd[var3] = var6 | this.dLd[var3] & var17;
         return true;
      } else {
         return false;
      }
   }

   private boolean r(long[] var1, int var2) {
      int var3 = var2 >>> 6;
      long var4 = var3 == 0 ? 0L : this.dLc[var3 - 1];
      int var6 = var2 & 63;
      long var7 = Long.MIN_VALUE >>> var6;
      long var9 = this.dKU[var3] & var7;
      if ((var4 | var9) != var4) {
         return false;
      } else {
         var1[var3] &= ~var7;
         long var11 = this.dKV[var3] & var7;
         long var13 = var3 == 0 ? 0L : this.dLd[var3 - 1];
         var13 |= var11 & this.dKV[var3];
         long var15 = ~(-1L >>> var6);
         this.dLc[var3] = var4 | this.dLc[var3] & var15;
         this.dLd[var3] = var13 | this.dLd[var3] & var15;
         return true;
      }
   }

   private boolean s(long[] var1, int var2) {
      int var3 = var2 >>> 6;
      long var5 = var3 == 0 ? 0L : this.dLd[var3 - 1];
      int var7 = var2 & 63;
      long var8 = Long.MIN_VALUE >>> var7;
      long var10 = (var8 ^ this.dKV[var3]) & var8;
      if ((var5 | var10) != var5) {
         return false;
      } else {
         var1[var3] |= var8;
         long var12 = (var8 ^ this.dKU[var3]) & var8;
         long var14 = var3 == 0 ? 0L : this.dLc[var3 - 1];
         var14 |= var12 & ~this.dKU[var3];
         long var16 = ~(-1L >>> var7);
         this.dLc[var3] = var14 | this.dLc[var3] & var16;
         this.dLd[var3] = var5 | this.dLd[var3] & var16;
         return true;
      }
   }
}
