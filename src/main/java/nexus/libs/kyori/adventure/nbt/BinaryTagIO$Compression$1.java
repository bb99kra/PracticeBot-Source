/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.nbt;

import java.io.InputStream;
import java.io.OutputStream;
import nexus.libs.kyori.adventure.nbt.BinaryTagIO$Compression;
import org.jetbrains.annotations.NotNull;

class BinaryTagIO$Compression$1
extends BinaryTagIO$Compression {
    BinaryTagIO$Compression$1() {
    }

    @Override
    @NotNull
    InputStream decompress(@NotNull InputStream inputStream) {
        return inputStream;
    }

    @Override
    @NotNull
    OutputStream compress(@NotNull OutputStream outputStream) {
        return outputStream;
    }

    public String toString() {
        return "Compression.NONE";
    }
}

