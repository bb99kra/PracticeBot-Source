/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.cG;
import com.sheldera.practicebot.x.dn;

public class dl {
    private cG[] mk;
    private int iF;

    public dl a(dn dn2, cG[] cGArray) {
        this.mk = cGArray;
        this.iF = 0;
        dn dn3 = this.d(dn2);
        this.e(dn3);
        return this;
    }

    private dn d(dn dn2) {
        while (!dn2.el()) {
            if (dn2.ee() == -1) {
                return null;
            }
            dn2 = dn2.k1(0);
        }
        return dn2;
    }

    private void e(dn dn2) {
        while (dn2 != null) {
            cG[] cGArray = dn2.eg();
            System.arraycopy(cGArray, 0, this.mk, this.iF, dn2.ee());
            this.iF += dn2.ee();
            dn2 = dn2.eq();
        }
    }

    public int dZ() {
        return this.iF;
    }
}

