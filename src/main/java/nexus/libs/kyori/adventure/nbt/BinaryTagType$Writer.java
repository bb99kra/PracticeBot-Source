/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.nbt;

import java.io.DataOutput;
import nexus.libs.kyori.adventure.nbt.BinaryTag;
import org.jetbrains.annotations.NotNull;

interface BinaryTagType$Writer<T extends BinaryTag> {
    public void write(@NotNull T var1, @NotNull DataOutput var2);
}

