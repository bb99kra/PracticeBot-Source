/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.B;
import com.sheldera.practicebot.x.D;
import com.sheldera.practicebot.x.ac;
import com.sheldera.practicebot.x.ae;
import com.sheldera.practicebot.x.af;
import com.sheldera.practicebot.x.bt;
import com.sheldera.practicebot.x.bu;
import com.sheldera.practicebot.x.d1;
import com.sheldera.practicebot.x.t;
import com.sheldera.practicebot.x.y;
import java.util.Iterator;
import java.util.List;

public class c1
extends bt {
    public final Object bS = new Object();
    private final ac<Object> bT;

    public c1(int n2) {
        this.bT = ac.d(n2);
    }

    public c1(ac<Object> ac2) {
        this.bT = ac2;
    }

    @Override
    public int size() {
        return this.bT.size();
    }

    @Override
    public D y1() {
        return this.bT.bk();
    }

    @Override
    public boolean b(long ... lArray) {
        return this.bT.a(lArray, this.bS) != null;
    }

    @Override
    public boolean c(long ... lArray) {
        return this.bT.c(lArray);
    }

    @Override
    public boolean f(long ... lArray) {
        return this.bT.e(lArray) != null;
    }

    @Override
    public String bl() {
        return this.bT.bl();
    }

    @Override
    public String u() {
        return this.bT.u();
    }

    @Override
    public Iterator<long[]> z0() {
        return new d1(this.bT.bm(), null);
    }

    @Override
    public bu m(long[] lArray, long[] lArray2) {
        return new d1((ae)this.bT.c(lArray, (Object)lArray2), null);
    }

    public String toString() {
        return this.bT.toString();
    }

    @Override
    public int z1() {
        return this.bT.bn();
    }

    @Override
    public int A() {
        return this.bT.bo();
    }

    @Override
    public af<long[]> b(int n2, long ... lArray) {
        throw new UnsupportedOperationException();
    }

    @Override
    public boolean n(long[] lArray, long[] lArray2) {
        return this.bT.d(lArray, (Object)lArray2) != null;
    }

    @Override
    public List<t<Object>> e(long[] lArray, long[] lArray2) {
        return this.bT.e(lArray, lArray2);
    }

    @Override
    public <R> List<R> a(long[] lArray, long[] lArray2, int n2, y y2, B<R> b2) {
        if (b2 != null) {
            return this.bT.a(lArray, lArray2, n2, y2, (t<T> t2) -> b2.map(t2.ae()));
        }
        return this.bT.a(lArray, lArray2, n2, null, null);
    }
}

