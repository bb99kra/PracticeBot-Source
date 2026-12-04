package com.sheldera.nexusnpc.api.ai.flocking;

import com.google.common.collect.Collections2;
import com.sheldera.nexusnpc.api.npc.NPC;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import org.bukkit.util.Vector;

public class Flocker implements Runnable {
   private final List<FlockBehavior> apB;
   private final NPCFlock apC;
   private double apD = 1.5;
   private final NPC apE;
   public static double apF = 0.05;
   public static double apG = 0.005;

   public Flocker(NPC var1, NPCFlock var2, FlockBehavior... var3) {
      this.apE = var1;
      this.apC = var2;
      this.apB = Arrays.asList(var3);
   }

   @Override
   public void run() {
      Collection var1 = Collections2.filter(this.apC.z(this.apE), NPC::nv);
      if (!var1.isEmpty()) {
         Vector var2 = new Vector(0, 0, 0);

         for (FlockBehavior var4 : this.apB) {
            var2.add(var4.a(this.apE, var1));
         }

         var2 = a(this.apD, var2);
         this.apE.jw().setVelocity(this.apE.jw().getVelocity().add(var2));
      }
   }

   public void l(double var1) {
      if (var1 == 0.0) {
         throw new IllegalArgumentException();
      } else {
         this.apD = var1;
      }
   }

   private static Vector a(double var0, Vector var2) {
      return var2.length() > var0 ? var2.normalize().multiply(var0) : var2;
   }
}
