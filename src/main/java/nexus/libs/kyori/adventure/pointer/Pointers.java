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

import java.util.Optional;
import java.util.function.Supplier;
import nexus.libs.kyori.adventure.pointer.Pointer;
import nexus.libs.kyori.adventure.pointer.Pointers$Builder;
import nexus.libs.kyori.adventure.pointer.PointersImpl;
import nexus.libs.kyori.adventure.pointer.PointersImpl$BuilderImpl;
import nexus.libs.kyori.adventure.util.Buildable;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ApiStatus.NonExtendable
public interface Pointers
extends Buildable<Pointers, Pointers$Builder> {
    @Contract(pure=true)
    @NotNull
    public static Pointers empty() {
        return PointersImpl.EMPTY;
    }

    @Contract(pure=true)
    @NotNull
    public static Pointers$Builder builder() {
        return new PointersImpl$BuilderImpl();
    }

    @NotNull
    public <T> Optional<T> get(@NotNull Pointer<T> var1);

    @Contract(value="_, null -> _; _, !null -> !null")
    @Nullable
    default public <T> T getOrDefault(@NotNull Pointer<T> pointer, @Nullable T t2) {
        return this.get(pointer).orElse(t2);
    }

    default public <T> T getOrDefaultFrom(@NotNull Pointer<T> pointer, @NotNull Supplier<? extends T> supplier) {
        return this.get(pointer).orElseGet(supplier);
    }

    public <T> boolean supports(@NotNull Pointer<T> var1);
}

