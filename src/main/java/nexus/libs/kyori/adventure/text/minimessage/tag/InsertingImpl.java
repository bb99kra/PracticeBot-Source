/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.text.minimessage.tag;

import java.util.Objects;
import java.util.stream.Stream;
import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.minimessage.tag.AbstractTag;
import nexus.libs.kyori.adventure.text.minimessage.tag.Inserting;
import nexus.libs.kyori.examination.ExaminableProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class InsertingImpl
extends AbstractTag
implements Inserting {
    private final boolean allowsChildren;
    private final Component value;

    InsertingImpl(boolean bl2, Component component) {
        this.allowsChildren = bl2;
        this.value = component;
    }

    @Override
    public boolean allowsChildren() {
        return this.allowsChildren;
    }

    @Override
    @NotNull
    public Component value() {
        return this.value;
    }

    public int hashCode() {
        return Objects.hash(this.allowsChildren, this.value);
    }

    public boolean equals(@Nullable Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof InsertingImpl)) {
            return false;
        }
        InsertingImpl insertingImpl = (InsertingImpl)object;
        return this.allowsChildren == insertingImpl.allowsChildren && Objects.equals(this.value, insertingImpl.value);
    }

    @Override
    @NotNull
    public Stream<? extends ExaminableProperty> examinableProperties() {
        return Stream.of(ExaminableProperty.of("allowsChildren", this.allowsChildren), ExaminableProperty.of("value", this.value));
    }
}

