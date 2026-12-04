package com.sheldera.nexusnpc.api.persistence;

import com.sheldera.nexusnpc.api.util.DataKey;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.UUID;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;

public class LocationPersister implements Persister<Location> {
   public Location k(DataKey var1) {
      if (!var1.A(aGT) && !var1.A(aGU)) {
         return null;
      } else {
         World var2 = null;
         UUID var3 = null;
         String var4 = null;
         if (var1.A(aGU)) {
            var3 = UUID.fromString(var1.getString(aGU));
            var2 = Bukkit.getWorld(var3);
         }

         if (var2 == null && var1.A(aGT)) {
            var2 = Bukkit.getWorld(var1.getString(aGT));
            var4 = var1.getString(aGT);
         }

         double var5 = var1.getDouble(aGV);
         double var7 = var1.getDouble(aGW);
         double var9 = var1.getDouble(aGX);
         float var11 = this.p(var1.getDouble(aGY));
         float var12 = this.p(var1.getDouble(aGZ));
         return (Location)(var2 == null
            ? new LocationPersister$LazilyLoadedLocation(var3, var4, var5, var7, var9, var11, var12)
            : new Location(var2, var5, var7, var9, var11, var12));
      }
   }

   private float p(double var1) {
      return Double.isNaN(var1) ? 0.0F : (float)(!Double.isFinite(var1) ? 0.0 : var1);
   }

   private double f(double var1) {
      return !Double.isInfinite(var1) && !Double.isNaN(var1) ? new BigDecimal(var1).setScale(4, RoundingMode.HALF_DOWN).doubleValue() : 0.0;
   }

   public void a(Location var1, DataKey var2) {
      if (var1.getWorld() != null) {
         var2.setString(aGU, var1.getWorld().getUID().toString());
         var2.setString(aGT, var1.getWorld().getName());
      }

      var2.setDouble(aGV, this.f(var1.getX()));
      var2.setDouble(aGW, this.f(var1.getY()));
      var2.setDouble(aGX, this.f(var1.getZ()));
      var2.setDouble(aGY, this.f(var1.getYaw()));
      var2.setDouble(aGZ, this.f(var1.getPitch()));
   }
}
