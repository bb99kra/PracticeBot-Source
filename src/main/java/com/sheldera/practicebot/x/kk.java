package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.astar.AStarNode;
import com.sheldera.nexusnpc.api.astar.Plan;
import java.util.ArrayList;
import java.util.Objects;

class kk extends AStarNode {
   final kv bvx;

   public kk(kf var1, kk var2, kv var3) {
      super(var2);
      this.bvy = var1;
      this.bvx = var3;
   }

   @Override
   public Plan jS() {
      return new ki(this.jW());
   }

   public double e(kv var1) {
      return this.bvx.e(var1);
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         kk var2 = (kk)var1;
         return Objects.equals(this.bvx, var2.bvx);
      } else {
         return false;
      }
   }

   @Override
   public Iterable<AStarNode> jT() {
      ac var1 = this.jU() == null ? this.bvy.buO : this.bvy.buP;
      ab var2 = var1.b(
         this.bvy.buM == -1.0F ? this.bvy.npc.jn().iI().jf() : this.bvy.buM,
         this.bvx.getLocation().getBlockX(),
         this.bvx.getLocation().getBlockY(),
         this.bvx.getLocation().getBlockZ()
      );
      ArrayList var3 = new ArrayList();
      var2.forEachRemaining(var2x -> var3.add(new kk(this.bvy, this, var2x)));
      return var3;
   }

   @Override
   public int hashCode() {
      return 31 + (this.bvx == null ? 0 : this.bvx.hashCode());
   }

   @Override
   public String toString() {
      return bvz + this.bvx + bvA;
   }
}
