package nexus.libs.kyori.adventure.nbt;

import java.util.Arrays;
import java.util.PrimitiveIterator.OfInt;
import java.util.function.IntConsumer;
import java.util.stream.IntStream;
import java.util.stream.Stream;
import nexus.libs.kyori.examination.ExaminableProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.Debug.Renderer;

@Renderer(
   text = "\"int[\" + this.value.length + \"]\"",
   childrenArray = "this.value",
   hasChildren = "this.value.length > 0"
)
final class IntArrayBinaryTagImpl extends ArrayBinaryTagImpl implements IntArrayBinaryTag {
   final int[] value;

   IntArrayBinaryTagImpl(int... var1) {
      this.value = Arrays.copyOf(var1, var1.length);
   }

   @Override
   public int[] value() {
      return Arrays.copyOf(this.value, this.value.length);
   }

   @Override
   public int size() {
      return this.value.length;
   }

   @Override
   public int get(int var1) {
      checkIndex(var1, this.value.length);
      return this.value[var1];
   }

   @Override
   public OfInt iterator() {
      return new IntArrayBinaryTagImpl$1(this);
   }

   @Override
   public java.util.Spliterator.OfInt spliterator() {
      return Arrays.spliterator(this.value);
   }

   @NotNull
   @Override
   public IntStream stream() {
      return Arrays.stream(this.value);
   }

   @Override
   public void forEachInt(@NotNull IntConsumer var1) {
      int var2 = 0;

      for (int var3 = this.value.length; var2 < var3; var2++) {
         var1.accept(this.value[var2]);
      }
   }

   static int[] value(IntArrayBinaryTag var0) {
      return var0 instanceof IntArrayBinaryTagImpl ? ((IntArrayBinaryTagImpl)var0).value : var0.value();
   }

   @Override
   public boolean equals(@Nullable Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         IntArrayBinaryTagImpl var2 = (IntArrayBinaryTagImpl)var1;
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
