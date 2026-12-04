package com.sheldera.nexusnpc.api.ai.tree;

import java.util.List;

public class CoalescedBehavior implements Behavior {
   private final List<Behavior> asb;

   public CoalescedBehavior(List<Behavior> var1) {
      this.asb = var1;
   }

   @Override
   public void reset() {
      for (Behavior var2 : this.asb) {
         var2.reset();
      }
   }

   @Override
   public BehaviorStatus run() {
      for (Behavior var2 : this.asb) {
         BehaviorStatus var3 = var2.run();
         if (var3 == BehaviorStatus.FAILURE || var3 == BehaviorStatus.RESET_AND_REMOVE) {
            return var3;
         }
      }

      return BehaviorStatus.SUCCESS;
   }

   @Override
   public boolean shouldExecute() {
      for (Behavior var2 : this.asb) {
         if (var2.shouldExecute()) {
            return true;
         }
      }

      return false;
   }
}
