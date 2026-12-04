/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.jetbrains.annotations.NotNull
 */
package nexus.libs.megavex.scoreboardlibrary.implementation.packetAdapter.util.reflect;

import java.lang.invoke.MethodHandle;
import org.jetbrains.annotations.NotNull;

public final class MethodAccessor {
    private final MethodHandle handle;

    public MethodAccessor(@NotNull MethodHandle methodHandle) {
        this.handle = methodHandle;
    }

    public Object invoke(Object ... objectArray) {
        try {
            return this.handle.invokeExact(objectArray);
        }
        catch (Throwable throwable) {
            throw new IllegalStateException("couldn't set value of field", throwable);
        }
    }
}

