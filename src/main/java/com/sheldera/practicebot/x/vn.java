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
import com.sheldera.practicebot.x.vo;
import java.util.concurrent.ThreadLocalRandom;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import org.bukkit.util.BoundingBox;

final class vn {
    private float cxD;
    private float cxE;
    private float cxF;
    private float cxG;
    private float cxH;
    private float cxI;
    private long cxJ;
    private long dBZ;
    private int cIn = Integer.MIN_VALUE;
    private float cIp;
    private float cIq;
    private boolean cIr;
    private vo dCa;
    private boolean initialized;
    private final qe dCb;

    vn() {
        this(ThreadLocalRandom.current().nextLong());
    }

    vn(long l2) {
        this.dCb = new qe(l2);
    }

    void reset() {
        this.cxD = 0.0f;
        this.cxE = 0.0f;
        this.cxF = 0.0f;
        this.cxG = 0.0f;
        this.cxH = 0.0f;
        this.cxI = 0.0f;
        this.cxJ = 0L;
        this.dBZ = 0L;
        this.cIn = Integer.MIN_VALUE;
        this.cIp = 0.0f;
        this.cIq = 0.0f;
        this.cIr = false;
        this.dCa = null;
        this.initialized = false;
        this.dCb.reset();
    }

    Location a(Player player, BoundingBox boundingBox, int n2, long l2, boolean bl2) {
        if (player == null || boundingBox == null) {
            return null;
        }
        qf qf2 = this.dCb.a(n2, 72, l2, bl2);
        qg qg2 = qe.a(qf2, player.getEyeLocation().getX(), player.getEyeLocation().getZ(), boundingBox.getMinX(), boundingBox.getMinY(), boundingBox.getMinZ(), boundingBox.getMaxX(), boundingBox.getMaxY(), boundingBox.getMaxZ());
        return new Location(player.getWorld(), qg2.x(), qg2.y(), qg2.z());
    }

    double a(Player player, Location location, int n2, long l2, vo vo2) {
        float f2;
        float f3;
        boolean bl2;
        float f4;
        float f5;
        Location location2;
        boolean bl3;
        int n3;
        if (player == null || location == null || location.getWorld() == null || !location.getWorld().equals((Object)player.getWorld())) {
            return 180.0;
        }
        int n4 = Math.max(0, Math.min(3, n2));
        Location location3 = player.getEyeLocation();
        double d2 = location.getX() - location3.getX();
        double d3 = location.getY() - location3.getY();
        double d4 = location.getZ() - location3.getZ();
        double d5 = Math.max(1.0E-4, Math.sqrt(d2 * d2 + d4 * d4));
        float f6 = (float)Math.toDegrees(Math.atan2(-d2, d4));
        float f7 = vn.r((float)(-Math.toDegrees(Math.atan2(d3, d5))));
        if (!this.initialized) {
            this.cxD = f6;
            this.cxE = f7;
            this.initialized = true;
            this.cxJ = l2;
        }
        if ((n3 = vn.bk(l2)) == this.cIn) {
            this.i0(player);
            return this.q(player, location);
        }
        this.cIn = n3;
        if (vo2 == vo.ESCAPE_TURN && Math.abs(vn.s(f6 - this.cxD)) > 28.0f) {
            this.cxJ = Math.min(this.cxJ, l2);
        }
        boolean bl4 = bl3 = this.dCa == vo.ESCAPE_TURN && vo2 != vo.ESCAPE_TURN;
        if (bl3) {
            location2 = player.getLocation();
            f5 = Math.abs(vn.s(f6 - location2.getYaw()));
            f4 = Math.abs(f7 - location2.getPitch());
            if (f5 > 22.0f || f4 > 14.0f) {
                this.cxF *= 0.18f;
                this.cxG *= 0.24f;
                this.cxJ = Math.min(this.cxJ, l2);
                this.dBZ = l2 + 280L;
            }
        }
        this.dCa = vo2;
        if (l2 >= this.cxJ) {
            float f8 = switch (vo2.ordinal()) {
                default -> throw new MatchException(null, null);
                case 0 -> {
                    switch (n4) {
                        case 0: {
                            yield 3.0f;
                        }
                        case 1: {
                            yield 1.65f;
                        }
                        case 2: {
                            yield 0.82f;
                        }
                    }
                    yield 0.34f;
                }
                case 1 -> {
                    switch (n4) {
                        case 0: {
                            yield 3.8f;
                        }
                        case 1: {
                            yield 2.1f;
                        }
                        case 2: {
                            yield 1.05f;
                        }
                    }
                    yield 0.44f;
                }
                case 2 -> {
                    switch (n4) {
                        case 0: {
                            yield 4.5f;
                        }
                        case 1: {
                            yield 2.6f;
                        }
                        case 2: {
                            yield 1.2f;
                        }
                    }
                    yield 0.5f;
                }
                case 3 -> {
                    switch (n4) {
                        case 0: {
                            yield 2.0f;
                        }
                        case 1: {
                            yield 1.25f;
                        }
                        case 2: {
                            yield 0.72f;
                        }
                    }
                    yield 0.38f;
                }
            };
            this.cxH = this.cxH * 0.48f + vn.v(f8);
            this.cxI = this.cxI * 0.42f + vn.v(f8 * 0.55f);
            f5 = vn.s(f6 - this.cxD);
            if (Math.abs(f5) > 28.0f && ThreadLocalRandom.current().nextDouble() < 0.32) {
                this.cxH += Math.copySign(Math.min(2.4f, Math.abs(f5) * 0.035f), f5);
            }
            this.cxD = f6 + this.cxH;
            this.cxE = vn.r(f7 + this.cxI);
            long l3 = switch (vo2.ordinal()) {
                default -> throw new MatchException(null, null);
                case 0 -> 58L;
                case 1 -> 72L;
                case 2 -> 86L;
                case 3 -> 42L;
            };
            long l4 = switch (n4) {
                case 0 -> 70L;
                case 1 -> 40L;
                case 2 -> 18L;
                default -> 0L;
            };
            this.cxJ = l2 + l3 + l4 + ThreadLocalRandom.current().nextLong(20L, 66L);
        }
        location2 = player.getLocation();
        f5 = vn.s(this.cxD - location2.getYaw());
        f4 = this.cxE - location2.getPitch();
        float f9 = switch (vo2.ordinal()) {
            default -> throw new MatchException(null, null);
            case 0 -> {
                switch (n4) {
                    case 0: {
                        yield 17.0f;
                    }
                    case 1: {
                        yield 22.0f;
                    }
                    case 2: {
                        yield 27.0f;
                    }
                }
                yield 32.0f;
            }
            case 1 -> {
                switch (n4) {
                    case 0: {
                        yield 14.0f;
                    }
                    case 1: {
                        yield 18.5f;
                    }
                    case 2: {
                        yield 23.0f;
                    }
                }
                yield 27.0f;
            }
            case 2 -> {
                switch (n4) {
                    case 0: {
                        yield 11.5f;
                    }
                    case 1: {
                        yield 15.0f;
                    }
                    case 2: {
                        yield 19.0f;
                    }
                }
                yield 23.0f;
            }
            case 3 -> {
                switch (n4) {
                    case 0: {
                        yield 32.0f;
                    }
                    case 1: {
                        yield 36.0f;
                    }
                    case 2: {
                        yield 40.0f;
                    }
                }
                yield 44.0f;
            }
        };
        boolean bl5 = bl2 = vo2 != vo.ESCAPE_TURN && l2 < this.dBZ;
        if (bl2) {
            f9 = Math.max(f9, switch (n4) {
                case 0 -> 32.0f;
                case 1 -> 36.0f;
                case 2 -> 40.0f;
                default -> 44.0f;
            });
        }
        float f10 = f9 * (bl2 ? 0.72f : 0.62f);
        float f11 = vn.clamp(f5 * (bl2 ? 0.58f : 0.47f), -f9, f9);
        float f12 = vn.clamp(f4 * (bl2 ? 0.54f : 0.43f), -f10, f10);
        switch (n4) {
            case 0: {
                float f13 = 0.55f;
                break;
            }
            case 1: {
                float f13 = 0.7f;
                break;
            }
            case 2: {
                float f13 = 0.86f;
                break;
            }
            default: {
                float f13 = f3 = 1.0f;
            }
        }
        float f14 = vo2 == vo.ESCAPE_TURN ? 0.82f * (0.85f + (float)n4 * 0.05f) : (f2 = (vo2 == vo.MELEE ? 0.58f : 0.46f) * f3);
        if (bl2) {
            f2 = Math.max(f2, 0.78f);
        }
        this.cxF += vn.clamp(f11 - this.cxF, -f9 * f2, f9 * f2);
        this.cxG += vn.clamp(f12 - this.cxG, -f10 * f2, f10 * f2);
        if (Math.abs(f5) < 1.2f) {
            this.cxF *= 0.48f;
        }
        if (Math.abs(f4) < 0.9f) {
            this.cxG *= 0.48f;
        }
        float f15 = location2.getYaw() + vn.clamp(this.cxF, -Math.abs(f5), Math.abs(f5));
        float f16 = vn.r(location2.getPitch() + vn.clamp(this.cxG, -Math.abs(f4), Math.abs(f4)));
        uk.applyPlayerRotation(player, f15, f16);
        this.cIp = f15;
        this.cIq = f16;
        this.cIr = true;
        float f17 = vn.s(f6 - f15);
        float f18 = f7 - f16;
        return Math.hypot(f17, f18);
    }

    double q(Player player, Location location) {
        if (player == null || location == null || location.getWorld() == null || !location.getWorld().equals((Object)player.getWorld())) {
            return 180.0;
        }
        Location location2 = player.getEyeLocation();
        double d2 = location.getX() - location2.getX();
        double d3 = location.getY() - location2.getY();
        double d4 = location.getZ() - location2.getZ();
        double d5 = Math.max(1.0E-4, Math.sqrt(d2 * d2 + d4 * d4));
        float f2 = (float)Math.toDegrees(Math.atan2(-d2, d4));
        float f3 = vn.r((float)(-Math.toDegrees(Math.atan2(d3, d5))));
        return Math.hypot(vn.s(f2 - player.getLocation().getYaw()), f3 - player.getLocation().getPitch());
    }

    boolean d(Player player, Location location, double d2) {
        if (player == null || location == null || location.getWorld() == null || !location.getWorld().equals((Object)player.getWorld()) || d2 < 0.0) {
            return false;
        }
        Location location2 = player.getEyeLocation();
        double d3 = location.getX() - location2.getX();
        double d4 = location.getY() - location2.getY();
        double d5 = location.getZ() - location2.getZ();
        double d6 = Math.max(1.0E-4, Math.sqrt(d3 * d3 + d5 * d5));
        float f2 = (float)Math.toDegrees(Math.atan2(-d3, d5));
        float f3 = vn.r((float)(-Math.toDegrees(Math.atan2(d4, d6))));
        Location location3 = player.getLocation();
        double d7 = Math.hypot(vn.s(f2 - location3.getYaw()), f3 - location3.getPitch());
        if (d7 > d2) {
            return false;
        }
        uk.applyPlayerRotation(player, f2, f3);
        this.cIp = f2;
        this.cIq = f3;
        this.cIr = true;
        this.cxD = f2;
        this.cxE = f3;
        this.cxH = 0.0f;
        this.cxI = 0.0f;
        this.cxF *= 0.18f;
        this.cxG *= 0.18f;
        this.initialized = true;
        return true;
    }

    private void i0(Player player) {
        if (!this.cIr) {
            return;
        }
        Location location = player.getLocation();
        if (Math.abs(vn.s(this.cIp - location.getYaw())) <= 0.01f && Math.abs(this.cIq - location.getPitch()) <= 0.01f) {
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

    private static float v(float f2) {
        ThreadLocalRandom threadLocalRandom = ThreadLocalRandom.current();
        double d2 = threadLocalRandom.nextDouble() + threadLocalRandom.nextDouble() + threadLocalRandom.nextDouble() + threadLocalRandom.nextDouble() - 2.0;
        return (float)(d2 * (double)f2 * 0.82);
    }

    private static float r(float f2) {
        return vn.clamp(f2, -89.5f, 89.5f);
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

