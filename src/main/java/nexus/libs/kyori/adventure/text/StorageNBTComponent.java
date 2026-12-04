/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Contract
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.text;

import java.util.stream.Stream;
import nexus.libs.kyori.adventure.key.Key;
import nexus.libs.kyori.adventure.text.NBTComponent;
import nexus.libs.kyori.adventure.text.ScopedComponent;
import nexus.libs.kyori.adventure.text.StorageNBTComponent$Builder;
import nexus.libs.kyori.examination.ExaminableProperty;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;

public interface StorageNBTComponent
extends NBTComponent<StorageNBTComponent, StorageNBTComponent$Builder>,
ScopedComponent<StorageNBTComponent> {
    @NotNull
    public Key storage();

    @Contract(pure=true)
    @NotNull
    public StorageNBTComponent storage(@NotNull Key var1);

    @Override
    @NotNull
    default public Stream<? extends ExaminableProperty> examinableProperties() {
        return Stream.concat(Stream.of(ExaminableProperty.of("storage", this.storage())), NBTComponent.super.examinableProperties());
    }
}

