/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.ApiStatus$NonExtendable
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.nbt;

import nexus.libs.kyori.adventure.nbt.BinaryTag;
import nexus.libs.kyori.adventure.nbt.ListBinaryTag;
import nexus.libs.kyori.adventure.nbt.ListTagSetter;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;

@ApiStatus.NonExtendable
public interface ListBinaryTag$Builder<T extends BinaryTag>
extends ListTagSetter<ListBinaryTag$Builder<T>, T> {
    @NotNull
    public ListBinaryTag build();
}

