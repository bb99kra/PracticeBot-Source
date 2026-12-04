/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.ApiStatus$Internal
 *  org.jetbrains.annotations.ApiStatus$NonExtendable
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.kyori.adventure.internal.properties;

import java.util.Objects;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@ApiStatus.Internal
@ApiStatus.NonExtendable
public interface AdventureProperties$Property<T> {
    @Nullable
    public T value();

    @NotNull
    default public T valueOr(@NotNull T t2) {
        T t3 = this.value();
        return t3 == null ? Objects.requireNonNull(t2, "defaultValue") : t3;
    }
}

