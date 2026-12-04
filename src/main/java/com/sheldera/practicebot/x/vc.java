/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.nM;
import com.sheldera.practicebot.x.uH;
import com.sheldera.practicebot.x.uQ;

final class vc {
    boolean enabled;
    int skillLevel;
    int aggression;
    int aimSuccessChancePercent;
    int stunSlamSuccessChancePercent;
    int breachSwapSuccessChancePercent;
    int pearlWindSuccessChancePercent;
    boolean useGroundPop;
    boolean usePearls;
    boolean useElytra;
    boolean useShieldDefense;
    boolean useCounterSlam;
    boolean useGapples;
    boolean usePotions;
    boolean useAxeDisable;
    boolean useBreachSwap;
    boolean useWindBurstChain;
    int aerialLandingChancePercent;
    boolean elytraUnbreakingThree;

    private vc() {
    }

    static vc f(uH uH2) {
        vc vc2 = new vc();
        uQ uQ2 = uH2.OR();
        vc2.enabled = uQ2.isEnabled();
        vc2.skillLevel = uQ2.Pc();
        vc2.aggression = uQ2.Pd();
        vc2.aimSuccessChancePercent = uQ2.PX();
        vc2.stunSlamSuccessChancePercent = uQ2.PY();
        vc2.breachSwapSuccessChancePercent = uQ2.PZ();
        vc2.pearlWindSuccessChancePercent = uQ2.Qa();
        vc2.useGroundPop = uQ2.Qb();
        vc2.usePearls = uQ2.Hx();
        vc2.useElytra = uQ2.Qc();
        vc2.useShieldDefense = uQ2.Qd();
        vc2.useCounterSlam = uQ2.Qe();
        vc2.useGapples = uQ2.Ph();
        vc2.usePotions = uQ2.Qf();
        vc2.useAxeDisable = uQ2.Qg();
        vc2.useBreachSwap = uQ2.Qh();
        vc2.useWindBurstChain = uQ2.Qi();
        vc2.aerialLandingChancePercent = uQ2.Qj();
        vc2.elytraUnbreakingThree = uQ2.Qk();
        return vc2;
    }

    void bc(nM nM2) {
        this.enabled = nM2.uv();
        this.skillLevel = nM2.ux();
        this.aggression = nM2.uy();
        this.aimSuccessChancePercent = nM2.uz();
        this.stunSlamSuccessChancePercent = nM2.uA();
        this.breachSwapSuccessChancePercent = nM2.uB();
        this.pearlWindSuccessChancePercent = nM2.uC();
        this.useGroundPop = nM2.uE();
        this.usePearls = nM2.uF();
        this.useElytra = nM2.uG();
        this.useShieldDefense = nM2.uH();
        this.useCounterSlam = nM2.uI();
        this.useGapples = nM2.uJ();
        this.usePotions = nM2.uK();
        this.useAxeDisable = nM2.uL();
        this.useBreachSwap = nM2.uM();
        this.useWindBurstChain = nM2.uN();
        this.aerialLandingChancePercent = nM2.uO();
        this.elytraUnbreakingThree = nM2.uw();
    }
}

