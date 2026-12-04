/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.pointer;

import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Function;
import nexus.libs.kyori.adventure.pointer.Pointer;
import nexus.libs.kyori.adventure.pointer.Pointers;
import nexus.libs.kyori.adventure.pointer.Pointers$Builder;
import nexus.libs.kyori.adventure.pointer.PointersSupplier;
import nexus.libs.kyori.adventure.pointer.PointersSupplierImpl;
import org.jetbrains.annotations.NotNull;

final class PointersSupplierImpl$ForwardingPointers<U>
implements Pointers {
    private final U instance;
    private final PointersSupplierImpl<U> supplier;

    PointersSupplierImpl$ForwardingPointers(@NotNull U u2, @NotNull PointersSupplierImpl<U> pointersSupplierImpl) {
        this.instance = u2;
        this.supplier = pointersSupplierImpl;
    }

    @Override
    @NotNull
    public <T> Optional<T> get(@NotNull Pointer<T> pointer) {
        PointersSupplier pointersSupplier;
        Function<U, U> function = (Function<U, U>)PointersSupplierImpl.access$200(this.supplier).get(Objects.requireNonNull(pointer, "pointer"));
        if (function == null && (pointersSupplier = PointersSupplierImpl.access$300(this.supplier)) != null) {
            function = pointersSupplier.resolver(pointer);
        }
        if (function == null) {
            return Optional.empty();
        }
        return Optional.ofNullable(function.apply(this.instance));
    }

    @Override
    public <T> boolean supports(@NotNull Pointer<T> pointer) {
        return this.supplier.supports(pointer);
    }

    @Override
    public Pointers$Builder toBuilder() {
        Pointers$Builder pointers$Builder = PointersSupplierImpl.access$300(this.supplier) == null ? Pointers.builder() : (Pointers$Builder)PointersSupplierImpl.access$300(this.supplier).view(this.instance).toBuilder();
        for (Map.Entry entry : PointersSupplierImpl.access$200(this.supplier).entrySet()) {
            pointers$Builder.withDynamic((Pointer)entry.getKey(), () -> ((Function)entry.getValue()).apply(this.instance));
        }
        return pointers$Builder;
    }
}

