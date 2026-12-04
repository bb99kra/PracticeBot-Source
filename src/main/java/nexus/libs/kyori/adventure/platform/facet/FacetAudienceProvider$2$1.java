package nexus.libs.kyori.adventure.platform.facet;

import java.util.Iterator;
import java.util.NoSuchElementException;

class FacetAudienceProvider$2$1 implements Iterator<V> {
   private final Iterator<T> parent;
   private V next;

   FacetAudienceProvider$2$1(FacetAudienceProvider$2 var1) {
      this.this$0 = var1;
      this.parent = this.this$0.val$input.iterator();
      this.populate();
   }

   private void populate() {
      this.next = null;

      while (this.parent.hasNext()) {
         Object var1 = this.parent.next();
         if (this.this$0.val$filter.test(var1)) {
            this.next = (V)this.this$0.val$transformer.apply(var1);
            return;
         }
      }
   }

   @Override
   public boolean hasNext() {
      return this.next != null;
   }

   @Override
   public V next() {
      if (this.next == null) {
         throw new NoSuchElementException();
      } else {
         Object var1 = this.next;
         this.populate();
         return (V)var1;
      }
   }
}
