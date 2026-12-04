/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.bu;
import com.sheldera.practicebot.x.bw;
import com.sheldera.practicebot.x.bx;
import com.sheldera.practicebot.x.by;
import java.util.Iterator;

public class bz
implements Iterator<by> {
    private final bu bM;
    private final int bN;
    final /* synthetic */ bw bO;

    private bz(bw bw2, bu bu2, int n2) {
        this.bO = bw2;
        this.bM = bu2;
        this.bN = n2;
    }

    @Override
    public boolean hasNext() {
        return this.bM.B();
    }

    public by D() {
        double[] dArray = new double[this.bN];
        double[] dArray2 = new double[this.bN];
        bw.a(this.bO).a(this.bM.ai(), dArray, dArray2);
        return new by(dArray, dArray2);
    }

    @Override
    public void remove() {
        this.bM.remove();
    }

    @Override
    public /* synthetic */ Object next() {
        return this.D();
    }

    /* synthetic */ bz(bw bw2, bu bu2, int n2, bx bx2) {
        this(bw2, bu2, n2);
    }
}

