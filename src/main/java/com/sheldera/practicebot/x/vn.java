package com.sheldera.practicebot.x;

import java.util.concurrent.ThreadLocalRandom;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.util.BoundingBox;

final class vn {
   private float cxD;
   private float cxE;
   private float cxF;
   private float cxG;
   private float cxH;
   private float cxI;
   private long cxJ;
   private long dBZ;
   private int cIn = Integer.MIN_VALUE;
   private float cIp;
   private float cIq;
   private boolean cIr;
   private vo dCa;
   private boolean initialized;
   private final qe dCb;

   vn() {
      this(ThreadLocalRandom.current().nextLong());
   }

   vn(long var1) {
      this.dCb = new qe(var1);
   }

   void reset() {
      this.cxD = 0.0F;
      this.cxE = 0.0F;
      this.cxF = 0.0F;
      this.cxG = 0.0F;
      this.cxH = 0.0F;
      this.cxI = 0.0F;
      this.cxJ = 0L;
      this.dBZ = 0L;
      this.cIn = Integer.MIN_VALUE;
      this.cIp = 0.0F;
      this.cIq = 0.0F;
      this.cIr = false;
      this.dCa = null;
      this.initialized = false;
      this.dCb.reset();
   }

   Location a(Player var1, BoundingBox var2, int var3, long var4, boolean var6) {
      if (var1 != null && var2 != null) {
         qf var7 = this.dCb.a(var3, 72, var4, var6);
         qg var8 = qe.a(
            var7,
            var1.getEyeLocation().getX(),
            var1.getEyeLocation().getZ(),
            var2.getMinX(),
            var2.getMinY(),
            var2.getMinZ(),
            var2.getMaxX(),
            var2.getMaxY(),
            var2.getMaxZ()
         );
         return new Location(var1.getWorld(), var8.x(), var8.y(), var8.z());
      } else {
         return null;
      }
   }

   double a(Player var1, Location var2, int var3, long var4, vo var6) {
      if (var1 != null && var2 != null && var2.getWorld() != null && var2.getWorld().equals(var1.getWorld())) {
         int var7 = Math.max(0, Math.min(3, var3));
         Location var8 = var1.getEyeLocation();
         double var9 = var2.getX() - var8.getX();
         double var11 = var2.getY() - var8.getY();
         double var13 = var2.getZ() - var8.getZ();
         double var15 = Math.max(1.0E-4, Math.sqrt(var9 * var9 + var13 * var13));
         float var17 = (float)Math.toDegrees(Math.atan2(-var9, var13));
         float var18 = r((float)(-Math.toDegrees(Math.atan2(var11, var15))));
         if (!this.initialized) {
            this.cxD = var17;
            this.cxE = var18;
            this.initialized = true;
            this.cxJ = var4;
         }

         int var19 = bk(var4);
         if (var19 == this.cIn) {
            this.i0(var1);
            return this.q(var1, var2);
         } else {
            this.cIn = var19;
            if (var6 == vo.ESCAPE_TURN && Math.abs(s(var17 - this.cxD)) > 28.0F) {
               this.cxJ = Math.min(this.cxJ, var4);
            }

            boolean var20 = this.dCa == vo.ESCAPE_TURN && var6 != vo.ESCAPE_TURN;
            if (var20) {
               Location var21 = var1.getLocation();
               float var22 = Math.abs(s(var17 - var21.getYaw()));
               float var23 = Math.abs(var18 - var21.getPitch());
               if (var22 > 22.0F || var23 > 14.0F) {
                  this.cxF *= 0.18F;
                  this.cxG *= 0.24F;
                  this.cxJ = Math.min(this.cxJ, var4);
                  this.dBZ = var4 + 280L;
               }
            }

            this.dCa = var6;
            if (var4 >= this.cxJ) {
               float var10000_1 = switch (var6) {
                  case MELEE -> {
                     switch (var7) {
                        case 0:
                           yield 3.0F;
                        case 1:
                           yield 1.65F;
                        case 2:
                           yield 0.82F;
                        default:
                           yield 0.34F;
                     }
                  }
                  case UTILITY -> {
                     switch (var7) {
                        case 0:
                           yield 3.8F;
                        case 1:
                           yield 2.1F;
                        case 2:
                           yield 1.05F;
                        default:
                           yield 0.44F;
                     }
                  }
                  case RANGED -> {
                     switch (var7) {
                        case 0:
                           yield 4.5F;
                        case 1:
                           yield 2.6F;
                        case 2:
                           yield 1.2F;
                        default:
                           yield 0.5F;
                     }
                  }
                  case ESCAPE_TURN -> {
                     switch (var7) {
                        case 0:
                           yield 2.0F;
                        case 1:
                           yield 1.25F;
                        case 2:
                           yield 0.72F;
                        default:
                           yield 0.38F;
                     }
                  }
               };

               float var35 = var10000;
               this.cxH = this.cxH * 0.48F + v(var35);
               this.cxI = this.cxI * 0.42F + v(var35 * 0.55F);
               float var37 = s(var17 - this.cxD);
               if (Math.abs(var37) > 28.0F && ThreadLocalRandom.current().nextDouble() < 0.32) {
                  this.cxH = this.cxH + Math.copySign(Math.min(2.4F, Math.abs(var37) * 0.035F), var37);
               }

               this.cxD = var17 + this.cxH;
               this.cxE = r(var18 + this.cxI);

               long var39 = switch (var6) {
                  case MELEE -> 58L;
                  case UTILITY -> 72L;
                  case RANGED -> 86L;
                  case ESCAPE_TURN -> 42L;
               };

               long var25 = switch (var7) {
                  case 0 -> 70L;
                  case 1 -> 40L;
                  case 2 -> 18L;
                  default -> 0L;
               };
               this.cxJ = var4 + var39 + var25 + ThreadLocalRandom.current().nextLong(20L, 66L);
            }

            Location var36 = var1.getLocation();
            float var38 = s(this.cxD - var36.getYaw());
            float var40 = this.cxE - var36.getPitch();

            float var44_1 = switch (var6) {
               case MELEE -> {
                  switch (var7) {
                     case 0:
                        yield 17.0F;
                     case 1:
                        yield 22.0F;
                     case 2:
                        yield 27.0F;
                     default:
                        yield 32.0F;
                  }
               }
               case UTILITY -> {
                  switch (var7) {
                     case 0:
                        yield 14.0F;
                     case 1:
                        yield 18.5F;
                     case 2:
                        yield 23.0F;
                     default:
                        yield 27.0F;
                  }
               }
               case RANGED -> {
                  switch (var7) {
                     case 0:
                        yield 11.5F;
                     case 1:
                        yield 15.0F;
                     case 2:
                        yield 19.0F;
                     default:
                        yield 23.0F;
                  }
               }
               case ESCAPE_TURN -> {
                  switch (var7) {
                     case 0:
                        yield 32.0F;
                     case 1:
                        yield 36.0F;
                     case 2:
                        yield 40.0F;
                     default:
                        yield 44.0F;
                  }
               }
            };

            float var24 = var44;
            boolean var41 = var6 != vo.ESCAPE_TURN && var4 < this.dBZ;
            if (var41) {
               var24 = Math.max(var24, switch (var7) {
                  case 0 -> 32.0F;
                  case 1 -> 36.0F;
                  case 2 -> 40.0F;
                  default -> 44.0F;
               });
            }

            float var26 = var24 * (var41 ? 0.72F : 0.62F);
            float var27 = clamp(var38 * (var41 ? 0.58F : 0.47F), -var24, var24);
            float var28 = clamp(var40 * (var41 ? 0.54F : 0.43F), -var26, var26);

            float var29 = switch (var7) {
               case 0 -> 0.55F;
               case 1 -> 0.7F;
               case 2 -> 0.86F;
               default -> 1.0F;
            };
            float var30 = var6 == vo.ESCAPE_TURN ? 0.82F * (0.85F + var7 * 0.05F) : (var6 == vo.MELEE ? 0.58F : 0.46F) * var29;
            if (var41) {
               var30 = Math.max(var30, 0.78F);
            }

            this.cxF = this.cxF + clamp(var27 - this.cxF, -var24 * var30, var24 * var30);
            this.cxG = this.cxG + clamp(var28 - this.cxG, -var26 * var30, var26 * var30);
            if (Math.abs(var38) < 1.2F) {
               this.cxF *= 0.48F;
            }

            if (Math.abs(var40) < 0.9F) {
               this.cxG *= 0.48F;
            }

            float var31 = var36.getYaw() + clamp(this.cxF, -Math.abs(var38), Math.abs(var38));
            float var32 = r(var36.getPitch() + clamp(this.cxG, -Math.abs(var40), Math.abs(var40)));
            uk.applyPlayerRotation(var1, var31, var32);
            this.cIp = var31;
            this.cIq = var32;
            this.cIr = true;
            float var33 = s(var17 - var31);
            float var34 = var18 - var32;
            return Math.hypot(var33, var34);
         }
      } else {
         return 180.0;
      }
   }

   double q(Player var1, Location var2) {
      if (var1 != null && var2 != null && var2.getWorld() != null && var2.getWorld().equals(var1.getWorld())) {
         Location var3 = var1.getEyeLocation();
         double var4 = var2.getX() - var3.getX();
         double var6 = var2.getY() - var3.getY();
         double var8 = var2.getZ() - var3.getZ();
         double var10 = Math.max(1.0E-4, Math.sqrt(var4 * var4 + var8 * var8));
         float var12 = (float)Math.toDegrees(Math.atan2(-var4, var8));
         float var13 = r((float)(-Math.toDegrees(Math.atan2(var6, var10))));
         return Math.hypot(s(var12 - var1.getLocation().getYaw()), var13 - var1.getLocation().getPitch());
      } else {
         return 180.0;
      }
   }

   boolean d(Player var1, Location var2, double var3) {
      if (var1 != null && var2 != null && var2.getWorld() != null && var2.getWorld().equals(var1.getWorld()) && !(var3 < 0.0)) {
         Location var5 = var1.getEyeLocation();
         double var6 = var2.getX() - var5.getX();
         double var8 = var2.getY() - var5.getY();
         double var10 = var2.getZ() - var5.getZ();
         double var12 = Math.max(1.0E-4, Math.sqrt(var6 * var6 + var10 * var10));
         float var14 = (float)Math.toDegrees(Math.atan2(-var6, var10));
         float var15 = r((float)(-Math.toDegrees(Math.atan2(var8, var12))));
         Location var16 = var1.getLocation();
         double var17 = Math.hypot(s(var14 - var16.getYaw()), var15 - var16.getPitch());
         if (var17 > var3) {
            return false;
         } else {
            uk.applyPlayerRotation(var1, var14, var15);
            this.cIp = var14;
            this.cIq = var15;
            this.cIr = true;
            this.cxD = var14;
            this.cxE = var15;
            this.cxH = 0.0F;
            this.cxI = 0.0F;
            this.cxF *= 0.18F;
            this.cxG *= 0.18F;
            this.initialized = true;
            return true;
         }
      } else {
         return false;
      }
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

   private static float v(float var0) {
      ThreadLocalRandom var1 = ThreadLocalRandom.current();
      double var2 = var1.nextDouble() + var1.nextDouble() + var1.nextDouble() + var1.nextDouble() - 2.0;
      return (float)(var2 * var0 * 0.82);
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
