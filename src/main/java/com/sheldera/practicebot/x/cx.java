/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.sheldera.practicebot.x.cx$com.sheldera.practicebot.x.cy
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.cC;
import com.sheldera.practicebot.x.cx;
import com.sheldera.practicebot.x.cz;
import com.sheldera.practicebot.x.f;
import com.sheldera.practicebot.x.g;
import com.sheldera.practicebot.x.h;
import java.util.NoSuchElementException;

public final class cx<T>
implements h<T> {
    private final cy ku;
    private long gU;
    private long gV;
    private final boolean kv;
    private final g<T> kw;
    private final g<T> kx;
    private boolean gQ;
    boolean fI = false;

    public cx(int n2) {
        this.ku = new com.sheldera.practicebot.x.cy(this, cz.bi(n2));
        this.kv = n2 == 64;
        this.kw = new g<Object>(0L, new long[n2], null);
        this.kx = new g<Object>(0L, new long[n2], null);
    }

    @Override
    public void a(f f2, long l2, long l3) {
        this.b((cz)f2.aa(), l2, l3);
    }

    @Override
    public void a(f f2) {
        this.b((cz)f2.aa(), Long.MIN_VALUE, Long.MAX_VALUE);
    }

    public h<T> b(cz<T> cz2, long l2, long l3) {
        this.gU = l2;
        this.gV = l3;
        com.sheldera.practicebot.x.cy.a((com.sheldera.practicebot.x.cy)this.ku, 0);
        this.fI = false;
        if (cz2 == null) {
            this.fI = true;
            return this;
        }
        this.ku.b(cz2, 0L);
        this.cg();
        return this;
    }

    private void cg() {
        g<T> g2;
        g<T> g3 = g2 = this.gQ ? this.kw : this.kx;
        while (!this.ku.isEmpty()) {
            cC<T> cC2 = this.ku.dy();
            while (cC2.a(g2)) {
                if (cC2.cG()) {
                    cC2 = this.ku.b(cC2.dB(), cC2.cJ());
                    continue;
                }
                this.gQ = !this.gQ;
                return;
            }
            this.ku.dz();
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
        g<T> g2 = this.gQ ? this.kx : this.kw;
        this.cg();
        return g2;
    }

    @Override
    public void remove() {
        throw new UnsupportedOperationException();
    }

    static /* synthetic */ long a(cx cx2) {
        return cx2.gU;
    }

    static /* synthetic */ long b(cx cx2) {
        return cx2.gV;
    }

    static /* synthetic */ boolean c(cx cx2) {
        return cx2.kv;
    }
}

