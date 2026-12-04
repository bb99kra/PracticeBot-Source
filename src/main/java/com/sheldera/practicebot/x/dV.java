/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.dZ;
import com.sheldera.practicebot.x.ds;
import java.util.NoSuchElementException;

public class dV {
    private dZ nP;
    private int db;
    private ds nQ;

    public dV b(dZ dZ2) {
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
        if (this.db >= this.nP.ee()) {
            this.nP = this.nP.eT();
            if (this.nP == null) {
                return;
            }
            this.db = 0;
        }
        this.nQ = this.nP.eM()[this.db];
        ++this.db;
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
}

