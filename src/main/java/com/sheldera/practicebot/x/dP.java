/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.dO;
import com.sheldera.practicebot.x.dQ;
import com.sheldera.practicebot.x.t;
import com.sheldera.practicebot.x.y;
import com.sheldera.practicebot.x.z1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

class dP<T, R>
extends dO<T, R> {
    private final ArrayList<R> ny = new ArrayList();
    private t<T> gq;
    private final y nz;
    private final z1<T, R> nA;
    private final dQ<T> nB;

    dP(y y2, z1<T, R> z12, dQ<T> dQ2) {
        this.gq = dQ2.create();
        this.nz = y2;
        this.nA = z12;
        this.nB = dQ2;
    }

    @Override
    public int size() {
        return this.ny.size();
    }

    @Override
    public void clear() {
        this.ny.clear();
    }

    @Override
    public R get(int n2) {
        return this.ny.get(n2);
    }

    @Override
    t<T> ct() {
        t<T> t2 = this.gq;
        this.gq = null;
        return t2;
    }

    @Override
    void v(t<T> t2) {
        if (this.gq == null) {
            this.gq = t2;
        }
    }

    @Override
    void w(t<T> t2) {
        if (this.nz == null || this.nz.j(t2.ae())) {
            R r2 = this.nA.map(t2);
            this.ny.add(r2);
            this.gq = t2 == r2 ? this.nB.create() : t2;
        } else {
            this.gq = t2;
        }
    }

    @Override
    boolean m(long[] lArray, int n2) {
        return this.nz == null || this.nz.a(n2, lArray);
    }

    @Override
    public Iterator<R> iterator() {
        return Collections.unmodifiableList(this.ny).iterator();
    }
}

