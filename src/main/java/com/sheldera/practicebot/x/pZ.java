package com.sheldera.practicebot.x;

import org.bukkit.entity.Player;

public final class pZ {
   public static final int cGp = 20;
   public static final float cGq = 5.0F;
   public static final int cGr = 4;
   public static final float cGs = 9.6F;

   private pZ() {
   }

   public static qa a(int var0, float var1) {
      int var2 = Math.min(20, Math.max(0, var0) + 4);
      float var3 = Math.max(0.0F, var1);
      float var4 = Math.min((float)var2, var3 + 9.6F);
      return new qa(var2, var4);
   }

   public static void bv(Player var0) {
      qa var1 = a(var0.getFoodLevel(), var0.getSaturation());
      var0.setFoodLevel(var1.Gt());
      var0.setSaturation(var1.Gu());
   }

   public static void bw(Player var0) {
      var0.setFoodLevel(20);
      var0.setSaturation(5.0F);
      bx(var0);
   }

   public static void bx(Player var0) {
      var0.setExhaustion(0.0F);
      var0.setSaturatedRegenRate(10);
      var0.setUnsaturatedRegenRate(80);
   }

   public static void by(Player var0) {
      if (var0.getFoodLevel() != 20) {
         var0.setFoodLevel(20);
      }

      if (Float.compare(var0.getSaturation(), 5.0F) != 0) {
         var0.setSaturation(5.0F);
      }

      if (Float.compare(var0.getExhaustion(), 0.0F) != 0) {
         var0.setExhaustion(0.0F);
      }

      if (var0.getSaturatedRegenRate() != 10) {
         var0.setSaturatedRegenRate(10);
      }

      if (var0.getUnsaturatedRegenRate() != 80) {
         var0.setUnsaturatedRegenRate(80);
      }
   }
}
