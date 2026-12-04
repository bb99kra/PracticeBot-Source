package com.sheldera.nexusnpc.api.ai.tree;

import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.function.Function;

public class Selectors {
   private static final Comparator<Behavior> asJ = (var0, var1) -> ((Comparable)var0).compareTo(var1);

   private Selectors() {
   }

   public static Function<List<Behavior>, Behavior> jN() {
      return new Selectors$PrioritySelection(asJ);
   }

   public static Selector$Builder a(Comparator<Behavior> var0, Behavior... var1) {
      return a(var0, Arrays.asList(var1));
   }

   public static Selector$Builder a(Comparator<Behavior> var0, Collection<Behavior> var1) {
      if (var1.size() > 0) {
         throw new IllegalArgumentException(asK);
      } else {
         return Selector.b(var1).h(new Selectors$PrioritySelection(var0));
      }
   }
}
