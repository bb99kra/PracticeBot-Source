/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Debug$Renderer
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.nbt;

import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.Consumer;
import java.util.stream.Stream;
import nexus.libs.kyori.adventure.nbt.AbstractBinaryTag;
import nexus.libs.kyori.adventure.nbt.BinaryTag;
import nexus.libs.kyori.adventure.nbt.BinaryTagType;
import nexus.libs.kyori.adventure.nbt.BinaryTagTypes;
import nexus.libs.kyori.adventure.nbt.ByteArrayBinaryTag;
import nexus.libs.kyori.adventure.nbt.CompoundBinaryTag;
import nexus.libs.kyori.adventure.nbt.IntArrayBinaryTag;
import nexus.libs.kyori.adventure.nbt.ListBinaryTag;
import nexus.libs.kyori.adventure.nbt.LongArrayBinaryTag;
import nexus.libs.kyori.adventure.nbt.NumberBinaryTag;
import nexus.libs.kyori.adventure.nbt.StringBinaryTag;
import nexus.libs.kyori.examination.ExaminableProperty;
import org.jetbrains.annotations.Debug;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Debug.Renderer(text="\"CompoundBinaryTag[length=\" + this.tags.size() + \"]\"", childrenArray="this.tags.entrySet().toArray()", hasChildren="!this.tags.isEmpty()")
final class CompoundBinaryTagImpl
extends AbstractBinaryTag
implements CompoundBinaryTag {
    static final CompoundBinaryTag EMPTY = new CompoundBinaryTagImpl(Collections.emptyMap());
    private final Map<String, BinaryTag> tags;
    private final int hashCode;

    CompoundBinaryTagImpl(Map<String, BinaryTag> map) {
        this.tags = Collections.unmodifiableMap(map);
        this.hashCode = map.hashCode();
    }

    @Override
    public boolean contains(@NotNull String string) {
        return this.tags.containsKey(string);
    }

    @Override
    public boolean contains(@NotNull String string, @NotNull BinaryTagType<?> binaryTagType) {
        BinaryTag binaryTag = this.tags.get(Objects.requireNonNull(string, "key"));
        return binaryTag != null && Objects.requireNonNull(binaryTagType, "type").test(binaryTag.type());
    }

    @Override
    @NotNull
    public Set<String> keySet() {
        return Collections.unmodifiableSet(this.tags.keySet());
    }

    @Override
    @Nullable
    public BinaryTag get(String string) {
        return this.tags.get(string);
    }

    @Override
    public int size() {
        return this.tags.size();
    }

    @Override
    public boolean isEmpty() {
        return this.tags.isEmpty();
    }

    @Override
    @NotNull
    public CompoundBinaryTag put(@NotNull String string, @NotNull BinaryTag binaryTag) {
        return this.edit(map -> map.put(string, binaryTag));
    }

    @Override
    @NotNull
    public CompoundBinaryTag put(@NotNull CompoundBinaryTag compoundBinaryTag) {
        return this.edit(map -> {
            for (String string : compoundBinaryTag.keySet()) {
                map.put(string, compoundBinaryTag.get(string));
            }
        });
    }

    @Override
    @NotNull
    public CompoundBinaryTag put(@NotNull Map<String, ? extends BinaryTag> map) {
        return this.edit(map2 -> map2.putAll(map));
    }

    @Override
    @NotNull
    public CompoundBinaryTag remove(@NotNull String string, @Nullable Consumer<? super BinaryTag> consumer) {
        if (!this.tags.containsKey(string)) {
            return this;
        }
        return this.edit(map -> {
            BinaryTag binaryTag = (BinaryTag)map.remove(string);
            if (consumer != null) {
                consumer.accept(binaryTag);
            }
        });
    }

    @Override
    public byte getByte(@NotNull String string, byte by2) {
        if (this.contains(string, BinaryTagTypes.BYTE)) {
            return ((NumberBinaryTag)this.tags.get(string)).byteValue();
        }
        return by2;
    }

    @Override
    public short getShort(@NotNull String string, short s2) {
        if (this.contains(string, BinaryTagTypes.SHORT)) {
            return ((NumberBinaryTag)this.tags.get(string)).shortValue();
        }
        return s2;
    }

    @Override
    public int getInt(@NotNull String string, int n2) {
        if (this.contains(string, BinaryTagTypes.INT)) {
            return ((NumberBinaryTag)this.tags.get(string)).intValue();
        }
        return n2;
    }

    @Override
    public long getLong(@NotNull String string, long l2) {
        if (this.contains(string, BinaryTagTypes.LONG)) {
            return ((NumberBinaryTag)this.tags.get(string)).longValue();
        }
        return l2;
    }

    @Override
    public float getFloat(@NotNull String string, float f2) {
        if (this.contains(string, BinaryTagTypes.FLOAT)) {
            return ((NumberBinaryTag)this.tags.get(string)).floatValue();
        }
        return f2;
    }

    @Override
    public double getDouble(@NotNull String string, double d2) {
        if (this.contains(string, BinaryTagTypes.DOUBLE)) {
            return ((NumberBinaryTag)this.tags.get(string)).doubleValue();
        }
        return d2;
    }

    @Override
    public byte[] getByteArray(@NotNull String string) {
        if (this.contains(string, BinaryTagTypes.BYTE_ARRAY)) {
            return ((ByteArrayBinaryTag)this.tags.get(string)).value();
        }
        return new byte[0];
    }

    @Override
    public byte[] getByteArray(@NotNull String string, byte[] byArray) {
        if (this.contains(string, BinaryTagTypes.BYTE_ARRAY)) {
            return ((ByteArrayBinaryTag)this.tags.get(string)).value();
        }
        return byArray;
    }

    @Override
    @NotNull
    public String getString(@NotNull String string, @NotNull String string2) {
        if (this.contains(string, BinaryTagTypes.STRING)) {
            return ((StringBinaryTag)this.tags.get(string)).value();
        }
        return string2;
    }

    @Override
    @NotNull
    public ListBinaryTag getList(@NotNull String string, @NotNull ListBinaryTag listBinaryTag) {
        if (this.contains(string, BinaryTagTypes.LIST)) {
            return (ListBinaryTag)this.tags.get(string);
        }
        return listBinaryTag;
    }

    @Override
    @NotNull
    public ListBinaryTag getList(@NotNull String string, @NotNull BinaryTagType<? extends BinaryTag> binaryTagType, @NotNull ListBinaryTag listBinaryTag) {
        ListBinaryTag listBinaryTag2;
        if (this.contains(string, BinaryTagTypes.LIST) && binaryTagType.test((listBinaryTag2 = (ListBinaryTag)this.tags.get(string)).elementType())) {
            return listBinaryTag2;
        }
        return listBinaryTag;
    }

    @Override
    @NotNull
    public CompoundBinaryTag getCompound(@NotNull String string, @NotNull CompoundBinaryTag compoundBinaryTag) {
        if (this.contains(string, BinaryTagTypes.COMPOUND)) {
            return (CompoundBinaryTag)this.tags.get(string);
        }
        return compoundBinaryTag;
    }

    @Override
    public int[] getIntArray(@NotNull String string) {
        if (this.contains(string, BinaryTagTypes.INT_ARRAY)) {
            return ((IntArrayBinaryTag)this.tags.get(string)).value();
        }
        return new int[0];
    }

    @Override
    public int[] getIntArray(@NotNull String string, int[] nArray) {
        if (this.contains(string, BinaryTagTypes.INT_ARRAY)) {
            return ((IntArrayBinaryTag)this.tags.get(string)).value();
        }
        return nArray;
    }

    @Override
    public long[] getLongArray(@NotNull String string) {
        if (this.contains(string, BinaryTagTypes.LONG_ARRAY)) {
            return ((LongArrayBinaryTag)this.tags.get(string)).value();
        }
        return new long[0];
    }

    @Override
    public long[] getLongArray(@NotNull String string, long[] lArray) {
        if (this.contains(string, BinaryTagTypes.LONG_ARRAY)) {
            return ((LongArrayBinaryTag)this.tags.get(string)).value();
        }
        return lArray;
    }

    @Override
    public Stream<Map.Entry<String, ? extends BinaryTag>> stream() {
        return this.tags.entrySet().stream();
    }

    private CompoundBinaryTag edit(Consumer<Map<String, BinaryTag>> consumer) {
        HashMap<String, BinaryTag> hashMap = new HashMap<String, BinaryTag>(this.tags);
        consumer.accept(hashMap);
        return new CompoundBinaryTagImpl(new HashMap<String, BinaryTag>(hashMap));
    }

    public boolean equals(Object object) {
        return this == object || object instanceof CompoundBinaryTagImpl && this.tags.equals(((CompoundBinaryTagImpl)object).tags);
    }

    public int hashCode() {
        return this.hashCode;
    }

    @Override
    @NotNull
    public Stream<? extends ExaminableProperty> examinableProperties() {
        return Stream.of(ExaminableProperty.of("tags", this.tags));
    }

    @Override
    @NotNull
    public Iterator<Map.Entry<String, ? extends BinaryTag>> iterator() {
        return this.tags.entrySet().iterator();
    }

    @Override
    public void forEach(@NotNull Consumer<? super Map.Entry<String, ? extends BinaryTag>> consumer) {
        this.tags.entrySet().forEach(Objects.requireNonNull(consumer, "action"));
    }
}

