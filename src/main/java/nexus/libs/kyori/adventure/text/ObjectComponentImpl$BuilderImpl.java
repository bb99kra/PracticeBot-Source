/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.text;

import java.util.Objects;
import nexus.libs.kyori.adventure.text.AbstractComponentBuilder;
import nexus.libs.kyori.adventure.text.ObjectComponent;
import nexus.libs.kyori.adventure.text.ObjectComponent$Builder;
import nexus.libs.kyori.adventure.text.ObjectComponentImpl;
import nexus.libs.kyori.adventure.text.object.ObjectContents;
import org.jetbrains.annotations.NotNull;

final class ObjectComponentImpl$BuilderImpl
extends AbstractComponentBuilder<ObjectComponent, ObjectComponent$Builder>
implements ObjectComponent$Builder {
    private ObjectContents objectContents;

    ObjectComponentImpl$BuilderImpl() {
    }

    ObjectComponentImpl$BuilderImpl(@NotNull ObjectComponent objectComponent) {
        super(objectComponent);
        this.objectContents = objectComponent.contents();
    }

    @Override
    @NotNull
    public ObjectComponent$Builder contents(@NotNull ObjectContents objectContents) {
        this.objectContents = Objects.requireNonNull(objectContents, "contents");
        return this;
    }

    @Override
    @NotNull
    public ObjectComponent build() {
        if (this.objectContents == null) {
            throw new IllegalStateException("contents must be set");
        }
        return ObjectComponentImpl.create(this.children, this.buildStyle(), this.objectContents);
    }
}

