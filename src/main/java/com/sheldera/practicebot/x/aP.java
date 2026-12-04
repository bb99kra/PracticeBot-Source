/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.sheldera.practicebot.x.aP$com.sheldera.practicebot.x.aQ
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.aP;
import com.sheldera.practicebot.x.aT;
import com.sheldera.practicebot.x.aU;
import com.sheldera.practicebot.x.f;
import com.sheldera.practicebot.x.g;
import com.sheldera.practicebot.x.h;
import java.util.NoSuchElementException;

public final class aP<T>
implements h<T> {
    private final aQ gL;
    private long gM;
    private long gN;
    private final g<T> gO;
    private final g<T> gP;
    private boolean gQ;
    boolean fI = false;

    public aP(int n2) {
        this.gL = new com.sheldera.practicebot.x.aQ(this, aT.bi(n2));
        this.gO = new g<Object>(0L, new long[n2], null);
        this.gP = new g<Object>(0L, new long[n2], null);
    }

    @Override
    public void a(f f2, long l2, long l3) {
        this.a((aT)f2.aa(), l2, l3);
    }

    @Override
    public void a(f f2) {
        throw new UnsupportedOperationException();
    }

    public aP<T> a(aT<T> aT2, long l2, long l3) {
        this.gM = l2;
        this.gN = l3;
        com.sheldera.practicebot.x.aQ.a((com.sheldera.practicebot.x.aQ)this.gL, 0);
        this.fI = false;
        if (aT2 == null) {
            this.fI = true;
            return this;
        }
        this.gL.a(aT2, 0L);
        this.cg();
        return this;
    }

    private void cg() {
        g<T> g2;
        g<T> g3 = g2 = this.gQ ? this.gO : this.gP;
        while (!this.gL.isEmpty()) {
            aU<T> aU2 = this.gL.cA();
            while (aU2.a(g2)) {
                if (aU2.cG()) {
                    aU2 = this.gL.a(aU2.cH(), aU2.cJ());
                    continue;
                }
                this.gQ = !this.gQ;
                return;
            }
            this.gL.cB();
        }
        this.fI = true;
    }

    @Override
    public long ap() {
        return this.ar().an();
    }

    @Override
    public long[] aj() {
        long[] lArray = this.ar().af();
        long[] lArray2 = new long[lArray.length];
        System.arraycopy(lArray, 0, lArray2, 0, lArray.length);
        return lArray2;
    }

    @Override
    public T ak() {
        return this.ar().ag();
    }

    @Override
    public boolean hasNext() {
        return !this.fI;
    }

    @Override
    @Deprecated
    public g<T> aq() {
        return new g<T>(this.ar());
    }

    @Override
    public T next() {
        return this.ar().ag();
    }

    @Override
    public g<T> ar() {
        if (this.fI) {
            throw new NoSuchElementException();
        }
        g<T> g2 = this.gQ ? this.gP : this.gO;
        this.cg();
        return g2;
    }

    @Override
    public void remove() {
        throw new UnsupportedOperationException();
    }

    public void d(long l2, long l3) {
        while (com.sheldera.practicebot.x.aQ.a((com.sheldera.practicebot.x.aQ)this.gL) > 1 && !this.gL.cA().h(l2, l3)) {
            this.gL.cB();
        }
        while (!this.gL.isEmpty() && !this.gL.cA().g(l2, l3)) {
            this.gL.cB();
        }
    }

    static /* synthetic */ long a(aP aP2) {
        return aP2.gM;
    }

    static /* synthetic */ long b(aP aP2) {
        return aP2.gN;
    }
}

