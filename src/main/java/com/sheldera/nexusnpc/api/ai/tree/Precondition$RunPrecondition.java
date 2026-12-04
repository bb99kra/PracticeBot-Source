package com.sheldera.nexusnpc.api.ai.tree;

import java.util.function.Supplier;

class Precondition$RunPrecondition extends Precondition {
   public Precondition$RunPrecondition(Supplier<Boolean> var1) {
      super(var1);
   }

   @Override
   public void reset() {
   }

   @Override
   public BehaviorStatus run() {
      return this.asv.get() ? BehaviorStatus.SUCCESS : BehaviorStatus.FAILURE;
   }

   @Override
   public boolean shouldExecute() {
      return true;
   }
}
