/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.cg;
import com.sheldera.practicebot.x.cn;
import com.sheldera.practicebot.x.t;
import com.sheldera.practicebot.x.v;
import java.util.ArrayList;

class ci<T>
extends cn<T, v<T>> {
    private final ArrayList<v<T>> jE = new ArrayList();
    private v<T> gj;
    private final ArrayList<v<T>> jF;

    public ci(int n2, ArrayList<v<T>> arrayList) {
        this.jF = arrayList;
        this.gj = cg.b(arrayList, new long[n2], null, 0.0);
    }

    @Override
    public int size() {
        return this.jE.size();
    }

    @Override
    public void clear() {
        this.jE.clear();
    }

    public v<T> bb(int n2) {
        return this.jE.get(n2);
    }

    v<T> cs() {
        v<T> v2 = this.gj;
        this.gj = null;
        return v2;
    }

    @Override
    void v(t<T> t2) {
        if (this.gj == null) {
            this.gj = (v)t2;
        }
    }

    @Override
    void w(t<T> t2) {
        this.jE.add((v)t2);
        this.gj = cg.b(this.jF, new long[t2.ae().length], null, 0.0);
    }

    @Override
    boolean m(long[] lArray, int n2) {
        return true;
    }

    @Override
    /* synthetic */ t ct() {
        return this.cs();
    }

    @Override
    public /* synthetic */ Object get(int n2) {
        return this.bb(n2);
    }
}

