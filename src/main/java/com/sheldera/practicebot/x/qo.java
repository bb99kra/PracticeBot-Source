/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.Location
 *  org.bukkit.entity.Player
 *  org.bukkit.util.BoundingBox
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.qe;
import com.sheldera.practicebot.x.qf;
import com.sheldera.practicebot.x.qg;
import com.sheldera.practicebot.x.uk;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.util.BoundingBox;

public final class qo {
    private static final int cIk = 2;
    private static final int cIl = 78;
    private final qe cIm = new qe();
    private float cxD;
    private float cxE;
    private float cxF;
    private float cxG;
    private float cxH;
    private float cxI;
    private long cxJ;
    private int cIn = Integer.MIN_VALUE;
    private UUID cIo;
    private float cIp;
    private float cIq;
    private boolean cIr;
    private boolean initialized;

    public void reset() {
        this.cxD = 0.0f;
        this.cxE = 0.0f;
        this.cxF = 0.0f;
        this.cxG = 0.0f;
        this.cxH = 0.0f;
        this.cxI = 0.0f;
        this.cxJ = 0L;
        this.cIn = Integer.MIN_VALUE;
        this.cIo = null;
        this.cIp = 0.0f;
        this.cIq = 0.0f;
        this.cIr = false;
        this.initialized = false;
        this.cIm.reset();
    }

    public double a(Player player, Player player2, long l2, boolean bl2) {
        int n2;
        if (player == null || player2 == null || !player.getWorld().equals((Object)player2.getWorld())) {
            return 180.0;
        }
        Location location = this.b(player, player2, l2, bl2);
        Location location2 = player.getEyeLocation();
        double d2 = location.getX() - location2.getX();
        double d3 = location.getY() - location2.getY();
        double d4 = location.getZ() - location2.getZ();
        double d5 = Math.max(1.0E-4, Math.hypot(d2, d4));
        float f2 = Math.hypot(d2, d4) < 0.08 ? player.getLocation().getYaw() : (float)Math.toDegrees(Math.atan2(-d2, d4));
        float f3 = qo.r((float)(-Math.toDegrees(Math.atan2(d3, d5))));
        UUID uUID = player2.getUniqueId();
        if (!Objects.equals(uUID, this.cIo)) {
            this.ah(uUID);
        }
        if (!this.initialized) {
            this.cxD = f2;
            this.cxE = f3;
            this.cxJ = l2;
            this.initialized = true;
        }
        if ((n2 = qo.bk(l2)) == this.cIn) {
            this.i0(player);
            return qo.a(f2, f3, player.getLocation());
        }
        this.cIn = n2;
        if (l2 >= this.cxJ) {
            float f4 = bl2 ? 0.34f : 0.78f;
            this.cxH = this.cxH * 0.5f + qo.q(f4);
            this.cxI = this.cxI * 0.44f + qo.q(f4 * 0.52f);
            this.cxD = f2 + this.cxH;
            this.cxE = qo.r(f3 + this.cxI);
            long l3 = bl2 ? 52L : 68L;
            this.cxJ = l2 + l3 + ThreadLocalRandom.current().nextLong(22L, 65L);
        }
        Location location3 = player.getLocation();
        float f5 = qo.s(this.cxD - location3.getYaw());
        float f6 = this.cxE - location3.getPitch();
        float f7 = bl2 ? 34.0f : 29.0f;
        float f8 = f7 * 0.62f;
        float f9 = qo.clamp(f5 * 0.49f, -f7, f7);
        float f10 = qo.clamp(f6 * 0.44f, -f8, f8);
        float f11 = bl2 ? 0.76f : 0.64f;
        this.cxF += qo.clamp(f9 - this.cxF, -f7 * f11, f7 * f11);
        this.cxG += qo.clamp(f10 - this.cxG, -f8 * f11, f8 * f11);
        if (Math.abs(f5) < 1.1f) {
            this.cxF *= 0.46f;
        }
        if (Math.abs(f6) < 0.8f) {
            this.cxG *= 0.46f;
        }
        float f12 = location3.getYaw() + qo.d(this.cxF, f5);
        float f13 = qo.r(location3.getPitch() + qo.d(this.cxG, f6));
        uk.applyPlayerRotation(player, f12, f13);
        this.cIp = f12;
        this.cIq = f13;
        this.cIr = true;
        return Math.hypot(qo.s(f2 - f12), f3 - f13);
    }

    public Location b(Player player, Player player2, long l2) {
        if (player == null || player2 == null || !player.getWorld().equals((Object)player2.getWorld())) {
            return null;
        }
        UUID uUID = player2.getUniqueId();
        if (!Objects.equals(uUID, this.cIo)) {
            this.ah(uUID);
        }
        return this.b(player, player2, l2, false);
    }

    public double c(Player player, Player player2, long l2) {
        if (player == null || player2 == null || !player.getWorld().equals((Object)player2.getWorld())) {
            return 180.0;
        }
        Location location = this.b(player, player2, l2, true);
        Location location2 = player.getEyeLocation();
        double d2 = location.getX() - location2.getX();
        double d3 = location.getY() - location2.getY();
        double d4 = location.getZ() - location2.getZ();
        double d5 = Math.max(1.0E-4, Math.hypot(d2, d4));
        float f2 = Math.hypot(d2, d4) < 0.08 ? player.getLocation().getYaw() : (float)Math.toDegrees(Math.atan2(-d2, d4));
        float f3 = qo.r((float)(-Math.toDegrees(Math.atan2(d3, d5))));
        return qo.a(f2, f3, player.getLocation());
    }

    static float d(float f2, float f3) {
        if (Math.abs(f3) < 1.0E-4f || Math.signum(f2) != Math.signum(f3)) {
            return 0.0f;
        }
        return qo.clamp(f2, -Math.abs(f3), Math.abs(f3));
    }

    private void ah(UUID uUID) {
        this.cxD = 0.0f;
        this.cxE = 0.0f;
        this.cxF = 0.0f;
        this.cxG = 0.0f;
        this.cxH = 0.0f;
        this.cxI = 0.0f;
        this.cxJ = 0L;
        this.cIn = Integer.MIN_VALUE;
        this.cIp = 0.0f;
        this.cIq = 0.0f;
        this.cIr = false;
        this.initialized = false;
        this.cIo = uUID;
        this.cIm.reset();
    }

    private void i0(Player player) {
        if (!this.cIr) {
            return;
        }
        Location location = player.getLocation();
        if (Math.abs(qo.s(this.cIp - location.getYaw())) <= 0.01f && Math.abs(this.cIq - location.getPitch()) <= 0.01f) {
            return;
        }
        uk.applyPlayerRotation(player, this.cIp, this.cIq);
    }

    private static int bk(long l2) {
        try {
            return Bukkit.getCurrentTick();
        }
        catch (Throwable throwable) {
            return (int)Math.floorDiv(l2, 50L);
        }
    }

    private static double a(float f2, float f3, Location location) {
        return Math.hypot(qo.s(f2 - location.getYaw()), f3 - location.getPitch());
    }

    private Location b(Player player, Player player2, long l2, boolean bl2) {
        BoundingBox boundingBox = player2.getBoundingBox();
        qf qf2 = this.cIm.a(2, 78, l2, bl2);
        qg qg2 = qe.a(qf2, player.getEyeLocation().getX(), player.getEyeLocation().getZ(), boundingBox.getMinX(), boundingBox.getMinY(), boundingBox.getMinZ(), boundingBox.getMaxX(), boundingBox.getMaxY(), boundingBox.getMaxZ());
        return new Location(player2.getWorld(), qg2.x(), qg2.y(), qg2.z());
    }

    private static float q(float f2) {
        ThreadLocalRandom threadLocalRandom = ThreadLocalRandom.current();
        double d2 = threadLocalRandom.nextDouble() + threadLocalRandom.nextDouble() + threadLocalRandom.nextDouble() + threadLocalRandom.nextDouble() - 2.0;
        return (float)(d2 * (double)f2 * 0.78);
    }

    private static float r(float f2) {
        return qo.clamp(f2, -89.5f, 89.5f);
    }

    private static float clamp(float f2, float f3, float f4) {
        return Math.max(f3, Math.min(f4, f2));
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

