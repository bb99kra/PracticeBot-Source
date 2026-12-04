/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.nbt;

import nexus.libs.kyori.adventure.nbt.BinaryTag;
import nexus.libs.kyori.adventure.nbt.BinaryTagType;
import nexus.libs.kyori.adventure.nbt.BinaryTagType$Impl;
import nexus.libs.kyori.adventure.nbt.BinaryTagType$Reader;
import nexus.libs.kyori.adventure.nbt.BinaryTagType$Writer;
import org.jetbrains.annotations.Nullable;

class BinaryTagType$Impl$Numeric<T extends BinaryTag>
extends BinaryTagType$Impl<T> {
    BinaryTagType$Impl$Numeric(Class<T> clazz, byte by2, BinaryTagType$Reader<T> binaryTagType$Reader, @Nullable BinaryTagType$Writer<T> binaryTagType$Writer) {
        super(clazz, by2, binaryTagType$Reader, binaryTagType$Writer);
    }

    @Override
    boolean numeric() {
        return true;
    }

    @Override
    public String toString() {
        return BinaryTagType.class.getSimpleName() + '[' + this.type.getSimpleName() + " " + this.id + " (numeric)]";
    }
}

