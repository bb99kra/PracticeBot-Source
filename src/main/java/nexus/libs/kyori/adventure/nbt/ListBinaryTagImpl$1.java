package nexus.libs.kyori.adventure.nbt;

import java.util.Iterator;
import java.util.function.Consumer;

class ListBinaryTagImpl$1 implements Iterator<BinaryTag> {
   ListBinaryTagImpl$1(ListBinaryTagImpl var1, Iterator var2) {
      this.this$0 = var1;
      this.val$iterator = var2;
   }

   @Override
   public boolean hasNext() {
      return this.val$iterator.hasNext();
   }

   public BinaryTag next() {
      return (BinaryTag)this.val$iterator.next();
   }

   @Override
   public void forEachRemaining(Consumer<? super BinaryTag> var1) {
      this.val$iterator.forEachRemaining(var1);
   }
}
