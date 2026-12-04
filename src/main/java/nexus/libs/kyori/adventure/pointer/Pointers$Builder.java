/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.ApiStatus$NonExtendable
 *  org.jetbrains.annotations.Contract
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.pointer;

import java.util.function.Supplier;
import nexus.libs.kyori.adventure.builder.AbstractBuilder;
import nexus.libs.kyori.adventure.pointer.Pointer;
import nexus.libs.kyori.adventure.pointer.Pointers;
import nexus.libs.kyori.adventure.util.Buildable$Builder;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ApiStatus.NonExtendable
public interface Pointers$Builder
extends AbstractBuilder<Pointers>,
Buildable$Builder<Pointers> {
    @Contract(value="_, _ -> this")
    @NotNull
    default public <T> Pointers$Builder withStatic(@NotNull Pointer<T> pointer, @Nullable T t2) {
        return this.withDynamic(pointer, () -> t2);
    }

    @Contract(value="_, _ -> this")
    @NotNull
    public <T> Pointers$Builder withDynamic(@NotNull Pointer<T> var1, @NotNull Supplier<T> var2);
}

