/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.aH;
import com.sheldera.practicebot.x.aJ;
import com.sheldera.practicebot.x.t;
import com.sheldera.practicebot.x.y;
import com.sheldera.practicebot.x.z1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

class aI<T, R>
extends aH<T, R> {
    private final ArrayList<R> gp = new ArrayList();
    private t<T> gq;
    private final y gr;
    private final z1<T, R> gs;
    private final aJ<T> gt;

    public aI(y y2, z1<T, R> z12, aJ<T> aJ2) {
        this.gq = aJ2.create();
        this.gr = y2;
        this.gs = z12;
        this.gt = aJ2;
    }

    @Override
    public int size() {
        return this.gp.size();
    }

    @Override
    public void clear() {
        this.gp.clear();
    }

    @Override
    public R get(int n2) {
        return this.gp.get(n2);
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
        if (this.gr == null || this.gr.j(t2.ae())) {
            R r2 = this.gs.map(t2);
            this.gp.add(r2);
            this.gq = t2 == r2 ? this.gt.create() : t2;
        } else {
            this.gq = t2;
        }
    }

    @Override
    boolean m(long[] lArray, int n2) {
        return this.gr == null || this.gr.a(n2, lArray);
    }

    @Override
    public Iterator<R> iterator() {
        return Collections.unmodifiableList(this.gp).iterator();
    }
}

