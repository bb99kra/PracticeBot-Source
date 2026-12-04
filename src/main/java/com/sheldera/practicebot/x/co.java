/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.cn;
import com.sheldera.practicebot.x.cp;
import com.sheldera.practicebot.x.t;
import com.sheldera.practicebot.x.y;
import com.sheldera.practicebot.x.z1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

class co<T, R>
extends cn<T, R> {
    private final ArrayList<R> jW = new ArrayList();
    private t<T> gq;
    private final y jX;
    private final z1<T, R> jY;
    private final cp<T> jZ;

    public co(y y2, z1<T, R> z12, cp<T> cp2) {
        this.gq = cp2.create();
        this.jX = y2;
        this.jY = z12;
        this.jZ = cp2;
    }

    @Override
    public int size() {
        return this.jW.size();
    }

    @Override
    public void clear() {
        this.jW.clear();
    }

    @Override
    public R get(int n2) {
        return this.jW.get(n2);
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
        if (this.jX == null || this.jX.j(t2.ae())) {
            R r2 = this.jY.map(t2);
            this.jW.add(r2);
            this.gq = t2 == r2 ? this.jZ.create() : t2;
        } else {
            this.gq = t2;
        }
    }

    @Override
    boolean m(long[] lArray, int n2) {
        return this.jX == null || this.jX.a(n2, lArray);
    }

    @Override
    public Iterator<R> iterator() {
        return Collections.unmodifiableList(this.jW).iterator();
    }
}

