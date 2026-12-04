package com.sheldera.nexusnpc.api.ai.tree;

import java.util.Collection;

public class ParallelComposite extends Composite {
   public ParallelComposite(Collection<Behavior> var1) {
      super(var1);
   }

   @Override
   public BehaviorStatus run() {
      if (this.ase.isEmpty()) {
         return BehaviorStatus.SUCCESS;
      } else {
         this.jH();
         return BehaviorStatus.RUNNING;
      }
   }

   @Override
   public boolean shouldExecute() {
      return true;
   }
}
