/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.UUID;

final class oh
extends Record {
    final UUID cvo;
    final long cvp;

    oh(UUID uUID, long l2) {
        this.cvo = uUID;
        this.cvp = l2;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{oh.class, "playerId;timestampMillis", "cvo", "cvp"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{oh.class, "playerId;timestampMillis", "cvo", "cvp"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{oh.class, "playerId;timestampMillis", "cvo", "cvp"}, this, object);
    }

    public UUID CA() {
        return this.cvo;
    }

    public long CB() {
        return this.cvp;
    }
}

