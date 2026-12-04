/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.ApiStatus$NonExtendable
 *  org.jetbrains.annotations.Contract
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.nbt;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Stream;
import nexus.libs.kyori.adventure.nbt.BinaryTag;
import nexus.libs.kyori.adventure.nbt.BinaryTagType;
import nexus.libs.kyori.adventure.nbt.BinaryTagTypes;
import nexus.libs.kyori.adventure.nbt.ByteBinaryTag;
import nexus.libs.kyori.adventure.nbt.CompoundBinaryTag$Builder;
import nexus.libs.kyori.adventure.nbt.CompoundBinaryTagImpl;
import nexus.libs.kyori.adventure.nbt.CompoundTagBuilder;
import nexus.libs.kyori.adventure.nbt.CompoundTagSetter;
import nexus.libs.kyori.adventure.nbt.ListBinaryTag;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ApiStatus.NonExtendable
public interface CompoundBinaryTag
extends Iterable<Map.Entry<String, ? extends BinaryTag>>,
BinaryTag,
CompoundTagSetter<CompoundBinaryTag> {
    @NotNull
    public static CompoundBinaryTag empty() {
        return CompoundBinaryTagImpl.EMPTY;
    }

    @NotNull
    public static CompoundBinaryTag from(@NotNull Map<String, ? extends BinaryTag> map) {
        if (map.isEmpty()) {
            return CompoundBinaryTag.empty();
        }
        return new CompoundBinaryTagImpl(new HashMap<String, BinaryTag>(map));
    }

    @NotNull
    public static Collector<Map.Entry<String, ? extends BinaryTag>, ?, CompoundBinaryTag> toCompoundTag() {
        return CompoundBinaryTag.toCompoundTag(Map.Entry::getKey, Map.Entry::getValue);
    }

    @NotNull
    public static <T> Collector<T, ?, CompoundBinaryTag> toCompoundTag(@NotNull Function<T, String> function, @NotNull Function<T, ? extends BinaryTag> function2) {
        Objects.requireNonNull(function, "keyLens");
        Objects.requireNonNull(function2, "valueLens");
        return Collector.of(CompoundBinaryTag::builder, (compoundBinaryTag$Builder, object) -> compoundBinaryTag$Builder.put((String)function.apply(object), (BinaryTag)function2.apply(object)), (compoundBinaryTag$Builder, compoundBinaryTag$Builder2) -> (CompoundBinaryTag$Builder)compoundBinaryTag$Builder.put(compoundBinaryTag$Builder2.build()), CompoundBinaryTag$Builder::build, Collector.Characteristics.UNORDERED);
    }

    @NotNull
    public static Collector<Map.Entry<String, ? extends BinaryTag>, ?, CompoundBinaryTag> toCompoundTag(@NotNull CompoundBinaryTag compoundBinaryTag) {
        return CompoundBinaryTag.toCompoundTag(compoundBinaryTag, Map.Entry::getKey, Map.Entry::getValue);
    }

    @NotNull
    public static <T> Collector<T, ?, CompoundBinaryTag> toCompoundTag(@NotNull CompoundBinaryTag compoundBinaryTag, @NotNull Function<T, String> function, @NotNull Function<T, ? extends BinaryTag> function2) {
        Objects.requireNonNull(compoundBinaryTag, "initial");
        Objects.requireNonNull(function, "keyLens");
        Objects.requireNonNull(function2, "valueLens");
        return Collector.of(() -> (CompoundBinaryTag$Builder)CompoundBinaryTag.builder().put(compoundBinaryTag), (compoundBinaryTag$Builder, object) -> compoundBinaryTag$Builder.put((String)function.apply(object), (BinaryTag)function2.apply(object)), (compoundBinaryTag$Builder, compoundBinaryTag$Builder2) -> (CompoundBinaryTag$Builder)compoundBinaryTag$Builder.put(compoundBinaryTag$Builder2.build()), CompoundBinaryTag$Builder::build, Collector.Characteristics.UNORDERED);
    }

    @NotNull
    public static CompoundBinaryTag$Builder builder() {
        return new CompoundTagBuilder();
    }

    @NotNull
    public static CompoundBinaryTag$Builder builder(int n2) {
        return new CompoundTagBuilder(n2);
    }

    @NotNull
    default public BinaryTagType<CompoundBinaryTag> type() {
        return BinaryTagTypes.COMPOUND;
    }

    public boolean contains(@NotNull String var1);

    public boolean contains(@NotNull String var1, @NotNull BinaryTagType<?> var2);

    @NotNull
    public Set<String> keySet();

    @Nullable
    public BinaryTag get(String var1);

    public int size();

    public boolean isEmpty();

    default public boolean getBoolean(@NotNull String string) {
        return this.getBoolean(string, false);
    }

    default public boolean getBoolean(@NotNull String string, boolean bl2) {
        BinaryTag binaryTag = this.get(string);
        if (binaryTag instanceof ByteBinaryTag) {
            return ((ByteBinaryTag)binaryTag).value() != 0;
        }
        return bl2;
    }

    default public byte getByte(@NotNull String string) {
        return this.getByte(string, (byte)0);
    }

    public byte getByte(@NotNull String var1, byte var2);

    default public short getShort(@NotNull String string) {
        return this.getShort(string, (short)0);
    }

    public short getShort(@NotNull String var1, short var2);

    default public int getInt(@NotNull String string) {
        return this.getInt(string, 0);
    }

    public int getInt(@NotNull String var1, int var2);

    default public long getLong(@NotNull String string) {
        return this.getLong(string, 0L);
    }

    public long getLong(@NotNull String var1, long var2);

    default public float getFloat(@NotNull String string) {
        return this.getFloat(string, 0.0f);
    }

    public float getFloat(@NotNull String var1, float var2);

    default public double getDouble(@NotNull String string) {
        return this.getDouble(string, 0.0);
    }

    public double getDouble(@NotNull String var1, double var2);

    public byte[] getByteArray(@NotNull String var1);

    @Contract(value="_, !null -> !null")
    public byte[] getByteArray(@NotNull String var1, byte[] var2);

    @NotNull
    default public String getString(@NotNull String string) {
        return this.getString(string, "");
    }

    @Contract(value="_, !null -> !null")
    @Nullable
    public String getString(@NotNull String var1, @Nullable String var2);

    @NotNull
    default public ListBinaryTag getList(@NotNull String string) {
        return this.getList(string, ListBinaryTag.empty());
    }

    @Contract(value="_, !null -> !null")
    @Nullable
    public ListBinaryTag getList(@NotNull String var1, @Nullable ListBinaryTag var2);

    @NotNull
    default public ListBinaryTag getList(@NotNull String string, @NotNull BinaryTagType<? extends BinaryTag> binaryTagType) {
        return this.getList(string, binaryTagType, ListBinaryTag.empty());
    }

    @Contract(value="_, _, !null -> !null")
    @Nullable
    public ListBinaryTag getList(@NotNull String var1, @NotNull BinaryTagType<? extends BinaryTag> var2, @Nullable ListBinaryTag var3);

    @NotNull
    default public CompoundBinaryTag getCompound(@NotNull String string) {
        return this.getCompound(string, CompoundBinaryTag.empty());
    }

    @Contract(value="_, !null -> !null")
    @Nullable
    public CompoundBinaryTag getCompound(@NotNull String var1, @Nullable CompoundBinaryTag var2);

    public int[] getIntArray(@NotNull String var1);

    @Contract(value="_, !null -> !null")
    public int[] getIntArray(@NotNull String var1, int[] var2);

    public long[] getLongArray(@NotNull String var1);

    @Contract(value="_, !null -> !null")
    public long[] getLongArray(@NotNull String var1, long[] var2);

    public Stream<Map.Entry<String, ? extends BinaryTag>> stream();
}

