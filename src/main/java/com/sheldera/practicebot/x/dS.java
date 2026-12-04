/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.dO;
import com.sheldera.practicebot.x.t;
import com.sheldera.practicebot.x.y;
import java.util.ArrayList;

class dS<T>
extends dO<T, t<T>> {
    private final ArrayList<t<T>> nC = new ArrayList();
    private t<T> gq;
    private final y nD;

    public dS(int n2, y y2) {
        this.gq = new t<Object>(new long[n2], null);
        this.nD = y2;
    }

    @Override
    public int size() {
        return this.nC.size();
    }

    @Override
    public void clear() {
        this.nC.clear();
    }

    public t<T> bc(int n2) {
        return this.nC.get(n2);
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
        if (this.nD == null || this.nD.j(t2.ae())) {
            this.nC.add(t2);
            this.gq = new t<Object>(new long[t2.ae().length], null);
        } else {
            this.gq = t2;
        }
    }

    @Override
    boolean m(long[] lArray, int n2) {
        return this.nD == null || this.nD.a(n2, lArray);
    }

    @Override
    public /* synthetic */ Object get(int n2) {
        return this.bc(n2);
    }
}

