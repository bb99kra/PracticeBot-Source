package nexus.libs.kyori.adventure.nbt;

import java.util.Arrays;
import java.util.Iterator;
import java.util.stream.Stream;
import nexus.libs.kyori.examination.ExaminableProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.Debug.Renderer;

@Renderer(
   text = "\"byte[\" + this.value.length + \"]\"",
   childrenArray = "this.value",
   hasChildren = "this.value.length > 0"
)
final class ByteArrayBinaryTagImpl extends ArrayBinaryTagImpl implements ByteArrayBinaryTag {
   final byte[] value;

   ByteArrayBinaryTagImpl(byte[] var1) {
      this.value = Arrays.copyOf(var1, var1.length);
   }

   @Override
   public byte[] value() {
      return Arrays.copyOf(this.value, this.value.length);
   }

   @Override
   public int size() {
      return this.value.length;
   }

   @Override
   public byte get(int var1) {
      checkIndex(var1, this.value.length);
      return this.value[var1];
   }

   static byte[] value(ByteArrayBinaryTag var0) {
      return var0 instanceof ByteArrayBinaryTagImpl ? ((ByteArrayBinaryTagImpl)var0).value : var0.value();
   }

   @Override
   public boolean equals(@Nullable Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         ByteArrayBinaryTagImpl var2 = (ByteArrayBinaryTagImpl)var1;
         return Arrays.equals(this.value, var2.value);
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return Arrays.hashCode(this.value);
   }

   @NotNull
   @Override
   public Stream<? extends ExaminableProperty> examinableProperties() {
      return Stream.of(ExaminableProperty.of("value", this.value));
   }

   @Override
   public Iterator<Byte> iterator() {
      return new ByteArrayBinaryTagImpl$1(this);
   }
}
