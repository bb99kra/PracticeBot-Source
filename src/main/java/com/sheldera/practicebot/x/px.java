/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.util.Vector
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.pO;
import org.bukkit.util.Vector;

final class px {
    static final double cEu = 0.99;
    static final double cEv = 0.05;
    private static final long cEw = 300L;
    private static final long cEx = 700L;

    private px() {
    }

    static long a(pO pO2, double d2, int n2, double d3) {
        double d4 = px.d(d2, 2.0, 11.0);
        int n3 = Math.max(0, Math.min(3, n2));
        double d5 = switch (pO2) {
            default -> throw new MatchException(null, null);
            case pO.PRE_CART, pO.LEDGE -> 35.0;
            case pO.PRE_RAIL -> -25.0;
            case pO.INSTA, pO.BLOCK_CART -> -80.0;
            case pO.PEARL_CART -> 10.0;
            case pO.CHAIN -> -10.0;
            case pO.XBOW -> 0.0;
        };
        double d6 = (double)(3 - n3) * 24.0;
        double d7 = px.d(d3, 0.85, 1.18);
        long l2 = Math.round((260.0 + d4 * 40.0 + d5 + d6) * d7);
        long l3 = switch (pO2) {
            case pO.INSTA, pO.BLOCK_CART -> 250L;
            case pO.PEARL_CART -> 275L;
            default -> 300L;
        };
        long l4 = switch (pO2) {
            case pO.INSTA, pO.BLOCK_CART -> 375L;
            case pO.PEARL_CART -> 425L;
            default -> 700L;
        };
        return Math.max(l3, Math.min(l4, l2));
    }

    static long s(long l2, long l3) {
        long l4 = Math.max(0L, l3);
        return l2 > 0L ? Math.min(l2, l4) : l4;
    }

    static float bg(long l2) {
        float f2 = Math.min(1.0f, Math.max(0.0f, (float)l2) / 1000.0f);
        return Math.min(1.0f, (f2 * f2 + f2 * 2.0f) / 3.0f);
    }

    static Vector b(Vector vector, float f2) {
        double d2;
        double d3;
        if (vector == null || !px.m(vector) || vector.lengthSquared() < 1.0E-8 || f2 < 0.1f) {
            return null;
        }
        double d4 = 3.0 * Math.min(1.0, (double)f2);
        double d5 = Math.hypot(vector.getX(), vector.getZ());
        if (d5 < 1.0E-5) {
            return vector.clone().normalize().multiply(d4);
        }
        Vector vector2 = new Vector(vector.getX(), 0.0, vector.getZ()).normalize();
        double d6 = vector.getY();
        double d7 = d3 = px.f(d5, d6, d4);
        double d8 = Double.POSITIVE_INFINITY;
        for (d2 = Math.max(-68.0, d3 - 18.0); d2 <= Math.min(55.0, d3 + 18.0); d2 += 0.5) {
            double d9;
            Vector vector3 = px.a(vector2, d4, d2);
            double d10 = px.a(vector3, d5);
            if (!Double.isFinite(d10) || !((d9 = Math.abs(d10 - d6)) < d8)) continue;
            d8 = d9;
            d7 = d2;
        }
        d2 = Math.max(-68.0, d7 - 0.55);
        double d11 = Math.min(55.0, d7 + 0.55);
        for (double d12 = d2; d12 <= d11; d12 += 0.025) {
            double d13;
            Vector vector4 = px.a(vector2, d4, d12);
            double d14 = px.a(vector4, d5);
            if (!Double.isFinite(d14) || !((d13 = Math.abs(d14 - d6)) < d8)) continue;
            d8 = d13;
            d7 = d12;
        }
        Vector vector5 = px.a(vector2, d4, d7);
        return px.m(vector5) ? vector5 : null;
    }

    static double a(Vector vector, double d2) {
        if (vector == null || !px.m(vector) || d2 < 0.0) {
            return Double.NaN;
        }
        Vector vector2 = new Vector();
        Vector vector3 = vector.clone();
        double d3 = 0.0;
        double d4 = 0.0;
        for (int i2 = 0; i2 < 80; ++i2) {
            Vector vector4 = vector2.clone().add(vector3);
            double d5 = Math.hypot(vector4.getX(), vector4.getZ());
            if (d5 >= d2 && d5 > d3 + 1.0E-8) {
                double d6 = (d2 - d3) / (d5 - d3);
                return d4 + (vector4.getY() - d4) * px.d(d6, 0.0, 1.0);
            }
            vector2 = vector4;
            d3 = d5;
            d4 = vector4.getY();
            vector3.multiply(0.99);
            vector3.setY(vector3.getY() - 0.05);
        }
        return Double.NaN;
    }

    private static double f(double d2, double d3, double d4) {
        double d5 = d4 * d4;
        double d6 = d5 * d5 - 0.05 * (0.05 * d2 * d2 + 2.0 * d3 * d5);
        if (d6 < 0.0) {
            return Math.toDegrees(Math.atan2(d3, d2));
        }
        double d7 = (d5 - Math.sqrt(d6)) / (0.05 * d2);
        return Math.toDegrees(Math.atan(d7));
    }

    private static Vector a(Vector vector, double d2, double d3) {
        double d4 = Math.toRadians(d3);
        double d5 = Math.cos(d4) * d2;
        return vector.clone().multiply(d5).setY(Math.sin(d4) * d2);
    }

    private static boolean m(Vector vector) {
        return Double.isFinite(vector.getX()) && Double.isFinite(vector.getY()) && Double.isFinite(vector.getZ());
    }

    private static double d(double d2, double d3, double d4) {
        return Math.max(d3, Math.min(d4, d2));
    }
}

