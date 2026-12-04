/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Contract
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.util;

import java.util.function.Consumer;
import nexus.libs.kyori.adventure.builder.AbstractBuilder;
import nexus.libs.kyori.adventure.util.Buildable$Builder;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public interface Buildable<R, B extends Buildable$Builder<R>> {
    @Deprecated
    @Contract(mutates="param1")
    @NotNull
    public static <R extends Buildable<R, B>, B extends Buildable$Builder<R>> R configureAndBuild(@NotNull B b2, @Nullable Consumer<? super B> consumer) {
        return (R)((Buildable)AbstractBuilder.configureAndBuild(b2, consumer));
    }

    @Contract(value="-> new", pure=true)
    @NotNull
    public B toBuilder();
}

