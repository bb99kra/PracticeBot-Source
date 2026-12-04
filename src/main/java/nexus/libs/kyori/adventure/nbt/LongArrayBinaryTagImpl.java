/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Debug$Renderer
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.nbt;

import java.util.Arrays;
import java.util.PrimitiveIterator;
import java.util.Spliterator;
import java.util.function.LongConsumer;
import java.util.stream.LongStream;
import java.util.stream.Stream;
import nexus.libs.kyori.adventure.nbt.ArrayBinaryTagImpl;
import nexus.libs.kyori.adventure.nbt.LongArrayBinaryTag;
import nexus.libs.kyori.adventure.nbt.LongArrayBinaryTagImpl$1;
import nexus.libs.kyori.examination.ExaminableProperty;
import org.jetbrains.annotations.Debug;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Debug.Renderer(text="\"long[\" + this.value.length + \"]\"", childrenArray="this.value", hasChildren="this.value.length > 0")
final class LongArrayBinaryTagImpl
extends ArrayBinaryTagImpl
implements LongArrayBinaryTag {
    final long[] value;

    LongArrayBinaryTagImpl(long[] lArray) {
        this.value = Arrays.copyOf(lArray, lArray.length);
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
    public long get(int n2) {
        LongArrayBinaryTagImpl.checkIndex(n2, this.value.length);
        return this.value[n2];
    }

    @Override
    public PrimitiveIterator.OfLong iterator() {
        return new LongArrayBinaryTagImpl$1(this);
    }

    @Override
    public Spliterator.OfLong spliterator() {
        return Arrays.spliterator(this.value);
    }

    @Override
    @NotNull
    public LongStream stream() {
        return Arrays.stream(this.value);
    }

    @Override
    public void forEachLong(@NotNull LongConsumer longConsumer) {
        int n2 = this.value.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            longConsumer.accept(this.value[i2]);
        }
    }

    static long[] value(LongArrayBinaryTag longArrayBinaryTag) {
        return longArrayBinaryTag instanceof LongArrayBinaryTagImpl ? ((LongArrayBinaryTagImpl)longArrayBinaryTag).value : longArrayBinaryTag.value();
    }

    public boolean equals(@Nullable Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || this.getClass() != object.getClass()) {
            return false;
        }
        LongArrayBinaryTagImpl longArrayBinaryTagImpl = (LongArrayBinaryTagImpl)object;
        return Arrays.equals(this.value, longArrayBinaryTagImpl.value);
    }

    public int hashCode() {
        return Arrays.hashCode(this.value);
    }

    @Override
    @NotNull
    public Stream<? extends ExaminableProperty> examinableProperties() {
        return Stream.of(ExaminableProperty.of("value", this.value));
    }
}

