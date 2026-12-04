/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.util.reflect;

import java.lang.invoke.MethodHandle;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class FieldAccessor<T, V> {
    private final MethodHandle getter;
    private final MethodHandle setter;

    public FieldAccessor(@NotNull MethodHandle methodHandle, @Nullable MethodHandle methodHandle2) {
        this.getter = methodHandle;
        this.setter = methodHandle2;
    }

    public Object get(@Nullable T t2) {
        try {
            if (t2 == null) {
                return this.getter.invoke();
            }
            return this.getter.invoke(t2);
        }
        catch (Throwable throwable) {
            throw new IllegalStateException("couldn't set value of field", throwable);
        }
    }

    public void set(T t2, V v2) {
        if (this.setter == null) {
            throw new IllegalStateException("cannot set static final field");
        }
        try {
            this.setter.invokeExact(t2, v2);
        }
        catch (Throwable throwable) {
            throw new IllegalStateException("couldn't set value of field", throwable);
        }
    }
}

