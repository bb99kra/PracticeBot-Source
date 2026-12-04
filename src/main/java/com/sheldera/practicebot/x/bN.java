/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.bM;
import com.sheldera.practicebot.x.bO;
import com.sheldera.practicebot.x.t;
import com.sheldera.practicebot.x.y;
import com.sheldera.practicebot.x.z1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

class bN<T, R>
extends bM<T, R> {
    private final ArrayList<R> it = new ArrayList();
    private t<T> gq;
    private final y iu;
    private final z1<T, R> iv;
    private final bO<T> iw;

    public bN(y y2, z1<T, R> z12, bO<T> bO2) {
        this.gq = bO2.create();
        this.iu = y2;
        this.iv = z12;
        this.iw = bO2;
    }

    @Override
    public int size() {
        return this.it.size();
    }

    @Override
    public void clear() {
        this.it.clear();
    }

    @Override
    public R get(int n2) {
        return this.it.get(n2);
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
        if (this.iu == null || this.iu.j(t2.ae())) {
            R r2 = this.iv.map(t2);
            this.it.add(r2);
            this.gq = t2 == r2 ? this.iw.create() : t2;
        } else {
            this.gq = t2;
        }
    }

    @Override
    boolean m(long[] lArray, int n2) {
        return this.iu == null || this.iu.a(n2, lArray);
    }

    @Override
    public Iterator<R> iterator() {
        return Collections.unmodifiableList(this.it).iterator();
    }
}

