package com.sheldera.practicebot.x;

import com.google.common.collect.Iterables;
import com.sheldera.nexusnpc.api.astar.Agent;
import com.sheldera.nexusnpc.api.astar.Plan;

class ki implements Plan {
   private int index = 0;
   private final kv[] bvv;

   public ki(Iterable<kk> var1) {
      this.bvv = (kv[])Iterables.toArray(Iterables.transform(var1, var0 -> var0.bvx), kv.class);
   }

   public kv rQ() {
      return this.bvv[this.index];
   }

   @Override
   public boolean jY() {
      return this.index >= this.bvv.length;
   }

   @Override
   public void a(Agent var1) {
      this.index++;
   }
}
