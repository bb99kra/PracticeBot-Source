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

import java.util.function.Function;
import nexus.libs.kyori.adventure.builder.AbstractBuilder;
import nexus.libs.kyori.adventure.pointer.Pointer;
import nexus.libs.kyori.adventure.pointer.PointersSupplier;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.Contract;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ApiStatus.NonExtendable
public interface PointersSupplier$Builder<T>
extends AbstractBuilder<PointersSupplier<T>> {
    @Contract(value="_ -> this")
    @NotNull
    public PointersSupplier$Builder<T> parent(@Nullable PointersSupplier<? super T> var1);

    @Contract(value="_, _ -> this")
    @NotNull
    public <P> PointersSupplier$Builder<T> resolving(@NotNull Pointer<P> var1, @NotNull Function<T, P> var2);
}

