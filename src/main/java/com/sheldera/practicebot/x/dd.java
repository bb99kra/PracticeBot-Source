/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.dc;
import com.sheldera.practicebot.x.de;
import com.sheldera.practicebot.x.t;
import com.sheldera.practicebot.x.y;
import com.sheldera.practicebot.x.z1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

class dd<T, R>
extends dc<T, R> {
    private final ArrayList<R> lP = new ArrayList();
    private t<T> gq;
    private final y lQ;
    private final z1<T, R> lR;
    private final de<T> lS;

    dd(y y2, z1<T, R> z12, de<T> de2) {
        this.gq = de2.create();
        this.lQ = y2;
        this.lR = z12;
        this.lS = de2;
    }

    @Override
    public int size() {
        return this.lP.size();
    }

    @Override
    public void clear() {
        this.lP.clear();
    }

    @Override
    public R get(int n2) {
        return this.lP.get(n2);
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
        if (this.lQ == null || this.lQ.j(t2.ae())) {
            R r2 = this.lR.map(t2);
            this.lP.add(r2);
            this.gq = t2 == r2 ? this.lS.create() : t2;
        } else {
            this.gq = t2;
        }
    }

    @Override
    boolean m(long[] lArray, int n2) {
        return this.lQ == null || this.lQ.a(n2, lArray);
    }

    @Override
    public Iterator<R> iterator() {
        return Collections.unmodifiableList(this.lP).iterator();
    }
}

