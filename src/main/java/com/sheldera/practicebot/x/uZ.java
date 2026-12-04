/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.nM;
import com.sheldera.practicebot.x.qQ;
import com.sheldera.practicebot.x.uH;
import com.sheldera.practicebot.x.uM;

final class uZ {
    String skillLevel;
    double aggressionWeight;
    boolean usePearls;
    boolean useMace;
    boolean useGoldenApples;
    boolean placeObsidian;
    boolean breakBlocks;
    boolean shieldBreaker;
    boolean strafingEnabled;
    boolean anchoringMode;
    double healThreshold;
    double lowHpCrystalLethalReserve;
    long pearlCooldownMs;
    double cLn;
    long cLq;
    long cLr;
    long cLs;
    long cLt;
    long cLu;
    int cLv;
    long cLw;
    long cLx;
    int cLy;
    long cLz;
    long cLA;
    int cLB;

    private uZ() {
    }

    static uZ d(uH uH2) {
        uZ uZ2 = new uZ();
        uM uM2 = uH2.OQ();
        uZ2.skillLevel = uM2.PR();
        uZ2.aggressionWeight = uM2.Hv();
        uZ2.usePearls = uM2.Hx();
        uZ2.useMace = uM2.Hy();
        uZ2.useGoldenApples = uM2.Hz();
        uZ2.placeObsidian = uM2.HA();
        uZ2.breakBlocks = uM2.HB();
        uZ2.shieldBreaker = uH2.OO().PJ();
        uZ2.strafingEnabled = uM2.HC();
        uZ2.anchoringMode = uM2.HD();
        uZ2.healThreshold = uM2.HE();
        uZ2.lowHpCrystalLethalReserve = uM2.HF();
        uZ2.pearlCooldownMs = uM2.HG();
        uZ2.cLn = uM2.HH();
        uZ2.cLq = uM2.HJ();
        uZ2.cLr = uM2.HK();
        uZ2.cLs = uM2.HM();
        uZ2.cLt = uM2.HN();
        uZ2.cLu = uM2.HW();
        uZ2.cLv = uM2.HO();
        uZ2.cLw = uM2.HP();
        uZ2.cLx = uM2.HQ();
        uZ2.cLy = uM2.HR();
        uZ2.cLz = uM2.HS();
        uZ2.cLA = uM2.HT();
        uZ2.cLB = uM2.HU();
        return uZ2;
    }

    void bc(nM nM2) {
        qQ qQ2 = nM2.wQ();
        this.skillLevel = qQ2.Ht();
        this.aggressionWeight = qQ2.Hv();
        this.usePearls = qQ2.Hx();
        this.useMace = qQ2.Hy();
        this.useGoldenApples = qQ2.Hz();
        this.placeObsidian = qQ2.HA();
        this.breakBlocks = qQ2.HB();
        this.shieldBreaker = nM2.wy();
        this.strafingEnabled = qQ2.HC();
        this.anchoringMode = qQ2.HD();
        this.healThreshold = qQ2.HE();
        this.lowHpCrystalLethalReserve = qQ2.HF();
        this.pearlCooldownMs = qQ2.HG();
        this.cLn = qQ2.HH();
        this.cLq = qQ2.HJ();
        this.cLr = qQ2.HK();
        this.cLs = qQ2.HM();
        this.cLt = qQ2.HN();
        this.cLu = qQ2.HW();
        this.cLv = qQ2.HO();
        this.cLw = qQ2.HP();
        this.cLx = qQ2.HQ();
        this.cLy = qQ2.HR();
        this.cLz = qQ2.HS();
        this.cLA = qQ2.HT();
        this.cLB = qQ2.HU();
    }
}

