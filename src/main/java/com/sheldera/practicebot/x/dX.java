/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.dZ;
import com.sheldera.practicebot.x.ds;

public class dX {
    private ds[] nT;
    private int iF;

    public dX a(dZ dZ2, ds[] dsArray) {
        this.nT = dsArray;
        this.iF = 0;
        dZ dZ3 = this.c(dZ2);
        this.d(dZ3);
        return this;
    }

    private dZ c(dZ dZ2) {
        while (!dZ2.el()) {
            if (dZ2.ee() == -1) {
                return null;
            }
            dZ2 = dZ2.r0(0);
        }
        return dZ2;
    }

    private void d(dZ dZ2) {
        while (dZ2 != null) {
            ds[] dsArray = dZ2.eM();
            System.arraycopy(dsArray, 0, this.nT, this.iF, dZ2.ee());
            this.iF += dZ2.ee();
            dZ2 = dZ2.eT();
        }
    }

    public int dZ() {
        return this.iF;
    }
}

