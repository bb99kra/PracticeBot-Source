package nexus.libs.kyori.adventure.nbt;

import java.util.NoSuchElementException;
import java.util.PrimitiveIterator.OfInt;

class IntArrayBinaryTagImpl$1 implements OfInt {
   private int index;

   IntArrayBinaryTagImpl$1(IntArrayBinaryTagImpl var1) {
      this.this$0 = var1;
   }

   @Override
   public boolean hasNext() {
      return this.index < this.this$0.value.length - 1;
   }

   @Override
   public int nextInt() {
      if (!this.hasNext()) {
         throw new NoSuchElementException();
      } else {
         return this.this$0.value[this.index++];
      }
   }
}
