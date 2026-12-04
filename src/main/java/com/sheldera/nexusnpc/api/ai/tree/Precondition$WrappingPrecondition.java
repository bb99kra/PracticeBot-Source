package com.sheldera.nexusnpc.api.ai.tree;

import java.util.function.Supplier;

class Precondition$WrappingPrecondition extends Precondition {
   private final Behavior asw;

   public Precondition$WrappingPrecondition(Behavior var1, Supplier<Boolean> var2) {
      super(var2);
      this.asw = var1;
   }

   @Override
   public void reset() {
      this.asw.reset();
   }

   @Override
   public BehaviorStatus run() {
      return this.asw.run();
   }

   @Override
   public boolean shouldExecute() {
      return this.asv.get() ? this.asw.shouldExecute() : false;
   }
}
