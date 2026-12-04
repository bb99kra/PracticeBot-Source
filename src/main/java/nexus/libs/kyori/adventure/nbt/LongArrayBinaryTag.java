package nexus.libs.kyori.adventure.nbt;

import java.util.PrimitiveIterator.OfLong;
import java.util.function.LongConsumer;
import java.util.stream.LongStream;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.ApiStatus.NonExtendable;
import org.jetbrains.annotations.ApiStatus.ScheduledForRemoval;

@NonExtendable
public interface LongArrayBinaryTag extends Iterable<Long>, ArrayBinaryTag {
   @NotNull
   static LongArrayBinaryTag longArrayBinaryTag(long... var0) {
      return new LongArrayBinaryTagImpl(var0);
   }

   @Deprecated
   @ScheduledForRemoval(
      inVersion = "5.0.0"
   )
   @NotNull
   static LongArrayBinaryTag of(long... var0) {
      return new LongArrayBinaryTagImpl(var0);
   }

   @NotNull
   @Override
   default BinaryTagType<LongArrayBinaryTag> type() {
      return BinaryTagTypes.LONG_ARRAY;
   }

   long[] value();

   int size();

   long get(int var1);

   OfLong iterator();

   java.util.Spliterator.OfLong spliterator();

   @NotNull
   LongStream stream();

   void forEachLong(@NotNull LongConsumer var1);
}
