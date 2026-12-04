/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.pointer;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;
import nexus.libs.kyori.adventure.pointer.Pointer;
import nexus.libs.kyori.adventure.pointer.Pointers;
import nexus.libs.kyori.adventure.pointer.PointersSupplier;
import nexus.libs.kyori.adventure.pointer.PointersSupplierImpl$BuilderImpl;
import nexus.libs.kyori.adventure.pointer.PointersSupplierImpl$ForwardingPointers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class PointersSupplierImpl<T>
implements PointersSupplier<T> {
    @Nullable
    private final PointersSupplier<? super T> parent;
    private final Map<Pointer<?>, Function<T, ?>> resolvers;

    PointersSupplierImpl(@NotNull PointersSupplierImpl$BuilderImpl<T> pointersSupplierImpl$BuilderImpl) {
        this.parent = PointersSupplierImpl$BuilderImpl.access$000(pointersSupplierImpl$BuilderImpl);
        this.resolvers = new HashMap(PointersSupplierImpl$BuilderImpl.access$100(pointersSupplierImpl$BuilderImpl));
    }

    @Override
    @NotNull
    public Pointers view(@NotNull T t2) {
        return new PointersSupplierImpl$ForwardingPointers<T>(t2, this);
    }

    @Override
    public <P> boolean supports(@NotNull Pointer<P> pointer) {
        if (this.resolvers.containsKey(Objects.requireNonNull(pointer, "pointer"))) {
            return true;
        }
        if (this.parent == null) {
            return false;
        }
        return this.parent.supports(pointer);
    }

    @Override
    @Nullable
    public <P> Function<? super T, P> resolver(@NotNull Pointer<P> pointer) {
        Function<T, ?> function = this.resolvers.get(Objects.requireNonNull(pointer, "pointer"));
        if (function != null) {
            return function;
        }
        if (this.parent == null) {
            return null;
        }
        return this.parent.resolver(pointer);
    }

    static /* synthetic */ Map access$200(PointersSupplierImpl pointersSupplierImpl) {
        return pointersSupplierImpl.resolvers;
    }

    static /* synthetic */ PointersSupplier access$300(PointersSupplierImpl pointersSupplierImpl) {
        return pointersSupplierImpl.parent;
    }
}

