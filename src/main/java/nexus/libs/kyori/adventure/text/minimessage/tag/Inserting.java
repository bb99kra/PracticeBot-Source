/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.text.minimessage.tag;

import nexus.libs.kyori.adventure.text.Component;
import nexus.libs.kyori.adventure.text.minimessage.tag.Tag;
import org.jetbrains.annotations.NotNull;

public interface Inserting
extends Tag {
    @NotNull
    public Component value();

    default public boolean allowsChildren() {
        return true;
    }
}

