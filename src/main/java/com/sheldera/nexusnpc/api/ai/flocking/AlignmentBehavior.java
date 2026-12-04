package com.sheldera.nexusnpc.api.ai.flocking;

import com.sheldera.nexusnpc.api.npc.NPC;
import java.util.Collection;
import org.bukkit.util.Vector;

public class AlignmentBehavior implements FlockBehavior {
   private final double apz;

   public AlignmentBehavior(double var1) {
      this.apz = var1;
   }

   @Override
   public Vector a(NPC var1, Collection<NPC> var2) {
      Vector var3 = new Vector(0, 0, 0);

      for (NPC var5 : var2) {
         var3 = var3.add(var5.jw().getVelocity());
      }

      Vector var6 = var3.multiply(1.0 / var2.size());
      return var6.subtract(var1.jw().getVelocity()).multiply(this.apz);
   }
}
