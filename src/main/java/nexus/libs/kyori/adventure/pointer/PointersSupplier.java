/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.ApiStatus$NonExtendable
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.pointer;

import java.util.function.Function;
import nexus.libs.kyori.adventure.pointer.Pointer;
import nexus.libs.kyori.adventure.pointer.Pointers;
import nexus.libs.kyori.adventure.pointer.PointersSupplier$Builder;
import nexus.libs.kyori.adventure.pointer.PointersSupplierImpl$BuilderImpl;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ApiStatus.NonExtendable
public interface PointersSupplier<T> {
    @NotNull
    public static <T> PointersSupplier$Builder<T> builder() {
        return new PointersSupplierImpl$BuilderImpl();
    }

    @NotNull
    public Pointers view(@NotNull T var1);

    public <P> boolean supports(@NotNull Pointer<P> var1);

    @Nullable
    public <P> Function<? super T, P> resolver(@NotNull Pointer<P> var1);
}

