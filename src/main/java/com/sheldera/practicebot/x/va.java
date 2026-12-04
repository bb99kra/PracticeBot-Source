/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.nM;
import com.sheldera.practicebot.x.uH;
import com.sheldera.practicebot.x.uJ;

final class va {
    boolean lookAtTarget;
    boolean followTarget;
    boolean caH;
    boolean caI;
    boolean caJ;
    boolean caK;
    boolean caL;
    boolean caN;
    boolean drd;
    long dre;
    long caQ;
    boolean caR;
    boolean caS;

    private va() {
    }

    static va e(uH uH2) {
        va va2 = new va();
        uJ uJ2 = uH2.ON();
        va2.lookAtTarget = uJ2.OX();
        va2.followTarget = uJ2.OY();
        va2.caH = uJ2.tY();
        va2.caI = uJ2.tZ();
        va2.caJ = uJ2.ua();
        va2.caK = uJ2.ub();
        va2.caL = uJ2.uc();
        va2.caN = uJ2.ue();
        va2.drd = uJ2.OZ();
        va2.dre = uJ2.Pa();
        va2.caQ = uJ2.uh();
        va2.caR = uJ2.ui();
        va2.caS = uJ2.uj();
        return va2;
    }

    void bc(nM nM2) {
        this.lookAtTarget = nM2.tN();
        this.followTarget = nM2.tX();
        this.caH = nM2.tY();
        this.caI = nM2.tZ();
        this.caJ = nM2.ua();
        this.caK = nM2.ub();
        this.caL = nM2.uc();
        this.caN = nM2.ue();
        this.drd = nM2.uf();
        this.dre = nM2.ug();
        this.caQ = nM2.uh();
        this.caR = nM2.ui();
        this.caS = nM2.uj();
    }
}

