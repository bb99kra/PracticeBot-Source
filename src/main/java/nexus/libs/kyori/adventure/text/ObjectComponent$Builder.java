/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.text;

import nexus.libs.kyori.adventure.text.ComponentBuilder;
import nexus.libs.kyori.adventure.text.ObjectComponent;
import nexus.libs.kyori.adventure.text.object.ObjectContents;
import org.jetbrains.annotations.NotNull;

public interface ObjectComponent$Builder
extends ComponentBuilder<ObjectComponent, ObjectComponent$Builder> {
    @NotNull
    public ObjectComponent$Builder contents(@NotNull ObjectContents var1);
}

