/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.nM;
import com.sheldera.practicebot.x.uH;
import com.sheldera.practicebot.x.uS;

final class vh {
    private boolean enabled;
    int skillLevel;
    int aggression;
    int bowAccuracyPercent;
    boolean useBow;
    boolean useCrossbow;
    boolean useLava;
    boolean useWater;
    boolean useWebs;
    boolean useGapples;
    boolean useAxeDisable;
    boolean useShieldStun;
    int webTrapFrequencyPercent;
    int webLavaComboFrequencyPercent;
    private int fullBoxFrequencyPercent;
    int meleeAccuracyPercent;
    int rangedFrequencyPercent;
    boolean adaptiveMindGames;
    boolean useShieldDefense;
    boolean infiniteInventory;
    boolean rageEnabled;

    private vh() {
    }

    static vh h(uH uH2) {
        vh vh2 = new vh();
        uS uS2 = uH2.OT();
        vh2.enabled = true;
        vh2.skillLevel = uS2.Pc();
        vh2.aggression = uS2.Pd();
        vh2.bowAccuracyPercent = uS2.Qm();
        vh2.useBow = uS2.Qn();
        vh2.useCrossbow = uS2.Po();
        vh2.useLava = uS2.Qo();
        vh2.useWater = uS2.Qp();
        vh2.useWebs = uS2.Qq();
        vh2.useGapples = uS2.Ph();
        vh2.useAxeDisable = uS2.Qg();
        vh2.useShieldStun = uS2.Qr();
        vh2.webTrapFrequencyPercent = uS2.Qs();
        vh2.webLavaComboFrequencyPercent = uS2.Qt();
        vh2.fullBoxFrequencyPercent = 0;
        vh2.meleeAccuracyPercent = uS2.Qv();
        vh2.rangedFrequencyPercent = uS2.Qw();
        vh2.adaptiveMindGames = uS2.PD();
        vh2.useShieldDefense = uS2.Qd();
        vh2.infiniteInventory = uS2.PC();
        vh2.rageEnabled = uS2.Qx();
        return vh2;
    }

    void bc(nM nM2) {
        this.enabled = true;
        this.skillLevel = nM2.vz();
        this.aggression = nM2.vA();
        this.bowAccuracyPercent = nM2.vB();
        this.useBow = nM2.vD();
        this.useCrossbow = nM2.vE();
        this.useLava = nM2.vF();
        this.useWater = nM2.vG();
        this.useWebs = nM2.vH();
        this.useGapples = nM2.vI();
        this.useAxeDisable = nM2.vJ();
        this.useShieldStun = nM2.vK();
        this.webTrapFrequencyPercent = nM2.vL();
        this.webLavaComboFrequencyPercent = nM2.vM();
        this.fullBoxFrequencyPercent = 0;
        this.meleeAccuracyPercent = nM2.vO();
        this.rangedFrequencyPercent = nM2.vP();
        this.adaptiveMindGames = nM2.vQ();
        this.useShieldDefense = nM2.vR();
        this.infiniteInventory = nM2.vS();
        this.rageEnabled = nM2.vT();
    }
}

