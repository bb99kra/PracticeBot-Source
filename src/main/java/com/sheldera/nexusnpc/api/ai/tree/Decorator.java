package com.sheldera.nexusnpc.api.ai.tree;

import java.util.Collection;
import java.util.function.Function;
import java.util.function.Predicate;

public class Decorator implements Behavior {
   private final Collection<Runnable> asg;
   private final Collection<Runnable> ash;
   private final Collection<Predicate<Boolean>> asi;
   private final Collection<Function<BehaviorStatus, BehaviorStatus>> asj;
   private final Behavior ask;

   Decorator(
      Behavior var1,
      Collection<Runnable> var2,
      Collection<Function<BehaviorStatus, BehaviorStatus>> var3,
      Collection<Predicate<Boolean>> var4,
      Collection<Runnable> var5
   ) {
      this.ask = var1;
      this.ash = var2;
      this.asj = var3;
      this.asi = var4;
      this.asg = var5;
   }

   @Override
   public void reset() {
      for (Runnable var2 : this.asg) {
         var2.run();
      }

      this.ask.reset();
   }

   @Override
   public BehaviorStatus run() {
      for (Runnable var2 : this.ash) {
         var2.run();
      }

      BehaviorStatus var4 = this.ask.run();

      for (Function var3 : this.asj) {
         var4 = (BehaviorStatus)var3.apply(var4);
      }

      return var4;
   }

   @Override
   public boolean shouldExecute() {
      boolean var1 = this.ask.shouldExecute();

      for (Predicate var3 : this.asi) {
         var1 = var3.test(var1);
      }

      return var1;
   }

   public static Decorator$Builder e(Behavior var0) {
      return new Decorator$Builder(var0);
   }
}
