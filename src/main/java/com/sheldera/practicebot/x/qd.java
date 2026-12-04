package com.sheldera.practicebot.x;

import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.entity.Pose;
import org.bukkit.util.BoundingBox;

public final class qd {
   private static final double cGZ = 0.68;
   private static final double cHa = 0.06;

   private qd() {
   }

   public static Location f0(Player var0) {
      if (var0 == null) {
         return null;
      } else if (!f1(var0)) {
         return var0.getEyeLocation();
      } else {
         BoundingBox var1 = var0.getBoundingBox();
         return new Location(var0.getWorld(), (var1.getMinX() + var1.getMaxX()) * 0.5, b(var1), (var1.getMinZ() + var1.getMaxZ()) * 0.5);
      }
   }

   public static boolean f1(Player var0) {
      if (var0 == null) {
         return false;
      } else {
         Pose var1 = var0.getPose();
         return var1 == Pose.SWIMMING || var1 == Pose.FALL_FLYING || var1 == Pose.SPIN_ATTACK || var0.isSwimming() || var0.isGliding();
      }
   }

   static double b(BoundingBox var0) {
      double var1 = var0.getMinY();
      double var3 = var0.getMaxY();
      double var5 = Math.max(0.0, var3 - var1);
      double var7 = Math.min(0.06, var5 * 0.2);
      return d(var1 + var5 * 0.68, var1 + var7, var3 - var7);
   }

   private static double d(double var0, double var2, double var4) {
      return Math.max(var2, Math.min(var4, var0));
   }
}
