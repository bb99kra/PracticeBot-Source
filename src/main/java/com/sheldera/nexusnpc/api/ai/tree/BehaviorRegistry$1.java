package com.sheldera.nexusnpc.api.ai.tree;

import com.sheldera.nexusnpc.api.expr.ExpressionRegistry$ExpressionValue;
import com.sheldera.nexusnpc.api.util.SpigotUtil;

class BehaviorRegistry$1 implements Behavior {
   private int arj;

   BehaviorRegistry$1(BehaviorRegistry var1, ExpressionRegistry$ExpressionValue var2, BehaviorRegistry$BehaviorContext var3, String var4) {
      this.ark = var2;
      this.arl = var3;
      this.arm = var4;
      this.arn = var1;
   }

   @Override
   public void reset() {
      this.arj = SpigotUtil.d1(this.ark.d(this.arl.jF()));
   }

   @Override
   public BehaviorStatus run() {
      return --this.arj <= 0 ? BehaviorStatus.SUCCESS : BehaviorStatus.RUNNING;
   }

   @Override
   public boolean shouldExecute() {
      this.arj = this.arn.a(this.arm, this.arl.jF());
      return this.arj > 0;
   }
}
