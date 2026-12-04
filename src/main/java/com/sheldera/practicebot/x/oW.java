package com.sheldera.practicebot.x;

import java.util.SplittableRandom;
import java.util.UUID;

record oW(oX cCR, double cCS, double cCT, int cCU, pO cCV, pO cCW, double cCX, double cCY, double cCZ, double cDa, long cDb) {
   oW(oX cCR, double cCS, double cCT, int cCU, pO cCV, pO cCW, double cCX, double cCY, double cCZ, double cDa, long cDb) {
      if (cCR != null && cCV != null && cCW != null) {
         a(cCS, 3.25, 4.75, "preferredDistance");
         a(cCT, 0.9, 1.1, "tempoScale");
         if (cCU != -1 && cCU != 1) {
            throw new IllegalArgumentException("preferredStrafeDirection must be -1 or 1");
         } else {
            a(cCX, -0.16, 0.16, "timingBias");
            a(cCY, -0.3, 0.3, "meleeRangeOffset");
            a(cCZ, -0.12, 0.12, "rangedBias");
            a(cDa, 0.88, 1.12, "cadenceScale");
            this.cCR = cCR;
            this.cCS = cCS;
            this.cCT = cCT;
            this.cCU = cCU;
            this.cCV = cCV;
            this.cCW = cCW;
            this.cCX = cCX;
            this.cCY = cCY;
            this.cCZ = cCZ;
            this.cDa = cDa;
            this.cDb = cDb;
         }
      } else {
         throw new IllegalArgumentException("personality values cannot be null");
      }
   }

   static oW a(UUID var0, int var1) {
      if (var0 == null) {
         throw new IllegalArgumentException("botId cannot be null");
      } else {
         long var2 = bd(var0.getMostSignificantBits() ^ Long.rotateLeft(var0.getLeastSignificantBits(), 19) ^ var1 * -7046029254386353131L);
         SplittableRandom var4 = new SplittableRandom(var2);
         oX var5 = oX.values()[var4.nextInt(oX.values().length)];
         double var6;
         double var8;
         double var10;
         double var12;
         double var14;
         pO var16;
         pO var17;
         switch (var5) {
            case PRESSURER:
               var6 = a(var4, 3.25, 3.72);
               var8 = -0.09;
               var10 = 0.22;
               var12 = -0.07;
               var14 = 0.93;
               var16 = var4.nextBoolean() ? pO.INSTA : pO.BLOCK_CART;
               var17 = pO.CHAIN;
               break;
            case CHAINER:
               var6 = a(var4, 3.62, 4.2);
               var8 = -0.02;
               var10 = 0.02;
               var12 = 0.0;
               var14 = 0.98;
               var16 = pO.CHAIN;
               var17 = var4.nextBoolean() ? pO.PRE_CART : pO.BLOCK_CART;
               break;
            case MARKSMAN:
               var6 = a(var4, 4.18, 4.75);
               var8 = 0.04;
               var10 = -0.22;
               var12 = 0.09;
               var14 = 1.04;
               var16 = pO.XBOW;
               var17 = var4.nextBoolean() ? pO.PRE_RAIL : pO.PRE_CART;
               break;
            case TRICKSTER:
               var6 = a(var4, 3.65, 4.42);
               var8 = 0.01;
               var10 = -0.04;
               var12 = 0.03;
               var14 = 1.01;
               var16 = var4.nextBoolean() ? pO.PEARL_CART : pO.LEDGE;
               var17 = pO.BLOCK_CART;
               break;
            default:
               throw new IllegalStateException("Unhandled Cart style");
         }

         return new oW(
            var5,
            var6,
            a(var4, 0.9, 1.1),
            var4.nextBoolean() ? 1 : -1,
            var16,
            var17,
            d(var8 + a(var4, -0.045, 0.045), -0.16, 0.16),
            d(var10 + a(var4, -0.07, 0.07), -0.3, 0.3),
            d(var12 + a(var4, -0.035, 0.035), -0.12, 0.12),
            d(var14 + a(var4, -0.04, 0.04), 0.88, 1.12),
            var2
         );
      }
   }

   int d(pO var1) {
      if (var1 == this.cCV) {
         return 34;
      } else if (var1 == this.cCW) {
         return 18;
      } else {
         return switch (this.cCR) {
            case PRESSURER -> var1 != pO.INSTA && var1 != pO.BLOCK_CART ? 0 : 8;
            case CHAINER -> var1 != pO.CHAIN && var1 != pO.PRE_CART ? 0 : 8;
            case MARKSMAN -> var1 != pO.XBOW && var1 != pO.PRE_RAIL ? 0 : 8;
            case TRICKSTER -> var1 != pO.PEARL_CART && var1 != pO.LEDGE ? 0 : 8;
         };
      }
   }

   double x(double var1) {
      return d(var1 + this.cCX, 0.0, 1.0);
   }

   long bc(long var1) {
      return Math.max(50L, Math.round(Math.max(0L, var1) * this.cDa));
   }

   long a(long var1, long var3, double var5) {
      if (var1 >= 0L && var3 >= var1) {
         double var7 = d(var5, 0.0, 1.0);
         long var9 = var1 + Math.round((var3 - var1) * var7);
         return this.bc(var9);
      } else {
         throw new IllegalArgumentException("invalid action delay range");
      }
   }

   double y(double var1) {
      return b(var1, this.cCZ);
   }

   private static double b(double var0, double var2) {
      double var4 = d(var0, 0.0, 1.0);
      return d(var4 + var2 * 4.0 * var4 * (1.0 - var4), 0.0, 1.0);
   }

   private static double a(SplittableRandom var0, double var1, double var3) {
      return var1 + var0.nextDouble() * (var3 - var1);
   }

   private static double d(double var0, double var2, double var4) {
      return Math.max(var2, Math.min(var4, var0));
   }

   private static void a(double var0, double var2, double var4, String var6) {
      if (!Double.isFinite(var0) || var0 < var2 || var0 > var4) {
         throw new IllegalArgumentException(var6 + " is out of range");
      }
   }

   private static long bd(long var0) {
      var0 = (var0 ^ var0 >>> 30) * -4658895280553007687L;
      var0 = (var0 ^ var0 >>> 27) * -7723592293110705685L;
      return var0 ^ var0 >>> 31;
   }

   public oX Ec() {
      return this.cCR;
   }

   public double Ed() {
      return this.cCS;
   }

   public double Ee() {
      return this.cCT;
   }

   public int Ef() {
      return this.cCU;
   }

   public pO Eg() {
      return this.cCV;
   }

   public pO Eh() {
      return this.cCW;
   }

   public double Ei() {
      return this.cCX;
   }

   public double Ej() {
      return this.cCY;
   }

   public double Ek() {
      return this.cCZ;
   }

   public double El() {
      return this.cDa;
   }

   public long Em() {
      return this.cDb;
   }
}
