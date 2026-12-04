package com.sheldera.nexusnpc.api.ai.tree;

public class RetryDecorator implements Behavior {
   private final int asx;
   private int asy;
   private final Behavior asz;

   private RetryDecorator(Behavior var1, int var2) {
      this.asx = var2;
      this.asz = var1;
   }

   @Override
   public void reset() {
      this.asy = 0;
      this.asz.reset();
   }

   @Override
   public BehaviorStatus run() {
      BehaviorStatus var1 = this.asz.run();
      if (var1 != BehaviorStatus.FAILURE || this.asx >= 0 && ++this.asy >= this.asx) {
         return var1;
      } else {
         this.reset();
         return BehaviorStatus.RUNNING;
      }
   }

   @Override
   public boolean shouldExecute() {
      return this.asz.shouldExecute();
   }

   public static RetryDecorator a(Behavior var0, int var1) {
      return new RetryDecorator(var0, var1);
   }

   public static RetryDecorator f(Behavior var0) {
      return a(var0, -1);
   }
}
