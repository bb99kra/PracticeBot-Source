/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.pO;
import com.sheldera.practicebot.x.pm;
import com.sheldera.practicebot.x.pp;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.Objects;

public final class po
extends Record {
    private final pO cEc;
    private final int cEd;
    private final int cEe;
    private final int cEf;
    private final int cEg;
    private final int cEh;
    private final int cEi;
    private final pm cEj;

    public po(pO pO2, int n2, int n3, int n4, int n5, int n6, int n7, pm pm2) {
        Objects.requireNonNull(pO2, "technique");
        Objects.requireNonNull(pm2, "missKind");
        if (n2 < 0 || n3 < 0 || n4 < 0 || n5 < 0 || n6 < 0) {
            throw new IllegalArgumentException("timings cannot be negative");
        }
        this.cEc = pO2;
        this.cEd = n2;
        this.cEe = n3;
        this.cEf = n4;
        this.cEg = n5;
        this.cEh = n6;
        this.cEi = n7;
        this.cEj = pm2;
    }

    public int a(pp pp2) {
        Objects.requireNonNull(pp2, "stage");
        return switch (pp2.ordinal()) {
            default -> throw new MatchException(null, null);
            case 0 -> this.cEd;
            case 1 -> this.cEe;
            case 2, 3, 5, 6 -> this.cEf + (this.cEj == pm.PLACEMENT_FUMBLE ? 2 : 0);
            case 4 -> this.cEg + (this.cEj == pm.LATE_RELEASE ? 2 : 0);
            case 7 -> this.cEh;
        };
    }

    public boolean b(pp pp2) {
        Objects.requireNonNull(pp2, "stage");
        if (this.cEj == pm.AIM_ABORT) {
            return pp2 == pp.REACTION || pp2 == pp.RECOVERY;
        }
        return this.cEj != pm.PLACEMENT_FUMBLE || pp2 != pp.CART;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{po.class, "technique;reactionTicks;aimTicks;cadenceTicks;releaseTicks;recoveryTicks;commonTimingBiasTicks;missKind", "cEc", "cEd", "cEe", "cEf", "cEg", "cEh", "cEi", "cEj"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{po.class, "technique;reactionTicks;aimTicks;cadenceTicks;releaseTicks;recoveryTicks;commonTimingBiasTicks;missKind", "cEc", "cEd", "cEe", "cEf", "cEg", "cEh", "cEi", "cEj"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{po.class, "technique;reactionTicks;aimTicks;cadenceTicks;releaseTicks;recoveryTicks;commonTimingBiasTicks;missKind", "cEc", "cEd", "cEe", "cEf", "cEg", "cEh", "cEi", "cEj"}, this, object);
    }

    public pO EC() {
        return this.cEc;
    }

    public int Fe() {
        return this.cEd;
    }

    public int Ff() {
        return this.cEe;
    }

    public int Fg() {
        return this.cEf;
    }

    public int Fh() {
        return this.cEg;
    }

    public int Fi() {
        return this.cEh;
    }

    public int Fj() {
        return this.cEi;
    }

    public pm Fk() {
        return this.cEj;
    }
}

