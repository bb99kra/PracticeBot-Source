/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.util.reflect;

import java.lang.invoke.MethodHandle;
import org.jetbrains.annotations.NotNull;

public final class ConstructorAccessor<T> {
    private final MethodHandle handle;

    public ConstructorAccessor(@NotNull MethodHandle methodHandle) {
        this.handle = methodHandle;
    }

    @NotNull
    public T invoke(Object ... objectArray) {
        try {
            return (T)this.handle.invokeExact(objectArray);
        }
        catch (Throwable throwable) {
            throw new IllegalStateException("couldn't instantiate constructor", throwable);
        }
    }
}

