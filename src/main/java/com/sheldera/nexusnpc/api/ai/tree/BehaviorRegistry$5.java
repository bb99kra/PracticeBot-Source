package com.sheldera.nexusnpc.api.ai.tree;

import com.sheldera.nexusnpc.api.expr.ExpressionRegistry$ExpressionValue;
import com.sheldera.nexusnpc.api.npc.NPC;
import org.bukkit.Location;

class BehaviorRegistry$5 implements Behavior {
   private boolean arA;

   BehaviorRegistry$5(
      BehaviorRegistry var1,
      BehaviorRegistry$BehaviorContext var2,
      ExpressionRegistry$ExpressionValue var3,
      ExpressionRegistry$ExpressionValue var4,
      ExpressionRegistry$ExpressionValue var5,
      ExpressionRegistry$ExpressionValue var6,
      ExpressionRegistry$ExpressionValue var7,
      ExpressionRegistry$ExpressionValue var8
   ) {
      this.arB = var2;
      this.arC = var3;
      this.arD = var4;
      this.arE = var5;
      this.arF = var6;
      this.arG = var7;
      this.arH = var8;
      this.arA = false;
   }

   @Override
   public void reset() {
      this.arA = false;
   }

   @Override
   public BehaviorStatus run() {
      NPC var1 = this.arB.getNPC();
      if (!this.arA) {
         double var2 = this.arC.c(this.arB.jF());
         double var4 = this.arD.c(this.arB.jF());
         double var6 = this.arE.c(this.arB.jF());
         Location var8 = new Location(var1.nr().getWorld(), var2, var4, var6);
         var1.jn().setTarget(var8);
         if (this.arF != null) {
            var1.jn().iK().g((float)this.arF.c(this.arB.jF()));
         }

         if (this.arG != null) {
            var1.jn().iK().e((float)this.arG.c(this.arB.jF()));
         }

         if (this.arH != null) {
            var1.jn().iK().j(this.arH.c(this.arB.jF()));
         }

         this.arA = true;
      }

      return var1.jn().isNavigating() ? BehaviorStatus.RUNNING : BehaviorStatus.SUCCESS;
   }

   @Override
   public boolean shouldExecute() {
      return this.arB.getNPC().nv() && !this.arB.getNPC().jn().isNavigating();
   }
}
