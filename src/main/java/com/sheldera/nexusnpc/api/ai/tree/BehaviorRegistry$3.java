package com.sheldera.nexusnpc.api.ai.tree;

import com.sheldera.nexusnpc.api.expr.ExpressionRegistry$ExpressionValue;

class BehaviorRegistry$3 implements Behavior {
   private int ij;
   private int arv;

   BehaviorRegistry$3(BehaviorRegistry var1, ExpressionRegistry$ExpressionValue var2, BehaviorRegistry$BehaviorContext var3) {
      this.arw = var2;
      this.arx = var3;
   }

   @Override
   public void reset() {
      this.arv = (int)this.arw.c(this.arx.jF());
      this.ij = this.arv;
   }

   @Override
   public BehaviorStatus run() {
      if (this.ij <= 0) {
         return BehaviorStatus.SUCCESS;
      } else {
         this.ij--;
         return BehaviorStatus.RUNNING;
      }
   }

   @Override
   public boolean shouldExecute() {
      this.arv = (int)this.arw.c(this.arx.jF());
      this.ij = this.arv;
      return this.arv > 0;
   }
}
