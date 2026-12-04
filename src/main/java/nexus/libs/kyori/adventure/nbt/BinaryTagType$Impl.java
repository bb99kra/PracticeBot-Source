/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.nbt;

import java.io.DataInput;
import java.io.DataOutput;
import nexus.libs.kyori.adventure.nbt.BinaryTag;
import nexus.libs.kyori.adventure.nbt.BinaryTagType;
import nexus.libs.kyori.adventure.nbt.BinaryTagType$Reader;
import nexus.libs.kyori.adventure.nbt.BinaryTagType$Writer;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

class BinaryTagType$Impl<T extends BinaryTag>
extends BinaryTagType<T> {
    final Class<T> type;
    final byte id;
    private final BinaryTagType$Reader<T> reader;
    @Nullable
    private final BinaryTagType$Writer<T> writer;

    BinaryTagType$Impl(Class<T> clazz, byte by2, BinaryTagType$Reader<T> binaryTagType$Reader, @Nullable BinaryTagType$Writer<T> binaryTagType$Writer) {
        this.type = clazz;
        this.id = by2;
        this.reader = binaryTagType$Reader;
        this.writer = binaryTagType$Writer;
    }

    @Override
    @NotNull
    public final T read(@NotNull DataInput dataInput) {
        return this.reader.read(dataInput);
    }

    @Override
    public final void write(@NotNull T t2, @NotNull DataOutput dataOutput) {
        if (this.writer != null) {
            this.writer.write(t2, dataOutput);
        }
    }

    @Override
    public final byte id() {
        return this.id;
    }

    @Override
    boolean numeric() {
        return false;
    }

    public String toString() {
        return BinaryTagType.class.getSimpleName() + '[' + this.type.getSimpleName() + " " + this.id + "]";
    }
}

