/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.text;

import java.util.Objects;
import nexus.libs.kyori.adventure.text.AbstractNBTComponentBuilder;
import nexus.libs.kyori.adventure.text.EntityNBTComponent;
import nexus.libs.kyori.adventure.text.EntityNBTComponent$Builder;
import nexus.libs.kyori.adventure.text.EntityNBTComponentImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class EntityNBTComponentImpl$BuilderImpl
extends AbstractNBTComponentBuilder<EntityNBTComponent, EntityNBTComponent$Builder>
implements EntityNBTComponent$Builder {
    @Nullable
    private String selector;

    EntityNBTComponentImpl$BuilderImpl() {
    }

    EntityNBTComponentImpl$BuilderImpl(@NotNull EntityNBTComponent entityNBTComponent) {
        super(entityNBTComponent);
        this.selector = entityNBTComponent.selector();
    }

    @Override
    public EntityNBTComponent$Builder selector(@NotNull String string) {
        this.selector = Objects.requireNonNull(string, "selector");
        return this;
    }

    @Override
    @NotNull
    public EntityNBTComponent build() {
        if (this.nbtPath == null) {
            throw new IllegalStateException("nbt path must be set");
        }
        if (this.selector == null) {
            throw new IllegalStateException("selector must be set");
        }
        return EntityNBTComponentImpl.create(this.children, this.buildStyle(), this.nbtPath, this.interpret, this.separator, this.selector);
    }
}

