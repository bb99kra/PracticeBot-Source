package com.sheldera.nexusnpc.api.ai.flocking;

import com.sheldera.nexusnpc.api.npc.NPC;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

public class GroupNPCFlock implements NPCFlock {
   private final List<NPC> apH = new ArrayList<>();
   private final double radius;

   public GroupNPCFlock(Iterable<NPC> var1, double var2) {
      this.radius = var2;
   }

   @Override
   public Collection<NPC> z(NPC var1) {
      return this.radius < 0.0
         ? this.apH
         : this.apH
            .stream()
            .filter(var2 -> var1.nr().getWorld() == var2.nr().getWorld() && var2.nr().distance(var1.nr()) < this.radius)
            .collect(Collectors.toList());
   }

   public List<NPC> jp() {
      return this.apH;
   }

   public static GroupNPCFlock b(Iterable<NPC> var0) {
      return new GroupNPCFlock(var0, -1.0);
   }

   public static GroupNPCFlock a(Iterable<NPC> var0, double var1) {
      return new GroupNPCFlock(var0, var1);
   }
}
