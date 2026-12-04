package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.ai.tree.Behavior;
import com.sheldera.nexusnpc.api.ai.tree.BehaviorStatus;

class kh implements Behavior {
   private ki bvs;
   private kv bvt;

   kh(kf var1) {
      this.bvu = var1;
   }

   public void rT() {
      if (this.bvs != null) {
         this.reset();
         if (this.bvu.npc.jn().isNavigating()) {
            this.bvu.npc.jn().cancelNavigation();
         }
      }
   }

   @Override
   public void reset() {
      this.bvs = null;
      this.bvt = null;
   }

   @Override
   public BehaviorStatus run() {
      if (this.bvs != null && this.bvs.jY()) {
         this.bvt.by(this.bvu.npc);
         this.bvs = null;
      }

      if (this.bvs == null) {
         return BehaviorStatus.SUCCESS;
      } else if (this.bvu.npc.jn().isNavigating()) {
         return BehaviorStatus.RUNNING;
      } else {
         kv var1 = this.bvs.rQ();
         this.bvu.npc.jn().setTarget(lp.g(var1.getLocation().getBlock()));
         this.bvu.npc.jn().iK().a(var1x -> {
            if (this.bvs != null) {
               this.bvs.a(this.bvu.npc);
            }
         });
         return BehaviorStatus.RUNNING;
      }
   }

   @Override
   public boolean shouldExecute() {
      if (!this.bvu.apl && this.bvu.buL.size() != 0 && this.bvu.npc.nv() && !this.bvu.npc.jn().isNavigating()) {
         this.bvt = this.bvu.buL.get(lp.sW().nextInt(this.bvu.buL.size()));
         if (!this.bvt.getLocation().getWorld().equals(this.bvu.npc.jw().getWorld())) {
            this.bvt = null;
            return false;
         } else {
            this.bvs = kf.buQ.c(new kj(this.bvt), new kk(this.bvu, null, new kv(this.bvu.npc.nr())));
            return this.bvs != null;
         }
      } else {
         return false;
      }
   }
}
