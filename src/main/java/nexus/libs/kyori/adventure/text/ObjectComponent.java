/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.text;

import java.util.stream.Stream;
import nexus.libs.kyori.adventure.text.BuildableComponent;
import nexus.libs.kyori.adventure.text.ObjectComponent$Builder;
import nexus.libs.kyori.adventure.text.ScopedComponent;
import nexus.libs.kyori.adventure.text.object.ObjectContents;
import nexus.libs.kyori.examination.ExaminableProperty;
import org.jetbrains.annotations.NotNull;

public interface ObjectComponent
extends BuildableComponent<ObjectComponent, ObjectComponent$Builder>,
ScopedComponent<ObjectComponent> {
    @NotNull
    public ObjectContents contents();

    @NotNull
    public ObjectComponent contents(@NotNull ObjectContents var1);

    @Override
    @NotNull
    default public Stream<? extends ExaminableProperty> examinableProperties() {
        return Stream.concat(Stream.of(ExaminableProperty.of("contents", this.contents())), BuildableComponent.super.examinableProperties());
    }
}

