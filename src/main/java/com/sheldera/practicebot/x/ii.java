package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.ai.tree.Behavior;
import com.sheldera.nexusnpc.api.ai.tree.BehaviorStatus;
import com.sheldera.nexusnpc.api.expr.ExpressionScope;
import com.sheldera.nexusnpc.api.util.Messaging;

public class ii implements Behavior {
   boolean bnh;
   BehaviorStatus bni;
   final Behavior bnj;
   final ExpressionScope bnk;

   public ii(Behavior var1, ExpressionScope var2) {
      this.bnj = var1;
      this.bnk = var2;
   }

   @Override
   public void reset() {
      this.bnj.reset();
      this.bni = null;
   }

   @Override
   public BehaviorStatus run() {
      this.bnk.lS();

      try {
         this.bni = this.bnj.run();
      } catch (Throwable var2) {
         if (!this.bnh) {
            Messaging.f(bnl);
            var2.printStackTrace();
            this.bnh = true;
         }

         this.bni = BehaviorStatus.FAILURE;
      }

      if (this.bni == BehaviorStatus.SUCCESS || this.bni == BehaviorStatus.FAILURE) {
         this.bnj.reset();
      }

      return this.bni;
   }

   @Override
   public boolean shouldExecute() {
      return !this.bnh && this.bnj != null && this.bnj.shouldExecute();
   }
}
