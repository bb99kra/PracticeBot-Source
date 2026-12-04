package com.sheldera.nexusnpc.api.trait;

import it.unimi.dsi.fastutil.ints.Int2ReferenceOpenHashMap;
import it.unimi.dsi.fastutil.objects.ObjectIterator;
import java.util.function.Consumer;

public class TraitLookup$IntMapTraitLookup implements TraitLookup {
   private final Int2ReferenceOpenHashMap<Trait> aIb = new Int2ReferenceOpenHashMap();

   @Override
   public void a(int var1, Trait var2) {
      this.aIb.put(var1, var2);
   }

   @Override
   public void clear() {
      this.aIb.clear();
   }

   @Override
   public void forEach(Consumer<Trait> var1) {
      ObjectIterator var2 = this.aIb.values().iterator();

      while (var2.hasNext()) {
         Trait var3 = (Trait)var2.next();
         if (var3 != null) {
            var1.accept(var3);
         }
      }
   }

   @Override
   public Trait O(int var1) {
      return (Trait)this.aIb.get(var1);
   }

   @Override
   public boolean P(int var1) {
      return this.aIb.containsKey(var1);
   }

   @Override
   public Iterable<Trait> nY() {
      return this.aIb.values();
   }

   @Override
   public Trait Q(int var1) {
      return (Trait)this.aIb.remove(var1);
   }
}
