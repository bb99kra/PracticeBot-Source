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
import nexus.libs.kyori.adventure.text.AbstractComponent;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.ComponentLike;
import nexus.libs.kyori.adventure.text.ObjectComponent;
import nexus.libs.kyori.adventure.text.ObjectComponent$Builder;
import nexus.libs.kyori.adventure.text.ObjectComponentImpl$BuilderImpl;
import nexus.libs.kyori.adventure.text.format.Style;
import nexus.libs.kyori.adventure.text.object.ObjectContents;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class ObjectComponentImpl
extends AbstractComponent
implements ObjectComponent {
    private final ObjectContents contents;

    private ObjectComponentImpl(@NotNull List<Component> list, @NotNull Style style, @NotNull ObjectContents objectContents) {
        super(list, style);
        this.contents = objectContents;
    }

    @Override
    @NotNull
    public ObjectContents contents() {
        return this.contents;
    }

    @Override
    @NotNull
    public ObjectComponent contents(@NotNull ObjectContents objectContents) {
        return ObjectComponentImpl.create(this.children, this.style, objectContents);
    }

    @Override
    public boolean equals(@Nullable Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof ObjectComponent)) {
            return false;
        }
        if (!super.equals(object)) {
            return false;
        }
        ObjectComponentImpl objectComponentImpl = (ObjectComponentImpl)object;
        return Objects.equals(this.contents, objectComponentImpl.contents());
    }

    @Override
    public int hashCode() {
        int n2 = super.hashCode();
        n2 = 31 * n2 + this.contents.hashCode();
        return n2;
    }

    @Override
    public String toString() {
        return Internals.toString(this);
    }

    @Override
    @NotNull
    public ObjectComponent$Builder toBuilder() {
        return new ObjectComponentImpl$BuilderImpl(this);
    }

    @NotNull
    static ObjectComponentImpl create(@NotNull List<? extends ComponentLike> list, @NotNull Style style, @NotNull ObjectContents objectContents) {
        return new ObjectComponentImpl(ComponentLike.asComponents(list, IS_NOT_EMPTY), Objects.requireNonNull(style, "style"), Objects.requireNonNull(objectContents, "contents"));
    }

    @Override
    @NotNull
    public ObjectComponent children(@NotNull List<? extends ComponentLike> list) {
        return ObjectComponentImpl.create(list, this.style, this.contents);
    }

    @Override
    @NotNull
    public ObjectComponent style(@NotNull Style style) {
        return ObjectComponentImpl.create(this.children, style, this.contents);
    }
}

