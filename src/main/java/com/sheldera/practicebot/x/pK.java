/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.pH;
import com.sheldera.practicebot.x.pI;
import com.sheldera.practicebot.x.pO;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.Objects;

public final class pK
extends Record {
    private final pO cEZ;
    private final pI cFa;
    private final long cFb;
    private final long cFc;
    private final pH cFd;

    public pK(pO pO2, pI pI2, long l2, long l3, pH pH2) {
        Objects.requireNonNull(pO2, "technique");
        Objects.requireNonNull(pI2, "progress");
        Objects.requireNonNull(pH2, "effects");
        if (l2 < 0L || l3 < l2) {
            throw new IllegalArgumentException("invalid sequence time window");
        }
        this.cEZ = pO2;
        this.cFa = pI2;
        this.cFb = l2;
        this.cFc = l3;
        this.cFd = pH2;
    }

    public boolean FJ() {
        return this.cFa.ordinal() >= pI.FIRST_VISIBLE_ACTION.ordinal() || this.cFd.FC();
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{pK.class, "technique;progress;startTick;deadlineTick;effects", "cEZ", "cFa", "cFb", "cFc", "cFd"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{pK.class, "technique;progress;startTick;deadlineTick;effects", "cEZ", "cFa", "cFb", "cFc", "cFd"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{pK.class, "technique;progress;startTick;deadlineTick;effects", "cEZ", "cFa", "cFb", "cFc", "cFd"}, this, object);
    }

    public pO EC() {
        return this.cEZ;
    }

    public pI FK() {
        return this.cFa;
    }

    public long FL() {
        return this.cFb;
    }

    public long FM() {
        return this.cFc;
    }

    public pH FN() {
        return this.cFd;
    }
}

