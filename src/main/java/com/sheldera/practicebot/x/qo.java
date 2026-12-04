package com.sheldera.practicebot.x;

import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.util.BoundingBox;

public final class qo {
   private static final int cIk = 2;
   private static final int cIl = 78;
   private final qe cIm = new qe();
   private float cxD;
   private float cxE;
   private float cxF;
   private float cxG;
   private float cxH;
   private float cxI;
   private long cxJ;
   private int cIn = Integer.MIN_VALUE;
   private UUID cIo;
   private float cIp;
   private float cIq;
   private boolean cIr;
   private boolean initialized;

   public void reset() {
      this.cxD = 0.0F;
      this.cxE = 0.0F;
      this.cxF = 0.0F;
      this.cxG = 0.0F;
      this.cxH = 0.0F;
      this.cxI = 0.0F;
      this.cxJ = 0L;
      this.cIn = Integer.MIN_VALUE;
      this.cIo = null;
      this.cIp = 0.0F;
      this.cIq = 0.0F;
      this.cIr = false;
      this.initialized = false;
      this.cIm.reset();
   }

   public double a(Player var1, Player var2, long var3, boolean var5) {
      if (var1 != null && var2 != null && var1.getWorld().equals(var2.getWorld())) {
         Location var6 = this.b(var1, var2, var3, var5);
         Location var7 = var1.getEyeLocation();
         double var8 = var6.getX() - var7.getX();
         double var10 = var6.getY() - var7.getY();
         double var12 = var6.getZ() - var7.getZ();
         double var14 = Math.max(1.0E-4, Math.hypot(var8, var12));
         float var16 = Math.hypot(var8, var12) < 0.08 ? var1.getLocation().getYaw() : (float)Math.toDegrees(Math.atan2(-var8, var12));
         float var17 = r((float)(-Math.toDegrees(Math.atan2(var10, var14))));
         UUID var18 = var2.getUniqueId();
         if (!Objects.equals(var18, this.cIo)) {
            this.ah(var18);
         }

         if (!this.initialized) {
            this.cxD = var16;
            this.cxE = var17;
            this.cxJ = var3;
            this.initialized = true;
         }

         int var19 = bk(var3);
         if (var19 == this.cIn) {
            this.i0(var1);
            return a(var16, var17, var1.getLocation());
         } else {
            this.cIn = var19;
            if (var3 >= this.cxJ) {
               float var20 = var5 ? 0.34F : 0.78F;
               this.cxH = this.cxH * 0.5F + q(var20);
               this.cxI = this.cxI * 0.44F + q(var20 * 0.52F);
               this.cxD = var16 + this.cxH;
               this.cxE = r(var17 + this.cxI);
               long var21 = var5 ? 52L : 68L;
               this.cxJ = var3 + var21 + ThreadLocalRandom.current().nextLong(22L, 65L);
            }

            Location var30 = var1.getLocation();
            float var31 = s(this.cxD - var30.getYaw());
            float var22 = this.cxE - var30.getPitch();
            float var23 = var5 ? 34.0F : 29.0F;
            float var24 = var23 * 0.62F;
            float var25 = clamp(var31 * 0.49F, -var23, var23);
            float var26 = clamp(var22 * 0.44F, -var24, var24);
            float var27 = var5 ? 0.76F : 0.64F;
            this.cxF = this.cxF + clamp(var25 - this.cxF, -var23 * var27, var23 * var27);
            this.cxG = this.cxG + clamp(var26 - this.cxG, -var24 * var27, var24 * var27);
            if (Math.abs(var31) < 1.1F) {
               this.cxF *= 0.46F;
            }

            if (Math.abs(var22) < 0.8F) {
               this.cxG *= 0.46F;
            }

            float var28 = var30.getYaw() + d(this.cxF, var31);
            float var29 = r(var30.getPitch() + d(this.cxG, var22));
            uk.applyPlayerRotation(var1, var28, var29);
            this.cIp = var28;
            this.cIq = var29;
            this.cIr = true;
            return Math.hypot(s(var16 - var28), var17 - var29);
         }
      } else {
         return 180.0;
      }
   }

   public Location b(Player var1, Player var2, long var3) {
      if (var1 != null && var2 != null && var1.getWorld().equals(var2.getWorld())) {
         UUID var5 = var2.getUniqueId();
         if (!Objects.equals(var5, this.cIo)) {
            this.ah(var5);
         }

         return this.b(var1, var2, var3, false);
      } else {
         return null;
      }
   }

   public double c(Player var1, Player var2, long var3) {
      if (var1 != null && var2 != null && var1.getWorld().equals(var2.getWorld())) {
         Location var5 = this.b(var1, var2, var3, true);
         Location var6 = var1.getEyeLocation();
         double var7 = var5.getX() - var6.getX();
         double var9 = var5.getY() - var6.getY();
         double var11 = var5.getZ() - var6.getZ();
         double var13 = Math.max(1.0E-4, Math.hypot(var7, var11));
         float var15 = Math.hypot(var7, var11) < 0.08 ? var1.getLocation().getYaw() : (float)Math.toDegrees(Math.atan2(-var7, var11));
         float var16 = r((float)(-Math.toDegrees(Math.atan2(var9, var13))));
         return a(var15, var16, var1.getLocation());
      } else {
         return 180.0;
      }
   }

   static float d(float var0, float var1) {
      return !(Math.abs(var1) < 1.0E-4F) && Math.signum(var0) == Math.signum(var1) ? clamp(var0, -Math.abs(var1), Math.abs(var1)) : 0.0F;
   }

   private void ah(UUID var1) {
      this.cxD = 0.0F;
      this.cxE = 0.0F;
      this.cxF = 0.0F;
      this.cxG = 0.0F;
      this.cxH = 0.0F;
      this.cxI = 0.0F;
      this.cxJ = 0L;
      this.cIn = Integer.MIN_VALUE;
      this.cIp = 0.0F;
      this.cIq = 0.0F;
      this.cIr = false;
      this.initialized = false;
      this.cIo = var1;
      this.cIm.reset();
   }

   private void i0(Player var1) {
      if (this.cIr) {
         Location var2 = var1.getLocation();
         if (!(Math.abs(s(this.cIp - var2.getYaw())) <= 0.01F) || !(Math.abs(this.cIq - var2.getPitch()) <= 0.01F)) {
            uk.applyPlayerRotation(var1, this.cIp, this.cIq);
         }
      }
   }

   private static int bk(long var0) {
      try {
         return Bukkit.getCurrentTick();
      } catch (Throwable var3) {
         return (int)Math.floorDiv(var0, 50L);
      }
   }

   private static double a(float var0, float var1, Location var2) {
      return Math.hypot(s(var0 - var2.getYaw()), var1 - var2.getPitch());
   }

   private Location b(Player var1, Player var2, long var3, boolean var5) {
      BoundingBox var6 = var2.getBoundingBox();
      qf var7 = this.cIm.a(2, 78, var3, var5);
      qg var8 = qe.a(
         var7,
         var1.getEyeLocation().getX(),
         var1.getEyeLocation().getZ(),
         var6.getMinX(),
         var6.getMinY(),
         var6.getMinZ(),
         var6.getMaxX(),
         var6.getMaxY(),
         var6.getMaxZ()
      );
      return new Location(var2.getWorld(), var8.x(), var8.y(), var8.z());
   }

   private static float q(float var0) {
      ThreadLocalRandom var1 = ThreadLocalRandom.current();
      double var2 = var1.nextDouble() + var1.nextDouble() + var1.nextDouble() + var1.nextDouble() - 2.0;
      return (float)(var2 * var0 * 0.78);
   }

   private static float r(float var0) {
      return clamp(var0, -89.5F, 89.5F);
   }

   private static float clamp(float var0, float var1, float var2) {
      return Math.max(var1, Math.min(var2, var0));
   }

   private static float s(float var0) {
      float var1 = var0 % 360.0F;
      if (var1 >= 180.0F) {
         var1 -= 360.0F;
      }

      if (var1 < -180.0F) {
         var1 += 360.0F;
      }

      return var1;
   }
}
