package nexus.libs.kyori.adventure.text.format;

import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Spliterators;
import org.jetbrains.annotations.NotNull;

final class DecorationMap$KeySet extends AbstractSet<TextDecoration> {
   @Override
   public boolean contains(Object var1) {
      return var1 instanceof TextDecoration;
   }

   @Override
   public boolean isEmpty() {
      return false;
   }

   @Override
   public Object[] toArray() {
      return Arrays.copyOf(DecorationMap.DECORATIONS, DecorationMap.access$100(), Object[].class);
   }

   @Override
   public <T> T[] toArray(T[] var1) {
      if (var1.length < DecorationMap.access$100()) {
         return (T[])Arrays.copyOf(DecorationMap.DECORATIONS, DecorationMap.access$100(), (Class<? extends T[]>)var1.getClass());
      } else {
         System.arraycopy(DecorationMap.DECORATIONS, 0, var1, 0, DecorationMap.access$100());
         if (var1.length > DecorationMap.access$100()) {
            var1[DecorationMap.access$100()] = null;
         }

         return (T[])var1;
      }
   }

   @NotNull
   @Override
   public Iterator<TextDecoration> iterator() {
      return Spliterators.iterator(Arrays.spliterator(DecorationMap.DECORATIONS));
   }

   @Override
   public int size() {
      return DecorationMap.access$100();
   }
}
