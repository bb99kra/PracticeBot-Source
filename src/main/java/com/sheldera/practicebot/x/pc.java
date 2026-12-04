/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.pO;
import com.sheldera.practicebot.x.pd;
import com.sheldera.practicebot.x.pe;
import com.sheldera.practicebot.x.pg;
import com.sheldera.practicebot.x.pi;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.Objects;

public final class pc
extends Record {
    private final pd cDt;
    private final pO cDu;
    private final pg cDv;
    private final pe cDw;
    private final pi cDx;

    public pc(pd pd2, pO pO2, pg pg2, pe pe2, pi pi2) {
        Objects.requireNonNull(pd2, "directive");
        Objects.requireNonNull(pg2, "riskBand");
        Objects.requireNonNull(pe2, "healthAction");
        Objects.requireNonNull(pi2, "spacingAction");
        if (pd2 == pd.EXECUTE_TECHNIQUE != (pO2 != null)) {
            throw new IllegalArgumentException("only EXECUTE_TECHNIQUE decisions carry a technique");
        }
        this.cDt = pd2;
        this.cDu = pO2;
        this.cDv = pg2;
        this.cDw = pe2;
        this.cDx = pi2;
    }

    public boolean EA() {
        return this.cDu != null;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{pc.class, "directive;technique;riskBand;healthAction;spacingAction", "cDt", "cDu", "cDv", "cDw", "cDx"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{pc.class, "directive;technique;riskBand;healthAction;spacingAction", "cDt", "cDu", "cDv", "cDw", "cDx"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{pc.class, "directive;technique;riskBand;healthAction;spacingAction", "cDt", "cDu", "cDv", "cDw", "cDx"}, this, object);
    }

    public pd EB() {
        return this.cDt;
    }

    public pO EC() {
        return this.cDu;
    }

    public pg ED() {
        return this.cDv;
    }

    public pe EE() {
        return this.cDw;
    }

    public pi EF() {
        return this.cDx;
    }
}

