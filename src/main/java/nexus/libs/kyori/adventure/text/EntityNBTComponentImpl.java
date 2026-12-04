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
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.ComponentLike;
import nexus.libs.kyori.adventure.text.EntityNBTComponent;
import nexus.libs.kyori.adventure.text.EntityNBTComponent$Builder;
import nexus.libs.kyori.adventure.text.EntityNBTComponentImpl$BuilderImpl;
import nexus.libs.kyori.adventure.text.NBTComponentImpl;
import nexus.libs.kyori.adventure.text.format.Style;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class EntityNBTComponentImpl
extends NBTComponentImpl<EntityNBTComponent, EntityNBTComponent$Builder>
implements EntityNBTComponent {
    private final String selector;

    static EntityNBTComponent create(@NotNull List<? extends ComponentLike> list, @NotNull Style style, String string, boolean bl2, @Nullable ComponentLike componentLike, String string2) {
        return new EntityNBTComponentImpl(ComponentLike.asComponents(list, IS_NOT_EMPTY), Objects.requireNonNull(style, "style"), Objects.requireNonNull(string, "nbtPath"), bl2, ComponentLike.unbox(componentLike), Objects.requireNonNull(string2, "selector"));
    }

    EntityNBTComponentImpl(@NotNull List<Component> list, @NotNull Style style, String string, boolean bl2, @Nullable Component component, String string2) {
        super(list, style, string, bl2, component);
        this.selector = string2;
    }

    @Override
    @NotNull
    public EntityNBTComponent nbtPath(@NotNull String string) {
        if (Objects.equals(this.nbtPath, string)) {
            return this;
        }
        return EntityNBTComponentImpl.create(this.children, this.style, string, this.interpret, this.separator, this.selector);
    }

    @Override
    @NotNull
    public EntityNBTComponent interpret(boolean bl2) {
        if (this.interpret == bl2) {
            return this;
        }
        return EntityNBTComponentImpl.create(this.children, this.style, this.nbtPath, bl2, this.separator, this.selector);
    }

    @Override
    @Nullable
    public Component separator() {
        return this.separator;
    }

    @Override
    @NotNull
    public EntityNBTComponent separator(@Nullable ComponentLike componentLike) {
        return EntityNBTComponentImpl.create(this.children, this.style, this.nbtPath, this.interpret, componentLike, this.selector);
    }

    @Override
    @NotNull
    public String selector() {
        return this.selector;
    }

    @Override
    @NotNull
    public EntityNBTComponent selector(@NotNull String string) {
        if (Objects.equals(this.selector, string)) {
            return this;
        }
        return EntityNBTComponentImpl.create(this.children, this.style, this.nbtPath, this.interpret, this.separator, string);
    }

    @Override
    @NotNull
    public EntityNBTComponent children(@NotNull List<? extends ComponentLike> list) {
        return EntityNBTComponentImpl.create(list, this.style, this.nbtPath, this.interpret, this.separator, this.selector);
    }

    @Override
    @NotNull
    public EntityNBTComponent style(@NotNull Style style) {
        return EntityNBTComponentImpl.create(this.children, style, this.nbtPath, this.interpret, this.separator, this.selector);
    }

    @Override
    public boolean equals(@Nullable Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof EntityNBTComponent)) {
            return false;
        }
        if (!super.equals(object)) {
            return false;
        }
        EntityNBTComponentImpl entityNBTComponentImpl = (EntityNBTComponentImpl)object;
        return Objects.equals(this.selector, entityNBTComponentImpl.selector());
    }

    @Override
    public int hashCode() {
        int n2 = super.hashCode();
        n2 = 31 * n2 + this.selector.hashCode();
        return n2;
    }

    @Override
    public String toString() {
        return Internals.toString(this);
    }

    @Override
    public EntityNBTComponent$Builder toBuilder() {
        return new EntityNBTComponentImpl$BuilderImpl(this);
    }
}

