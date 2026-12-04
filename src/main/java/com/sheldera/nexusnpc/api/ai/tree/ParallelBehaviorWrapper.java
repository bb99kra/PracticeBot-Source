package com.sheldera.nexusnpc.api.ai.tree;

public class ParallelBehaviorWrapper implements Behavior, ParallelBehavior {
   private final Behavior asu;

   public ParallelBehaviorWrapper(Behavior var1) {
      this.asu = var1;
   }

   @Override
   public void reset() {
      this.asu.reset();
   }

   @Override
   public BehaviorStatus run() {
      return this.asu.run();
   }

   @Override
   public boolean shouldExecute() {
      return this.asu.shouldExecute();
   }

   public Behavior jJ() {
      return this.asu;
   }
}
