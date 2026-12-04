package com.sheldera.practicebot.x;

import org.bukkit.entity.Player;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;

final class qm {
   static final int cHT = 1;
   static final int cHU = 2;
   static final int cHV = 4;
   private static final int cHW = 200;
   private static final float cHX = 16.0F;
   private static final long cHY = 300L;
   private static final double cHZ = 0.24;

   private qm() {
   }

   static boolean a(boolean var0, double var1, double var3, double var5, long var7, long var9) {
      return var0 && var7 >= var9 && var3 < 0.5 && var1 <= ag(var5) * 2.0;
   }

   static double ag(double var0) {
      return Math.max(1.0, Math.min(10.0, Math.round(var0 * 2.0) / 2.0));
   }

   static int b(int var0, float var1) {
      float var2 = Math.max(0.0F, Math.min(20.0F, (float)var0));
      float var3 = Math.max(0.0F, Math.min(var2, var1));
      return var3 < 16.0F ? 3 : 2;
   }

   static boolean a(boolean var0, long var1, boolean var3, double var4) {
      return var0 && var1 >= 0L ? var1 < 300L || !var3 || var4 > 0.24 : false;
   }

   static int a(Player var0, boolean var1, boolean var2, boolean var3) {
      if (var0 == null) {
         return 0;
      } else {
         byte var4 = 0;
         if (var1 && !d(var0, PotionEffectType.STRENGTH)) {
            var4 |= 1;
         }

         if (var2 && !d(var0, PotionEffectType.SPEED)) {
            var4 |= 2;
         }

         if (var3 && !d(var0, PotionEffectType.FIRE_RESISTANCE)) {
            var4 |= 4;
         }

         return var4;
      }
   }

   static boolean d(Player var0, PotionEffectType var1) {
      PotionEffect var2 = var0.getPotionEffect(var1);
      return var2 != null && var2.getDuration() > 200;
   }
}
