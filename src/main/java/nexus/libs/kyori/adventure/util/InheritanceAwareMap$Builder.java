/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.util;

import nexus.libs.kyori.adventure.builder.AbstractBuilder;
import nexus.libs.kyori.adventure.util.InheritanceAwareMap;
import org.jetbrains.annotations.NotNull;

public interface InheritanceAwareMap$Builder<C, V>
extends AbstractBuilder<InheritanceAwareMap<C, V>> {
    @NotNull
    public InheritanceAwareMap$Builder<C, V> strict(boolean var1);

    @NotNull
    public InheritanceAwareMap$Builder<C, V> put(@NotNull Class<? extends C> var1, @NotNull V var2);

    @NotNull
    public InheritanceAwareMap$Builder<C, V> remove(@NotNull Class<? extends C> var1);

    @NotNull
    public InheritanceAwareMap$Builder<C, V> putAll(@NotNull InheritanceAwareMap<? extends C, ? extends V> var1);
}

