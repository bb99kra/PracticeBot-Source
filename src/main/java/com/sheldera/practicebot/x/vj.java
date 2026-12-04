/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.vk;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.SplittableRandom;
import java.util.UUID;

final class vj
extends Record {
    private final vk dBI;
    private final int dBJ;
    private final double dBK;
    private final double dBL;
    private final double dBM;
    private final double dBN;
    private final double dBO;
    private final double dBP;
    private final double dBQ;
    private final double dBR;
    private final long dBS;
    private static final long dBT = 6145235768195829836L;

    vj(vk vk2, int n2, double d2, double d3, double d4, double d5, double d6, double d7, double d8, double d9, long l2) {
        if (vk2 == null) {
            throw new IllegalArgumentException("style cannot be null");
        }
        if (n2 != -1 && n2 != 1) {
            throw new IllegalArgumentException("preferredStrafeSign must be -1 or 1");
        }
        vj.a(d2, 0.82, 1.18, "strafeCadenceScale");
        vj.a(d3, 0.9, 1.1, "strafeAmplitudeScale");
        vj.a(d4, -0.28, 0.28, "spacingOffset");
        vj.a(d5, 0.88, 1.12, "reactionScale");
        vj.a(d6, -0.075, 0.075, "aggressionBias");
        vj.a(d7, -0.12, 0.12, "utilityBias");
        vj.a(d8, -0.12, 0.12, "rangedBias");
        vj.a(d9, 0.88, 1.12, "actionCadenceScale");
        this.dBI = vk2;
        this.dBJ = n2;
        this.dBK = d2;
        this.dBL = d3;
        this.dBM = d4;
        this.dBN = d5;
        this.dBO = d6;
        this.dBP = d7;
        this.dBQ = d8;
        this.dBR = d9;
        this.dBS = l2;
    }

    static vj bl(UUID uUID) {
        double d2;
        double d3;
        double d4;
        double d5;
        double d6;
        double d7;
        double d8;
        if (uUID == null) {
            throw new IllegalArgumentException("npcUuid cannot be null");
        }
        long l2 = vj.bd(uUID.getMostSignificantBits() ^ Long.rotateLeft(uUID.getLeastSignificantBits(), 29) ^ 0x5548435F5056504CL);
        SplittableRandom splittableRandom = new SplittableRandom(l2);
        vk vk2 = vk.values()[splittableRandom.nextInt(vk.values().length)];
        return new vj(vk2, splittableRandom.nextBoolean() ? 1 : -1, d8, d7, d6, d5, d4, d3, d2, switch (vk2.ordinal()) {
            case 0 -> {
                d8 = vj.a(splittableRandom, 0.82, 0.98);
                d7 = vj.a(splittableRandom, 0.92, 1.06);
                d6 = vj.a(splittableRandom, -0.28, -0.08);
                d5 = vj.a(splittableRandom, 0.88, 1.02);
                d4 = vj.a(splittableRandom, 0.035, 0.075);
                d3 = vj.a(splittableRandom, -0.025, 0.045);
                d2 = vj.a(splittableRandom, -0.12, -0.025);
                yield vj.a(splittableRandom, 0.88, 1.0);
            }
            case 1 -> {
                d8 = vj.a(splittableRandom, 0.92, 1.08);
                d7 = vj.a(splittableRandom, 0.94, 1.08);
                d6 = vj.a(splittableRandom, -0.1, 0.12);
                d5 = vj.a(splittableRandom, 0.9, 1.06);
                d4 = vj.a(splittableRandom, -0.005, 0.045);
                d3 = vj.a(splittableRandom, 0.055, 0.12);
                d2 = vj.a(splittableRandom, -0.045, 0.045);
                yield vj.a(splittableRandom, 0.9, 1.04);
            }
            case 2 -> {
                d8 = vj.a(splittableRandom, 0.98, 1.18);
                d7 = vj.a(splittableRandom, 0.98, 1.1);
                d6 = vj.a(splittableRandom, -0.02, 0.18);
                d5 = vj.a(splittableRandom, 0.94, 1.12);
                d4 = vj.a(splittableRandom, -0.075, -0.015);
                d3 = vj.a(splittableRandom, -0.035, 0.055);
                d2 = vj.a(splittableRandom, -0.025, 0.065);
                yield vj.a(splittableRandom, 0.98, 1.12);
            }
            case 3 -> {
                d8 = vj.a(splittableRandom, 0.88, 1.1);
                d7 = vj.a(splittableRandom, 0.96, 1.1);
                d6 = vj.a(splittableRandom, 0.1, 0.28);
                d5 = vj.a(splittableRandom, 0.9, 1.08);
                d4 = vj.a(splittableRandom, -0.045, 0.02);
                d3 = vj.a(splittableRandom, -0.06, 0.025);
                d2 = vj.a(splittableRandom, 0.055, 0.12);
                yield vj.a(splittableRandom, 0.92, 1.08);
            }
            default -> throw new IllegalStateException("Unhandled UHC style " + String.valueOf((Object)vk2));
        }, vj.bd(l2 ^ 0x494E444956494455L));
    }

    long c1(long l2) {
        return Math.max(120L, Math.min(900L, Math.round((double)Math.max(0L, l2) * this.dBK)));
    }

    long d0(long l2) {
        return Math.max(35L, Math.min(650L, Math.round((double)Math.max(0L, l2) * this.dBN)));
    }

    long d1(long l2) {
        return Math.max(25L, Math.min(6000L, Math.round((double)Math.max(0L, l2) * this.dBR)));
    }

    long a(long l2, long l3, double d2) {
        if (l2 < 0L || l3 < l2) {
            throw new IllegalArgumentException("invalid action delay range");
        }
        double d3 = Math.max(0.0, Math.min(1.0, d2));
        long l4 = l2 + Math.round((double)(l3 - l2) * d3);
        return Math.max(l2, Math.min(l3, Math.round((double)l4 * this.dBR)));
    }

    double ba(double d2) {
        return vj.g(d2, this.dBO);
    }

    double bb(double d2) {
        return vj.g(d2, -this.dBO);
    }

    double bc(double d2) {
        return vj.g(d2, this.dBP);
    }

    double y(double d2) {
        return vj.g(d2, this.dBQ);
    }

    double bd(double d2) {
        double d3 = switch (this.dBI.ordinal()) {
            default -> throw new MatchException(null, null);
            case 0 -> 0.88;
            case 1 -> 0.96;
            case 2 -> 1.16;
            case 3 -> 1.06;
        };
        return vj.b(d2, d2 * d3);
    }

    private static double g(double d2, double d3) {
        double d4 = 4.0 * d2 * (1.0 - d2);
        return vj.b(d2, d2 + d3 * Math.max(0.0, d4));
    }

    private static double b(double d2, double d3) {
        if (d2 <= 0.0) {
            return 0.0;
        }
        if (d2 >= 1.0) {
            return 1.0;
        }
        return vj.be(d3);
    }

    private static double a(SplittableRandom splittableRandom, double d2, double d3) {
        return d2 + splittableRandom.nextDouble() * (d3 - d2);
    }

    private static double be(double d2) {
        return Math.max(0.0, Math.min(1.0, d2));
    }

    private static void a(double d2, double d3, double d4, String string) {
        if (!Double.isFinite(d2) || d2 < d3 || d2 > d4) {
            throw new IllegalArgumentException(string + " is out of range");
        }
    }

    private static long bd(long l2) {
        l2 = (l2 ^ l2 >>> 30) * -4658895280553007687L;
        l2 = (l2 ^ l2 >>> 27) * -7723592293110705685L;
        return l2 ^ l2 >>> 31;
    }

    @Override
    public final String toString() {
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{vj.class, "style;preferredStrafeSign;strafeCadenceScale;strafeAmplitudeScale;spacingOffset;reactionScale;aggressionBias;utilityBias;rangedBias;actionCadenceScale;randomSeed", "dBI", "dBJ", "dBK", "dBL", "dBM", "dBN", "dBO", "dBP", "dBQ", "dBR", "dBS"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{vj.class, "style;preferredStrafeSign;strafeCadenceScale;strafeAmplitudeScale;spacingOffset;reactionScale;aggressionBias;utilityBias;rangedBias;actionCadenceScale;randomSeed", "dBI", "dBJ", "dBK", "dBL", "dBM", "dBN", "dBO", "dBP", "dBQ", "dBR", "dBS"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{vj.class, "style;preferredStrafeSign;strafeCadenceScale;strafeAmplitudeScale;spacingOffset;reactionScale;aggressionBias;utilityBias;rangedBias;actionCadenceScale;randomSeed", "dBI", "dBJ", "dBK", "dBL", "dBM", "dBN", "dBO", "dBP", "dBQ", "dBR", "dBS"}, this, object);
    }

    public vk QK() {
        return this.dBI;
    }

    public int QL() {
        return this.dBJ;
    }

    public double QM() {
        return this.dBK;
    }

    public double QN() {
        return this.dBL;
    }

    public double QO() {
        return this.dBM;
    }

    public double QP() {
        return this.dBN;
    }

    public double QQ() {
        return this.dBO;
    }

    public double QR() {
        return this.dBP;
    }

    public double Ek() {
        return this.dBQ;
    }

    public double QS() {
        return this.dBR;
    }

    public long Em() {
        return this.dBS;
    }
}

