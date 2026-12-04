/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.bw;
import com.sheldera.practicebot.x.bx;
import com.sheldera.practicebot.x.by;
import java.util.Iterator;

public class c0
implements Iterator<by> {
    private final Iterator<long[]> bP;
    private final int bQ;
    final /* synthetic */ bw bR;

    /*
     * Ignored method signature, as it can't be verified against descriptor
     */
    private c0(bw bw2, Iterator iterator, int n2) {
        this.bR = bw2;
        this.bP = iterator;
        this.bQ = n2;
    }

    @Override
    public boolean hasNext() {
        return this.bP.hasNext();
    }

    public by D() {
        double[] dArray = new double[this.bQ];
        double[] dArray2 = new double[this.bQ];
        bw.a(this.bR).a(this.bP.next(), dArray, dArray2);
        return new by(dArray, dArray2);
    }

    @Override
    public void remove() {
        this.bP.remove();
    }

    @Override
    public /* synthetic */ Object next() {
        return this.D();
    }

    /* synthetic */ c0(bw bw2, Iterator iterator, int n2, bx bx2) {
        this(bw2, iterator, n2);
    }
}

