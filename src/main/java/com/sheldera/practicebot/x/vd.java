/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.nM;
import com.sheldera.practicebot.x.uH;
import com.sheldera.practicebot.x.uJ;
import com.sheldera.practicebot.x.uL;

final class vd {
    boolean lookAtTarget;
    boolean followTarget;
    boolean caH;
    boolean caI;
    boolean caJ;
    boolean caK;
    boolean caN;
    boolean drd;
    long dre;
    long caQ;
    boolean caR;
    boolean caS;
    boolean caF;
    boolean strafe;
    boolean wTap;
    boolean sTap;
    boolean crits;
    boolean shieldBreaker;
    boolean retreat;
    int reachMode;
    int aggression;
    int critChance;
    int critSpeed;
    boolean gappleEnabled;
    double gappleHealthHearts;
    int potionMode;

    private vd() {
    }

    static vd g(uH uH2) {
        vd vd2 = new vd();
        uJ uJ2 = uH2.ON();
        uL uL2 = uH2.OO();
        vd2.lookAtTarget = uJ2.OX();
        vd2.followTarget = uJ2.OY();
        vd2.caH = uJ2.tY();
        vd2.caI = uJ2.tZ();
        vd2.caJ = uJ2.ua();
        vd2.caK = uJ2.ub();
        vd2.caN = uJ2.ue();
        vd2.drd = uJ2.OZ();
        vd2.dre = uJ2.Pa();
        vd2.caQ = uJ2.uh();
        vd2.caR = uJ2.ui();
        vd2.caS = uJ2.uj();
        vd2.caF = uJ2.tO();
        vd2.strafe = uL2.PF();
        vd2.wTap = uL2.PG();
        vd2.sTap = uL2.PH();
        vd2.crits = uL2.PI();
        vd2.shieldBreaker = uL2.PJ();
        vd2.retreat = uL2.PK();
        vd2.reachMode = uL2.PL();
        vd2.aggression = uL2.Pd();
        vd2.critChance = uL2.PM();
        vd2.critSpeed = uL2.PN();
        vd2.gappleEnabled = uL2.PO();
        vd2.gappleHealthHearts = uL2.PP();
        vd2.potionMode = uL2.PQ();
        return vd2;
    }

    void bc(nM nM2) {
        this.lookAtTarget = nM2.tN();
        this.followTarget = nM2.tX();
        this.caH = nM2.tY();
        this.caI = nM2.tZ();
        this.caJ = nM2.ua();
        this.caK = nM2.ub();
        this.caN = nM2.ue();
        this.drd = nM2.uf();
        this.dre = nM2.ug();
        this.caQ = nM2.uh();
        this.caR = nM2.ui();
        this.caS = nM2.uj();
        this.caF = nM2.tO();
        this.strafe = nM2.wu();
        this.wTap = nM2.wv();
        this.sTap = nM2.ww();
        this.crits = nM2.wx();
        this.shieldBreaker = nM2.wy();
        this.retreat = nM2.wz();
        this.reachMode = nM2.wL();
        this.aggression = nM2.wM();
        this.critChance = nM2.wN();
        this.critSpeed = nM2.wO();
        this.gappleEnabled = nM2.wA();
        this.gappleHealthHearts = nM2.wC();
        this.potionMode = nM2.wD();
    }
}

