/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.nbt;

import java.io.InputStream;
import java.io.OutputStream;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.InflaterInputStream;
import nexus.libs.kyori.adventure.nbt.BinaryTagIO$Compression;
import org.jetbrains.annotations.NotNull;

class BinaryTagIO$Compression$3
extends BinaryTagIO$Compression {
    BinaryTagIO$Compression$3() {
    }

    @Override
    @NotNull
    InputStream decompress(@NotNull InputStream inputStream) {
        return new InflaterInputStream(inputStream);
    }

    @Override
    @NotNull
    OutputStream compress(@NotNull OutputStream outputStream) {
        return new DeflaterOutputStream(outputStream);
    }

    public String toString() {
        return "Compression.ZLIB";
    }
}

