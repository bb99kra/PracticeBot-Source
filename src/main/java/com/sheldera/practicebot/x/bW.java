package com.sheldera.practicebot.x;

import java.util.List;

public class bW<T, R> {
   private final int iY;
   private final cn<T, R> iZ;
   private int fh;
   private final long[] ja;
   private long[] fj;
   private long[] fk;
   private final bZ<T, R> jb;

   bW(int var1, cn<T, R> var2) {
      this.iY = var1;
      this.ja = new long[var1];
      this.iZ = var2;
      this.jb = new bZ(this, null);
   }

   List<R> a(bT var1, long[] var2, long[] var3, int var4) {
      this.iZ.clear();
      this.fj = var2;
      this.fk = var3;
      this.fh = var4;
      this.b(var1);
      return this.iZ;
   }

   private void b(bT var1) {
      long var2 = 1L << var1.bM();
      long var4 = -1L << var1.bM();
      long var6 = 0L;
      long var8 = 0L;
      if (var2 >= 0L) {
         for (int var10 = 0; var10 < this.ja.length; var10++) {
            var6 <<= 1;
            var8 <<= 1;
            long var11 = (this.ja[var10] | var2) & var4;
            if (this.fj[var10] >= var11) {
               var6 |= 1L;
            }

            if (this.fk[var10] >= var11) {
               var8 |= 1L;
            }
         }
      } else {
         for (int var13 = 0; var13 < this.ja.length; var13++) {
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

      bY var14 = this.jb.dk();
      var14.a(var1, var6, var8);
      this.jb.dl();
   }
}
