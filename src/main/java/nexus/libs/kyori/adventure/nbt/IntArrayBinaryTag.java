package nexus.libs.kyori.adventure.nbt;

import java.util.PrimitiveIterator.OfInt;
import java.util.function.IntConsumer;
import java.util.stream.IntStream;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.ApiStatus.NonExtendable;
import org.jetbrains.annotations.ApiStatus.ScheduledForRemoval;

@NonExtendable
public interface IntArrayBinaryTag extends Iterable<Integer>, ArrayBinaryTag {
   @NotNull
   static IntArrayBinaryTag intArrayBinaryTag(int... var0) {
      return new IntArrayBinaryTagImpl(var0);
   }

   @Deprecated
   @ScheduledForRemoval(
      inVersion = "5.0.0"
   )
   @NotNull
   static IntArrayBinaryTag of(int... var0) {
      return new IntArrayBinaryTagImpl(var0);
   }

   @NotNull
   @Override
   default BinaryTagType<IntArrayBinaryTag> type() {
      return BinaryTagTypes.INT_ARRAY;
   }

   int[] value();

   int size();

   int get(int var1);

   OfInt iterator();

   java.util.Spliterator.OfInt spliterator();

   @NotNull
   IntStream stream();

   void forEachInt(@NotNull IntConsumer var1);
}
