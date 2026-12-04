/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.nbt;

import java.io.BufferedOutputStream;
import java.io.DataOutput;
import java.io.DataOutputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.util.Map;
import nexus.libs.kyori.adventure.nbt.BinaryTagIO$Compression;
import nexus.libs.kyori.adventure.nbt.BinaryTagIO$Writer;
import nexus.libs.kyori.adventure.nbt.BinaryTagTypes;
import nexus.libs.kyori.adventure.nbt.CompoundBinaryTag;
import nexus.libs.kyori.adventure.nbt.IOStreamUtil;
import org.jetbrains.annotations.NotNull;

final class BinaryTagWriterImpl
implements BinaryTagIO$Writer {
    static final BinaryTagIO$Writer INSTANCE = new BinaryTagWriterImpl();

    BinaryTagWriterImpl() {
    }

    @Override
    public void write(@NotNull CompoundBinaryTag compoundBinaryTag, @NotNull Path path, BinaryTagIO$Compression binaryTagIO$Compression) {
        try (OutputStream outputStream = Files.newOutputStream(path, new OpenOption[0]);){
            this.write(compoundBinaryTag, outputStream, binaryTagIO$Compression);
        }
    }

    @Override
    public void write(@NotNull CompoundBinaryTag compoundBinaryTag, @NotNull OutputStream outputStream, BinaryTagIO$Compression binaryTagIO$Compression) {
        try (DataOutputStream dataOutputStream = new DataOutputStream(new BufferedOutputStream(binaryTagIO$Compression.compress(IOStreamUtil.closeShield(outputStream))));){
            this.write(compoundBinaryTag, dataOutputStream);
        }
    }

    @Override
    public void write(@NotNull CompoundBinaryTag compoundBinaryTag, @NotNull DataOutput dataOutput) {
        this.write(compoundBinaryTag, dataOutput, true);
    }

    private void write(@NotNull CompoundBinaryTag compoundBinaryTag, @NotNull DataOutput dataOutput, boolean bl2) {
        dataOutput.writeByte(BinaryTagTypes.COMPOUND.id());
        if (bl2) {
            dataOutput.writeUTF("");
        }
        BinaryTagTypes.COMPOUND.write(compoundBinaryTag, dataOutput);
    }

    @Override
    public void writeNameless(@NotNull CompoundBinaryTag compoundBinaryTag, @NotNull Path path, BinaryTagIO$Compression binaryTagIO$Compression) {
        try (OutputStream outputStream = Files.newOutputStream(path, new OpenOption[0]);){
            this.writeNameless(compoundBinaryTag, outputStream, binaryTagIO$Compression);
        }
    }

    @Override
    public void writeNameless(@NotNull CompoundBinaryTag compoundBinaryTag, @NotNull OutputStream outputStream, BinaryTagIO$Compression binaryTagIO$Compression) {
        try (DataOutputStream dataOutputStream = new DataOutputStream(new BufferedOutputStream(binaryTagIO$Compression.compress(IOStreamUtil.closeShield(outputStream))));){
            this.writeNameless(compoundBinaryTag, dataOutputStream);
        }
    }

    @Override
    public void writeNameless(@NotNull CompoundBinaryTag compoundBinaryTag, @NotNull DataOutput dataOutput) {
        this.write(compoundBinaryTag, dataOutput, false);
    }

    @Override
    public void writeNamed(Map.Entry<String, CompoundBinaryTag> entry, @NotNull Path path, BinaryTagIO$Compression binaryTagIO$Compression) {
        try (OutputStream outputStream = Files.newOutputStream(path, new OpenOption[0]);){
            this.writeNamed(entry, outputStream, binaryTagIO$Compression);
        }
    }

    @Override
    public void writeNamed(Map.Entry<String, CompoundBinaryTag> entry, @NotNull OutputStream outputStream, BinaryTagIO$Compression binaryTagIO$Compression) {
        try (DataOutputStream dataOutputStream = new DataOutputStream(new BufferedOutputStream(binaryTagIO$Compression.compress(IOStreamUtil.closeShield(outputStream))));){
            this.writeNamed(entry, dataOutputStream);
        }
    }

    @Override
    public void writeNamed(Map.Entry<String, CompoundBinaryTag> entry, @NotNull DataOutput dataOutput) {
        dataOutput.writeByte(BinaryTagTypes.COMPOUND.id());
        dataOutput.writeUTF(entry.getKey());
        BinaryTagTypes.COMPOUND.write(entry.getValue(), dataOutput);
    }
}

