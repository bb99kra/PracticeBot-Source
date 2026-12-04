package com.sheldera.nexusnpc.api.ai.tree;

import com.google.common.collect.Lists;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

public abstract class Composite implements Behavior {
   private final List<Behavior> asc;
   private final List<Behavior> asd = Lists.newArrayListWithCapacity(0);
   protected final List<Behavior> ase = Lists.newArrayListWithCapacity(0);

   public Composite(Behavior... var1) {
      this(Arrays.asList(var1));
   }

   public Composite(Collection<Behavior> var1) {
      this.asc = Lists.newArrayList(var1);
      Iterator var2 = this.asc.iterator();

      while (var2.hasNext()) {
         Behavior var3 = (Behavior)var2.next();
         if (var3 instanceof ParallelBehavior) {
            this.asd.add(var3);
            var2.remove();
         }
      }
   }

   public void a(Behavior var1) {
      this.asc.add(var1);
   }

   public List<Behavior> jG() {
      return this.asc;
   }

   public void b(Behavior var1) {
      this.asc.remove(var1);
   }

   @Override
   public void reset() {
      if (this.ase.size() > 0) {
         for (Behavior var2 : this.ase) {
            this.c(var2);
         }

         this.ase.clear();
      }
   }

   @Override
   public boolean shouldExecute() {
      return this.asc.size() > 0;
   }

   protected void c(Behavior var1) {
      if (var1 != null) {
         var1.reset();
      }
   }

   protected void jH() {
      for (Behavior var2 : this.asd) {
         this.d(var2);
      }

      Iterator var4 = this.ase.iterator();

      while (var4.hasNext()) {
         Behavior var5 = (Behavior)var4.next();
         BehaviorStatus var3 = var5.run();
         switch (var3) {
            case RESET_AND_REMOVE:
               this.asc.remove(var5);
            case FAILURE:
            case SUCCESS:
               var4.remove();
               this.c(var5);
         }
      }
   }

   private void d(Behavior var1) {
      if (var1.shouldExecute() && !this.ase.contains(var1)) {
         this.ase.add(var1);
      }
   }
}
