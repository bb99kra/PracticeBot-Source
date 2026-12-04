/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.text;

import nexus.libs.kyori.adventure.text.ComponentLike;
import org.jetbrains.annotations.NotNull;

public interface VirtualComponentRenderer<C> {
    public ComponentLike apply(@NotNull C var1);

    @NotNull
    default public String fallbackString() {
        return "";
    }
}

