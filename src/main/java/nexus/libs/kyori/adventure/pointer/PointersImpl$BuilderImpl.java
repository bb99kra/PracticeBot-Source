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
import java.util.function.Supplier;
import nexus.libs.kyori.adventure.pointer.Pointer;
import nexus.libs.kyori.adventure.pointer.Pointers;
import nexus.libs.kyori.adventure.pointer.Pointers$Builder;
import nexus.libs.kyori.adventure.pointer.PointersImpl;
import org.jetbrains.annotations.NotNull;

final class PointersImpl$BuilderImpl
implements Pointers$Builder {
    private final Map<Pointer<?>, Supplier<?>> pointers;

    PointersImpl$BuilderImpl() {
        this.pointers = new HashMap();
    }

    PointersImpl$BuilderImpl(@NotNull PointersImpl pointersImpl) {
        this.pointers = new HashMap(PointersImpl.access$100(pointersImpl));
    }

    @Override
    @NotNull
    public <T> Pointers$Builder withDynamic(@NotNull Pointer<T> pointer, @NotNull Supplier<T> supplier) {
        this.pointers.put(Objects.requireNonNull(pointer, "pointer"), Objects.requireNonNull(supplier, "value"));
        return this;
    }

    @Override
    @NotNull
    public Pointers build() {
        return new PointersImpl(this);
    }

    static /* synthetic */ Map access$000(PointersImpl$BuilderImpl pointersImpl$BuilderImpl) {
        return pointersImpl$BuilderImpl.pointers;
    }
}

