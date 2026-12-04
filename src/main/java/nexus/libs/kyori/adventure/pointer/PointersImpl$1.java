/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.pointer;

import java.util.Optional;
import nexus.libs.kyori.adventure.pointer.Pointer;
import nexus.libs.kyori.adventure.pointer.Pointers;
import nexus.libs.kyori.adventure.pointer.Pointers$Builder;
import nexus.libs.kyori.adventure.pointer.PointersImpl$BuilderImpl;
import org.jetbrains.annotations.NotNull;

class PointersImpl$1
implements Pointers {
    PointersImpl$1() {
    }

    @Override
    @NotNull
    public <T> Optional<T> get(@NotNull Pointer<T> pointer) {
        return Optional.empty();
    }

    @Override
    public <T> boolean supports(@NotNull Pointer<T> pointer) {
        return false;
    }

    @Override
    public Pointers$Builder toBuilder() {
        return new PointersImpl$BuilderImpl();
    }

    public String toString() {
        return "EmptyPointers";
    }
}

