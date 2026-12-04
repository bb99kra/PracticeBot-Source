package nexus.libs.kyori.adventure.platform.facet;

import java.util.Iterator;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import org.jetbrains.annotations.NotNull;

class FacetAudienceProvider$2 implements Iterable<V> {
   FacetAudienceProvider$2(Iterable var1, Predicate var2, Function var3) {
      this.val$input = var1;
      this.val$filter = var2;
      this.val$transformer = var3;
   }

   @NotNull
   @Override
   public Iterator<V> iterator() {
      return new FacetAudienceProvider$2$1(this);
   }

   @Override
   public void forEach(Consumer<? super V> var1) {
      for (Object var3 : this.val$input) {
         if (this.val$filter.test(var3)) {
            var1.accept(this.val$transformer.apply(var3));
         }
      }
   }
}
