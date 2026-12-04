package nexus.libs.kyori.adventure.nbt;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.Map.Entry;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Stream;
import java.util.stream.Collector.Characteristics;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.ApiStatus.NonExtendable;

@NonExtendable
public interface CompoundBinaryTag extends Iterable<Entry<String, ? extends BinaryTag>>, BinaryTag, CompoundTagSetter<CompoundBinaryTag> {
   @NotNull
   static CompoundBinaryTag empty() {
      return CompoundBinaryTagImpl.EMPTY;
   }

   @NotNull
   static CompoundBinaryTag from(@NotNull Map<String, ? extends BinaryTag> var0) {
      return (CompoundBinaryTag)(var0.isEmpty() ? empty() : new CompoundBinaryTagImpl(new HashMap<>(var0)));
   }

   @NotNull
   static Collector<Entry<String, ? extends BinaryTag>, ?, CompoundBinaryTag> toCompoundTag() {
      return toCompoundTag(Entry::getKey, Entry::getValue);
   }

   @NotNull
   static <T> Collector<T, ?, CompoundBinaryTag> toCompoundTag(@NotNull Function<T, String> var0, @NotNull Function<T, ? extends BinaryTag> var1) {
      Objects.requireNonNull(var0, "keyLens");
      Objects.requireNonNull(var1, "valueLens");
      return Collector.of(
         CompoundBinaryTag::builder,
         (var2, var3) -> var2.put((String)var0.apply(var3), (BinaryTag)var1.apply(var3)),
         (var0x, var1x) -> var0x.put(var1x.build()),
         CompoundBinaryTag$Builder::build,
         Characteristics.UNORDERED
      );
   }

   @NotNull
   static Collector<Entry<String, ? extends BinaryTag>, ?, CompoundBinaryTag> toCompoundTag(@NotNull CompoundBinaryTag var0) {
      return toCompoundTag(var0, Entry::getKey, Entry::getValue);
   }

   @NotNull
   static <T> Collector<T, ?, CompoundBinaryTag> toCompoundTag(
      @NotNull CompoundBinaryTag var0, @NotNull Function<T, String> var1, @NotNull Function<T, ? extends BinaryTag> var2
   ) {
      Objects.requireNonNull(var0, "initial");
      Objects.requireNonNull(var1, "keyLens");
      Objects.requireNonNull(var2, "valueLens");
      return Collector.of(
         () -> builder().put(var0),
         (var2x, var3) -> var2x.put((String)var1.apply(var3), (BinaryTag)var2.apply(var3)),
         (var0x, var1x) -> var0x.put(var1x.build()),
         CompoundBinaryTag$Builder::build,
         Characteristics.UNORDERED
      );
   }

   @NotNull
   static CompoundBinaryTag$Builder builder() {
      return new CompoundTagBuilder();
   }

   @NotNull
   static CompoundBinaryTag$Builder builder(int var0) {
      return new CompoundTagBuilder(var0);
   }

   @NotNull
   @Override
   default BinaryTagType<CompoundBinaryTag> type() {
      return BinaryTagTypes.COMPOUND;
   }

   boolean contains(@NotNull String var1);

   boolean contains(@NotNull String var1, @NotNull BinaryTagType<?> var2);

   @NotNull
   Set<String> keySet();

   @Nullable
   BinaryTag get(String var1);

   int size();

   boolean isEmpty();

   default boolean getBoolean(@NotNull String var1) {
      return this.getBoolean(var1, false);
   }

   default boolean getBoolean(@NotNull String var1, boolean var2) {
      BinaryTag var3 = this.get(var1);
      return var3 instanceof ByteBinaryTag ? ((ByteBinaryTag)var3).value() != 0 : var2;
   }

   default byte getByte(@NotNull String var1) {
      return this.getByte(var1, (byte)0);
   }

   byte getByte(@NotNull String var1, byte var2);

   default short getShort(@NotNull String var1) {
      return this.getShort(var1, (short)0);
   }

   short getShort(@NotNull String var1, short var2);

   default int getInt(@NotNull String var1) {
      return this.getInt(var1, 0);
   }

   int getInt(@NotNull String var1, int var2);

   default long getLong(@NotNull String var1) {
      return this.getLong(var1, 0L);
   }

   long getLong(@NotNull String var1, long var2);

   default float getFloat(@NotNull String var1) {
      return this.getFloat(var1, 0.0F);
   }

   float getFloat(@NotNull String var1, float var2);

   default double getDouble(@NotNull String var1) {
      return this.getDouble(var1, 0.0);
   }

   double getDouble(@NotNull String var1, double var2);

   byte[] getByteArray(@NotNull String var1);

   @Contract("_, !null -> !null")
   byte[] getByteArray(@NotNull String var1, byte[] var2);

   @NotNull
   default String getString(@NotNull String var1) {
      return this.getString(var1, "");
   }

   @Contract("_, !null -> !null")
   @Nullable
   String getString(@NotNull String var1, @Nullable String var2);

   @NotNull
   default ListBinaryTag getList(@NotNull String var1) {
      return this.getList(var1, ListBinaryTag.empty());
   }

   @Contract("_, !null -> !null")
   @Nullable
   ListBinaryTag getList(@NotNull String var1, @Nullable ListBinaryTag var2);

   @NotNull
   default ListBinaryTag getList(@NotNull String var1, @NotNull BinaryTagType<? extends BinaryTag> var2) {
      return this.getList(var1, var2, ListBinaryTag.empty());
   }

   @Contract("_, _, !null -> !null")
   @Nullable
   ListBinaryTag getList(@NotNull String var1, @NotNull BinaryTagType<? extends BinaryTag> var2, @Nullable ListBinaryTag var3);

   @NotNull
   default CompoundBinaryTag getCompound(@NotNull String var1) {
      return this.getCompound(var1, empty());
   }

   @Contract("_, !null -> !null")
   @Nullable
   CompoundBinaryTag getCompound(@NotNull String var1, @Nullable CompoundBinaryTag var2);

   int[] getIntArray(@NotNull String var1);

   @Contract("_, !null -> !null")
   int[] getIntArray(@NotNull String var1, int[] var2);

   long[] getLongArray(@NotNull String var1);

   @Contract("_, !null -> !null")
   long[] getLongArray(@NotNull String var1, long[] var2);

   Stream<Entry<String, ? extends BinaryTag>> stream();
}
