package com.sheldera.nexusnpc.api.ai.tree;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Random;
import java.util.function.Function;

public class Selector extends Composite {
   private Behavior asn;
   private final Function<List<Behavior>, Behavior> asA;
   private static final Random asB = new Random();
   static final Function<List<Behavior>, Behavior> asC = var0 -> var0.isEmpty() ? null : var0.get(asB.nextInt(var0.size()));

   Selector(Function<List<Behavior>, Behavior> var1, Collection<Behavior> var2) {
      super(var2);
      this.asA = var1;
   }

   public Behavior jK() {
      return this.asA.apply(this.jG());
   }

   public Function<List<Behavior>, Behavior> jL() {
      return this.asA;
   }

   @Override
   public void reset() {
      super.reset();
      if (this.asn != null) {
         this.c(this.asn);
      }

      this.asn = null;
   }

   @Override
   public BehaviorStatus run() {
      this.jH();
      BehaviorStatus var1 = null;
      if (this.asn == null) {
         if ((this.asn = this.jK()) == null) {
            return BehaviorStatus.FAILURE;
         }

         if (!this.asn.shouldExecute()) {
            var1 = BehaviorStatus.FAILURE;
         }
      }

      if (var1 == null) {
         var1 = this.asn.run();
      }

      switch (var1) {
         case RESET_AND_REMOVE:
            this.jG().remove(this.asn);
            this.c(this.asn);
            this.asn = null;
            return BehaviorStatus.SUCCESS;
         case SUCCESS:
         case FAILURE:
            this.c(this.asn);
            this.asn = null;
         default:
            return var1;
      }
   }

   @Override
   public String toString() {
      return asD + this.asn + asE + this.asA + asF + this.jG() + asG;
   }

   public static Selector$Builder a(Behavior... var0) {
      return b(Arrays.asList(var0));
   }

   public static Selector$Builder b(Collection<Behavior> var0) {
      return new Selector$Builder(var0);
   }
}
