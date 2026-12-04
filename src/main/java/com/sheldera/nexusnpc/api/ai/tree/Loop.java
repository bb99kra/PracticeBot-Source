package com.sheldera.nexusnpc.api.ai.tree;

import java.util.function.Supplier;

public class Loop implements Behavior {
   private final Supplier<Boolean> ass;
   private final Behavior ast;

   public Loop(Behavior var1, Supplier<Boolean> var2) {
      this.ast = var1;
      this.ass = var2;
   }

   @Override
   public void reset() {
      this.ast.reset();
   }

   @Override
   public BehaviorStatus run() {
      BehaviorStatus var1 = this.ast.run();
      if (var1 == BehaviorStatus.SUCCESS) {
         this.ast.reset();
         if (this.ass.get() && this.ast.shouldExecute()) {
            return BehaviorStatus.RUNNING;
         }
      }

      return var1;
   }

   @Override
   public boolean shouldExecute() {
      return this.ast.shouldExecute();
   }

   public static Loop a(Behavior var0, Supplier<Boolean> var1) {
      return new Loop(var0, var1);
   }
}
