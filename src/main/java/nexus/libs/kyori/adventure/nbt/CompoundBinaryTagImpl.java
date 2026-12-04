package nexus.libs.kyori.adventure.nbt;

import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.Map.Entry;
import java.util.function.Consumer;
import java.util.stream.Stream;
import nexus.libs.kyori.examination.ExaminableProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.Debug.Renderer;

@Renderer(
   text = "\"CompoundBinaryTag[length=\" + this.tags.size() + \"]\"",
   childrenArray = "this.tags.entrySet().toArray()",
   hasChildren = "!this.tags.isEmpty()"
)
final class CompoundBinaryTagImpl extends AbstractBinaryTag implements CompoundBinaryTag {
   static final CompoundBinaryTag EMPTY = new CompoundBinaryTagImpl(Collections.emptyMap());
   private final Map<String, BinaryTag> tags;
   private final int hashCode;

   CompoundBinaryTagImpl(Map<String, BinaryTag> var1) {
      this.tags = Collections.unmodifiableMap(var1);
      this.hashCode = var1.hashCode();
   }

   @Override
   public boolean contains(@NotNull String var1) {
      return this.tags.containsKey(var1);
   }

   @Override
   public boolean contains(@NotNull String var1, @NotNull BinaryTagType<?> var2) {
      BinaryTag var3 = this.tags.get(Objects.requireNonNull(var1, "key"));
      return var3 != null && Objects.requireNonNull(var2, "type").test(var3.type());
   }

   @NotNull
   @Override
   public Set<String> keySet() {
      return Collections.unmodifiableSet(this.tags.keySet());
   }

   @Nullable
   @Override
   public BinaryTag get(String var1) {
      return this.tags.get(var1);
   }

   @Override
   public int size() {
      return this.tags.size();
   }

   @Override
   public boolean isEmpty() {
      return this.tags.isEmpty();
   }

   @NotNull
   public CompoundBinaryTag put(@NotNull String var1, @NotNull BinaryTag var2) {
      return this.edit(var2x -> var2x.put(var1, var2));
   }

   @NotNull
   public CompoundBinaryTag put(@NotNull CompoundBinaryTag var1) {
      return this.edit(var1x -> {
         for (String var3 : var1.keySet()) {
            var1x.put(var3, var1.get(var3));
         }
      });
   }

   @NotNull
   public CompoundBinaryTag put(@NotNull Map<String, ? extends BinaryTag> var1) {
      return this.edit(var1x -> var1x.putAll(var1));
   }

   @NotNull
   public CompoundBinaryTag remove(@NotNull String var1, @Nullable Consumer<? super BinaryTag> var2) {
      return (CompoundBinaryTag)(!this.tags.containsKey(var1) ? this : this.edit(var2x -> {
         BinaryTag var3 = var2x.remove(var1);
         if (var2 != null) {
            var2.accept(var3);
         }
      }));
   }

   @Override
   public byte getByte(@NotNull String var1, byte var2) {
      return this.contains(var1, BinaryTagTypes.BYTE) ? ((NumberBinaryTag)this.tags.get(var1)).byteValue() : var2;
   }

   @Override
   public short getShort(@NotNull String var1, short var2) {
      return this.contains(var1, BinaryTagTypes.SHORT) ? ((NumberBinaryTag)this.tags.get(var1)).shortValue() : var2;
   }

   @Override
   public int getInt(@NotNull String var1, int var2) {
      return this.contains(var1, BinaryTagTypes.INT) ? ((NumberBinaryTag)this.tags.get(var1)).intValue() : var2;
   }

   @Override
   public long getLong(@NotNull String var1, long var2) {
      return this.contains(var1, BinaryTagTypes.LONG) ? ((NumberBinaryTag)this.tags.get(var1)).longValue() : var2;
   }

   @Override
   public float getFloat(@NotNull String var1, float var2) {
      return this.contains(var1, BinaryTagTypes.FLOAT) ? ((NumberBinaryTag)this.tags.get(var1)).floatValue() : var2;
   }

   @Override
   public double getDouble(@NotNull String var1, double var2) {
      return this.contains(var1, BinaryTagTypes.DOUBLE) ? ((NumberBinaryTag)this.tags.get(var1)).doubleValue() : var2;
   }

   @Override
   public byte[] getByteArray(@NotNull String var1) {
      return this.contains(var1, BinaryTagTypes.BYTE_ARRAY) ? ((ByteArrayBinaryTag)this.tags.get(var1)).value() : new byte[0];
   }

   @Override
   public byte[] getByteArray(@NotNull String var1, byte[] var2) {
      return this.contains(var1, BinaryTagTypes.BYTE_ARRAY) ? ((ByteArrayBinaryTag)this.tags.get(var1)).value() : var2;
   }

   @NotNull
   @Override
   public String getString(@NotNull String var1, @NotNull String var2) {
      return this.contains(var1, BinaryTagTypes.STRING) ? ((StringBinaryTag)this.tags.get(var1)).value() : var2;
   }

   @NotNull
   @Override
   public ListBinaryTag getList(@NotNull String var1, @NotNull ListBinaryTag var2) {
      return this.contains(var1, BinaryTagTypes.LIST) ? (ListBinaryTag)this.tags.get(var1) : var2;
   }

   @NotNull
   @Override
   public ListBinaryTag getList(@NotNull String var1, @NotNull BinaryTagType<? extends BinaryTag> var2, @NotNull ListBinaryTag var3) {
      if (this.contains(var1, BinaryTagTypes.LIST)) {
         ListBinaryTag var4 = (ListBinaryTag)this.tags.get(var1);
         if (var2.test(var4.elementType())) {
            return var4;
         }
      }

      return var3;
   }

   @NotNull
   @Override
   public CompoundBinaryTag getCompound(@NotNull String var1, @NotNull CompoundBinaryTag var2) {
      return this.contains(var1, BinaryTagTypes.COMPOUND) ? (CompoundBinaryTag)this.tags.get(var1) : var2;
   }

   @Override
   public int[] getIntArray(@NotNull String var1) {
      return this.contains(var1, BinaryTagTypes.INT_ARRAY) ? ((IntArrayBinaryTag)this.tags.get(var1)).value() : new int[0];
   }

   @Override
   public int[] getIntArray(@NotNull String var1, int[] var2) {
      return this.contains(var1, BinaryTagTypes.INT_ARRAY) ? ((IntArrayBinaryTag)this.tags.get(var1)).value() : var2;
   }

   @Override
   public long[] getLongArray(@NotNull String var1) {
      return this.contains(var1, BinaryTagTypes.LONG_ARRAY) ? ((LongArrayBinaryTag)this.tags.get(var1)).value() : new long[0];
   }

   @Override
   public long[] getLongArray(@NotNull String var1, long[] var2) {
      return this.contains(var1, BinaryTagTypes.LONG_ARRAY) ? ((LongArrayBinaryTag)this.tags.get(var1)).value() : var2;
   }

   @Override
   public Stream<Entry<String, ? extends BinaryTag>> stream() {
      return this.tags.entrySet().stream();
   }

   private CompoundBinaryTag edit(Consumer<Map<String, BinaryTag>> var1) {
      HashMap var2 = new HashMap<>(this.tags);
      var1.accept(var2);
      return new CompoundBinaryTagImpl(new HashMap<>(var2));
   }

   @Override
   public boolean equals(Object var1) {
      return this == var1 || var1 instanceof CompoundBinaryTagImpl && this.tags.equals(((CompoundBinaryTagImpl)var1).tags);
   }

   @Override
   public int hashCode() {
      return this.hashCode;
   }

   @NotNull
   @Override
   public Stream<? extends ExaminableProperty> examinableProperties() {
      return Stream.of(ExaminableProperty.of("tags", this.tags));
   }

   @NotNull
   @Override
   public Iterator<Entry<String, ? extends BinaryTag>> iterator() {
      return this.tags.entrySet().iterator();
   }

   @Override
   public void forEach(@NotNull Consumer<? super Entry<String, ? extends BinaryTag>> var1) {
      this.tags.entrySet().forEach(Objects.requireNonNull(var1, "action"));
   }
}
