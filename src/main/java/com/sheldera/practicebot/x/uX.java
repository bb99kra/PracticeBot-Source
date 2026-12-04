/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.nM;
import com.sheldera.practicebot.x.uH;
import com.sheldera.practicebot.x.uK;

final class uX {
    private boolean enabled;
    int skillLevel;
    int aggression;
    int placeSuccessChancePercent;
    int igniteTimingSuccessChancePercent;
    boolean dro;
    boolean usePearls;
    boolean useGapples;
    boolean useMeleePressure;
    boolean useObsidianPlatform;
    boolean drt;
    boolean usePreCart;
    boolean usePreRail;
    boolean useInstaCart;
    boolean useCrossbow;
    boolean usePearlCart;
    boolean useBlockCart;
    boolean useLedgeCart;
    int preCartFrequencyPercent;
    int preRailFrequencyPercent;
    int instaCartFrequencyPercent;
    int crossbowFrequencyPercent;
    int pearlCartFrequencyPercent;
    int blockCartFrequencyPercent;
    int ledgeCartFrequencyPercent;
    int chainCartFrequencyPercent;
    int defensiveAwarenessPercent;
    boolean infiniteInventory;
    boolean adaptiveMindGames;
    int humanizationPercent;

    private uX() {
    }

    static uX c(uH uH2) {
        uX uX2 = new uX();
        uK uK2 = uH2.OS();
        uX2.enabled = true;
        uX2.skillLevel = uK2.Pc();
        uX2.aggression = uK2.Pd();
        uX2.placeSuccessChancePercent = uK2.Pe();
        uX2.igniteTimingSuccessChancePercent = uK2.Pf();
        uX2.dro = uK2.Pg();
        uX2.usePearls = uK2.Hx();
        uX2.useGapples = uK2.Ph();
        uX2.useMeleePressure = uK2.Pi();
        uX2.useObsidianPlatform = uK2.Pj();
        uX2.drt = uK2.Pk();
        uX2.usePreCart = uK2.Pl();
        uX2.usePreRail = uK2.Pm();
        uX2.useInstaCart = uK2.Pn();
        uX2.useCrossbow = uK2.Po();
        uX2.usePearlCart = uK2.Pp();
        uX2.useBlockCart = uK2.Pq();
        uX2.useLedgeCart = uK2.Pr();
        uX2.preCartFrequencyPercent = uK2.Pt();
        uX2.preRailFrequencyPercent = uK2.Pu();
        uX2.instaCartFrequencyPercent = uK2.Pv();
        uX2.crossbowFrequencyPercent = uK2.Pw();
        uX2.pearlCartFrequencyPercent = uK2.Px();
        uX2.blockCartFrequencyPercent = uK2.Py();
        uX2.ledgeCartFrequencyPercent = uK2.Pz();
        uX2.chainCartFrequencyPercent = uK2.PA();
        uX2.defensiveAwarenessPercent = uK2.PB();
        uX2.infiniteInventory = uK2.PC();
        uX2.adaptiveMindGames = uK2.PD();
        uX2.humanizationPercent = uK2.PE();
        return uX2;
    }

    void bc(nM nM2) {
        this.enabled = true;
        this.skillLevel = nM2.uR();
        this.aggression = nM2.uS();
        this.placeSuccessChancePercent = nM2.uT();
        this.igniteTimingSuccessChancePercent = nM2.uU();
        this.dro = nM2.uW();
        this.usePearls = nM2.uX();
        this.useGapples = nM2.uY();
        this.useMeleePressure = nM2.uZ();
        this.useObsidianPlatform = nM2.va();
        this.drt = nM2.vb();
        this.usePreCart = nM2.vc();
        this.usePreRail = nM2.vd();
        this.useInstaCart = nM2.ve();
        this.useCrossbow = nM2.vf();
        this.usePearlCart = nM2.vg();
        this.useBlockCart = nM2.vh();
        this.useLedgeCart = nM2.vi();
        this.preCartFrequencyPercent = nM2.vk();
        this.preRailFrequencyPercent = nM2.vl();
        this.instaCartFrequencyPercent = nM2.vm();
        this.crossbowFrequencyPercent = nM2.vn();
        this.pearlCartFrequencyPercent = nM2.vo();
        this.blockCartFrequencyPercent = nM2.vp();
        this.ledgeCartFrequencyPercent = nM2.vq();
        this.chainCartFrequencyPercent = nM2.vr();
        this.defensiveAwarenessPercent = nM2.vs();
        this.infiniteInventory = nM2.vt();
        this.adaptiveMindGames = nM2.vv();
        this.humanizationPercent = nM2.vw();
    }
}

