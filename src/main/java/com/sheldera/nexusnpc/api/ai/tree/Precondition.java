package com.sheldera.nexusnpc.api.ai.tree;

import java.util.function.Supplier;

public abstract class Precondition implements Behavior {
   protected final Supplier<Boolean> asv;

   protected Precondition(Supplier<Boolean> var1) {
      this.asv = var1;
   }

   public static Precondition h(Supplier<Boolean> var0) {
      return new Precondition$RunPrecondition(var0);
   }

   public static Precondition b(Behavior var0, Supplier<Boolean> var1) {
      return new Precondition$WrappingPrecondition(var0, var1);
   }
}
