/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.nbt;

import java.io.BufferedInputStream;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.util.AbstractMap;
import java.util.Map;
import nexus.libs.kyori.adventure.nbt.BinaryTag;
import nexus.libs.kyori.adventure.nbt.BinaryTagIO$Compression;
import nexus.libs.kyori.adventure.nbt.BinaryTagIO$Reader;
import nexus.libs.kyori.adventure.nbt.BinaryTagType;
import nexus.libs.kyori.adventure.nbt.BinaryTagTypes;
import nexus.libs.kyori.adventure.nbt.CompoundBinaryTag;
import nexus.libs.kyori.adventure.nbt.IOStreamUtil;
import nexus.libs.kyori.adventure.nbt.TrackingDataInput;
import org.jetbrains.annotations.NotNull;

final class BinaryTagReaderImpl
implements BinaryTagIO$Reader {
    private final long maxBytes;
    static final BinaryTagIO$Reader UNLIMITED = new BinaryTagReaderImpl(-1L);
    static final BinaryTagIO$Reader DEFAULT_LIMIT = new BinaryTagReaderImpl(131082L);

    BinaryTagReaderImpl(long l2) {
        this.maxBytes = l2;
    }

    @Override
    @NotNull
    public CompoundBinaryTag read(@NotNull Path path, BinaryTagIO$Compression binaryTagIO$Compression) {
        try (InputStream inputStream = Files.newInputStream(path, new OpenOption[0]);){
            CompoundBinaryTag compoundBinaryTag = this.read(inputStream, binaryTagIO$Compression);
            return compoundBinaryTag;
        }
    }

    @Override
    @NotNull
    public CompoundBinaryTag read(@NotNull InputStream inputStream, BinaryTagIO$Compression binaryTagIO$Compression) {
        try (DataInputStream dataInputStream = new DataInputStream(new BufferedInputStream(binaryTagIO$Compression.decompress(IOStreamUtil.closeShield(inputStream))));){
            CompoundBinaryTag compoundBinaryTag = this.read(dataInputStream);
            return compoundBinaryTag;
        }
    }

    @Override
    @NotNull
    public CompoundBinaryTag read(@NotNull DataInput dataInput) {
        return this.read(dataInput, true);
    }

    @NotNull
    private CompoundBinaryTag read(@NotNull DataInput dataInput, boolean bl2) {
        if (!(dataInput instanceof TrackingDataInput)) {
            dataInput = new TrackingDataInput(dataInput, this.maxBytes);
        }
        BinaryTagType<BinaryTag> binaryTagType = BinaryTagType.binaryTagType(dataInput.readByte());
        BinaryTagReaderImpl.requireCompound(binaryTagType);
        if (bl2) {
            dataInput.skipBytes(dataInput.readUnsignedShort());
        }
        return BinaryTagTypes.COMPOUND.read(dataInput);
    }

    @Override
    @NotNull
    public CompoundBinaryTag readNameless(@NotNull Path path, BinaryTagIO$Compression binaryTagIO$Compression) {
        try (InputStream inputStream = Files.newInputStream(path, new OpenOption[0]);){
            CompoundBinaryTag compoundBinaryTag = this.readNameless(inputStream, binaryTagIO$Compression);
            return compoundBinaryTag;
        }
    }

    @Override
    @NotNull
    public CompoundBinaryTag readNameless(@NotNull InputStream inputStream, BinaryTagIO$Compression binaryTagIO$Compression) {
        try (DataInputStream dataInputStream = new DataInputStream(new BufferedInputStream(binaryTagIO$Compression.decompress(IOStreamUtil.closeShield(inputStream))));){
            CompoundBinaryTag compoundBinaryTag = this.readNameless(dataInputStream);
            return compoundBinaryTag;
        }
    }

    @Override
    @NotNull
    public CompoundBinaryTag readNameless(@NotNull DataInput dataInput) {
        return this.read(dataInput, false);
    }

    @Override
    public Map.Entry<String, CompoundBinaryTag> readNamed(@NotNull Path path, BinaryTagIO$Compression binaryTagIO$Compression) {
        try (InputStream inputStream = Files.newInputStream(path, new OpenOption[0]);){
            Map.Entry<String, CompoundBinaryTag> entry = this.readNamed(inputStream, binaryTagIO$Compression);
            return entry;
        }
    }

    @Override
    public Map.Entry<String, CompoundBinaryTag> readNamed(@NotNull InputStream inputStream, BinaryTagIO$Compression binaryTagIO$Compression) {
        try (DataInputStream dataInputStream = new DataInputStream(new BufferedInputStream(binaryTagIO$Compression.decompress(IOStreamUtil.closeShield(inputStream))));){
            Map.Entry<String, CompoundBinaryTag> entry = this.readNamed(dataInputStream);
            return entry;
        }
    }

    @Override
    public Map.Entry<String, CompoundBinaryTag> readNamed(@NotNull DataInput dataInput) {
        BinaryTagType<BinaryTag> binaryTagType = BinaryTagType.binaryTagType(dataInput.readByte());
        BinaryTagReaderImpl.requireCompound(binaryTagType);
        String string = dataInput.readUTF();
        return new AbstractMap.SimpleImmutableEntry<String, CompoundBinaryTag>(string, BinaryTagTypes.COMPOUND.read(dataInput));
    }

    private static void requireCompound(BinaryTagType<? extends BinaryTag> binaryTagType) {
        if (binaryTagType != BinaryTagTypes.COMPOUND) {
            throw new IOException(String.format("Expected root tag to be a %s, was %s", BinaryTagTypes.COMPOUND, binaryTagType));
        }
    }
}

