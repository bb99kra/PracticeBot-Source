/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.platform.facet;

import nexus.libs.kyori.adventure.identity.Identity;
import nexus.libs.kyori.adventure.platform.facet.Facet$Message;
import org.jetbrains.annotations.NotNull;

public interface Facet$Chat<V, M>
extends Facet$Message<V, M> {
    public void sendMessage(@NotNull V var1, @NotNull Identity var2, @NotNull M var3, @NotNull Object var4);
}

