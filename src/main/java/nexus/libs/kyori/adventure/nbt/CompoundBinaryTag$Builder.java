/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.nbt;

import nexus.libs.kyori.adventure.nbt.CompoundBinaryTag;
import nexus.libs.kyori.adventure.nbt.CompoundTagSetter;
import org.jetbrains.annotations.NotNull;

public interface CompoundBinaryTag$Builder
extends CompoundTagSetter<CompoundBinaryTag$Builder> {
    @NotNull
    public CompoundBinaryTag build();
}

