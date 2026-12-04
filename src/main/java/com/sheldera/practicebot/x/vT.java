package com.sheldera.practicebot.x;

final class vT {
   private static final int dIT = 600;
   private static final long dIU = 200L;
   private static final long dIV = 1500L;
   private static final long dIW = 5000L;
   private static final double dIX = 150.0;
   private static final long dIY = 35L;
   private int dIZ;
   private double dJa;
   private double dJb;
   private int dJc;
   private long dJd = Long.MIN_VALUE;
   private double dJe;
   private double dJf;
   private int dJg;

   boolean g(int var1, long var2) {
      if (var2 < 0L) {
         return false;
      } else if (this.dJc <= 0 || var2 > this.dJd && var2 - this.dJd >= 200L) {
         int var4 = ad(var1, 0, 600);
         this.dIZ = var4;
         if (this.dJc == 0) {
            this.dJa = var4;
            this.dJb = 0.0;
            this.dJc = 1;
            this.dJd = var2;
            return true;
         } else {
            double var5 = Math.abs(var4 - this.dJa);
            this.dJb = this.dJb + (var5 - this.dJb) * 0.18;
            double var7 = d(48.0 + this.dJb * 2.35, 48.0, 180.0);
            double var9 = d((double)var4, this.dJa - var7, this.dJa + var7);
            double var11 = this.dJc < 4 ? 0.36 : (var5 > 120.0 ? 0.16 : 0.22);
            this.dJa = this.dJa + (var9 - this.dJa) * var11;
            this.dJa = d(this.dJa, 0.0, 600.0);
            this.dJb = d(this.dJb, 0.0, 180.0);
            this.dJc++;
            this.dJd = var2;
            return true;
         }
      } else {
         return false;
      }
   }

   void c(long var1, boolean var3) {
      if (var3 && var1 >= 20L && var1 <= 350L) {
         double var4 = var1;
         if (this.dJg == 0) {
            this.dJe = var4;
            this.dJf = 0.0;
            this.dJg = 1;
         } else {
            double var6 = Math.abs(var4 - this.dJe);
            this.dJf = this.dJf + (var6 - this.dJf) * 0.22;
            double var8 = d(var4, this.dJe - 125.0, this.dJe + 125.0);
            this.dJe = this.dJe + (var8 - this.dJe) * 0.24;
            this.dJe = d(this.dJe, 20.0, 250.0);
            this.dJf = d(this.dJf, 0.0, 150.0);
            this.dJg++;
         }
      }
   }

   vV f1(long var1) {
      if (this.dJc == 0) {
         return new vV(0, 0.0, 0.0, 0.0, 0.0, 0.0, false);
      } else {
         long var3 = var1 >= this.dJd ? var1 - this.dJd : Long.MAX_VALUE;
         double var5;
         if (var3 <= 1500L) {
            var5 = 1.0;
         } else if (var3 >= 5000L) {
            var5 = 0.0;
         } else {
            var5 = 1.0 - (var3 - 1500L) / 3500.0;
         }

         double var7 = d(0.35 + this.dJc * 0.13, 0.0, 1.0);
         double var9 = 1.0 - Math.min(0.48, this.dJb / 230.0);
         double var11 = d(var7 * var9 * var5, 0.0, 1.0);
         double var13 = d(this.dJa * 0.5, 0.0, 150.0);
         double var15 = d(var13 + Math.min(35.0, this.dJb * 0.45), 0.0, 185.0);
         return new vV(this.dIZ, this.dJa, this.dJb, var13, var15, var11, var3 <= 1500L);
      }
   }

   long aj(long var1, long var3) {
      long var5 = Math.max(0L, var1);
      if (var5 != 0L && this.dJc != 0) {
         vV var7 = this.f1(var3);
         double var8 = var7.Rt() ? Math.max(0.6, var7.FT()) : var7.FT() * 0.35;
         double var10 = var7.Rr() * 0.45 * var8;
         long var12 = Math.min(var5, 35L);
         return d(Math.round(var5 - var10), var12, var5);
      } else {
         return var5;
      }
   }

   double a(double var1, long var3) {
      double var5 = d(var1, 0.0, 1.0);
      if (this.dJc == 0) {
         return var5;
      } else {
         vV var7 = this.f1(var3);
         if (var7.FT() <= 0.0) {
            return var5;
         } else {
            double var8 = d((var7.Rq() + this.Rn() * 0.75) / 120.0, 0.0, 1.0);
            return d(var5 * (1.0 - 0.42 * var8), var5 * 0.55, var5);
         }
      }
   }

   long a(vU var1, long var2, long var4, double var6, boolean var8, long var9) {
      if (var1 == null) {
         throw new IllegalArgumentException("action cannot be null");
      } else {
         long var11 = d(var2, 0L, 600L);
         long var13 = d(var4, 0L, 400L);
         if (var8) {
            return Math.min(75L, var13);
         } else {
            vV var15 = this.f1(var9);

            double var16 = switch (var1) {
               case MELEE -> 0.12;
               case COBWEB -> 0.6;
               case LAVA -> 0.46;
               case WATER -> 0.42;
               case PROJECTILE -> 0.28;
            };
            double var18 = d(var6, 0.0, 1.0);
            double var20 = var15.Rt() ? Math.max(0.55, var15.FT()) : var15.FT() * 0.25;
            double var22 = this.Rn();
            double var24 = (var15.Rr() + var22 * 0.45) * var16 * (0.45 + 0.55 * var18) * var20;
            long var26 = Math.round(var11 + var13 + var24);

            long var28 = switch (var1) {
               case MELEE -> 200L;
               case COBWEB -> 350L;
               case LAVA, WATER -> 300L;
               case PROJECTILE -> 500L;
            };
            return d(var26, 0L, var28);
         }
      }
   }

   int b(vU var1, long var2, long var4, double var6, boolean var8, long var9) {
      long var11 = this.a(var1, var2, var4, var6, var8, var9);
      if (var11 <= 0L) {
         return 0;
      } else {
         int var13 = var1 == vU.COBWEB ? 7 : 6;
         return ad((int)Math.ceil(var11 / 50.0), 1, var13);
      }
   }

   int g0(long var1) {
      vV var3 = this.f1(var1);
      if (!var3.Rt()) {
         return 0;
      } else {
         double var4 = var3.Rr() + var3.Rq() * 0.85 + this.Rn() * 0.65;
         if (var4 >= 105.0) {
            return 2;
         } else {
            return var4 >= 45.0 ? 1 : 0;
         }
      }
   }

   long g1(long var1) {
      vV var3 = this.f1(var1);
      return !var3.Rt() ? 75L : d(Math.round(50.0 + var3.Rr() + var3.Rq() * 2.0 + this.Rn()), 75L, 300L);
   }

   long h0(long var1) {
      vV var3 = this.f1(var1);
      return !var3.Rt() ? 0L : d(Math.round(var3.Rr() + var3.Rq() + this.Rn() * 0.55), 0L, 250L);
   }

   long h1(long var1) {
      vV var3 = this.f1(var1);
      return !var3.Rt() ? 0L : d(Math.round(0.5 * Math.max(0.0, var3.Rp() - 50.0) + var3.Rq() + this.Rn() * 0.35), 0L, 150L);
   }

   private double Rn() {
      if (this.dJg < 2) {
         return 0.0;
      } else {
         double var1 = Math.max(0.0, this.dJe - 50.0);
         return d(var1 + this.dJf, 0.0, 150.0);
      }
   }

   int FO() {
      return this.dJc;
   }

   void reset() {
      this.dIZ = 0;
      this.dJa = 0.0;
      this.dJb = 0.0;
      this.dJc = 0;
      this.dJd = Long.MIN_VALUE;
      this.dJe = 0.0;
      this.dJf = 0.0;
      this.dJg = 0;
   }

   private static int ad(int var0, int var1, int var2) {
      return Math.max(var1, Math.min(var2, var0));
   }

   private static long d(long var0, long var2, long var4) {
      return Math.max(var2, Math.min(var4, var0));
   }

   private static double d(double var0, double var2, double var4) {
      return Math.max(var2, Math.min(var4, var0));
   }
}
