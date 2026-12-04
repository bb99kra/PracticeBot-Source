/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.platform.facet;

import nexus.libs.kyori.adventure.platform.facet.Facet$Message;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface Facet$Book<V, M, B>
extends Facet$Message<V, M> {
    @Nullable
    public B createBook(@NotNull String var1, @NotNull String var2, @NotNull Iterable<M> var3);

    public void openBook(@NotNull V var1, @NotNull B var2);
}

