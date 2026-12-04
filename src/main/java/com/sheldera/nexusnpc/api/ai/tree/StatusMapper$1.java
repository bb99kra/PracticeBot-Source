package com.sheldera.nexusnpc.api.ai.tree;

class StatusMapper$1 implements Behavior {
   StatusMapper$1(Behavior var1) {
      this.asU = var1;
   }

   @Override
   public void reset() {
      this.asU.reset();
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public BehaviorStatus run() {
      BehaviorStatus var1 = this.asU.run();
      switch (var1) {
         case FAILURE:
         case SUCCESS:
            return BehaviorStatus.RESET_AND_REMOVE;
         default:
            return var1;
      }
   }

   @Override
   public boolean shouldExecute() {
      return this.asU.shouldExecute();
   }
}
