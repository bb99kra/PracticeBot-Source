/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.UUID;

public final class un
extends Record {
    private final UUID doG;
    private final String doH;
    private final String doI;
    private final String doJ;

    public un(UUID uUID, String string, String string2, String string3) {
        this.doG = uUID;
        this.doH = string;
        this.doI = string2;
        this.doJ = string3;
    }

    public boolean CI() {
        return this.doI != null && !this.doI.isBlank();
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{un.class, "uniqueId;name;texture;signature", "doG", "doH", "doI", "doJ"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{un.class, "uniqueId;name;texture;signature", "doG", "doH", "doI", "doJ"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{un.class, "uniqueId;name;texture;signature", "doG", "doH", "doI", "doJ"}, this, object);
    }

    public UUID hQ() {
        return this.doG;
    }

    public String name() {
        return this.doH;
    }

    public String texture() {
        return this.doI;
    }

    public String signature() {
        return this.doJ;
    }
}

