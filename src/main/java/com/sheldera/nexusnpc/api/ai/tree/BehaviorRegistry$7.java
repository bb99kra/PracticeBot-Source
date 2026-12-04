package com.sheldera.nexusnpc.api.ai.tree;

import com.sheldera.nexusnpc.api.expr.ExpressionRegistry$ExpressionValue;
import com.sheldera.nexusnpc.api.npc.BlockBreaker;
import com.sheldera.nexusnpc.api.npc.BlockBreaker$BlockBreakerConfiguration;
import com.sheldera.nexusnpc.api.npc.NPC;
import org.bukkit.block.Block;

class BehaviorRegistry$7 implements Behavior {
   private BlockBreaker arM;

   BehaviorRegistry$7(
      BehaviorRegistry var1,
      BehaviorRegistry$BehaviorContext var2,
      ExpressionRegistry$ExpressionValue var3,
      ExpressionRegistry$ExpressionValue var4,
      ExpressionRegistry$ExpressionValue var5,
      ExpressionRegistry$ExpressionValue var6
   ) {
      this.arN = var2;
      this.arO = var3;
      this.arP = var4;
      this.arQ = var5;
      this.arR = var6;
      this.arM = null;
   }

   @Override
   public void reset() {
      if (this.arM != null) {
         this.arM.reset();
         this.arM = null;
      }
   }

   @Override
   public BehaviorStatus run() {
      NPC var1 = this.arN.getNPC();
      if (!var1.nv()) {
         return BehaviorStatus.FAILURE;
      } else {
         if (this.arM == null) {
            int var2 = (int)this.arO.c(this.arN.jF());
            int var3 = (int)this.arP.c(this.arN.jF());
            int var4 = (int)this.arQ.c(this.arN.jF());
            double var5 = this.arR.c(this.arN.jF());
            Block var7 = var1.jw().getWorld().getBlockAt(var2, var3, var4);
            if (var7.isEmpty()) {
               return BehaviorStatus.SUCCESS;
            }

            BlockBreaker$BlockBreakerConfiguration var8 = new BlockBreaker$BlockBreakerConfiguration();
            if (var5 > 0.0) {
               var8.o(var5);
            }

            this.arM = var1.a(var7, var8);
         }

         return this.arM.run();
      }
   }

   @Override
   public boolean shouldExecute() {
      return this.arN.getNPC().nv();
   }
}
