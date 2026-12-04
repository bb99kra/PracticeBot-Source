package com.sheldera.nexusnpc.api.ai.tree;

import java.util.function.Supplier;

public class StatusMapper implements Behavior {
   private final Supplier<BehaviorStatus> asS;
   private final Behavior asT;

   private StatusMapper(Behavior var1, Supplier<BehaviorStatus> var2) {
      this.asT = var1;
      this.asS = var2;
   }

   @Override
   public void reset() {
      this.asT.reset();
   }

   @Override
   public BehaviorStatus run() {
      return this.asS.get();
   }

   @Override
   public boolean shouldExecute() {
      return this.asT.shouldExecute();
   }

   public static StatusMapper c(Behavior var0, Supplier<BehaviorStatus> var1) {
      return new StatusMapper(var0, var1);
   }

   public static Behavior g(Behavior var0) {
      return new StatusMapper$1(var0);
   }
}
