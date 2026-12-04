/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.nbt;

import java.io.InputStream;
import java.io.OutputStream;
import nexus.libs.kyori.adventure.nbt.BinaryTagIO$Compression$1;
import nexus.libs.kyori.adventure.nbt.BinaryTagIO$Compression$2;
import nexus.libs.kyori.adventure.nbt.BinaryTagIO$Compression$3;
import org.jetbrains.annotations.NotNull;

public abstract class BinaryTagIO$Compression {
    public static final BinaryTagIO$Compression NONE = new BinaryTagIO$Compression$1();
    public static final BinaryTagIO$Compression GZIP = new BinaryTagIO$Compression$2();
    public static final BinaryTagIO$Compression ZLIB = new BinaryTagIO$Compression$3();

    @NotNull
    abstract InputStream decompress(@NotNull InputStream var1);

    @NotNull
    abstract OutputStream compress(@NotNull OutputStream var1);
}

