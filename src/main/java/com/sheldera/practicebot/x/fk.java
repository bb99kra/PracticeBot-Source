package com.sheldera.practicebot.x;

import java.util.Locale;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.configuration.file.YamlConfiguration;

final class fk {
   private volatile YamlConfiguration adK;

   fk(YamlConfiguration var1) {
      this.adK = var1;
   }

   boolean gI() {
      return this.adK.getBoolean(adL, true);
   }

   String gJ() {
      return this.adK.getString(adM, adN);
   }

   long gK() {
      return this.a(adO, 1L, 1L, 10L);
   }

   Material gL() {
      return this.a(adP, Material.LIGHT_GRAY_STAINED_GLASS_PANE);
   }

   Sound gM() {
      return this.f(adQ, adR);
   }

   float gN() {
      return this.b(adS, 0.3, 0.0, 4.0);
   }

   float gO() {
      return this.b(adT, 1.16, 0.5, 2.0);
   }

   Sound gP() {
      return this.f(adU, adV);
   }

   float gQ() {
      return this.b(adW, 0.2, 0.0, 4.0);
   }

   float gR() {
      return this.b(adX, 1.55, 0.5, 2.0);
   }

   boolean gS() {
      return this.adK.getBoolean(adY, true);
   }

   String gT() {
      return this.adK.getString(adZ, aea);
   }

   long gU() {
      return this.a(aeb, 1L, 1L, 10L);
   }

   int gV() {
      return (int)this.a(aec, 3L, 2L, 9L);
   }

   Material gW() {
      return this.a(aed, Material.BLACK_STAINED_GLASS_PANE);
   }

   Material gX() {
      return this.a(aee, Material.LIGHT_GRAY_STAINED_GLASS_PANE);
   }

   Sound gY() {
      return this.f(aef, aeg);
   }

   float gZ() {
      return this.b(aeh, 0.32, 0.0, 4.0);
   }

   float ha() {
      return this.b(aei, 1.24, 0.5, 2.0);
   }

   Sound hb() {
      return this.f(aej, aek);
   }

   float hc() {
      return this.b(ael, 0.18, 0.0, 4.0);
   }

   float hd() {
      return this.b(aem, 1.38, 0.5, 2.0);
   }

   double he() {
      return this.a(aen, 0.5, 0.0, 1.0);
   }

   Sound hf() {
      return this.f(aeo, aep);
   }

   Material b(Material var1) {
      return this.a(aeq + var1.name(), var1);
   }

   float hg() {
      return this.b(aer, 0.25, 0.0, 4.0);
   }

   float hh() {
      return this.b(aes, 1.35, 0.5, 2.0);
   }

   void b(YamlConfiguration var1) {
      this.adK = var1;
   }

   private double a(String var1, double var2, double var4, double var6) {
      double var8 = this.adK.getDouble(var1, var2);
      return !Double.isFinite(var8) ? var2 : Math.max(var4, Math.min(var6, var8));
   }

   private float b(String var1, double var2, double var4, double var6) {
      return (float)this.a(var1, var2, var4, var6);
   }

   private long a(String var1, long var2, long var4, long var6) {
      return Math.max(var4, Math.min(var6, this.adK.getLong(var1, var2)));
   }

   private Material a(String var1, Material var2) {
      String var3 = this.adK.getString(var1, var2.name());

      try {
         Material var4 = Material.valueOf(var3.trim().toUpperCase(Locale.ROOT));
         return var4.isItem() && !var4.isAir() ? var4 : var2;
      } catch (RuntimeException var5) {
         return var2;
      }
   }

   private Sound f(String var1, String var2) {
      String var3 = this.adK.getString(var1, var2);

      try {
         return Sound.valueOf(var3.trim().toUpperCase(Locale.ROOT));
      } catch (RuntimeException var7) {
         try {
            return Sound.valueOf(var2);
         } catch (RuntimeException var6) {
            return null;
         }
      }
   }
}
