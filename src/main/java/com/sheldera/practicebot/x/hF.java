package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.ai.tree.BehaviorRegistry$BehaviorContext;
import com.sheldera.nexusnpc.api.ai.tree.BehaviorStatus;
import com.sheldera.nexusnpc.api.ai.tree.InstantBehavior;
import com.sheldera.nexusnpc.api.expr.ExpressionRegistry$ExpressionValue;

class hF implements InstantBehavior {
   hF(hD var1, ExpressionRegistry$ExpressionValue var2, BehaviorRegistry$BehaviorContext var3, String var4) {
      this.bjR = var2;
      this.bjS = var3;
      this.bjT = var4;
   }

   @Override
   public BehaviorStatus run() {
      this.bjR.a(this.bjS.jF());
      return BehaviorStatus.SUCCESS;
   }

   @Override
   public String toString() {
      return bjU + this.bjT + bjV;
   }
}
