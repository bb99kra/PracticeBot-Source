/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.ApiStatus$NonExtendable
 *  org.jetbrains.annotations.ApiStatus$ScheduledForRemoval
 *  org.jetbrains.annotations.Contract
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.nbt;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.stream.Collector;
import java.util.stream.Stream;
import nexus.libs.kyori.adventure.nbt.BinaryTag;
import nexus.libs.kyori.adventure.nbt.BinaryTagType;
import nexus.libs.kyori.adventure.nbt.BinaryTagTypes;
import nexus.libs.kyori.adventure.nbt.ByteArrayBinaryTag;
import nexus.libs.kyori.adventure.nbt.CompoundBinaryTag;
import nexus.libs.kyori.adventure.nbt.IntArrayBinaryTag;
import nexus.libs.kyori.adventure.nbt.ListBinaryTag$Builder;
import nexus.libs.kyori.adventure.nbt.ListBinaryTagImpl;
import nexus.libs.kyori.adventure.nbt.ListTagBuilder;
import nexus.libs.kyori.adventure.nbt.ListTagSetter;
import nexus.libs.kyori.adventure.nbt.LongArrayBinaryTag;
import nexus.libs.kyori.adventure.nbt.NumberBinaryTag;
import nexus.libs.kyori.adventure.nbt.StringBinaryTag;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ApiStatus.NonExtendable
public interface ListBinaryTag
extends Iterable<BinaryTag>,
BinaryTag,
ListTagSetter<ListBinaryTag, BinaryTag> {
    @NotNull
    public static ListBinaryTag empty() {
        return ListBinaryTagImpl.EMPTY;
    }

    @NotNull
    public static ListBinaryTag from(@NotNull Iterable<? extends BinaryTag> iterable) {
        return ((ListBinaryTag$Builder)ListBinaryTag.builder().add(iterable)).build();
    }

    @NotNull
    public static ListBinaryTag$Builder<BinaryTag> builder() {
        return new ListTagBuilder<BinaryTag>(false);
    }

    @NotNull
    public static ListBinaryTag$Builder<BinaryTag> builder(int n2) {
        return new ListTagBuilder<BinaryTag>(false, n2);
    }

    @NotNull
    public static ListBinaryTag$Builder<BinaryTag> heterogeneousListBinaryTag() {
        return new ListTagBuilder<BinaryTag>(true);
    }

    @NotNull
    public static ListBinaryTag$Builder<BinaryTag> heterogeneousListBinaryTag(int n2) {
        return new ListTagBuilder<BinaryTag>(true, n2);
    }

    @NotNull
    public static <T extends BinaryTag> ListBinaryTag$Builder<T> builder(@NotNull BinaryTagType<T> binaryTagType) {
        if (binaryTagType == BinaryTagTypes.END) {
            throw new IllegalArgumentException("Cannot create a list of " + BinaryTagTypes.END);
        }
        return new ListTagBuilder(false, binaryTagType);
    }

    @NotNull
    public static <T extends BinaryTag> ListBinaryTag$Builder<T> builder(@NotNull BinaryTagType<T> binaryTagType, int n2) {
        if (binaryTagType == BinaryTagTypes.END) {
            throw new IllegalArgumentException("Cannot create a list of " + BinaryTagTypes.END);
        }
        return new ListTagBuilder(false, binaryTagType, n2);
    }

    @NotNull
    public static ListBinaryTag listBinaryTag(@NotNull BinaryTagType<? extends BinaryTag> binaryTagType, @NotNull List<BinaryTag> list) {
        if (list.isEmpty()) {
            return ListBinaryTag.empty();
        }
        if (binaryTagType == BinaryTagTypes.END) {
            throw new IllegalArgumentException("Cannot create a list of " + BinaryTagTypes.END);
        }
        ListBinaryTagImpl.validateTagType(list, binaryTagType == BinaryTagTypes.LIST_WILDCARD);
        return new ListBinaryTagImpl(binaryTagType, binaryTagType == BinaryTagTypes.LIST_WILDCARD, new ArrayList<BinaryTag>(list));
    }

    @Deprecated
    @ApiStatus.ScheduledForRemoval(inVersion="5.0.0")
    @NotNull
    public static ListBinaryTag of(@NotNull BinaryTagType<? extends BinaryTag> binaryTagType, @NotNull List<BinaryTag> list) {
        return ListBinaryTag.listBinaryTag(binaryTagType, list);
    }

    @NotNull
    public static Collector<BinaryTag, ?, ListBinaryTag> toListTag() {
        return ListBinaryTag.toListTag(null);
    }

    @NotNull
    public static Collector<BinaryTag, ?, ListBinaryTag> toListTag(@Nullable ListBinaryTag listBinaryTag) {
        return Collector.of(listBinaryTag == null ? ListBinaryTag::builder : () -> (ListBinaryTag$Builder)ListBinaryTag.builder().add(listBinaryTag), ListTagSetter::add, (listBinaryTag$Builder, listBinaryTag$Builder2) -> (ListBinaryTag$Builder)listBinaryTag$Builder.add(listBinaryTag$Builder2.build()), ListBinaryTag$Builder::build, new Collector.Characteristics[0]);
    }

    @NotNull
    default public BinaryTagType<ListBinaryTag> type() {
        return BinaryTagTypes.LIST;
    }

    @Deprecated
    @NotNull
    default public BinaryTagType<? extends BinaryTag> listType() {
        return this.elementType();
    }

    @NotNull
    public BinaryTagType<? extends BinaryTag> elementType();

    public int size();

    public boolean isEmpty();

    @NotNull
    public BinaryTag get(int var1);

    @NotNull
    public ListBinaryTag set(int var1, @NotNull BinaryTag var2, @Nullable Consumer<? super BinaryTag> var3);

    @NotNull
    public ListBinaryTag remove(int var1, @Nullable Consumer<? super BinaryTag> var2);

    default public byte getByte(int n2) {
        return this.getByte(n2, (byte)0);
    }

    default public byte getByte(int n2, byte by2) {
        BinaryTag binaryTag = this.get(n2);
        if (binaryTag.type().numeric()) {
            return ((NumberBinaryTag)binaryTag).byteValue();
        }
        return by2;
    }

    default public short getShort(int n2) {
        return this.getShort(n2, (short)0);
    }

    default public short getShort(int n2, short s2) {
        BinaryTag binaryTag = this.get(n2);
        if (binaryTag.type().numeric()) {
            return ((NumberBinaryTag)binaryTag).shortValue();
        }
        return s2;
    }

    default public int getInt(int n2) {
        return this.getInt(n2, 0);
    }

    default public int getInt(int n2, int n3) {
        BinaryTag binaryTag = this.get(n2);
        if (binaryTag.type().numeric()) {
            return ((NumberBinaryTag)binaryTag).intValue();
        }
        return n3;
    }

    default public long getLong(int n2) {
        return this.getLong(n2, 0L);
    }

    default public long getLong(int n2, long l2) {
        BinaryTag binaryTag = this.get(n2);
        if (binaryTag.type().numeric()) {
            return ((NumberBinaryTag)binaryTag).longValue();
        }
        return l2;
    }

    default public float getFloat(int n2) {
        return this.getFloat(n2, 0.0f);
    }

    default public float getFloat(int n2, float f2) {
        BinaryTag binaryTag = this.get(n2);
        if (binaryTag.type().numeric()) {
            return ((NumberBinaryTag)binaryTag).floatValue();
        }
        return f2;
    }

    default public double getDouble(int n2) {
        return this.getDouble(n2, 0.0);
    }

    default public double getDouble(int n2, double d2) {
        BinaryTag binaryTag = this.get(n2);
        if (binaryTag.type().numeric()) {
            return ((NumberBinaryTag)binaryTag).doubleValue();
        }
        return d2;
    }

    default public byte[] getByteArray(int n2) {
        BinaryTag binaryTag = this.get(n2);
        if (binaryTag.type() == BinaryTagTypes.BYTE_ARRAY) {
            return ((ByteArrayBinaryTag)binaryTag).value();
        }
        return new byte[0];
    }

    @Contract(value="_, !null -> !null")
    default public byte[] getByteArray(int n2, byte[] byArray) {
        BinaryTag binaryTag = this.get(n2);
        if (binaryTag.type() == BinaryTagTypes.BYTE_ARRAY) {
            return ((ByteArrayBinaryTag)binaryTag).value();
        }
        return byArray;
    }

    @NotNull
    default public String getString(int n2) {
        return this.getString(n2, "");
    }

    @Contract(value="_, !null -> !null")
    @Nullable
    default public String getString(int n2, @Nullable String string) {
        BinaryTag binaryTag = this.get(n2);
        if (binaryTag.type() == BinaryTagTypes.STRING) {
            return ((StringBinaryTag)binaryTag).value();
        }
        return string;
    }

    @NotNull
    default public ListBinaryTag getList(int n2) {
        return this.getList(n2, null, ListBinaryTag.empty());
    }

    @NotNull
    default public ListBinaryTag getList(int n2, @Nullable BinaryTagType<?> binaryTagType) {
        return this.getList(n2, binaryTagType, ListBinaryTag.empty());
    }

    @Contract(value="_, !null -> !null")
    @Nullable
    default public ListBinaryTag getList(int n2, @Nullable ListBinaryTag listBinaryTag) {
        return this.getList(n2, null, listBinaryTag);
    }

    @Contract(value="_, _, !null -> !null")
    @Nullable
    default public ListBinaryTag getList(int n2, @Nullable BinaryTagType<?> binaryTagType, @Nullable ListBinaryTag listBinaryTag) {
        BinaryTag binaryTag = this.get(n2);
        if (binaryTag.type() == BinaryTagTypes.LIST) {
            ListBinaryTag listBinaryTag2 = (ListBinaryTag)binaryTag;
            if (binaryTagType == null || listBinaryTag2.elementType() == binaryTagType) {
                return listBinaryTag2;
            }
        }
        return listBinaryTag;
    }

    @NotNull
    default public CompoundBinaryTag getCompound(int n2) {
        return this.getCompound(n2, CompoundBinaryTag.empty());
    }

    @Contract(value="_, !null -> !null")
    @Nullable
    default public CompoundBinaryTag getCompound(int n2, @Nullable CompoundBinaryTag compoundBinaryTag) {
        BinaryTag binaryTag = this.get(n2);
        if (binaryTag.type() == BinaryTagTypes.COMPOUND) {
            return (CompoundBinaryTag)binaryTag;
        }
        return compoundBinaryTag;
    }

    default public int[] getIntArray(int n2) {
        BinaryTag binaryTag = this.get(n2);
        if (binaryTag.type() == BinaryTagTypes.INT_ARRAY) {
            return ((IntArrayBinaryTag)binaryTag).value();
        }
        return new int[0];
    }

    @Contract(value="_, !null -> !null")
    default public int[] getIntArray(int n2, int[] nArray) {
        BinaryTag binaryTag = this.get(n2);
        if (binaryTag.type() == BinaryTagTypes.INT_ARRAY) {
            return ((IntArrayBinaryTag)binaryTag).value();
        }
        return nArray;
    }

    default public long[] getLongArray(int n2) {
        BinaryTag binaryTag = this.get(n2);
        if (binaryTag.type() == BinaryTagTypes.LONG_ARRAY) {
            return ((LongArrayBinaryTag)binaryTag).value();
        }
        return new long[0];
    }

    @Contract(value="_, !null -> !null")
    default public long[] getLongArray(int n2, long[] lArray) {
        BinaryTag binaryTag = this.get(n2);
        if (binaryTag.type() == BinaryTagTypes.LONG_ARRAY) {
            return ((LongArrayBinaryTag)binaryTag).value();
        }
        return lArray;
    }

    @NotNull
    public Stream<BinaryTag> stream();

    @NotNull
    public ListBinaryTag unwrapHeterogeneity();

    @NotNull
    public ListBinaryTag wrapHeterogeneity();
}

