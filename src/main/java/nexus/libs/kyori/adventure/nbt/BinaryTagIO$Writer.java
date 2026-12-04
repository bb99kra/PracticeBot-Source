/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.nbt;

import java.io.DataOutput;
import java.io.OutputStream;
import java.nio.file.Path;
import java.util.Map;
import nexus.libs.kyori.adventure.nbt.BinaryTagIO$Compression;
import nexus.libs.kyori.adventure.nbt.CompoundBinaryTag;
import org.jetbrains.annotations.NotNull;

public interface BinaryTagIO$Writer {
    default public void write(@NotNull CompoundBinaryTag compoundBinaryTag, @NotNull Path path) {
        this.write(compoundBinaryTag, path, BinaryTagIO$Compression.NONE);
    }

    public void write(@NotNull CompoundBinaryTag var1, @NotNull Path var2, @NotNull BinaryTagIO$Compression var3);

    default public void write(@NotNull CompoundBinaryTag compoundBinaryTag, @NotNull OutputStream outputStream) {
        this.write(compoundBinaryTag, outputStream, BinaryTagIO$Compression.NONE);
    }

    public void write(@NotNull CompoundBinaryTag var1, @NotNull OutputStream var2, @NotNull BinaryTagIO$Compression var3);

    public void write(@NotNull CompoundBinaryTag var1, @NotNull DataOutput var2);

    default public void writeNameless(@NotNull CompoundBinaryTag compoundBinaryTag, @NotNull Path path) {
        this.writeNameless(compoundBinaryTag, path, BinaryTagIO$Compression.NONE);
    }

    public void writeNameless(@NotNull CompoundBinaryTag var1, @NotNull Path var2, @NotNull BinaryTagIO$Compression var3);

    default public void writeNameless(@NotNull CompoundBinaryTag compoundBinaryTag, @NotNull OutputStream outputStream) {
        this.writeNameless(compoundBinaryTag, outputStream, BinaryTagIO$Compression.NONE);
    }

    public void writeNameless(@NotNull CompoundBinaryTag var1, @NotNull OutputStream var2, @NotNull BinaryTagIO$Compression var3);

    public void writeNameless(@NotNull CompoundBinaryTag var1, @NotNull DataOutput var2);

    default public void writeNamed(Map.Entry<String, CompoundBinaryTag> entry, @NotNull Path path) {
        this.writeNamed(entry, path, BinaryTagIO$Compression.NONE);
    }

    public void writeNamed(Map.Entry<String, CompoundBinaryTag> var1, @NotNull Path var2, @NotNull BinaryTagIO$Compression var3);

    default public void writeNamed(Map.Entry<String, CompoundBinaryTag> entry, @NotNull OutputStream outputStream) {
        this.writeNamed(entry, outputStream, BinaryTagIO$Compression.NONE);
    }

    public void writeNamed(Map.Entry<String, CompoundBinaryTag> var1, @NotNull OutputStream var2, @NotNull BinaryTagIO$Compression var3);

    public void writeNamed(Map.Entry<String, CompoundBinaryTag> var1, @NotNull DataOutput var2);
}

