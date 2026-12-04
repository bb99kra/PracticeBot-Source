package com.sheldera.nexusnpc.api.ai.tree;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.function.Function;
import java.util.function.Predicate;

public class Decorator$Builder {
   private Collection<Runnable> asg = Collections.emptyList();
   private Collection<Runnable> ash = Collections.emptyList();
   private Collection<Predicate<Boolean>> asi = Collections.emptyList();
   private Collection<Function<BehaviorStatus, BehaviorStatus>> asj = Collections.emptyList();
   private final Behavior asl;

   Decorator$Builder(Behavior var1) {
      this.asl = var1;
   }

   public Decorator jI() {
      return new Decorator(this.asl, this.ash, this.asj, this.asi, this.asg);
   }

   public Decorator$Builder c(Runnable var1) {
      if (this.ash == Collections.EMPTY_LIST) {
         this.ash = new ArrayList<>();
      }

      this.ash.add(var1);
      return this;
   }

   public Decorator$Builder d(Runnable var1) {
      if (this.asg == Collections.EMPTY_LIST) {
         this.asg = new ArrayList<>();
      }

      this.asg.add(var1);
      return this;
   }

   public Decorator$Builder a(Predicate<Boolean> var1) {
      if (this.asi == Collections.EMPTY_LIST) {
         this.asi = new ArrayList<>();
      }

      this.asi.add(var1);
      return this;
   }

   public Decorator$Builder g(Function<BehaviorStatus, BehaviorStatus> var1) {
      if (this.asj == Collections.EMPTY_LIST) {
         this.asj = new ArrayList<>();
      }

      this.asj.add(var1);
      return this;
   }
}
