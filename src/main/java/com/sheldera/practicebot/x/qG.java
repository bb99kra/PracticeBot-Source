/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.UUID;

final class qG
extends Record {
    private final UUID cKf;
    private final String cKg;

    qG(UUID uUID, String string) {
        this.cKf = uUID;
        this.cKg = string;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{qG.class, "uuid;name", "cKf", "cKg"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{qG.class, "uuid;name", "cKf", "cKg"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{qG.class, "uuid;name", "cKf", "cKg"}, this, object);
    }

    public UUID uuid() {
        return this.cKf;
    }

    public String name() {
        return this.cKg;
    }
}

