package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.ai.tree.BehaviorRegistry$BehaviorContext;
import com.sheldera.nexusnpc.api.ai.tree.BehaviorStatus;
import com.sheldera.nexusnpc.api.ai.tree.InstantBehavior;
import com.sheldera.nexusnpc.api.expr.ExpressionRegistry$ExpressionValue;
import com.sheldera.nexusnpc.api.npc.NPC;
import org.bukkit.Location;

class hO implements InstantBehavior {
   hO(
      hN var1,
      BehaviorRegistry$BehaviorContext var2,
      ExpressionRegistry$ExpressionValue var3,
      ExpressionRegistry$ExpressionValue var4,
      ExpressionRegistry$ExpressionValue var5
   ) {
      this.bls = var2;
      this.blt = var3;
      this.blu = var4;
      this.blv = var5;
   }

   @Override
   public BehaviorStatus run() {
      NPC var1 = this.bls.getNPC();
      double var2 = this.blt.c(this.bls.jF());
      double var4 = this.blu.c(this.bls.jF());
      double var6 = this.blv.c(this.bls.jF());
      Location var8 = new Location(var1.nr().getWorld(), var2, var4, var6);
      var1.g(var8);
      return BehaviorStatus.SUCCESS;
   }

   @Override
   public boolean shouldExecute() {
      return this.bls.getNPC().nv();
   }
}
