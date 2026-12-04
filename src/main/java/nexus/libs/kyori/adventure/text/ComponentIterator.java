package nexus.libs.kyori.adventure.text;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Set;
import org.jetbrains.annotations.NotNull;

final class ComponentIterator implements Iterator<Component> {
   private Component component;
   private final ComponentIteratorType type;
   private final Set<ComponentIteratorFlag> flags;
   private final Deque<Component> deque;

   ComponentIterator(@NotNull Component var1, @NotNull ComponentIteratorType var2, @NotNull Set<ComponentIteratorFlag> var3) {
      this.component = var1;
      this.type = var2;
      this.flags = var3;
      this.deque = new ArrayDeque<>();
   }

   @Override
   public boolean hasNext() {
      return this.component != null || !this.deque.isEmpty();
   }

   public Component next() {
      if (this.component != null) {
         Component var1 = this.component;
         this.component = null;
         this.type.populate(var1, this.deque, this.flags);
         return var1;
      } else if (this.deque.isEmpty()) {
         throw new NoSuchElementException();
      } else {
         this.component = this.deque.poll();
         return this.next();
      }
   }
}
