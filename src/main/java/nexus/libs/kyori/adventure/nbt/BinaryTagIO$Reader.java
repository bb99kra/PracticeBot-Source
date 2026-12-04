/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.nbt;

import java.io.DataInput;
import java.io.InputStream;
import java.nio.file.Path;
import java.util.Map;
import nexus.libs.kyori.adventure.nbt.BinaryTagIO$Compression;
import nexus.libs.kyori.adventure.nbt.CompoundBinaryTag;
import org.jetbrains.annotations.NotNull;

public interface BinaryTagIO$Reader {
    @NotNull
    default public CompoundBinaryTag read(@NotNull Path path) {
        return this.read(path, BinaryTagIO$Compression.NONE);
    }

    @NotNull
    public CompoundBinaryTag read(@NotNull Path var1, @NotNull BinaryTagIO$Compression var2);

    @NotNull
    default public CompoundBinaryTag read(@NotNull InputStream inputStream) {
        return this.read(inputStream, BinaryTagIO$Compression.NONE);
    }

    @NotNull
    public CompoundBinaryTag read(@NotNull InputStream var1, @NotNull BinaryTagIO$Compression var2);

    @NotNull
    public CompoundBinaryTag read(@NotNull DataInput var1);

    @NotNull
    default public CompoundBinaryTag readNameless(@NotNull Path path) {
        return this.readNameless(path, BinaryTagIO$Compression.NONE);
    }

    @NotNull
    public CompoundBinaryTag readNameless(@NotNull Path var1, @NotNull BinaryTagIO$Compression var2);

    @NotNull
    default public CompoundBinaryTag readNameless(@NotNull InputStream inputStream) {
        return this.readNameless(inputStream, BinaryTagIO$Compression.NONE);
    }

    @NotNull
    public CompoundBinaryTag readNameless(@NotNull InputStream var1, @NotNull BinaryTagIO$Compression var2);

    @NotNull
    public CompoundBinaryTag readNameless(@NotNull DataInput var1);

    default public Map.Entry<String, CompoundBinaryTag> readNamed(@NotNull Path path) {
        return this.readNamed(path, BinaryTagIO$Compression.NONE);
    }

    public Map.Entry<String, CompoundBinaryTag> readNamed(@NotNull Path var1, @NotNull BinaryTagIO$Compression var2);

    default public Map.Entry<String, CompoundBinaryTag> readNamed(@NotNull InputStream inputStream) {
        return this.readNamed(inputStream, BinaryTagIO$Compression.NONE);
    }

    public Map.Entry<String, CompoundBinaryTag> readNamed(@NotNull InputStream var1, @NotNull BinaryTagIO$Compression var2);

    public Map.Entry<String, CompoundBinaryTag> readNamed(@NotNull DataInput var1);
}

