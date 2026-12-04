/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.text;

import java.util.Objects;
import nexus.libs.kyori.adventure.key.Key;
import nexus.libs.kyori.adventure.text.AbstractNBTComponentBuilder;
import nexus.libs.kyori.adventure.text.StorageNBTComponent;
import nexus.libs.kyori.adventure.text.StorageNBTComponent$Builder;
import nexus.libs.kyori.adventure.text.StorageNBTComponentImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

class StorageNBTComponentImpl$BuilderImpl
extends AbstractNBTComponentBuilder<StorageNBTComponent, StorageNBTComponent$Builder>
implements StorageNBTComponent$Builder {
    @Nullable
    private Key storage;

    StorageNBTComponentImpl$BuilderImpl() {
    }

    StorageNBTComponentImpl$BuilderImpl(@NotNull StorageNBTComponent storageNBTComponent) {
        super(storageNBTComponent);
        this.storage = storageNBTComponent.storage();
    }

    @Override
    public StorageNBTComponent$Builder storage(@NotNull Key key) {
        this.storage = Objects.requireNonNull(key, "storage");
        return this;
    }

    @Override
    @NotNull
    public StorageNBTComponent build() {
        if (this.nbtPath == null) {
            throw new IllegalStateException("nbt path must be set");
        }
        if (this.storage == null) {
            throw new IllegalStateException("storage must be set");
        }
        return StorageNBTComponentImpl.create(this.children, this.buildStyle(), this.nbtPath, this.interpret, this.separator, this.storage);
    }
}

