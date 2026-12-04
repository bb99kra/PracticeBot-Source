/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.sheldera.practicebot.x.cv$com.sheldera.practicebot.x.cw
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.cB;
import com.sheldera.practicebot.x.cv;
import com.sheldera.practicebot.x.cz;
import com.sheldera.practicebot.x.f;
import com.sheldera.practicebot.x.g;
import com.sheldera.practicebot.x.h;
import java.util.NoSuchElementException;

public final class cv<T>
implements h<T> {
    private final cw kp;
    private long gM;
    private long gN;
    private final g<T> kq;
    private final g<T> kr;
    private boolean gQ;
    boolean fI = false;

    public cv(int n2) {
        this.kp = new com.sheldera.practicebot.x.cw(this, cz.bi(n2));
        this.kq = new g<Object>(0L, new long[n2], null);
        this.kr = new g<Object>(0L, new long[n2], null);
    }

    @Override
    public void a(f f2, long l2, long l3) {
        this.a((cz)f2.aa(), l2, l3);
    }

    @Override
    public void a(f f2) {
        throw new UnsupportedOperationException();
    }

    public cv<T> a(cz<T> cz2, long l2, long l3) {
        this.gM = l2;
        this.gN = l3;
        com.sheldera.practicebot.x.cw.a((com.sheldera.practicebot.x.cw)this.kp, 0);
        this.fI = false;
        if (cz2 == null) {
            this.fI = true;
            return this;
        }
        this.kp.a(cz2, 0L);
        this.cg();
        return this;
    }

    private void cg() {
        g<T> g2;
        g<T> g3 = g2 = this.gQ ? this.kq : this.kr;
        while (!this.kp.isEmpty()) {
            cB<T> cB2 = this.kp.dw();
            while (cB2.a(g2)) {
                if (cB2.cG()) {
                    cB2 = this.kp.a(cB2.dB(), cB2.cJ());
                    continue;
                }
                this.gQ = !this.gQ;
                return;
            }
            this.kp.dx();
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
        g<T> g2 = this.gQ ? this.kr : this.kq;
        this.cg();
        return g2;
    }

    @Override
    public void remove() {
        throw new UnsupportedOperationException();
    }

    public void d(long l2, long l3) {
        while (com.sheldera.practicebot.x.cw.a((com.sheldera.practicebot.x.cw)this.kp) > 1 && !this.kp.dw().h(l2, l3)) {
            this.kp.dx();
        }
        while (!this.kp.isEmpty() && !this.kp.dw().g(l2, l3)) {
            this.kp.dx();
        }
    }

    static /* synthetic */ long a(cv cv2) {
        return cv2.gM;
    }

    static /* synthetic */ long b(cv cv2) {
        return cv2.gN;
    }
}

