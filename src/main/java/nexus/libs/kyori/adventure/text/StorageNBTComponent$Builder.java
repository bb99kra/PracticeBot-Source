/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Contract
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.text;

import nexus.libs.kyori.adventure.key.Key;
import nexus.libs.kyori.adventure.text.NBTComponentBuilder;
import nexus.libs.kyori.adventure.text.StorageNBTComponent;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;

public interface StorageNBTComponent$Builder
extends NBTComponentBuilder<StorageNBTComponent, StorageNBTComponent$Builder> {
    @Contract(value="_ -> this")
    @NotNull
    public StorageNBTComponent$Builder storage(@NotNull Key var1);
}

