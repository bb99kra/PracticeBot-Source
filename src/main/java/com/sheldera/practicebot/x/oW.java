/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.oX;
import com.sheldera.practicebot.x.pO;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import java.util.SplittableRandom;
import java.util.UUID;

final class oW
extends Record {
    private final oX cCR;
    private final double cCS;
    private final double cCT;
    private final int cCU;
    private final pO cCV;
    private final pO cCW;
    private final double cCX;
    private final double cCY;
    private final double cCZ;
    private final double cDa;
    private final long cDb;

    oW(oX oX2, double d2, double d3, int n2, pO pO2, pO pO3, double d4, double d5, double d6, double d7, long l2) {
        if (oX2 == null || pO2 == null || pO3 == null) {
            throw new IllegalArgumentException("personality values cannot be null");
        }
        oW.a(d2, 3.25, 4.75, "preferredDistance");
        oW.a(d3, 0.9, 1.1, "tempoScale");
        if (n2 != -1 && n2 != 1) {
            throw new IllegalArgumentException("preferredStrafeDirection must be -1 or 1");
        }
        oW.a(d4, -0.16, 0.16, "timingBias");
        oW.a(d5, -0.3, 0.3, "meleeRangeOffset");
        oW.a(d6, -0.12, 0.12, "rangedBias");
        oW.a(d7, 0.88, 1.12, "cadenceScale");
        this.cCR = oX2;
        this.cCS = d2;
        this.cCT = d3;
        this.cCU = n2;
        this.cCV = pO2;
        this.cCW = pO3;
        this.cCX = d4;
        this.cCY = d5;
        this.cCZ = d6;
        this.cDa = d7;
        this.cDb = l2;
    }

    static oW a(UUID uUID, int n2) {
        pO pO2;
        double d2;
        double d3;
        double d4;
        double d5;
        double d6;
        if (uUID == null) {
            throw new IllegalArgumentException("botId cannot be null");
        }
        long l2 = oW.bd(uUID.getMostSignificantBits() ^ Long.rotateLeft(uUID.getLeastSignificantBits(), 19) ^ (long)n2 * -7046029254386353131L);
        SplittableRandom splittableRandom = new SplittableRandom(l2);
        oX oX2 = oX.values()[splittableRandom.nextInt(oX.values().length)];
        return new oW(oX2, d6, oW.a(splittableRandom, 0.9, 1.1), splittableRandom.nextBoolean() ? 1 : -1, pO2, switch (oX2.ordinal()) {
            case 0 -> {
                d6 = oW.a(splittableRandom, 3.25, 3.72);
                d5 = -0.09;
                d4 = 0.22;
                d3 = -0.07;
                d2 = 0.93;
                pO2 = splittableRandom.nextBoolean() ? pO.INSTA : pO.BLOCK_CART;
                yield pO.CHAIN;
            }
            case 1 -> {
                d6 = oW.a(splittableRandom, 3.62, 4.2);
                d5 = -0.02;
                d4 = 0.02;
                d3 = 0.0;
                d2 = 0.98;
                pO2 = pO.CHAIN;
                yield splittableRandom.nextBoolean() ? pO.PRE_CART : pO.BLOCK_CART;
            }
            case 2 -> {
                d6 = oW.a(splittableRandom, 4.18, 4.75);
                d5 = 0.04;
                d4 = -0.22;
                d3 = 0.09;
                d2 = 1.04;
                pO2 = pO.XBOW;
                yield splittableRandom.nextBoolean() ? pO.PRE_RAIL : pO.PRE_CART;
            }
            case 3 -> {
                d6 = oW.a(splittableRandom, 3.65, 4.42);
                d5 = 0.01;
                d4 = -0.04;
                d3 = 0.03;
                d2 = 1.01;
                pO2 = splittableRandom.nextBoolean() ? pO.PEARL_CART : pO.LEDGE;
                yield pO.BLOCK_CART;
            }
            default -> throw new IllegalStateException("Unhandled Cart style");
        }, oW.d(d5 + oW.a(splittableRandom, -0.045, 0.045), -0.16, 0.16), oW.d(d4 + oW.a(splittableRandom, -0.07, 0.07), -0.3, 0.3), oW.d(d3 + oW.a(splittableRandom, -0.035, 0.035), -0.12, 0.12), oW.d(d2 + oW.a(splittableRandom, -0.04, 0.04), 0.88, 1.12), l2);
    }

    int d(pO pO2) {
        if (pO2 == this.cCV) {
            return 34;
        }
        if (pO2 == this.cCW) {
            return 18;
        }
        return switch (this.cCR.ordinal()) {
            default -> throw new MatchException(null, null);
            case 0 -> {
                if (pO2 == pO.INSTA || pO2 == pO.BLOCK_CART) {
                    yield 8;
                }
                yield 0;
            }
            case 1 -> {
                if (pO2 == pO.CHAIN || pO2 == pO.PRE_CART) {
                    yield 8;
                }
                yield 0;
            }
            case 2 -> {
                if (pO2 == pO.XBOW || pO2 == pO.PRE_RAIL) {
                    yield 8;
                }
                yield 0;
            }
            case 3 -> pO2 == pO.PEARL_CART || pO2 == pO.LEDGE ? 8 : 0;
        };
    }

    double x(double d2) {
        return oW.d(d2 + this.cCX, 0.0, 1.0);
    }

    long bc(long l2) {
        return Math.max(50L, Math.round((double)Math.max(0L, l2) * this.cDa));
    }

    long a(long l2, long l3, double d2) {
        if (l2 < 0L || l3 < l2) {
            throw new IllegalArgumentException("invalid action delay range");
        }
        double d3 = oW.d(d2, 0.0, 1.0);
        long l4 = l2 + Math.round((double)(l3 - l2) * d3);
        return this.bc(l4);
    }

    double y(double d2) {
        return oW.b(d2, this.cCZ);
    }

    private static double b(double d2, double d3) {
        double d4 = oW.d(d2, 0.0, 1.0);
        return oW.d(d4 + d3 * 4.0 * d4 * (1.0 - d4), 0.0, 1.0);
    }

    private static double a(SplittableRandom splittableRandom, double d2, double d3) {
        return d2 + splittableRandom.nextDouble() * (d3 - d2);
    }

    private static double d(double d2, double d3, double d4) {
        return Math.max(d3, Math.min(d4, d2));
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
        return ObjectMethods.bootstrap("toString", new MethodHandle[]{oW.class, "style;preferredDistance;tempoScale;preferredStrafeDirection;primaryTechnique;secondaryTechnique;timingBias;meleeRangeOffset;rangedBias;cadenceScale;randomSeed", "cCR", "cCS", "cCT", "cCU", "cCV", "cCW", "cCX", "cCY", "cCZ", "cDa", "cDb"}, this);
    }

    @Override
    public final int hashCode() {
        return (int)ObjectMethods.bootstrap("hashCode", new MethodHandle[]{oW.class, "style;preferredDistance;tempoScale;preferredStrafeDirection;primaryTechnique;secondaryTechnique;timingBias;meleeRangeOffset;rangedBias;cadenceScale;randomSeed", "cCR", "cCS", "cCT", "cCU", "cCV", "cCW", "cCX", "cCY", "cCZ", "cDa", "cDb"}, this);
    }

    @Override
    public final boolean equals(Object object) {
        return (boolean)ObjectMethods.bootstrap("equals", new MethodHandle[]{oW.class, "style;preferredDistance;tempoScale;preferredStrafeDirection;primaryTechnique;secondaryTechnique;timingBias;meleeRangeOffset;rangedBias;cadenceScale;randomSeed", "cCR", "cCS", "cCT", "cCU", "cCV", "cCW", "cCX", "cCY", "cCZ", "cDa", "cDb"}, this, object);
    }

    public oX Ec() {
        return this.cCR;
    }

    public double Ed() {
        return this.cCS;
    }

    public double Ee() {
        return this.cCT;
    }

    public int Ef() {
        return this.cCU;
    }

    public pO Eg() {
        return this.cCV;
    }

    public pO Eh() {
        return this.cCW;
    }

    public double Ei() {
        return this.cCX;
    }

    public double Ej() {
        return this.cCY;
    }

    public double Ek() {
        return this.cCZ;
    }

    public double El() {
        return this.cDa;
    }

    public long Em() {
        return this.cDb;
    }
}

