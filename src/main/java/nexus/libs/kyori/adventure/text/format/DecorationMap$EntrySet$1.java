package nexus.libs.kyori.adventure.text.format;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.Map.Entry;

class DecorationMap$EntrySet$1 implements Iterator<Entry<TextDecoration, TextDecoration$State>> {
   private final Iterator<TextDecoration> decorations;
   private final Iterator<TextDecoration$State> states;

   DecorationMap$EntrySet$1(DecorationMap$EntrySet var1) {
      this.this$1 = var1;
      this.decorations = DecorationMap.access$000().iterator();
      this.states = this.this$1.this$0.values().iterator();
   }

   @Override
   public boolean hasNext() {
      return this.decorations.hasNext() && this.states.hasNext();
   }

   public Entry<TextDecoration, TextDecoration$State> next() {
      if (this.hasNext()) {
         return new SimpleImmutableEntry<>(this.decorations.next(), this.states.next());
      } else {
         throw new NoSuchElementException();
      }
   }
}
