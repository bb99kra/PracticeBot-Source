/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.ApiStatus$ScheduledForRemoval
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.kyori.adventure.key;

import java.util.Objects;
import nexus.libs.kyori.adventure.key.Key;
import nexus.libs.kyori.adventure.key.Keyed;
import nexus.libs.kyori.adventure.key.KeyedValueImpl;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.NotNull;

public interface KeyedValue<T>
extends Keyed {
    @NotNull
    public static <T> KeyedValue<T> keyedValue(@NotNull Key key, @NotNull T t2) {
        return new KeyedValueImpl<T>(key, Objects.requireNonNull(t2, "value"));
    }

    @Deprecated
    @ApiStatus.ScheduledForRemoval(inVersion="5.0.0")
    @NotNull
    public static <T> KeyedValue<T> of(@NotNull Key key, @NotNull T t2) {
        return new KeyedValueImpl<T>(key, Objects.requireNonNull(t2, "value"));
    }

    @NotNull
    public T value();
}

