package com.sheldera.nexusnpc.api.ai.tree;

public class TimeoutDecorator implements Behavior {
   private final Behavior asW;
   private final int asX;
   private int asY;

   public TimeoutDecorator(Behavior var1, int var2) {
      this.asW = var1;
      this.asX = var2;
   }

   @Override
   public void reset() {
      this.asW.reset();
      this.asY = 0;
   }

   @Override
   public BehaviorStatus run() {
      if (this.asY >= this.asX) {
         this.asW.reset();
         return BehaviorStatus.FAILURE;
      } else {
         this.asY++;
         BehaviorStatus var1 = this.asW.run();
         if (var1 != BehaviorStatus.RUNNING) {
            this.asY = 0;
         }

         return var1;
      }
   }

   @Override
   public boolean shouldExecute() {
      return this.asW.shouldExecute();
   }
}
