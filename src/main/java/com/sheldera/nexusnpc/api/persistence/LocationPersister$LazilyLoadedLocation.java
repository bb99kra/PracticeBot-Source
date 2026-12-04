package com.sheldera.nexusnpc.api.persistence;

import java.util.UUID;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;

public class LocationPersister$LazilyLoadedLocation extends Location {
   private UUID aHa;
   private final String aHb;

   public LocationPersister$LazilyLoadedLocation(UUID var1, String var2, double var3, double var5, double var7, float var9, float var10) {
      super(null, var3, var5, var7, var9, var10);
      this.aHa = var1;
      this.aHb = var2;
   }

   @Override
   public World getWorld() {
      if (super.getWorld() == null) {
         super.setWorld(this.aHb != null ? Bukkit.getWorld(this.aHb) : Bukkit.getWorld(this.aHa));
         if (this.aHa == null && super.getWorld() != null) {
            this.aHa = super.getWorld().getUID();
         }
      }

      return super.getWorld();
   }

   public UUID getWorldUUID() {
      return this.aHa;
   }
}
