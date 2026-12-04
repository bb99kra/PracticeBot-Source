package nexus.libs.kyori.adventure.nbt;

import java.util.Arrays;
import java.util.PrimitiveIterator.OfLong;
import java.util.function.LongConsumer;
import java.util.stream.LongStream;
import java.util.stream.Stream;
import nexus.libs.kyori.examination.ExaminableProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.Debug.Renderer;

@Renderer(
   text = "\"long[\" + this.value.length + \"]\"",
   childrenArray = "this.value",
   hasChildren = "this.value.length > 0"
)
final class LongArrayBinaryTagImpl extends ArrayBinaryTagImpl implements LongArrayBinaryTag {
   final long[] value;

   LongArrayBinaryTagImpl(long[] var1) {
      this.value = Arrays.copyOf(var1, var1.length);
   }

   @Override
   public long[] value() {
      return Arrays.copyOf(this.value, this.value.length);
   }

   @Override
   public int size() {
      return this.value.length;
   }

   @Override
   public long get(int var1) {
      checkIndex(var1, this.value.length);
      return this.value[var1];
   }

   @Override
   public OfLong iterator() {
      return new LongArrayBinaryTagImpl$1(this);
   }

   @Override
   public java.util.Spliterator.OfLong spliterator() {
      return Arrays.spliterator(this.value);
   }

   @NotNull
   @Override
   public LongStream stream() {
      return Arrays.stream(this.value);
   }

   @Override
   public void forEachLong(@NotNull LongConsumer var1) {
      int var2 = 0;

      for (int var3 = this.value.length; var2 < var3; var2++) {
         var1.accept(this.value[var2]);
      }
   }

   static long[] value(LongArrayBinaryTag var0) {
      return var0 instanceof LongArrayBinaryTagImpl ? ((LongArrayBinaryTagImpl)var0).value : var0.value();
   }

   @Override
   public boolean equals(@Nullable Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         LongArrayBinaryTagImpl var2 = (LongArrayBinaryTagImpl)var1;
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
}
