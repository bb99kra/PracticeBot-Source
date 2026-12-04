package nexus.libs.kyori.adventure.nbt;

import java.util.NoSuchElementException;
import java.util.PrimitiveIterator.OfLong;

class LongArrayBinaryTagImpl$1 implements OfLong {
   private int index;

   LongArrayBinaryTagImpl$1(LongArrayBinaryTagImpl var1) {
      this.this$0 = var1;
   }

   @Override
   public boolean hasNext() {
      return this.index < this.this$0.value.length - 1;
   }

   @Override
   public long nextLong() {
      if (!this.hasNext()) {
         throw new NoSuchElementException();
      } else {
         return this.this$0.value[this.index++];
      }
   }
}
