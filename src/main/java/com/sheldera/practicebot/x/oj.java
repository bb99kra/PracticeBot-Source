/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.nN;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.Map;

public final class oj
extends Record {
    private final int cvq;
    private final int cvr;
    private final int cvs;
    private final int cvt;
    private final Map<nN, Integer> cvu;
    private final Map<String, Integer> cvv;

    public oj(int n2, int n3, int n4, int n5, Map<nN, Integer> map, Map<String, Integer> map2) {
        map = Map.copyOf(map);
        map2 = Map.copyOf(map2);
        this.cvq = n2;
        this.cvr = n3;
        this.cvs = n4;
        this.cvt = n5;
        this.cvu = map;
        this.cvv = map2;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{oj.class, "activeBots;templateControllers;pendingRespawns;editorPreviews;byType;byWorld", "cvq", "cvr", "cvs", "cvt", "cvu", "cvv"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{oj.class, "activeBots;templateControllers;pendingRespawns;editorPreviews;byType;byWorld", "cvq", "cvr", "cvs", "cvt", "cvu", "cvv"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{oj.class, "activeBots;templateControllers;pendingRespawns;editorPreviews;byType;byWorld", "cvq", "cvr", "cvs", "cvt", "cvu", "cvv"}, this, object);
    }

    public int CC() {
        return this.cvq;
    }

    public int CD() {
        return this.cvr;
    }

    public int CE() {
        return this.cvs;
    }

    public int CF() {
        return this.cvt;
    }

    public Map<nN, Integer> CG() {
        return this.cvu;
    }

    public Map<String, Integer> CH() {
        return this.cvv;
    }
}

