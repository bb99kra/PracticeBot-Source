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
import java.util.function.Function;
import nexus.libs.kyori.adventure.pointer.Pointer;
import nexus.libs.kyori.adventure.pointer.PointersSupplier;
import nexus.libs.kyori.adventure.pointer.PointersSupplier$Builder;
import nexus.libs.kyori.adventure.pointer.PointersSupplierImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class PointersSupplierImpl$BuilderImpl<T>
implements PointersSupplier$Builder<T> {
    @Nullable
    private PointersSupplier<? super T> parent = null;
    private final Map<Pointer<?>, Function<T, ?>> resolvers = new HashMap();

    PointersSupplierImpl$BuilderImpl() {
    }

    @Override
    @NotNull
    public PointersSupplier$Builder<T> parent(@Nullable PointersSupplier<? super T> pointersSupplier) {
        this.parent = pointersSupplier;
        return this;
    }

    @Override
    @NotNull
    public <P> PointersSupplier$Builder<T> resolving(@NotNull Pointer<P> pointer, @NotNull Function<T, P> function) {
        this.resolvers.put(pointer, function);
        return this;
    }

    @Override
    @NotNull
    public PointersSupplier<T> build() {
        return new PointersSupplierImpl(this);
    }

    static /* synthetic */ PointersSupplier access$000(PointersSupplierImpl$BuilderImpl pointersSupplierImpl$BuilderImpl) {
        return pointersSupplierImpl$BuilderImpl.parent;
    }

    static /* synthetic */ Map access$100(PointersSupplierImpl$BuilderImpl pointersSupplierImpl$BuilderImpl) {
        return pointersSupplierImpl$BuilderImpl.resolvers;
    }
}

