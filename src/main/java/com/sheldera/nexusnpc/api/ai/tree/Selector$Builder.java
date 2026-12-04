package com.sheldera.nexusnpc.api.ai.tree;

import java.util.Collection;
import java.util.List;
import java.util.function.Function;

public class Selector$Builder {
   private final Collection<Behavior> asI;
   private Function<List<Behavior>, Behavior> asA = Selector.asC;

   Selector$Builder(Collection<Behavior> var1) {
      this.asI = var1;
   }

   public Selector jM() {
      return new Selector(this.asA, this.asI);
   }

   public Selector$Builder h(Function<List<Behavior>, Behavior> var1) {
      this.asA = var1;
      return this;
   }
}
