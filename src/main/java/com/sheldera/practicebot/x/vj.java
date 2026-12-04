package com.sheldera.practicebot.x;

import java.util.SplittableRandom;
import java.util.UUID;

record vj(vk dBI, int dBJ, double dBK, double dBL, double dBM, double dBN, double dBO, double dBP, double dBQ, double dBR, long dBS) {
   private static final long dBT = 6145235768195829836L;

   vj(vk dBI, int dBJ, double dBK, double dBL, double dBM, double dBN, double dBO, double dBP, double dBQ, double dBR, long dBS) {
      if (dBI == null) {
         throw new IllegalArgumentException("style cannot be null");
      } else if (dBJ != -1 && dBJ != 1) {
         throw new IllegalArgumentException("preferredStrafeSign must be -1 or 1");
      } else {
         a(dBK, 0.82, 1.18, "strafeCadenceScale");
         a(dBL, 0.9, 1.1, "strafeAmplitudeScale");
         a(dBM, -0.28, 0.28, "spacingOffset");
         a(dBN, 0.88, 1.12, "reactionScale");
         a(dBO, -0.075, 0.075, "aggressionBias");
         a(dBP, -0.12, 0.12, "utilityBias");
         a(dBQ, -0.12, 0.12, "rangedBias");
         a(dBR, 0.88, 1.12, "actionCadenceScale");
         this.dBI = dBI;
         this.dBJ = dBJ;
         this.dBK = dBK;
         this.dBL = dBL;
         this.dBM = dBM;
         this.dBN = dBN;
         this.dBO = dBO;
         this.dBP = dBP;
         this.dBQ = dBQ;
         this.dBR = dBR;
         this.dBS = dBS;
      }
   }

   static vj bl(UUID var0) {
      if (var0 == null) {
         throw new IllegalArgumentException("npcUuid cannot be null");
      } else {
         long var1 = bd(var0.getMostSignificantBits() ^ Long.rotateLeft(var0.getLeastSignificantBits(), 29) ^ 6145235768195829836L);
         SplittableRandom var3 = new SplittableRandom(var1);
         vk var4 = vk.values()[var3.nextInt(vk.values().length)];
         double var5;
         double var7;
         double var9;
         double var11;
         double var13;
         double var15;
         double var17;
         double var19;
         switch (var4) {
            case PRESSURER:
               var5 = a(var3, 0.82, 0.98);
               var7 = a(var3, 0.92, 1.06);
               var9 = a(var3, -0.28, -0.08);
               var11 = a(var3, 0.88, 1.02);
               var13 = a(var3, 0.035, 0.075);
               var15 = a(var3, -0.025, 0.045);
               var17 = a(var3, -0.12, -0.025);
               var19 = a(var3, 0.88, 1.0);
               break;
            case TRAPPER:
               var5 = a(var3, 0.92, 1.08);
               var7 = a(var3, 0.94, 1.08);
               var9 = a(var3, -0.1, 0.12);
               var11 = a(var3, 0.9, 1.06);
               var13 = a(var3, -0.005, 0.045);
               var15 = a(var3, 0.055, 0.12);
               var17 = a(var3, -0.045, 0.045);
               var19 = a(var3, 0.9, 1.04);
               break;
            case COUNTER:
               var5 = a(var3, 0.98, 1.18);
               var7 = a(var3, 0.98, 1.1);
               var9 = a(var3, -0.02, 0.18);
               var11 = a(var3, 0.94, 1.12);
               var13 = a(var3, -0.075, -0.015);
               var15 = a(var3, -0.035, 0.055);
               var17 = a(var3, -0.025, 0.065);
               var19 = a(var3, 0.98, 1.12);
               break;
            case RANGER:
               var5 = a(var3, 0.88, 1.1);
               var7 = a(var3, 0.96, 1.1);
               var9 = a(var3, 0.1, 0.28);
               var11 = a(var3, 0.9, 1.08);
               var13 = a(var3, -0.045, 0.02);
               var15 = a(var3, -0.06, 0.025);
               var17 = a(var3, 0.055, 0.12);
               var19 = a(var3, 0.92, 1.08);
               break;
            default:
               throw new IllegalStateException("Unhandled UHC style " + var4);
         }

         return new vj(var4, var3.nextBoolean() ? 1 : -1, var5, var7, var9, var11, var13, var15, var17, var19, bd(var1 ^ 5282234494723114069L));
      }
   }

   long c1(long var1) {
      return Math.max(120L, Math.min(900L, Math.round(Math.max(0L, var1) * this.dBK)));
   }

   long d0(long var1) {
      return Math.max(35L, Math.min(650L, Math.round(Math.max(0L, var1) * this.dBN)));
   }

   long d1(long var1) {
      return Math.max(25L, Math.min(6000L, Math.round(Math.max(0L, var1) * this.dBR)));
   }

   long a(long var1, long var3, double var5) {
      if (var1 >= 0L && var3 >= var1) {
         double var7 = Math.max(0.0, Math.min(1.0, var5));
         long var9 = var1 + Math.round((var3 - var1) * var7);
         return Math.max(var1, Math.min(var3, Math.round(var9 * this.dBR)));
      } else {
         throw new IllegalArgumentException("invalid action delay range");
      }
   }

   double ba(double var1) {
      return g(var1, this.dBO);
   }

   double bb(double var1) {
      return g(var1, -this.dBO);
   }

   double bc(double var1) {
      return g(var1, this.dBP);
   }

   double y(double var1) {
      return g(var1, this.dBQ);
   }

   double bd(double var1) {
      double var3 = switch (this.dBI) {
         case PRESSURER -> 0.88;
         case TRAPPER -> 0.96;
         case COUNTER -> 1.16;
         case RANGER -> 1.06;
      };
      return b(var1, var1 * var3);
   }

   private static double g(double var0, double var2) {
      double var4 = 4.0 * var0 * (1.0 - var0);
      return b(var0, var0 + var2 * Math.max(0.0, var4));
   }

   private static double b(double var0, double var2) {
      if (var0 <= 0.0) {
         return 0.0;
      } else {
         return var0 >= 1.0 ? 1.0 : be(var2);
      }
   }

   private static double a(SplittableRandom var0, double var1, double var3) {
      return var1 + var0.nextDouble() * (var3 - var1);
   }

   private static double be(double var0) {
      return Math.max(0.0, Math.min(1.0, var0));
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

   public vk QK() {
      return this.dBI;
   }

   public int QL() {
      return this.dBJ;
   }

   public double QM() {
      return this.dBK;
   }

   public double QN() {
      return this.dBL;
   }

   public double QO() {
      return this.dBM;
   }

   public double QP() {
      return this.dBN;
   }

   public double QQ() {
      return this.dBO;
   }

   public double QR() {
      return this.dBP;
   }

   public double Ek() {
      return this.dBQ;
   }

   public double QS() {
      return this.dBR;
   }

   public long Em() {
      return this.dBS;
   }
}
