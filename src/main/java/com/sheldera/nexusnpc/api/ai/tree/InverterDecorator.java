package com.sheldera.nexusnpc.api.ai.tree;

public class InverterDecorator implements Behavior {
   private final Behavior asq;

   public InverterDecorator(Behavior var1) {
      this.asq = var1;
   }

   @Override
   public void reset() {
      this.asq.reset();
   }

   @Override
   public BehaviorStatus run() {
      BehaviorStatus var1 = this.asq.run();
      switch (var1) {
         case SUCCESS:
            return BehaviorStatus.FAILURE;
         case FAILURE:
            return BehaviorStatus.SUCCESS;
         default:
            return var1;
      }
   }

   @Override
   public boolean shouldExecute() {
      return this.asq.shouldExecute();
   }
}
