/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.sheldera.practicebot.x.aR$com.sheldera.practicebot.x.aS
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.aR;
import com.sheldera.practicebot.x.aT;
import com.sheldera.practicebot.x.aV;
import com.sheldera.practicebot.x.f;
import com.sheldera.practicebot.x.g;
import com.sheldera.practicebot.x.h;
import java.util.NoSuchElementException;

public final class aR<T>
implements h<T> {
    private final aS gT;
    private long gU;
    private long gV;
    private final boolean gW;
    private final g<T> gX;
    private final g<T> gY;
    private boolean gQ;
    boolean fI = false;

    public aR(int n2) {
        this.gT = new com.sheldera.practicebot.x.aS(this, aT.bi(n2));
        this.gW = n2 == 64;
        this.gX = new g<Object>(0L, new long[n2], null);
        this.gY = new g<Object>(0L, new long[n2], null);
    }

    @Override
    public void a(f f2, long l2, long l3) {
        this.b((aT)f2.aa(), l2, l3);
    }

    @Override
    public void a(f f2) {
        this.b((aT)f2.aa(), Long.MIN_VALUE, Long.MAX_VALUE);
    }

    public h<T> b(aT<T> aT2, long l2, long l3) {
        this.gU = l2;
        this.gV = l3;
        com.sheldera.practicebot.x.aS.a((com.sheldera.practicebot.x.aS)this.gT, 0);
        this.fI = false;
        if (aT2 == null) {
            this.fI = true;
            return this;
        }
        this.gT.b(aT2, 0L);
        this.cg();
        return this;
    }

    private void cg() {
        g<T> g2;
        g<T> g3 = g2 = this.gQ ? this.gX : this.gY;
        while (!this.gT.isEmpty()) {
            aV<T> aV2 = this.gT.cC();
            while (aV2.a(g2)) {
                if (aV2.cG()) {
                    aV2 = this.gT.b(aV2.cH(), aV2.cJ());
                    continue;
                }
                this.gQ = !this.gQ;
                return;
            }
            this.gT.cD();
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
        g<T> g2 = this.gQ ? this.gY : this.gX;
        this.cg();
        return g2;
    }

    @Override
    public void remove() {
        throw new UnsupportedOperationException();
    }

    static /* synthetic */ long a(aR aR2) {
        return aR2.gU;
    }

    static /* synthetic */ long b(aR aR2) {
        return aR2.gV;
    }

    static /* synthetic */ boolean c(aR aR2) {
        return aR2.gW;
    }
}

