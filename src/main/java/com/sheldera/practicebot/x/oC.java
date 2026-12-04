package com.sheldera.practicebot.x;

import java.util.concurrent.ThreadLocalRandom;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.util.BoundingBox;

final class oC {
   private float cxD;
   private float cxE;
   private float cxF;
   private float cxG;
   private float cxH;
   private float cxI;
   private long cxJ;
   private boolean initialized;
   private final qe cxK;

   oC() {
      this(ThreadLocalRandom.current().nextLong());
   }

   oC(long var1) {
      this.cxK = new qe(var1);
   }

   void reset() {
      this.cxD = 0.0F;
      this.cxE = 0.0F;
      this.cxF = 0.0F;
      this.cxG = 0.0F;
      this.cxH = 0.0F;
      this.cxI = 0.0F;
      this.cxJ = 0L;
      this.initialized = false;
      this.cxK.reset();
   }

   Location a(Player var1, Player var2, int var3, int var4, long var5, boolean var7) {
      if (var1 != null && var2 != null && var1.getWorld().equals(var2.getWorld())) {
         BoundingBox var8 = var2.getBoundingBox();
         qf var9 = this.cxK.a(var3, var4, var5, var7);
         qg var10 = qe.a(
            var9,
            var1.getEyeLocation().getX(),
            var1.getEyeLocation().getZ(),
            var8.getMinX(),
            var8.getMinY(),
            var8.getMinZ(),
            var8.getMaxX(),
            var8.getMaxY(),
            var8.getMaxZ()
         );
         return new Location(var2.getWorld(), var10.x(), var10.y(), var10.z());
      } else {
         return null;
      }
   }

   double a(Player var1, Location var2, int var3, int var4, long var5, oD var7) {
      if (var1 != null && var2 != null && var2.getWorld() != null && var2.getWorld().equals(var1.getWorld())) {
         int var8 = ad(var3, 0, 3);
         double var9 = ad(var4, 0, 100) / 100.0;
         Location var11 = var1.getEyeLocation();
         double var12 = var2.getX() - var11.getX();
         double var14 = var2.getY() - var11.getY();
         double var16 = var2.getZ() - var11.getZ();
         double var18 = Math.hypot(var12, var16);
         double var20 = Math.max(1.0E-4, var18);
         float var22 = a(var1.getLocation().getYaw(), var12, var16);
         float var23 = r((float)(-Math.toDegrees(Math.atan2(var14, var20))));
         if (!this.initialized) {
            this.cxD = var22;
            this.cxE = var23;
            this.initialized = true;
            this.cxJ = var5;
         }

         if (var5 >= this.cxJ) {
            float var24 = switch (var7) {
               case COMBAT -> new float[]{2.4F, 1.45F, 0.78F, 0.38F}[var8];
               case PLACEMENT -> new float[]{2.0F, 1.18F, 0.58F, 0.24F}[var8];
               case PROJECTILE -> new float[]{3.2F, 1.75F, 0.82F, 0.32F}[var8];
            };
            float var25 = (float)(var24 * (0.34 + var9 * 0.66));
            this.cxH = this.cxH * 0.52F + q(var25);
            this.cxI = this.cxI * 0.47F + q(var25 * 0.52F);
            this.cxD = var22 + this.cxH;
            this.cxE = r(var23 + this.cxI);

            long var26 = switch (var7) {
               case COMBAT -> 54L;
               case PLACEMENT -> 61L;
               case PROJECTILE -> 70L;
            };
            long var28 = Math.max(34L, var26 - var8 * 7L);
            long var30 = Math.round((16L + ThreadLocalRandom.current().nextLong(42L)) * (0.35 + var9 * 0.65));
            this.cxJ = var5 + var28 + var30;
         }

         Location var34 = var1.getLocation();
         float var35 = s(this.cxD - var34.getYaw());
         float var36 = this.cxE - var34.getPitch();

         float var27 = switch (var7) {
            case COMBAT -> 24.0F + var8 * 4.4F;
            case PLACEMENT -> 20.0F + var8 * 4.0F;
            case PROJECTILE -> 17.0F + var8 * 3.6F;
         };
         float var37 = var27 * 0.64F;
         float var29 = clamp(var35 * 0.51F, -var27, var27);
         float var38 = clamp(var36 * 0.47F, -var37, var37);
         float var31 = var7 == oD.COMBAT ? 0.61F : 0.52F;
         this.cxF = this.cxF + clamp(var29 - this.cxF, -var27 * var31, var27 * var31);
         this.cxG = this.cxG + clamp(var38 - this.cxG, -var37 * var31, var37 * var31);
         if (Math.abs(var35) < 1.0F) {
            this.cxF *= 0.42F;
         }

         if (Math.abs(var36) < 0.75F) {
            this.cxG *= 0.42F;
         }

         float var32 = var34.getYaw() + clamp(this.cxF, -Math.abs(var35), Math.abs(var35));
         float var33 = r(var34.getPitch() + clamp(this.cxG, -Math.abs(var36), Math.abs(var36)));
         var1.setRotation(var32, var33);
         return Math.hypot(s(var22 - var32), var23 - var33);
      } else {
         return 180.0;
      }
   }

   boolean a(Player var1, Location var2, double var3) {
      if (var1 != null && var2 != null && var2.getWorld() != null && var2.getWorld().equals(var1.getWorld())) {
         Location var5 = var1.getEyeLocation();
         double var6 = var2.getX() - var5.getX();
         double var8 = var2.getY() - var5.getY();
         double var10 = var2.getZ() - var5.getZ();
         double var12 = Math.max(1.0E-4, Math.hypot(var6, var10));
         float var14 = a(var1.getLocation().getYaw(), var6, var10);
         float var15 = r((float)(-Math.toDegrees(Math.atan2(var8, var12))));
         Location var16 = var1.getLocation();
         if (Math.hypot(s(var14 - var16.getYaw()), var15 - var16.getPitch()) > var3) {
            return false;
         } else {
            var1.setRotation(var14, var15);
            this.cxD = var14;
            this.cxE = var15;
            this.cxH = 0.0F;
            this.cxI = 0.0F;
            this.cxF *= 0.16F;
            this.cxG *= 0.16F;
            this.initialized = true;
            return true;
         }
      } else {
         return false;
      }
   }

   private static float q(float var0) {
      ThreadLocalRandom var1 = ThreadLocalRandom.current();
      double var2 = var1.nextDouble() + var1.nextDouble() + var1.nextDouble() + var1.nextDouble() - 2.0;
      return (float)(var2 * var0 * 0.78);
   }

   static float a(float var0, double var1, double var3) {
      return Math.hypot(var1, var3) < 0.08 ? var0 : (float)Math.toDegrees(Math.atan2(-var1, var3));
   }

   private static int ad(int var0, int var1, int var2) {
      return Math.max(var1, Math.min(var2, var0));
   }

   private static float clamp(float var0, float var1, float var2) {
      return Math.max(var1, Math.min(var2, var0));
   }

   private static float r(float var0) {
      return clamp(var0, -89.5F, 89.5F);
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
