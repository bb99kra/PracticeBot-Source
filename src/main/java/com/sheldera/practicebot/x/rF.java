package com.sheldera.practicebot.x;

import java.util.Locale;
import org.bukkit.Location;
import org.bukkit.block.Block;

public record rF(
   Block cQT,
   Location cQU,
   double cQV,
   double cQW,
   double cQX,
   double cQY,
   double cQZ,
   double cRa,
   double cRb,
   boolean cRc,
   String cRd,
   boolean cRe,
   String cRf
) {
   public boolean Jh() {
      return this.cRc && this.cRe;
   }

   public double Ji() {
      double var1 = aq(this.cRa);
      double var3 = aq(this.cRb);
      return Math.min(var1, var3);
   }

   public String Jm() {
      if (!this.cRc) {
         return "isSelfDamageSafe";
      } else {
         return !this.cRe ? "isCrystalSafeForBot" : "SAFE";
      }
   }

   public String Jn() {
      if (!this.cRc) {
         return i(this.cRd);
      } else {
         return !this.cRe ? i(this.cRf) : "SAFE";
      }
   }

   public String Jo() {
      return "method="
         + this.Jm()
         + " reason="
         + this.Jn()
         + " health="
         + ap(this.cQX)
         + " absorption="
         + ap(this.cQY)
         + " effectiveHealth="
         + ap(this.cQZ)
         + " maxSelf="
         + ap(this.Ji())
         + " self="
         + ap(this.cQW)
         + " enemy="
         + ap(this.cQV)
         + " crystal="
         + al(this.cQU);
   }

   private static double aq(double var0) {
      return Double.isFinite(var0) ? var0 : Double.MAX_VALUE;
   }

   private static String i(String var0) {
      return var0 != null && !var0.isBlank() ? var0 : "UNKNOWN";
   }

   private static String ap(double var0) {
      return !Double.isFinite(var0) ? "nan" : String.format(Locale.US, "%.2f", var0);
   }

   private static String al(Location var0) {
      return var0 == null ? "null" : String.format(Locale.US, "%.2f,%.2f,%.2f", var0.getX(), var0.getY(), var0.getZ());
   }

   public Block Jp() {
      return this.cQT;
   }

   public Location Jq() {
      return this.cQU;
   }

   public double Jr() {
      return this.cQV;
   }

   public double Js() {
      return this.cQW;
   }

   public double xn() {
      return this.cQX;
   }

   public double Jt() {
      return this.cQY;
   }

   public double Ju() {
      return this.cQZ;
   }

   public double Jv() {
      return this.cRa;
   }

   public double Jw() {
      return this.cRb;
   }

   public boolean Jx() {
      return this.cRc;
   }

   public String Jy() {
      return this.cRd;
   }

   public boolean Jz() {
      return this.cRe;
   }

   public String JA() {
      return this.cRf;
   }
}
