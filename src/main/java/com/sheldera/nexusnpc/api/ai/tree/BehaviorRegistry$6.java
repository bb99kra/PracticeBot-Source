package com.sheldera.nexusnpc.api.ai.tree;

import com.sheldera.nexusnpc.api.ai.goals.WanderGoal;
import com.sheldera.nexusnpc.api.expr.ExpressionRegistry$ExpressionValue;
import com.sheldera.nexusnpc.api.npc.NPC;

class BehaviorRegistry$6 implements Behavior {
   private WanderGoal arI;

   BehaviorRegistry$6(
      BehaviorRegistry var1, BehaviorRegistry$BehaviorContext var2, ExpressionRegistry$ExpressionValue var3, ExpressionRegistry$ExpressionValue var4
   ) {
      this.arJ = var2;
      this.arK = var3;
      this.arL = var4;
      this.arI = null;
   }

   @Override
   public void reset() {
      this.arI = null;
   }

   @Override
   public BehaviorStatus run() {
      NPC var1 = this.arJ.getNPC();
      if (!var1.nv()) {
         return BehaviorStatus.FAILURE;
      } else {
         if (this.arI == null) {
            int var2 = (int)this.arK.c(this.arJ.jF());
            this.arI = WanderGoal.ab(var1).z1(var2).A(var2).w(this.arL.b(this.arJ.jF())).jt();
         }

         return this.arI.run();
      }
   }

   @Override
   public boolean shouldExecute() {
      return this.arJ.getNPC().nv();
   }
}
