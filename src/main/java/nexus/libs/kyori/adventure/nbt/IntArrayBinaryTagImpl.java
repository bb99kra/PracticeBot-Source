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
import java.util.function.IntConsumer;
import java.util.stream.IntStream;
import java.util.stream.Stream;
import nexus.libs.kyori.adventure.nbt.ArrayBinaryTagImpl;
import nexus.libs.kyori.adventure.nbt.IntArrayBinaryTag;
import nexus.libs.kyori.adventure.nbt.IntArrayBinaryTagImpl$1;
import nexus.libs.kyori.examination.ExaminableProperty;
import org.jetbrains.annotations.Debug;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Debug.Renderer(text="\"int[\" + this.value.length + \"]\"", childrenArray="this.value", hasChildren="this.value.length > 0")
final class IntArrayBinaryTagImpl
extends ArrayBinaryTagImpl
implements IntArrayBinaryTag {
    final int[] value;

    IntArrayBinaryTagImpl(int ... nArray) {
        this.value = Arrays.copyOf(nArray, nArray.length);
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
    public int get(int n2) {
        IntArrayBinaryTagImpl.checkIndex(n2, this.value.length);
        return this.value[n2];
    }

    @Override
    public PrimitiveIterator.OfInt iterator() {
        return new IntArrayBinaryTagImpl$1(this);
    }

    @Override
    public Spliterator.OfInt spliterator() {
        return Arrays.spliterator(this.value);
    }

    @Override
    @NotNull
    public IntStream stream() {
        return Arrays.stream(this.value);
    }

    @Override
    public void forEachInt(@NotNull IntConsumer intConsumer) {
        int n2 = this.value.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            intConsumer.accept(this.value[i2]);
        }
    }

    static int[] value(IntArrayBinaryTag intArrayBinaryTag) {
        return intArrayBinaryTag instanceof IntArrayBinaryTagImpl ? ((IntArrayBinaryTagImpl)intArrayBinaryTag).value : intArrayBinaryTag.value();
    }

    public boolean equals(@Nullable Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || this.getClass() != object.getClass()) {
            return false;
        }
        IntArrayBinaryTagImpl intArrayBinaryTagImpl = (IntArrayBinaryTagImpl)object;
        return Arrays.equals(this.value, intArrayBinaryTagImpl.value);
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

