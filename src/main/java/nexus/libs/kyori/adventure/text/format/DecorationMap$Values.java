package nexus.libs.kyori.adventure.text.format;

import java.util.AbstractCollection;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Spliterators;
import org.jetbrains.annotations.NotNull;

final class DecorationMap$Values extends AbstractCollection<TextDecoration$State> {
   DecorationMap$Values(DecorationMap var1) {
      this.this$0 = var1;
   }

   @NotNull
   @Override
   public Iterator<TextDecoration$State> iterator() {
      return Spliterators.iterator(Arrays.spliterator(this.toArray(DecorationMap.access$200())));
   }

   @Override
   public boolean isEmpty() {
      return false;
   }

   @Override
   public Object[] toArray() {
      Object[] var1 = new Object[DecorationMap.access$100()];

      for (int var2 = 0; var2 < DecorationMap.access$100(); var2++) {
         var1[var2] = this.this$0.get(DecorationMap.DECORATIONS[var2]);
      }

      return var1;
   }

   @Override
   public <T> T[] toArray(T[] var1) {
      if (var1.length < DecorationMap.access$100()) {
         return (T[])Arrays.copyOf(this.toArray(), DecorationMap.access$100(), (Class<? extends T[]>)var1.getClass());
      } else {
         System.arraycopy(this.toArray(), 0, var1, 0, DecorationMap.access$100());
         if (var1.length > DecorationMap.access$100()) {
            var1[DecorationMap.access$100()] = null;
         }

         return (T[])var1;
      }
   }

   @Override
   public boolean contains(Object var1) {
      return var1 instanceof TextDecoration$State && super.contains(var1);
   }

   @Override
   public int size() {
      return DecorationMap.access$100();
   }
}
