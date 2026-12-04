package nexus.libs.kyori.adventure.nbt;

import java.util.Iterator;

class ByteArrayBinaryTagImpl$1 implements Iterator<Byte> {
   private int index;

   ByteArrayBinaryTagImpl$1(ByteArrayBinaryTagImpl var1) {
      this.this$0 = var1;
   }

   @Override
   public boolean hasNext() {
      return this.index < this.this$0.value.length - 1;
   }

   public Byte next() {
      return this.this$0.value[this.index++];
   }
}
