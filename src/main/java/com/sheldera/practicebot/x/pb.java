/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.oY;
import com.sheldera.practicebot.x.pa;
import com.sheldera.practicebot.x.pf;
import com.sheldera.practicebot.x.pj;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.Objects;

public final class pb
extends Record {
    private final int cDo;
    private final int cDp;
    private final pf cDq;
    private final pj cDr;
    private final pa cDs;

    public pb(int n2, int n3, pf pf2, pj pj2, pa pa2) {
        n2 = oY.cx(n2);
        n3 = oY.cx(n3);
        Objects.requireNonNull(pf2, "resources");
        Objects.requireNonNull(pj2, "terrain");
        Objects.requireNonNull(pa2, "combat");
        this.cDo = n2;
        this.cDp = n3;
        this.cDq = pf2;
        this.cDr = pj2;
        this.cDs = pa2;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{pb.class, "skillLevel;aggression;resources;terrain;combat", "cDo", "cDp", "cDq", "cDr", "cDs"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{pb.class, "skillLevel;aggression;resources;terrain;combat", "cDo", "cDp", "cDq", "cDr", "cDs"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{pb.class, "skillLevel;aggression;resources;terrain;combat", "cDo", "cDp", "cDq", "cDr", "cDs"}, this, object);
    }

    public int skillLevel() {
        return this.cDo;
    }

    public int aggression() {
        return this.cDp;
    }

    public pf Ex() {
        return this.cDq;
    }

    public pj Ey() {
        return this.cDr;
    }

    public pa Ez() {
        return this.cDs;
    }
}

