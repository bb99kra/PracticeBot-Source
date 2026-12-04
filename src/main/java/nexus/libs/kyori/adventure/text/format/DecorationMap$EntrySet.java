package nexus.libs.kyori.adventure.text.format;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map.Entry;
import org.jetbrains.annotations.NotNull;

final class DecorationMap$EntrySet extends AbstractSet<Entry<TextDecoration, TextDecoration$State>> {
   DecorationMap$EntrySet(DecorationMap var1) {
      this.this$0 = var1;
   }

   @NotNull
   @Override
   public Iterator<Entry<TextDecoration, TextDecoration$State>> iterator() {
      return new DecorationMap$EntrySet$1(this);
   }

   @Override
   public int size() {
      return DecorationMap.access$100();
   }
}
