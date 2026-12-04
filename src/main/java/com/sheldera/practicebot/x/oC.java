/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.entity.Player
 *  org.bukkit.util.BoundingBox
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.oD;
import com.sheldera.practicebot.x.qe;
import com.sheldera.practicebot.x.qf;
import com.sheldera.practicebot.x.qg;
import java.util.concurrent.ThreadLocalRandom;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.util.BoundingBox;

final class oC {
    private float cxD;
    private float cxE;
    private float cxF;
    private float cxG;
    private float cxH;
    private float cxI;
    private long cxJ;
    private boolean initialized;
    private final qe cxK;

    oC() {
        this(ThreadLocalRandom.current().nextLong());
    }

    oC(long l2) {
        this.cxK = new qe(l2);
    }

    void reset() {
        this.cxD = 0.0f;
        this.cxE = 0.0f;
        this.cxF = 0.0f;
        this.cxG = 0.0f;
        this.cxH = 0.0f;
        this.cxI = 0.0f;
        this.cxJ = 0L;
        this.initialized = false;
        this.cxK.reset();
    }

    Location a(Player player, Player player2, int n2, int n3, long l2, boolean bl2) {
        if (player == null || player2 == null || !player.getWorld().equals((Object)player2.getWorld())) {
            return null;
        }
        BoundingBox boundingBox = player2.getBoundingBox();
        qf qf2 = this.cxK.a(n2, n3, l2, bl2);
        qg qg2 = qe.a(qf2, player.getEyeLocation().getX(), player.getEyeLocation().getZ(), boundingBox.getMinX(), boundingBox.getMinY(), boundingBox.getMinZ(), boundingBox.getMaxX(), boundingBox.getMaxY(), boundingBox.getMaxZ());
        return new Location(player2.getWorld(), qg2.x(), qg2.y(), qg2.z());
    }

    double a(Player player, Location location, int n2, int n3, long l2, oD oD2) {
        float f2;
        if (player == null || location == null || location.getWorld() == null || !location.getWorld().equals((Object)player.getWorld())) {
            return 180.0;
        }
        int n4 = oC.ad(n2, 0, 3);
        double d2 = (double)oC.ad(n3, 0, 100) / 100.0;
        Location location2 = player.getEyeLocation();
        double d3 = location.getX() - location2.getX();
        double d4 = location.getY() - location2.getY();
        double d5 = location.getZ() - location2.getZ();
        double d6 = Math.hypot(d3, d5);
        double d7 = Math.max(1.0E-4, d6);
        float f3 = oC.a(player.getLocation().getYaw(), d3, d5);
        float f4 = oC.r((float)(-Math.toDegrees(Math.atan2(d4, d7))));
        if (!this.initialized) {
            this.cxD = f3;
            this.cxE = f4;
            this.initialized = true;
            this.cxJ = l2;
        }
        if (l2 >= this.cxJ) {
            float f5 = switch (oD2.ordinal()) {
                default -> throw new MatchException(null, null);
                case 0 -> (new float[]{2.4f, 1.45f, 0.78f, 0.38f})[n4];
                case 1 -> (new float[]{2.0f, 1.18f, 0.58f, 0.24f})[n4];
                case 2 -> (new float[]{3.2f, 1.75f, 0.82f, 0.32f})[n4];
            };
            f2 = (float)((double)f5 * (0.34 + d2 * 0.66));
            this.cxH = this.cxH * 0.52f + oC.q(f2);
            this.cxI = this.cxI * 0.47f + oC.q(f2 * 0.52f);
            this.cxD = f3 + this.cxH;
            this.cxE = oC.r(f4 + this.cxI);
            long l3 = switch (oD2.ordinal()) {
                default -> throw new MatchException(null, null);
                case 0 -> 54L;
                case 1 -> 61L;
                case 2 -> 70L;
            };
            long l4 = Math.max(34L, l3 - (long)n4 * 7L);
            long l5 = Math.round((double)(16L + ThreadLocalRandom.current().nextLong(42L)) * (0.35 + d2 * 0.65));
            this.cxJ = l2 + l4 + l5;
        }
        Location location3 = player.getLocation();
        f2 = oC.s(this.cxD - location3.getYaw());
        float f6 = this.cxE - location3.getPitch();
        float f7 = switch (oD2.ordinal()) {
            default -> throw new MatchException(null, null);
            case 0 -> 24.0f + (float)n4 * 4.4f;
            case 1 -> 20.0f + (float)n4 * 4.0f;
            case 2 -> 17.0f + (float)n4 * 3.6f;
        };
        float f8 = f7 * 0.64f;
        float f9 = oC.clamp(f2 * 0.51f, -f7, f7);
        float f10 = oC.clamp(f6 * 0.47f, -f8, f8);
        float f11 = oD2 == oD.COMBAT ? 0.61f : 0.52f;
        this.cxF += oC.clamp(f9 - this.cxF, -f7 * f11, f7 * f11);
        this.cxG += oC.clamp(f10 - this.cxG, -f8 * f11, f8 * f11);
        if (Math.abs(f2) < 1.0f) {
            this.cxF *= 0.42f;
        }
        if (Math.abs(f6) < 0.75f) {
            this.cxG *= 0.42f;
        }
        float f12 = location3.getYaw() + oC.clamp(this.cxF, -Math.abs(f2), Math.abs(f2));
        float f13 = oC.r(location3.getPitch() + oC.clamp(this.cxG, -Math.abs(f6), Math.abs(f6)));
        player.setRotation(f12, f13);
        return Math.hypot(oC.s(f3 - f12), f4 - f13);
    }

    boolean a(Player player, Location location, double d2) {
        if (player == null || location == null || location.getWorld() == null || !location.getWorld().equals((Object)player.getWorld())) {
            return false;
        }
        Location location2 = player.getEyeLocation();
        double d3 = location.getX() - location2.getX();
        double d4 = location.getY() - location2.getY();
        double d5 = location.getZ() - location2.getZ();
        double d6 = Math.max(1.0E-4, Math.hypot(d3, d5));
        float f2 = oC.a(player.getLocation().getYaw(), d3, d5);
        float f3 = oC.r((float)(-Math.toDegrees(Math.atan2(d4, d6))));
        Location location3 = player.getLocation();
        if (Math.hypot(oC.s(f2 - location3.getYaw()), f3 - location3.getPitch()) > d2) {
            return false;
        }
        player.setRotation(f2, f3);
        this.cxD = f2;
        this.cxE = f3;
        this.cxH = 0.0f;
        this.cxI = 0.0f;
        this.cxF *= 0.16f;
        this.cxG *= 0.16f;
        this.initialized = true;
        return true;
    }

    private static float q(float f2) {
        ThreadLocalRandom threadLocalRandom = ThreadLocalRandom.current();
        double d2 = threadLocalRandom.nextDouble() + threadLocalRandom.nextDouble() + threadLocalRandom.nextDouble() + threadLocalRandom.nextDouble() - 2.0;
        return (float)(d2 * (double)f2 * 0.78);
    }

    static float a(float f2, double d2, double d3) {
        if (Math.hypot(d2, d3) < 0.08) {
            return f2;
        }
        return (float)Math.toDegrees(Math.atan2(-d2, d3));
    }

    private static int ad(int n2, int n3, int n4) {
        return Math.max(n3, Math.min(n4, n2));
    }

    private static float clamp(float f2, float f3, float f4) {
        return Math.max(f3, Math.min(f4, f2));
    }

    private static float r(float f2) {
        return oC.clamp(f2, -89.5f, 89.5f);
    }

    private static float s(float f2) {
        float f3 = f2 % 360.0f;
        if (f3 >= 180.0f) {
            f3 -= 360.0f;
        }
        if (f3 < -180.0f) {
            f3 += 360.0f;
        }
        return f3;
    }
}

