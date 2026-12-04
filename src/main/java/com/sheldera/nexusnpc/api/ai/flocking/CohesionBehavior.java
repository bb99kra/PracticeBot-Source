package com.sheldera.nexusnpc.api.ai.flocking;

import com.sheldera.nexusnpc.api.npc.NPC;
import java.util.Collection;
import org.bukkit.Location;
import org.bukkit.util.Vector;

public class CohesionBehavior implements FlockBehavior {
   private final double apA;

   public CohesionBehavior(double var1) {
      this.apA = var1;
   }

   @Override
   public Vector a(NPC var1, Collection<NPC> var2) {
      Vector var3 = new Vector(0, 0, 0);
      Location var4 = new Location(null, 0.0, 0.0, 0.0);

      for (NPC var6 : var2) {
         var3 = var3.add(var6.jw().getLocation(var4).toVector());
      }

      Vector var7 = var3.multiply(1.0 / var2.size());
      Vector var8 = var1.jw().getLocation(var4).toVector().subtract(var7);
      return var8.length() == 0.0 ? new Vector(0, 0, 0) : var8.normalize().multiply(this.apA);
   }
}
