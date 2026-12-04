package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.ai.tree.BehaviorRegistry;
import com.sheldera.nexusnpc.api.ai.tree.BehaviorSignals;
import com.sheldera.nexusnpc.api.ai.tree.BehaviorStatus;
import com.sheldera.nexusnpc.api.expr.ExpressionRegistry;
import com.sheldera.nexusnpc.api.expr.ExpressionRegistry$ExpressionValue;
import com.sheldera.nexusnpc.api.npc.NPC;
import com.sheldera.nexusnpc.api.util.Messaging;

public class hN extends BehaviorRegistry {
   public hN(ExpressionRegistry var1) {
      super(var1);
   }

   public hN(ExpressionRegistry var1, BehaviorSignals var2) {
      super(var1, var2);
   }

   @Override
   public void jA() {
      super.jA();
      this.a(blj, (var1, var2) -> {
         String var3 = var2.a(0, blq, var1, null);
         if (var3 == null && var1 != null) {
            var3 = var1.getString("");
         }

         if (var3 == null) {
            return null;
         } else {
            ExpressionRegistry$ExpressionValue var4 = this.ig().k1(var3);
            return () -> {
               String var2x = var4.d(var2.jF());
               Messaging.e(var2x);
               return BehaviorStatus.SUCCESS;
            };
         }
      });
      this.a(blk, (var1, var2) -> {
         String var3 = var2.a(0, blq, var1, null);
         if (var3 == null && var1 != null) {
            var3 = var1.getString("");
         }

         if (var3 == null) {
            return null;
         } else {
            ExpressionRegistry$ExpressionValue var4 = this.ig().k1(var3);
            return () -> {
               NPC var2x = var2.getNPC();
               String var3x = var4.d(var2.jF());
               lp.a(var2x, null, blr + var3x, false, false);
               return BehaviorStatus.SUCCESS;
            };
         }
      });
      this.a(bll, (var1, var2) -> {
         String var3 = var2.a(0, bln, var1, null);
         String var4 = var2.a(1, blo, var1, null);
         String var5 = var2.a(2, blp, var1, null);
         if (var3 != null && var4 != null && var5 != null) {
            ExpressionRegistry$ExpressionValue var6 = this.ig().k1(var3);
            ExpressionRegistry$ExpressionValue var7 = this.ig().k1(var4);
            ExpressionRegistry$ExpressionValue var8 = this.ig().k1(var5);
            return new hO(this, var2, var6, var7, var8);
         } else {
            return null;
         }
      });
      this.a(blm, (var1, var2) -> {
         String var3 = var2.a(0, bln, var1, null);
         String var4 = var2.a(1, blo, var1, null);
         String var5 = var2.a(2, blp, var1, null);
         String var6 = var2.a(3, blp, var1, null);
         if (var3 != null && var4 != null && var5 != null) {
            ExpressionRegistry$ExpressionValue var7 = this.ig().k1(var3);
            ExpressionRegistry$ExpressionValue var8 = this.ig().k1(var4);
            ExpressionRegistry$ExpressionValue var9 = this.ig().k1(var5);
            ExpressionRegistry$ExpressionValue var10 = var6 == null ? null : this.ig().k1(var6);
            return new hP(this, var2, var7, var8, var9, var10);
         } else {
            return null;
         }
      });
   }
}
