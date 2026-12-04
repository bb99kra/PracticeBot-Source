package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.astar.AStarGoal;

class kj implements AStarGoal<kk> {
   private final kv bvw;

   public kj(kv var1) {
      this.bvw = var1;
   }

   public float a(kk var1, kk var2) {
      return (float)var1.e(var2.bvx);
   }

   public float b(kk var1) {
      return this.c(var1);
   }

   public float c(kk var1) {
      return (float)var1.e(this.bvw);
   }

   public boolean d(kk var1) {
      return var1.bvx.equals(this.bvw);
   }
}
