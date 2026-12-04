package com.sheldera.nexusnpc.api.ai.tree;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;

public class Sequence extends Composite {
   private Behavior asn;
   private int asM = -1;

   private Sequence(Behavior... var1) {
      this(Arrays.asList(var1));
   }

   private Sequence(Collection<Behavior> var1) {
      super(var1);
   }

   @Override
   public void reset() {
      super.reset();
      this.jO();
      this.asM = -1;
   }

   private void jO() {
      this.c(this.asn);
      this.asn = null;
   }

   @Override
   public BehaviorStatus run() {
      this.jH();
      List var1 = this.jG();
      if (this.asn == null) {
         BehaviorStatus var2 = this.f(var1);
         if (var2 != BehaviorStatus.RUNNING) {
            this.jO();
            return var2;
         }
      }

      BehaviorStatus var3 = this.asn.run();
      switch (var3) {
         case FAILURE:
            this.jO();
            return BehaviorStatus.FAILURE;
         case RESET_AND_REMOVE:
            var1.remove(this.asM--);
            return this.f(var1);
         case SUCCESS:
            this.jO();
            return this.f(var1);
         default:
            return var3;
      }
   }

   private BehaviorStatus f(List<Behavior> var1) {
      if (++this.asM >= var1.size()) {
         return BehaviorStatus.SUCCESS;
      } else {
         this.asn = (Behavior)var1.get(this.asM);
         if (!this.asn.shouldExecute()) {
            this.jO();
            return BehaviorStatus.FAILURE;
         } else {
            return BehaviorStatus.RUNNING;
         }
      }
   }

   @Override
   public String toString() {
      return asN + this.asn + asO + this.asM + asP + this.jG() + asQ;
   }

   public static Sequence b(Behavior... var0) {
      return c(Arrays.asList(var0));
   }

   public static Sequence c(Collection<Behavior> var0) {
      return new Sequence(var0);
   }
}
