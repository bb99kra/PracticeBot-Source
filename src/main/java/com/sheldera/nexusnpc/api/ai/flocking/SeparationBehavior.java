package com.sheldera.nexusnpc.api.ai.flocking;

import com.sheldera.nexusnpc.api.npc.NPC;
import java.util.Collection;
import org.bukkit.util.Vector;

public class SeparationBehavior implements FlockBehavior {
   private double apM = 0.5;
   private final double apN;

   public SeparationBehavior(double var1) {
      this.apN = var1;
   }

   public SeparationBehavior(double var1, double var3) {
      this.apM = var3;
      this.apN = var1;
   }

   @Override
   public Vector a(NPC var1, Collection<NPC> var2) {
      Vector var3 = new Vector(0, 0, 0);
      Vector var4 = var1.jw().getLocation().toVector();
      int var5 = 0;

      for (NPC var7 : var2) {
         Vector var8 = var4.subtract(var7.jw().getLocation().toVector()).setY(0);
         double var9 = var8.length();
         if (!(var9 > this.apM) && var9 != 0.0) {
            var3 = var3.add(var8.normalize().multiply(1.0 / (var9 * 50.0)));
            var5++;
         }
      }

      var5 = Math.max(1, var5);
      var3 = var3.divide(new Vector(var5, var5, var5));
      return var3.setY(0).multiply(this.apN);
   }
}
