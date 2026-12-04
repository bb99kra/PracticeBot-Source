package com.sheldera.nexusnpc.api.ai.tree;

import java.util.function.Supplier;

public class IfElse implements Behavior {
   private final Supplier<Boolean> asm;
   private Behavior asn;
   private final Behavior aso;
   private final Behavior asp;

   public IfElse(Supplier<Boolean> var1, Behavior var2, Behavior var3) {
      this.asm = var1;
      this.aso = var2;
      this.asp = var3;
   }

   @Override
   public void reset() {
      if (this.asn != null) {
         this.asn.reset();
         this.asn = null;
      }
   }

   @Override
   public BehaviorStatus run() {
      return this.asn.run();
   }

   @Override
   public boolean shouldExecute() {
      boolean var1 = this.asm.get();
      if (var1) {
         this.asn = this.aso;
      } else {
         this.asn = this.asp;
      }

      if (this.asn != null && this.asn.shouldExecute()) {
         return true;
      } else {
         this.asn = null;
         return false;
      }
   }

   public static IfElse a(Supplier<Boolean> var0, Behavior var1, Behavior var2) {
      return new IfElse(var0, var1, var2);
   }
}
