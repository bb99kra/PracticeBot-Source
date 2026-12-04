/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.Contract
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.builder;

import java.util.function.Consumer;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@FunctionalInterface
public interface AbstractBuilder<R> {
    @Contract(mutates="param1")
    @NotNull
    public static <R, B extends AbstractBuilder<R>> R configureAndBuild(@NotNull B b2, @Nullable Consumer<? super B> consumer) {
        if (consumer != null) {
            consumer.accept(b2);
        }
        return b2.build();
    }

    @Contract(value="-> new", pure=true)
    @NotNull
    public R build();
}

