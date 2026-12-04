/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.ApiStatus$NonExtendable
 *  org.jetbrains.annotations.ApiStatus$ScheduledForRemoval
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.nbt;

import nexus.libs.kyori.adventure.nbt.ArrayBinaryTag;
import nexus.libs.kyori.adventure.nbt.BinaryTagType;
import nexus.libs.kyori.adventure.nbt.BinaryTagTypes;
import nexus.libs.kyori.adventure.nbt.ByteArrayBinaryTagImpl;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;

@ApiStatus.NonExtendable
public interface ByteArrayBinaryTag
extends Iterable<Byte>,
ArrayBinaryTag {
    @NotNull
    public static ByteArrayBinaryTag byteArrayBinaryTag(byte ... byArray) {
        return new ByteArrayBinaryTagImpl(byArray);
    }

    @Deprecated
    @ApiStatus.ScheduledForRemoval(inVersion="5.0.0")
    @NotNull
    public static ByteArrayBinaryTag of(byte ... byArray) {
        return new ByteArrayBinaryTagImpl(byArray);
    }

    @NotNull
    default public BinaryTagType<ByteArrayBinaryTag> type() {
        return BinaryTagTypes.BYTE_ARRAY;
    }

    public byte[] value();

    public int size();

    public byte get(int var1);
}

