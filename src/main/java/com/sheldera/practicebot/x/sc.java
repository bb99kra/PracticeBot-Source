package com.sheldera.practicebot.x;

import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.entity.EnderCrystal;

public record sc(
   sd cUI,
   String cUJ,
   Block cUK,
   Block cUL,
   Block cUM,
   Block cUN,
   Location cUO,
   double cUP,
   double cUQ,
   double cUR,
   double cUS,
   double cUT,
   boolean cUU,
   boolean cUV,
   boolean cUW,
   boolean cUX,
   boolean cUY,
   boolean cUZ,
   EnderCrystal cVa
) {
   public static sc dZ(String var0) {
      return new sc(sd.NONE, var0, null, null, null, null, null, 0.0, 0.0, 0.0, 0.0, 0.0, false, false, false, false, false, false, null);
   }

   public boolean Kt() {
      return this.cUI == sd.PLACE_SAFE || this.cUI == sd.BREAK_SAFE || this.cUI == sd.CREATE_OBSIDIAN_PRESSURE || this.cUI == sd.SELF_DAMAGE_UNSAFE_RECOVERY;
   }

   public boolean Ku() {
      return this.Kv();
   }

   public boolean Kv() {
      return this.Kt();
   }

   public boolean Kw() {
      return this.cUI == sd.SELF_DAMAGE_UNSAFE_RECOVERY;
   }

   public boolean Kx() {
      return aj(this.cUM);
   }

   public boolean Ky() {
      return this.cUN != null;
   }

   public Location Kz() {
      if (this.cUO != null) {
         return this.cUO.clone();
      } else if (this.cUM != null) {
         return this.cUM.getLocation().add(0.5, 1.0, 0.5);
      } else if (this.cUN != null) {
         return this.cUN.getLocation().add(0.5, 1.0, 0.5);
      } else {
         return this.cUL == null ? null : this.cUL.getLocation().add(0.5, 0.5, 0.5);
      }
   }

   public boolean KA() {
      return this.cUM == null || aj(this.cUM);
   }

   public static boolean aj(Block var0) {
      return var0 != null && t(var0.getType());
   }

   public static boolean t(Material var0) {
      return var0 == Material.OBSIDIAN || var0 == Material.BEDROCK;
   }

   public sd KB() {
      return this.cUI;
   }

   public String hk() {
      return this.cUJ;
   }

   public Block KC() {
      return this.cUK;
   }

   public Block KD() {
      return this.cUL;
   }

   public Block KE() {
      return this.cUM;
   }

   public Block KF() {
      return this.cUN;
   }

   public Location Jq() {
      return this.cUO;
   }

   public double Js() {
      return this.cUP;
   }

   public double Jr() {
      return this.cUQ;
   }

   public double xn() {
      return this.cUR;
   }

   public double Eo() {
      return this.cUS;
   }

   public double Ji() {
      return this.cUT;
   }

   public boolean KG() {
      return this.cUU;
   }

   public boolean KH() {
      return this.cUV;
   }

   public boolean KI() {
      return this.cUW;
   }

   public boolean KJ() {
      return this.cUX;
   }

   public boolean KK() {
      return this.cUY;
   }

   public boolean KL() {
      return this.cUZ;
   }

   public EnderCrystal KM() {
      return this.cVa;
   }
}
