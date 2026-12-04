package com.sheldera.nexusnpc.api.ai.tree;

import java.util.Comparator;
import java.util.List;
import java.util.function.Function;

public final class Selectors$PrioritySelection implements Function<List<Behavior>, Behavior> {
   private final Comparator<Behavior> asL;

   Selectors$PrioritySelection(Comparator<Behavior> var1) {
      this.asL = var1;
   }

   public Behavior e(List<Behavior> var1) {
      var1.sort(this.asL);
      return (Behavior)var1.get(var1.size() - 1);
   }
}
