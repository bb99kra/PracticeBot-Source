/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.key;

import nexus.libs.kyori.adventure.key.KeyPattern$Namespace;
import org.jetbrains.annotations.NotNull;

public interface Namespaced {
    @KeyPattern$Namespace
    @NotNull
    public String namespace();
}

