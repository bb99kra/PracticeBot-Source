package com.sheldera.practicebot.x;

import java.util.Arrays;
import java.util.UUID;

public final class sL {
   public static final int cYL = -1;
   public static final int cYM = 0;
   public static final int cYN = 1;
   private final ThreadLocal<sM> cYO;

   public sL(int var1) {
      if (var1 <= 0) {
         throw new IllegalArgumentException("maxEntries must be positive");
      } else {
         byte var2 = 1;

         while (var2 < var1 * 2) {
            var2 <<= 1;
         }

         byte var3 = var2;
         this.cYO = ThreadLocal.withInitial(() -> new sM(var3));
      }
   }

   public int a(
      int var1, UUID var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9, int var10, int var11, int var12, int var13, int var14
   ) {
      if (var2 == null) {
         return -1;
      } else {
         sM var15 = this.cU(var1);
         long var16 = var2.getMostSignificantBits();
         long var18 = var2.getLeastSignificantBits();
         int var20 = a(var15.cYP, var16, var18, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14);
         if (var15.cYQ[var20] == var15.cZg && a(var15, var20, var16, var18, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14)) {
            return var15.cZf[var20] == 2 ? 1 : 0;
         } else {
            return -1;
         }
      }
   }

   public void a(
      int var1,
      UUID var2,
      int var3,
      int var4,
      int var5,
      int var6,
      int var7,
      int var8,
      int var9,
      int var10,
      int var11,
      int var12,
      int var13,
      int var14,
      boolean var15
   ) {
      if (var2 != null) {
         sM var16 = this.cU(var1);
         long var17 = var2.getMostSignificantBits();
         long var19 = var2.getLeastSignificantBits();
         int var21 = a(var16.cYP, var17, var19, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13, var14);
         var16.cYQ[var21] = var16.cZg;
         var16.cYR[var21] = var17;
         var16.cYS[var21] = var19;
         var16.cYT[var21] = var3;
         var16.cYU[var21] = var4;
         var16.cYV[var21] = var5;
         var16.cYW[var21] = var6;
         var16.cYX[var21] = var7;
         var16.cYY[var21] = var8;
         var16.cYZ[var21] = var9;
         var16.cZa[var21] = var10;
         var16.cZb[var21] = var11;
         var16.cZc[var21] = var12;
         var16.cZd[var21] = var13;
         var16.cZe[var21] = var14;
         var16.cZf[var21] = (byte)(var15 ? 2 : 1);
      }
   }

   public static int an(double var0) {
      return (int)Math.round(var0 * 1000.0);
   }

   private sM cU(int var1) {
      sM var2 = this.cYO.get();
      if (var2.tick != var1) {
         var2.tick = var1;
         if (var2.cZg == Integer.MAX_VALUE) {
            Arrays.fill(var2.cYQ, 0);
            var2.cZg = 1;
         } else {
            var2.cZg++;
         }
      }

      return var2;
   }

   private static boolean a(
      sM var0,
      int var1,
      long var2,
      long var4,
      int var6,
      int var7,
      int var8,
      int var9,
      int var10,
      int var11,
      int var12,
      int var13,
      int var14,
      int var15,
      int var16,
      int var17
   ) {
      return var0.cYR[var1] == var2
         && var0.cYS[var1] == var4
         && var0.cYT[var1] == var6
         && var0.cYU[var1] == var7
         && var0.cYV[var1] == var8
         && var0.cYW[var1] == var9
         && var0.cYX[var1] == var10
         && var0.cYY[var1] == var11
         && var0.cYZ[var1] == var12
         && var0.cZa[var1] == var13
         && var0.cZb[var1] == var14
         && var0.cZc[var1] == var15
         && var0.cZd[var1] == var16
         && var0.cZe[var1] == var17;
   }

   private static int a(
      int var0,
      long var1,
      long var3,
      int var5,
      int var6,
      int var7,
      int var8,
      int var9,
      int var10,
      int var11,
      int var12,
      int var13,
      int var14,
      int var15,
      int var16
   ) {
      int var17 = -2128831035;
      var17 = var17 * 31 + (int)(var1 ^ var1 >>> 32);
      var17 = var17 * 31 + (int)(var3 ^ var3 >>> 32);
      var17 = var17 * 31 + var5;
      var17 = var17 * 31 + var6;
      var17 = var17 * 31 + var7;
      var17 = var17 * 31 + var8;
      var17 = var17 * 31 + var9;
      var17 = var17 * 31 + var10;
      var17 = var17 * 31 + var11;
      var17 = var17 * 31 + var12;
      var17 = var17 * 31 + var13;
      var17 = var17 * 31 + var14;
      var17 = var17 * 31 + var15;
      var17 = var17 * 31 + var16;
      var17 ^= var17 >>> 16;
      return var17 & var0;
   }
}
