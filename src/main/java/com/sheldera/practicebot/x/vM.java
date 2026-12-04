package com.sheldera.practicebot.x;

import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.util.Vector;

record vM(
   long dDH,
   Location dDI,
   Location dDJ,
   boolean dDK,
   boolean dDL,
   boolean dDM,
   boolean dDN,
   boolean dDO,
   Material dDP,
   Material dDQ,
   boolean dDR,
   boolean dDS,
   Vector dDT
) {
   public long Rc() {
      return this.dDH;
   }

   public Location Rd() {
      return this.dDI;
   }

   public Location Re() {
      return this.dDJ;
   }

   public boolean Rf() {
      return this.dDK;
   }

   public boolean GN() {
      return this.dDL;
   }

   public boolean Ga() {
      return this.dDM;
   }

   public boolean Rg() {
      return this.dDN;
   }

   public boolean Rh() {
      return this.dDO;
   }

   public Material Ri() {
      return this.dDP;
   }

   public Material Rj() {
      return this.dDQ;
   }

   public boolean EM() {
      return this.dDR;
   }

   public boolean Rk() {
      return this.dDS;
   }

   public Vector Rl() {
      return this.dDT;
   }
}
