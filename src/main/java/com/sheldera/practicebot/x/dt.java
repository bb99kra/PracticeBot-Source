/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

public class dt {
    public int kU = 0;
    public int kV = 0;
    public int kW = 0;
    public int kX = 0;
    public int kY = 0;
    public int kZ = 0;

    public String toString() {
        return "nNodesI=" + this.kU + ";nNodesL=" + this.kV + ";capacityI=" + this.kW + ";capacityL=" + this.kX + ";nEntriesI=" + this.kY + ";nEntriesL=" + this.kZ + ";fillRatioI=" + dt.f((double)this.kY / (double)this.kW) + ";fillRatioL=" + dt.f((double)this.kZ / (double)this.kX) + ";fillRatio=" + dt.f((double)(this.kY + this.kZ) / (double)(this.kW + this.kX));
    }

    private static double f(double d2) {
        return (double)((int)(d2 * 100.0 + 0.5)) / 100.0;
    }
}

