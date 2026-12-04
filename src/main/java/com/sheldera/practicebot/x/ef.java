package com.sheldera.practicebot.x;

import java.util.ArrayList;

public class ef<T, R> {
   private final int oW;
   private final ArrayList<R> oX;
   private final int oY;
   private y gr;
   private z1<T, R> gs;
   private final long[] oZ;
   private long[] fj;
   private long[] fk;
   private final ei<T, R> pa;

   ef(int var1, long[] var2, long[] var3, long[] var4, ArrayList<R> var5, int var6, y var7, z1<T, R> var8) {
      this.oW = var1;
      this.oZ = var2;
      this.fj = var3;
      this.fk = var4;
      this.oX = var5;
      this.oY = var6;
      this.gr = var7;
      this.gs = var8;
      this.pa = new ei(this);
   }

   static <T, R> ArrayList<R> a(ec<T> var0, long[] var1, long[] var2, int var3, int var4, y var5, z1<T, R> var6) {
      long[] var7 = new long[var3];
      ArrayList var8 = new ArrayList();
      if (!es.a(var0, var7, var1, var2)) {
         return var8;
      } else {
         ef var9 = new ef(var3, var7, var1, var2, var8, var4, var5, var6);
         var9.b(var0);
         return var8;
      }
   }

   ArrayList<?> a(ec<T> var1, long[] var2, long[] var3, y var4, z1<T, R> var5) {
      this.oX.clear();
      this.fj = var2;
      this.fk = var3;
      this.gr = var4;
      this.gs = var5;
      this.b(var1);
      return this.oX;
   }

   void b(ec<T> var1) {
      long var2 = 1L << var1.bM();
      long var4 = -1L << var1.bM();
      long var6 = 0L;
      long var8 = 0L;
      if (var2 >= 0L) {
         for (int var10 = 0; var10 < this.oZ.length; var10++) {
            var6 <<= 1;
            var8 <<= 1;
            long var11 = (this.oZ[var10] | var2) & var4;
            if (this.fj[var10] >= var11) {
               var6 |= 1L;
            }

            if (this.fk[var10] >= var11) {
               var8 |= 1L;
            }
         }
      } else {
         for (int var13 = 0; var13 < this.oZ.length; var13++) {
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

      eh var14 = this.pa.c(var1);
      if (var14 != null) {
         var14.a(var1, var6, var8);
      }

      this.pa.fz();
   }
}
