package com.sheldera.nexusnpc.api.ai.tree;

import com.sheldera.nexusnpc.api.expr.ExpressionRegistry$ExpressionValue;

class BehaviorRegistry$4 implements Behavior {
   BehaviorRegistry$4(BehaviorRegistry var1, ExpressionRegistry$ExpressionValue var2, BehaviorRegistry$BehaviorContext var3) {
      this.ary = var2;
      this.arz = var3;
   }

   @Override
   public void reset() {
   }

   @Override
   public BehaviorStatus run() {
      return this.ary.b(this.arz.jF()) ? BehaviorStatus.SUCCESS : BehaviorStatus.RUNNING;
   }

   @Override
   public boolean shouldExecute() {
      return true;
   }
}
