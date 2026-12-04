/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.nN;
import com.sheldera.practicebot.x.uJ;
import com.sheldera.practicebot.x.uK;
import com.sheldera.practicebot.x.uL;
import com.sheldera.practicebot.x.uM;
import com.sheldera.practicebot.x.uN;
import com.sheldera.practicebot.x.uO;
import com.sheldera.practicebot.x.uP;
import com.sheldera.practicebot.x.uQ;
import com.sheldera.practicebot.x.uR;
import com.sheldera.practicebot.x.uS;

public final class uH {
    private final String dqA;
    private final String dqB;
    private final String dqC;
    private final String dqD;
    private final nN dqE;
    private final boolean dqF;
    private final boolean dqG;
    private final uR dqH;
    private final uN dqI;
    private final uP dqJ;
    private final long dqK;
    private final long dqL;
    private final uJ dqM;
    private final uL dqN;
    private final uO dqO;
    private final uM dqP;
    private final uQ dqQ;
    private final uK dqR;
    private final uS dqS;

    public uH(String string, String string2, String string3, String string4, nN nN2, boolean bl2, uR uR2, uN uN2, uP uP2, long l2, long l3, uJ uJ2, uL uL2, uO uO2, uM uM2) {
        this(string, string2, string3, string4, nN2, bl2, uR2, uN2, uP2, l2, l3, uJ2, uL2, uO2, uM2, uQ.PW());
    }

    public uH(String string, String string2, String string3, String string4, nN nN2, boolean bl2, uR uR2, uN uN2, uP uP2, long l2, long l3, uJ uJ2, uL uL2, uO uO2, uM uM2, uQ uQ2) {
        this(string, string2, string3, string4, nN2, bl2, uR2, uN2, uP2, l2, l3, uJ2, uL2, uO2, uM2, uQ2, uK.Pb(), uS.Ql());
    }

    public uH(String string, String string2, String string3, String string4, nN nN2, boolean bl2, uR uR2, uN uN2, uP uP2, long l2, long l3, uJ uJ2, uL uL2, uO uO2, uM uM2, uQ uQ2, uK uK2, uS uS2) {
        this(string, string2, string3, string4, nN2, bl2, true, uR2, uN2, uP2, l2, l3, uJ2, uL2, uO2, uM2, uQ2, uK2, uS2);
    }

    public uH(String string, String string2, String string3, String string4, nN nN2, boolean bl2, boolean bl3, uR uR2, uN uN2, uP uP2, long l2, long l3, uJ uJ2, uL uL2, uO uO2, uM uM2, uQ uQ2, uK uK2, uS uS2) {
        this.dqA = string;
        this.dqB = string2;
        this.dqC = string3;
        this.dqD = string4;
        this.dqE = nN2;
        this.dqF = bl2;
        this.dqG = bl3;
        this.dqH = uR2;
        this.dqI = uN2;
        this.dqJ = uP2;
        this.dqK = l2;
        this.dqL = l3;
        this.dqM = new uJ(uJ2);
        this.dqN = new uL(uL2);
        this.dqO = new uO(uO2);
        this.dqP = new uM(uM2);
        this.dqQ = new uQ(uQ2);
        this.dqR = new uK(uK2);
        this.dqS = new uS(uS2);
    }

    public uH(uH uH2) {
        this(uH2.dqA, uH2.dqB, uH2.dqC, uH2.dqD, uH2.dqE, uH2.dqF, uH2.dqG, uH2.dqH, uH2.dqI, uH2.dqJ, uH2.dqK, uH2.dqL, uH2.dqM, uH2.dqN, uH2.dqO, uH2.dqP, uH2.dqQ, uH2.dqR, uH2.dqS);
    }

    public uH OF() {
        return new uH(this);
    }

    public String getKey() {
        return this.dqA;
    }

    public String jx() {
        return this.dqB;
    }

    public String iA() {
        return this.dqC;
    }

    public String getSkinName() {
        return this.dqD;
    }

    public nN tp() {
        return this.dqE;
    }

    public boolean OG() {
        return this.dqF;
    }

    public boolean OH() {
        return this.dqG;
    }

    public uR OI() {
        return this.dqH;
    }

    public uN OJ() {
        return this.dqI;
    }

    public uP OK() {
        return this.dqJ;
    }

    public long OL() {
        return this.dqK;
    }

    public long OM() {
        return this.dqL;
    }

    public uJ ON() {
        return new uJ(this.dqM);
    }

    public uL OO() {
        return new uL(this.dqN);
    }

    public uO OP() {
        return new uO(this.dqO);
    }

    public uM OQ() {
        return new uM(this.dqP);
    }

    public uQ OR() {
        return new uQ(this.dqQ);
    }

    public uK OS() {
        return new uK(this.dqR);
    }

    public uS OT() {
        return new uS(this.dqS);
    }
}

