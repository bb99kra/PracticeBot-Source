/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.nbt;

import java.io.DataInput;
import nexus.libs.kyori.adventure.nbt.BinaryTag;
import org.jetbrains.annotations.NotNull;

interface BinaryTagType$Reader<T extends BinaryTag> {
    @NotNull
    public T read(@NotNull DataInput var1);
}

