/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.dZ;
import com.sheldera.practicebot.x.dq;
import com.sheldera.practicebot.x.ds;
import java.util.NoSuchElementException;

public class dW {
    private dZ nP = null;
    private int db = 0;
    private long[] nR;
    private long[] nS;
    private ds nQ;

    public dW a(dZ dZ2, long[] lArray, long[] lArray2) {
        this.nR = lArray;
        this.nS = lArray2;
        this.nP = dZ2;
        this.db = 0;
        if (this.dV()) {
            this.l1();
        }
        return this;
    }

    private boolean dV() {
        while (!this.nP.el()) {
            if (this.nP.ee() == -1) {
                this.nP = null;
                return false;
            }
            this.nP = this.nP.r0(0);
        }
        return true;
    }

    private void l1() {
        while (this.nP != null) {
            if (this.db >= this.nP.ee()) {
                this.nP = this.nP.eT();
                this.db = 0;
                continue;
            }
            if (this.aa(this.nP.eL()[this.db])) {
                this.nQ = this.nP.eM()[this.db];
                ++this.db;
                return;
            }
            ++this.db;
        }
    }

    public boolean dX() {
        return this.nP != null;
    }

    public ds eI() {
        if (!this.dX()) {
            throw new NoSuchElementException();
        }
        ds ds2 = this.nQ;
        this.l1();
        return ds2;
    }

    public void af(long[] lArray, long[] lArray2) {
        this.nR = lArray;
        this.nS = lArray2;
    }

    private boolean aa(long[] lArray) {
        return dq.f(lArray, this.nR, this.nS);
    }
}

