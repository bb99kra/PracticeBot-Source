/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.text;

import java.util.List;
import java.util.Objects;
import nexus.libs.kyori.adventure.internal.Internals;
import nexus.libs.kyori.adventure.key.Key;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.ComponentLike;
import nexus.libs.kyori.adventure.text.NBTComponentImpl;
import nexus.libs.kyori.adventure.text.StorageNBTComponent;
import nexus.libs.kyori.adventure.text.StorageNBTComponent$Builder;
import nexus.libs.kyori.adventure.text.StorageNBTComponentImpl$BuilderImpl;
import nexus.libs.kyori.adventure.text.format.Style;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class StorageNBTComponentImpl
extends NBTComponentImpl<StorageNBTComponent, StorageNBTComponent$Builder>
implements StorageNBTComponent {
    private final Key storage;

    @NotNull
    static StorageNBTComponent create(@NotNull List<? extends ComponentLike> list, @NotNull Style style, String string, boolean bl2, @Nullable ComponentLike componentLike, @NotNull Key key) {
        return new StorageNBTComponentImpl(ComponentLike.asComponents(list, IS_NOT_EMPTY), Objects.requireNonNull(style, "style"), Objects.requireNonNull(string, "nbtPath"), bl2, ComponentLike.unbox(componentLike), Objects.requireNonNull(key, "storage"));
    }

    StorageNBTComponentImpl(@NotNull List<Component> list, @NotNull Style style, String string, boolean bl2, @Nullable Component component, Key key) {
        super(list, style, string, bl2, component);
        this.storage = key;
    }

    @Override
    @NotNull
    public StorageNBTComponent nbtPath(@NotNull String string) {
        if (Objects.equals(this.nbtPath, string)) {
            return this;
        }
        return StorageNBTComponentImpl.create(this.children, this.style, string, this.interpret, this.separator, this.storage);
    }

    @Override
    @NotNull
    public StorageNBTComponent interpret(boolean bl2) {
        if (this.interpret == bl2) {
            return this;
        }
        return StorageNBTComponentImpl.create(this.children, this.style, this.nbtPath, bl2, this.separator, this.storage);
    }

    @Override
    @Nullable
    public Component separator() {
        return this.separator;
    }

    @Override
    @NotNull
    public StorageNBTComponent separator(@Nullable ComponentLike componentLike) {
        return StorageNBTComponentImpl.create(this.children, this.style, this.nbtPath, this.interpret, componentLike, this.storage);
    }

    @Override
    @NotNull
    public Key storage() {
        return this.storage;
    }

    @Override
    @NotNull
    public StorageNBTComponent storage(@NotNull Key key) {
        if (Objects.equals(this.storage, key)) {
            return this;
        }
        return StorageNBTComponentImpl.create(this.children, this.style, this.nbtPath, this.interpret, this.separator, key);
    }

    @Override
    @NotNull
    public StorageNBTComponent children(@NotNull List<? extends ComponentLike> list) {
        return StorageNBTComponentImpl.create(list, this.style, this.nbtPath, this.interpret, this.separator, this.storage);
    }

    @Override
    @NotNull
    public StorageNBTComponent style(@NotNull Style style) {
        return StorageNBTComponentImpl.create(this.children, style, this.nbtPath, this.interpret, this.separator, this.storage);
    }

    @Override
    public boolean equals(@Nullable Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof StorageNBTComponent)) {
            return false;
        }
        if (!super.equals(object)) {
            return false;
        }
        StorageNBTComponentImpl storageNBTComponentImpl = (StorageNBTComponentImpl)object;
        return Objects.equals(this.storage, storageNBTComponentImpl.storage());
    }

    @Override
    public int hashCode() {
        int n2 = super.hashCode();
        n2 = 31 * n2 + this.storage.hashCode();
        return n2;
    }

    @Override
    public String toString() {
        return Internals.toString(this);
    }

    @Override
    public StorageNBTComponent$Builder toBuilder() {
        return new StorageNBTComponentImpl$BuilderImpl(this);
    }
}

