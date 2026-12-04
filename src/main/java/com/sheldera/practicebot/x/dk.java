/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.cG;
import com.sheldera.practicebot.x.dn;
import java.util.NoSuchElementException;

public class dk {
    private dn mi = null;
    private int db = 0;
    private long gM;
    private long gN;
    private cG mj;

    public dk a(dn dn2, long l2, long l3, int n2) {
        this.gM = l2;
        this.gN = l3;
        this.mi = dn2;
        this.db = 0;
        if (n2 > 4 && Long.bitCount(l2 ^ l3) == 0) {
            dn dn3;
            long l4 = l2;
            for (dn3 = dn2; dn3 != null && !dn3.el(); dn3 = dn3.o(l4)) {
            }
            if (dn3 != null) {
                this.db = dn3.r(l4);
                if (this.db >= 0) {
                    this.mj = dn3.eg()[this.db];
                    this.mi = dn3;
                } else {
                    this.mi = null;
                }
                this.db = Integer.MAX_VALUE;
            } else {
                this.mi = null;
            }
            return this;
        }
        if (this.dV()) {
            this.l1();
        }
        return this;
    }

    private boolean dV() {
        while (!this.mi.el()) {
            if (this.mi.ee() == -1) {
                this.mi = null;
                return false;
            }
            this.mi = this.mi.k1(0);
        }
        return true;
    }

    private void l1() {
        while (this.mi != null) {
            int n2 = this.mi.ee();
            long[] lArray = this.mi.ef();
            while (this.db < n2) {
                long l2 = lArray[this.db];
                if (this.n(l2)) {
                    this.mj = this.mi.eg()[this.db];
                    ++this.db;
                    return;
                }
                if (l2 > this.gN) {
                    this.mi = null;
                    return;
                }
                ++this.db;
            }
            this.mi = this.mi.eq();
            this.db = 0;
        }
    }

    public boolean dX() {
        return this.mi != null;
    }

    public cG dY() {
        if (!this.dX()) {
            throw new NoSuchElementException();
        }
        cG cG2 = this.mj;
        this.l1();
        return cG2;
    }

    public void d(long l2, long l3) {
        this.gM = l2;
        this.gN = l3;
    }

    private boolean n(long l2) {
        return ((l2 | this.gM) & this.gN) == l2;
    }
}

