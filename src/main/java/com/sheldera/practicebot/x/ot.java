package com.sheldera.practicebot.x;

import java.util.UUID;
import org.bukkit.Location;
import org.bukkit.entity.Entity;

record ot(UUID cwD, double cwE, double cwF, double cwG) {

   static ot ae(Entity var0) {
      if (var0 != null && var0.getWorld() != null) {
         Location var1 = var0.getLocation();
         return new ot(var0.getWorld().getUID(), var1.getX(), var1.getY(), var1.getZ());
      } else {
         return null;
      }
   }

   public UUID Da() {
      return this.cwD;
   }

   public double x() {
      return this.cwE;
   }

   public double y() {
      return this.cwF;
   }

   public double z() {
      return this.cwG;
   }
}
