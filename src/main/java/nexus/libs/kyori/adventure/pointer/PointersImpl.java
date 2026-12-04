/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.pointer;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Supplier;
import nexus.libs.kyori.adventure.pointer.Pointer;
import nexus.libs.kyori.adventure.pointer.Pointers;
import nexus.libs.kyori.adventure.pointer.Pointers$Builder;
import nexus.libs.kyori.adventure.pointer.PointersImpl$1;
import nexus.libs.kyori.adventure.pointer.PointersImpl$BuilderImpl;
import org.jetbrains.annotations.NotNull;

final class PointersImpl
implements Pointers {
    static final Pointers EMPTY = new PointersImpl$1();
    private final Map<Pointer<?>, Supplier<?>> pointers;

    PointersImpl(@NotNull PointersImpl$BuilderImpl pointersImpl$BuilderImpl) {
        this.pointers = new HashMap(PointersImpl$BuilderImpl.access$000(pointersImpl$BuilderImpl));
    }

    @Override
    @NotNull
    public <T> Optional<T> get(@NotNull Pointer<T> pointer) {
        Objects.requireNonNull(pointer, "pointer");
        Supplier<?> supplier = this.pointers.get(pointer);
        if (supplier == null) {
            return Optional.empty();
        }
        return Optional.ofNullable(supplier.get());
    }

    @Override
    public <T> boolean supports(@NotNull Pointer<T> pointer) {
        Objects.requireNonNull(pointer, "pointer");
        return this.pointers.containsKey(pointer);
    }

    @Override
    public Pointers$Builder toBuilder() {
        return new PointersImpl$BuilderImpl(this);
    }

    static /* synthetic */ Map access$100(PointersImpl pointersImpl) {
        return pointersImpl.pointers;
    }
}

