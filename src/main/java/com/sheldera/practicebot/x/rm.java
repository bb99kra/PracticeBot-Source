package com.sheldera.practicebot.x;

import java.util.UUID;
import org.bukkit.Location;
import org.bukkit.entity.Player;

public record rm(UUID cOY, UUID cOZ, double cPa, double cPb, double cPc, int cPd, int cPe, int cPf) {
   static rm H(Player var0) {
      if (var0 != null && var0.getWorld() != null) {
         Location var1 = var0.getLocation();
         return new rm(
            var0.getUniqueId(), var0.getWorld().getUID(), var1.getX(), var1.getY(), var1.getZ(), var1.getBlockX(), var1.getBlockY(), var1.getBlockZ()
         );
      } else {
         return null;
      }
   }

   public UUID IK() {
      return this.cOY;
   }

   public UUID Da() {
      return this.cOZ;
   }

   public double x() {
      return this.cPa;
   }

   public double y() {
      return this.cPb;
   }

   public double z() {
      return this.cPc;
   }

   public int IL() {
      return this.cPd;
   }

   public int IM() {
      return this.cPe;
   }

   public int IN() {
      return this.cPf;
   }
}
