/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.CheckReturnValue
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.util;

import nexus.libs.kyori.adventure.util.InheritanceAwareMap$Builder;
import nexus.libs.kyori.adventure.util.InheritanceAwareMapImpl;
import nexus.libs.kyori.adventure.util.InheritanceAwareMapImpl$BuilderImpl;
import org.jetbrains.annotations.CheckReturnValue;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface InheritanceAwareMap<C, V> {
    @NotNull
    public static <K, E> InheritanceAwareMap<K, E> empty() {
        return InheritanceAwareMapImpl.EMPTY;
    }

    public static <K, E> InheritanceAwareMap$Builder<K, E> builder() {
        return new InheritanceAwareMapImpl$BuilderImpl();
    }

    public static <K, E> InheritanceAwareMap$Builder<K, E> builder(InheritanceAwareMap<? extends K, ? extends E> inheritanceAwareMap) {
        return new InheritanceAwareMapImpl$BuilderImpl<K, E>().putAll(inheritanceAwareMap);
    }

    public boolean containsKey(@NotNull Class<? extends C> var1);

    @Nullable
    public V get(@NotNull Class<? extends C> var1);

    @CheckReturnValue
    @NotNull
    public InheritanceAwareMap<C, V> with(@NotNull Class<? extends C> var1, @NotNull V var2);

    @CheckReturnValue
    @NotNull
    public InheritanceAwareMap<C, V> without(@NotNull Class<? extends C> var1);
}

