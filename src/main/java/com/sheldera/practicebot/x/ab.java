/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.ac;
import com.sheldera.practicebot.x.ae;
import com.sheldera.practicebot.x.ag;
import com.sheldera.practicebot.x.k;
import com.sheldera.practicebot.x.t;
import com.sheldera.practicebot.x.z;

public class ab<T>
implements ae<T> {
    private final long[] bc;
    private final long[] bd;
    private final ag<T> be;
    private final int bf;
    private final k bg;
    private final z bh;

    public ab(ag<T> ag2, ac<T> ac2, k k2, z z2) {
        this.bf = ac2.bn();
        this.be = ag2;
        this.bg = k2;
        this.bh = z2;
        this.bc = new long[this.bf];
        this.bd = new long[this.bf];
    }

    public ab<T> a(double d2, long ... lArray) {
        this.bh.a(lArray, this.bg, d2);
        this.bg.a(d2, lArray, this.bc, this.bd);
        this.be.f(this.bc, this.bd);
        return this;
    }

    @Override
    public long[] ai() {
        return this.be.ai();
    }

    @Override
    public T ak() {
        return (T)this.be.ak();
    }

    public t<T> bg() {
        return (t)this.be.bj();
    }

    @Override
    public boolean hasNext() {
        return this.be.hasNext();
    }

    @Override
    public T next() {
        return (T)this.be.next();
    }

    @Override
    public void remove() {
        this.be.remove();
    }

    @Override
    public t<T> bh() {
        return this.be.bh();
    }

    @Override
    public /* synthetic */ Object bi() {
        return this.bh();
    }

    @Override
    public /* synthetic */ Object bj() {
        return this.bg();
    }
}

