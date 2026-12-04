/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.nbt;

import java.io.DataInput;
import java.io.DataOutput;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Path;
import nexus.libs.kyori.adventure.nbt.BinaryTagIO$Compression;
import nexus.libs.kyori.adventure.nbt.BinaryTagIO$Reader;
import nexus.libs.kyori.adventure.nbt.BinaryTagIO$Writer;
import nexus.libs.kyori.adventure.nbt.BinaryTagReaderImpl;
import nexus.libs.kyori.adventure.nbt.BinaryTagTypes;
import nexus.libs.kyori.adventure.nbt.BinaryTagWriterImpl;
import nexus.libs.kyori.adventure.nbt.CompoundBinaryTag;
import org.jetbrains.annotations.NotNull;

public final class BinaryTagIO {
    private BinaryTagIO() {
    }

    @NotNull
    public static BinaryTagIO$Reader unlimitedReader() {
        return BinaryTagReaderImpl.UNLIMITED;
    }

    @NotNull
    public static BinaryTagIO$Reader reader() {
        return BinaryTagReaderImpl.DEFAULT_LIMIT;
    }

    @NotNull
    public static BinaryTagIO$Reader reader(long l2) {
        if (l2 <= 0L) {
            throw new IllegalArgumentException("The size limit must be greater than zero");
        }
        return new BinaryTagReaderImpl(l2);
    }

    @NotNull
    public static BinaryTagIO$Writer writer() {
        return BinaryTagWriterImpl.INSTANCE;
    }

    @Deprecated
    @NotNull
    public static CompoundBinaryTag readPath(@NotNull Path path) {
        return BinaryTagIO.reader().read(path);
    }

    @Deprecated
    @NotNull
    public static CompoundBinaryTag readInputStream(@NotNull InputStream inputStream) {
        return BinaryTagIO.reader().read(inputStream);
    }

    @Deprecated
    @NotNull
    public static CompoundBinaryTag readCompressedPath(@NotNull Path path) {
        return BinaryTagIO.reader().read(path, BinaryTagIO$Compression.GZIP);
    }

    @Deprecated
    @NotNull
    public static CompoundBinaryTag readCompressedInputStream(@NotNull InputStream inputStream) {
        return BinaryTagIO.reader().read(inputStream, BinaryTagIO$Compression.GZIP);
    }

    @Deprecated
    @NotNull
    public static CompoundBinaryTag readDataInput(@NotNull DataInput dataInput) {
        return BinaryTagIO.reader().read(dataInput);
    }

    @Deprecated
    public static void writePath(@NotNull CompoundBinaryTag compoundBinaryTag, @NotNull Path path) {
        BinaryTagIO.writer().write(compoundBinaryTag, path);
    }

    @Deprecated
    public static void writeOutputStream(@NotNull CompoundBinaryTag compoundBinaryTag, @NotNull OutputStream outputStream) {
        BinaryTagIO.writer().write(compoundBinaryTag, outputStream);
    }

    @Deprecated
    public static void writeCompressedPath(@NotNull CompoundBinaryTag compoundBinaryTag, @NotNull Path path) {
        BinaryTagIO.writer().write(compoundBinaryTag, path, BinaryTagIO$Compression.GZIP);
    }

    @Deprecated
    public static void writeCompressedOutputStream(@NotNull CompoundBinaryTag compoundBinaryTag, @NotNull OutputStream outputStream) {
        BinaryTagIO.writer().write(compoundBinaryTag, outputStream, BinaryTagIO$Compression.GZIP);
    }

    @Deprecated
    public static void writeDataOutput(@NotNull CompoundBinaryTag compoundBinaryTag, @NotNull DataOutput dataOutput) {
        BinaryTagIO.writer().write(compoundBinaryTag, dataOutput);
    }

    static {
        BinaryTagTypes.COMPOUND.id();
    }
}

