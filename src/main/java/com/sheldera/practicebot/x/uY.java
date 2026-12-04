/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.vb;
import com.sheldera.practicebot.x.ve;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.UUID;

final class uY
extends Record {
    final UUID dBh;
    final ve dBi;
    final vb dBj;

    uY(UUID uUID, ve ve2, vb vb2) {
        this.dBh = uUID;
        this.dBi = ve2;
        this.dBj = vb2;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{uY.class, "ownerId;type;returnPage", "dBh", "dBi", "dBj"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{uY.class, "ownerId;type;returnPage", "dBh", "dBi", "dBj"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{uY.class, "ownerId;type;returnPage", "dBh", "dBi", "dBj"}, this, object);
    }

    public UUID QG() {
        return this.dBh;
    }

    public ve QH() {
        return this.dBi;
    }

    public vb QI() {
        return this.dBj;
    }
}

