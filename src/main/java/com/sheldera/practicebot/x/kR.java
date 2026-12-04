package com.sheldera.practicebot.x;

import org.apache.commons.lang.builder.EqualsBuilder;
import org.apache.commons.lang.builder.HashCodeBuilder;
import org.bukkit.Bukkit;
import org.bukkit.Location;

public class kR {
   private Location location;
   private final String byZ;
   private final String bza;

   public kR(String var1, Location var2) {
      this.location = var2;
      this.byZ = var1;
      this.bza = var2.getWorld().getName() + ';' + var2.getX() + ';' + var2.getY() + ';' + var2.getZ();
   }

   public kR(String var1, String var2) {
      this.location = null;
      this.bza = var2;
      this.byZ = var1;
   }

   @Override
   public boolean equals(Object var1) {
      if (var1 == null) {
         return false;
      } else if (var1 == this) {
         return true;
      } else if (var1.getClass() != this.getClass()) {
         return false;
      } else {
         kR var2 = (kR)var1;
         return new EqualsBuilder().append(this.byZ, var2.byZ).isEquals();
      }
   }

   public Location getLocation() {
      return this.location;
   }

   public String jx() {
      return this.byZ;
   }

   public String[] sz() {
      return this.bza.split(bzb);
   }

   @Override
   public int hashCode() {
      return new HashCodeBuilder(13, 21).append(this.byZ).toHashCode();
   }

   public boolean sA() {
      return this.location != null;
   }

   public boolean oJ() {
      try {
         String[] var1 = this.sz();
         this.location = new Location(Bukkit.getWorld(var1[0]), Double.parseDouble(var1[1]), Double.parseDouble(var1[2]), Double.parseDouble(var1[3]));
      } catch (Exception var2) {
      }

      return this.location != null;
   }

   public String sB() {
      return this.byZ + ';' + this.bza;
   }

   @Override
   public String toString() {
      String[] var1 = this.sz();
      return bzc + this.byZ + bzd + var1[0] + bze + var1[1] + ',' + var1[2] + ',' + var1[3] + bzf;
   }
}
