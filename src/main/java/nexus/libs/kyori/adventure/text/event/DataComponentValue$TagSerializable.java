/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.text.event;

import nexus.libs.kyori.adventure.nbt.api.BinaryTagHolder;
import nexus.libs.kyori.adventure.text.event.DataComponentValue;
import org.jetbrains.annotations.NotNull;

public interface DataComponentValue$TagSerializable
extends DataComponentValue {
    @NotNull
    public BinaryTagHolder asBinaryTag();
}

