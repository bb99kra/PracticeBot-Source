package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.ai.tree.BehaviorRegistry$BehaviorContext;
import com.sheldera.nexusnpc.api.ai.tree.BehaviorStatus;
import com.sheldera.nexusnpc.api.ai.tree.InstantBehavior;
import com.sheldera.nexusnpc.api.expr.ExpressionRegistry$ExpressionValue;
import org.bukkit.entity.Player;

class hE implements InstantBehavior {
   hE(hD var1, ExpressionRegistry$ExpressionValue var2, BehaviorRegistry$BehaviorContext var3, String var4) {
      this.bjK = var2;
      this.bjL = var3;
      this.bjM = var4;
   }

   @Override
   public BehaviorStatus run() {
      String var1 = this.bjK.d(this.bjL.jF());
      lp.a(this.bjL.getNPC(), this.bjL.getNPC().jw() instanceof Player ? (Player)this.bjL.getNPC().jw() : null, var1, var1.contains(bjN), var1.contains(bjO));
      return BehaviorStatus.SUCCESS;
   }

   @Override
   public String toString() {
      return bjP + this.bjM + bjQ;
   }
}
