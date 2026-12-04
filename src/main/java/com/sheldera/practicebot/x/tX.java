/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.tT;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;

final class tX
extends Record {
    private final tT doi;
    private final tX doj;
    private final double dok;
    private final double dol;
    private final int dom;

    tX(tT tT2, tX tX2, double d2, double d3, int n2) {
        this.doi = tT2;
        this.doj = tX2;
        this.dok = d2;
        this.dol = d3;
        this.dom = n2;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{tX.class, "cell;parent;cost;priority;sequence", "doi", "doj", "dok", "dol", "dom"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{tX.class, "cell;parent;cost;priority;sequence", "doi", "doj", "dok", "dol", "dom"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{tX.class, "cell;parent;cost;priority;sequence", "doi", "doj", "dok", "dol", "dom"}, this, object);
    }

    public tT NP() {
        return this.doi;
    }

    public tX NQ() {
        return this.doj;
    }

    public double NR() {
        return this.dok;
    }

    public double NS() {
        return this.dol;
    }

    public int NT() {
        return this.dom;
    }
}

