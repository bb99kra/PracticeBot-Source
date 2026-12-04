package com.sheldera.practicebot.x;

import java.util.List;

public class bA<T, R> {
   private final int hI;
   private final bM<T, R> hJ;
   private int fh;
   private final long[] hK;
   private long[] fj;
   private long[] fk;
   private final bD<T, R> hL;

   bA(int var1, bM<T, R> var2) {
      this.hI = var1;
      this.hK = new long[var1];
      this.hJ = var2;
      this.hL = new bD(this, null);
   }

   List<R> a(aY var1, long[] var2, long[] var3, int var4) {
      this.hJ.clear();
      this.fj = var2;
      this.fk = var3;
      this.fh = var4;
      this.a(var1);
      return this.hJ;
   }

   private void a(aY var1) {
      long var2 = 1L << var1.bM();
      long var4 = -1L << var1.bM();
      long var6 = 0L;
      long var8 = 0L;
      if (var2 >= 0L) {
         for (int var10 = 0; var10 < this.hK.length; var10++) {
            var6 <<= 1;
            var8 <<= 1;
            long var11 = (this.hK[var10] | var2) & var4;
            if (this.fj[var10] >= var11) {
               var6 |= 1L;
            }

            if (this.fk[var10] >= var11) {
               var8 |= 1L;
            }
         }
      } else {
         for (int var13 = 0; var13 < this.hK.length; var13++) {
            var6 <<= 1;
            var8 <<= 1;
            if (this.fj[var13] < 0L) {
               var8 |= 1L;
            }

            if (this.fk[var13] < 0L) {
               var6 |= 1L;
            }
         }
      }

      bC var14 = this.hL.cS();
      var14.a(var1, var6, var8);
      this.hL.cT();
   }
}
