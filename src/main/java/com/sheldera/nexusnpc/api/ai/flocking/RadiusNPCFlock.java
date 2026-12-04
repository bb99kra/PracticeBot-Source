package com.sheldera.nexusnpc.api.ai.flocking;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.npc.NPC;
import java.util.ArrayList;
import java.util.Collection;

public class RadiusNPCFlock implements NPCFlock {
   private Collection<NPC> apI;
   private int apJ = 0;
   private final int apK;
   private final double apL;

   public RadiusNPCFlock(double var1) {
      this(var1, 30);
   }

   public RadiusNPCFlock(double var1, int var3) {
      this.apL = var1;
      this.apK = var3;
   }

   @Override
   public Collection<NPC> z(NPC var1) {
      if (this.apI != null && this.apJ++ < this.apK) {
         return this.apI;
      } else {
         this.apI = null;
         this.apJ = 0;
         ArrayList var2 = new ArrayList();

         for (NPC var4 : NexusCoreAPI.ii().a(var1.jw().getLocation(), this.apL)) {
            if (var4.jn().isNavigating()) {
               var2.add(var4);
            }
         }

         return (Collection<NPC>)(this.apK <= 0 ? var2 : (this.apI = var2));
      }
   }
}
