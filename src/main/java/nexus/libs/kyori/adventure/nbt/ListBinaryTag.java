package nexus.libs.kyori.adventure.nbt;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.stream.Collector;
import java.util.stream.Stream;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.ApiStatus.NonExtendable;
import org.jetbrains.annotations.ApiStatus.ScheduledForRemoval;

@NonExtendable
public interface ListBinaryTag extends Iterable<BinaryTag>, BinaryTag, ListTagSetter<ListBinaryTag, BinaryTag> {
   @NotNull
   static ListBinaryTag empty() {
      return ListBinaryTagImpl.EMPTY;
   }

   @NotNull
   static ListBinaryTag from(@NotNull Iterable<? extends BinaryTag> var0) {
      return builder().add(var0).build();
   }

   @NotNull
   static ListBinaryTag$Builder<BinaryTag> builder() {
      return new ListTagBuilder<>(false);
   }

   @NotNull
   static ListBinaryTag$Builder<BinaryTag> builder(int var0) {
      return new ListTagBuilder<>(false, var0);
   }

   @NotNull
   static ListBinaryTag$Builder<BinaryTag> heterogeneousListBinaryTag() {
      return new ListTagBuilder<>(true);
   }

   @NotNull
   static ListBinaryTag$Builder<BinaryTag> heterogeneousListBinaryTag(int var0) {
      return new ListTagBuilder<>(true, var0);
   }

   @NotNull
   static <T extends BinaryTag> ListBinaryTag$Builder<T> builder(@NotNull BinaryTagType<T> var0) {
      if (var0 == BinaryTagTypes.END) {
         throw new IllegalArgumentException("Cannot create a list of " + BinaryTagTypes.END);
      } else {
         return new ListTagBuilder<>(false, var0);
      }
   }

   @NotNull
   static <T extends BinaryTag> ListBinaryTag$Builder<T> builder(@NotNull BinaryTagType<T> var0, int var1) {
      if (var0 == BinaryTagTypes.END) {
         throw new IllegalArgumentException("Cannot create a list of " + BinaryTagTypes.END);
      } else {
         return new ListTagBuilder<>(false, var0, var1);
      }
   }

   @NotNull
   static ListBinaryTag listBinaryTag(@NotNull BinaryTagType<? extends BinaryTag> var0, @NotNull List<BinaryTag> var1) {
      if (var1.isEmpty()) {
         return empty();
      } else if (var0 == BinaryTagTypes.END) {
         throw new IllegalArgumentException("Cannot create a list of " + BinaryTagTypes.END);
      } else {
         ListBinaryTagImpl.validateTagType(var1, var0 == BinaryTagTypes.LIST_WILDCARD);
         return new ListBinaryTagImpl(var0, var0 == BinaryTagTypes.LIST_WILDCARD, new ArrayList<>(var1));
      }
   }

   @Deprecated
   @ScheduledForRemoval(
      inVersion = "5.0.0"
   )
   @NotNull
   static ListBinaryTag of(@NotNull BinaryTagType<? extends BinaryTag> var0, @NotNull List<BinaryTag> var1) {
      return listBinaryTag(var0, var1);
   }

   @NotNull
   static Collector<BinaryTag, ?, ListBinaryTag> toListTag() {
      return toListTag(null);
   }

   @NotNull
   static Collector<BinaryTag, ?, ListBinaryTag> toListTag(@Nullable ListBinaryTag var0) {
      return Collector.of(
         var0 == null ? ListBinaryTag::builder : () -> builder().add(var0),
         ListTagSetter::add,
         (var0x, var1) -> var0x.add(var1.build()),
         ListBinaryTag$Builder::build
      );
   }

   @NotNull
   @Override
   default BinaryTagType<ListBinaryTag> type() {
      return BinaryTagTypes.LIST;
   }

   @Deprecated
   @NotNull
   default BinaryTagType<? extends BinaryTag> listType() {
      return this.elementType();
   }

   @NotNull
   BinaryTagType<? extends BinaryTag> elementType();

   int size();

   boolean isEmpty();

   @NotNull
   BinaryTag get(int var1);

   @NotNull
   ListBinaryTag set(int var1, @NotNull BinaryTag var2, @Nullable Consumer<? super BinaryTag> var3);

   @NotNull
   ListBinaryTag remove(int var1, @Nullable Consumer<? super BinaryTag> var2);

   default byte getByte(int var1) {
      return this.getByte(var1, (byte)0);
   }

   default byte getByte(int var1, byte var2) {
      BinaryTag var3 = this.get(var1);
      return var3.type().numeric() ? ((NumberBinaryTag)var3).byteValue() : var2;
   }

   default short getShort(int var1) {
      return this.getShort(var1, (short)0);
   }

   default short getShort(int var1, short var2) {
      BinaryTag var3 = this.get(var1);
      return var3.type().numeric() ? ((NumberBinaryTag)var3).shortValue() : var2;
   }

   default int getInt(int var1) {
      return this.getInt(var1, 0);
   }

   default int getInt(int var1, int var2) {
      BinaryTag var3 = this.get(var1);
      return var3.type().numeric() ? ((NumberBinaryTag)var3).intValue() : var2;
   }

   default long getLong(int var1) {
      return this.getLong(var1, 0L);
   }

   default long getLong(int var1, long var2) {
      BinaryTag var4 = this.get(var1);
      return var4.type().numeric() ? ((NumberBinaryTag)var4).longValue() : var2;
   }

   default float getFloat(int var1) {
      return this.getFloat(var1, 0.0F);
   }

   default float getFloat(int var1, float var2) {
      BinaryTag var3 = this.get(var1);
      return var3.type().numeric() ? ((NumberBinaryTag)var3).floatValue() : var2;
   }

   default double getDouble(int var1) {
      return this.getDouble(var1, 0.0);
   }

   default double getDouble(int var1, double var2) {
      BinaryTag var4 = this.get(var1);
      return var4.type().numeric() ? ((NumberBinaryTag)var4).doubleValue() : var2;
   }

   default byte[] getByteArray(int var1) {
      BinaryTag var2 = this.get(var1);
      return var2.type() == BinaryTagTypes.BYTE_ARRAY ? ((ByteArrayBinaryTag)var2).value() : new byte[0];
   }

   @Contract("_, !null -> !null")
   default byte[] getByteArray(int var1, byte[] var2) {
      BinaryTag var3 = this.get(var1);
      return var3.type() == BinaryTagTypes.BYTE_ARRAY ? ((ByteArrayBinaryTag)var3).value() : var2;
   }

   @NotNull
   default String getString(int var1) {
      return this.getString(var1, "");
   }

   @Contract("_, !null -> !null")
   @Nullable
   default String getString(int var1, @Nullable String var2) {
      BinaryTag var3 = this.get(var1);
      return var3.type() == BinaryTagTypes.STRING ? ((StringBinaryTag)var3).value() : var2;
   }

   @NotNull
   default ListBinaryTag getList(int var1) {
      return this.getList(var1, null, empty());
   }

   @NotNull
   default ListBinaryTag getList(int var1, @Nullable BinaryTagType<?> var2) {
      return this.getList(var1, var2, empty());
   }

   @Contract("_, !null -> !null")
   @Nullable
   default ListBinaryTag getList(int var1, @Nullable ListBinaryTag var2) {
      return this.getList(var1, null, var2);
   }

   @Contract("_, _, !null -> !null")
   @Nullable
   default ListBinaryTag getList(int var1, @Nullable BinaryTagType<?> var2, @Nullable ListBinaryTag var3) {
      BinaryTag var4 = this.get(var1);
      if (var4.type() == BinaryTagTypes.LIST) {
         ListBinaryTag var5 = (ListBinaryTag)var4;
         if (var2 == null || var5.elementType() == var2) {
            return var5;
         }
      }

      return var3;
   }

   @NotNull
   default CompoundBinaryTag getCompound(int var1) {
      return this.getCompound(var1, CompoundBinaryTag.empty());
   }

   @Contract("_, !null -> !null")
   @Nullable
   default CompoundBinaryTag getCompound(int var1, @Nullable CompoundBinaryTag var2) {
      BinaryTag var3 = this.get(var1);
      return var3.type() == BinaryTagTypes.COMPOUND ? (CompoundBinaryTag)var3 : var2;
   }

   default int[] getIntArray(int var1) {
      BinaryTag var2 = this.get(var1);
      return var2.type() == BinaryTagTypes.INT_ARRAY ? ((IntArrayBinaryTag)var2).value() : new int[0];
   }

   @Contract("_, !null -> !null")
   default int[] getIntArray(int var1, int[] var2) {
      BinaryTag var3 = this.get(var1);
      return var3.type() == BinaryTagTypes.INT_ARRAY ? ((IntArrayBinaryTag)var3).value() : var2;
   }

   default long[] getLongArray(int var1) {
      BinaryTag var2 = this.get(var1);
      return var2.type() == BinaryTagTypes.LONG_ARRAY ? ((LongArrayBinaryTag)var2).value() : new long[0];
   }

   @Contract("_, !null -> !null")
   default long[] getLongArray(int var1, long[] var2) {
      BinaryTag var3 = this.get(var1);
      return var3.type() == BinaryTagTypes.LONG_ARRAY ? ((LongArrayBinaryTag)var3).value() : var2;
   }

   @NotNull
   Stream<BinaryTag> stream();

   @NotNull
   ListBinaryTag unwrapHeterogeneity();

   @NotNull
   ListBinaryTag wrapHeterogeneity();
}
