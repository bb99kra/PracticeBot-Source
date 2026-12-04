/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.nbt;

import java.io.InputStream;
import java.io.OutputStream;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import nexus.libs.kyori.adventure.nbt.BinaryTagIO$Compression;
import org.jetbrains.annotations.NotNull;

class BinaryTagIO$Compression$2
extends BinaryTagIO$Compression {
    BinaryTagIO$Compression$2() {
    }

    @Override
    @NotNull
    InputStream decompress(@NotNull InputStream inputStream) {
        return new GZIPInputStream(inputStream);
    }

    @Override
    @NotNull
    OutputStream compress(@NotNull OutputStream outputStream) {
        return new GZIPOutputStream(outputStream);
    }

    public String toString() {
        return "Compression.GZIP";
    }
}

