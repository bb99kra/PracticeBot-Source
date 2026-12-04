/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.block.Block
 *  org.bukkit.block.BlockFace
 *  org.bukkit.entity.Player
 *  org.bukkit.util.BoundingBox
 *  org.bukkit.util.Vector
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.nM;
import com.sheldera.practicebot.x.qj;
import com.sheldera.practicebot.x.qk;
import com.sheldera.practicebot.x.ql;
import com.sheldera.practicebot.x.qr;
import com.sheldera.practicebot.x.ub;
import com.sheldera.practicebot.x.ud;
import org.bukkit.Location;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.entity.Player;
import org.bukkit.util.BoundingBox;
import org.bukkit.util.Vector;

public final class qi {
    private static final double cHB = 0.095;
    private static final double cHC = 0.125;
    private static final double cHD = 0.2;
    private static final double cHE = (double)0.04f;
    private static final double cHF = 0.24;
    private static final double cHG = 0.42;
    private static final double cHH = 1.3;
    private static final ThreadLocal<ql> cHI = ThreadLocal.withInitial(ql::new);

    private qi() {
    }

    public static qj a(qk qk2, double d2) {
        return switch (qk2.ordinal()) {
            default -> throw new MatchException(null, null);
            case 0 -> {
                if (d2 < 1.7) {
                    yield new qj(-0.82, 0.62, false);
                }
                if (d2 < 2.2) {
                    yield new qj(-0.42, 0.88, false);
                }
                if (d2 < 2.7) {
                    yield new qj(0.04, 0.96, false);
                }
                yield new qj(1.0, 0.24, true);
            }
            case 1 -> {
                if (d2 > 2.75) {
                    yield new qj(0.82, 0.55, false);
                }
                if (d2 < 2.15) {
                    yield new qj(-0.72, 0.7, false);
                }
                yield new qj(0.12, 0.92, false);
            }
            case 2 -> new qj(-1.0, 0.45, false);
            case 3 -> new qj(0.0, 0.0, false);
        };
    }

    public static boolean g1(Player player) {
        boolean bl2;
        if (player == null) {
            return false;
        }
        boolean bl3 = player.isInWater();
        boolean bl4 = player.isUnderWater();
        BoundingBox boundingBox = player.getBoundingBox();
        ql ql2 = cHI.get();
        int n2 = player.getTicksLived();
        if (!ql2.a(player, player.getWorld(), n2, boundingBox, bl3, bl4)) {
            ql2.b(player, player.getWorld(), n2, boundingBox, bl3, bl4);
        } else if (ql2.cHP) {
            return ql2.cHQ;
        }
        ql2.cHQ = bl2 = bl3 || bl4 || qi.a(player, boundingBox);
        ql2.cHP = true;
        return bl2;
    }

    private static boolean a(Player player, BoundingBox boundingBox) {
        double[] dArray = qi.d(boundingBox.getMinX(), boundingBox.getMaxX());
        double[] dArray2 = qi.d(boundingBox.getMinZ(), boundingBox.getMaxZ());
        double d2 = boundingBox.getMinY() + 0.02;
        double d3 = Math.max(d2, boundingBox.getMaxY() - 0.02);
        for (double d4 : dArray) {
            for (double d5 : dArray2) {
                if (!qi.p(player.getWorld().getBlockAt(qi.floor(d4), qi.floor(d2), qi.floor(d5)))) continue;
                return true;
            }
        }
        for (double d6 = d2 + 0.48; d6 <= d3 + 1.0E-5; d6 += 0.48) {
            if (!qi.p(player.getWorld().getBlockAt(qi.floor(boundingBox.getCenterX()), qi.floor(Math.min(d6, d3)), qi.floor(boundingBox.getCenterZ())))) continue;
            return true;
        }
        return qi.p(player.getWorld().getBlockAt(qi.floor(boundingBox.getCenterX()), qi.floor(d3), qi.floor(boundingBox.getCenterZ())));
    }

    private static int floor(double d2) {
        return (int)Math.floor(d2);
    }

    public static boolean h0(Player player) {
        boolean bl2;
        if (player == null) {
            return false;
        }
        boolean bl3 = player.isInWater();
        boolean bl4 = player.isUnderWater();
        BoundingBox boundingBox = player.getBoundingBox();
        ql ql2 = cHI.get();
        int n2 = player.getTicksLived();
        if (!ql2.a(player, player.getWorld(), n2, boundingBox, bl3, bl4)) {
            ql2.b(player, player.getWorld(), n2, boundingBox, bl3, bl4);
        } else if (ql2.cHR) {
            return ql2.cHS;
        }
        boolean bl5 = bl2 = qi.g1(player) && qi.h1(player);
        if (bl2) {
            Location location = player.getLocation();
            bl2 = qi.p(location.clone().add(0.0, 0.12, 0.0).getBlock()) && qi.p(location.clone().add(0.0, 0.9, 0.0).getBlock()) && qi.p(location.clone().add(0.0, 1.55, 0.0).getBlock());
        }
        ql2.cHS = bl2;
        ql2.cHR = true;
        return bl2;
    }

    private static double[] d(double d2, double d3) {
        double d4 = Math.min(0.02, Math.max(0.0, (d3 - d2) * 0.1));
        return new double[]{d2 + d4, (d2 + d3) * 0.5, d3 - d4};
    }

    private static boolean h1(Player player) {
        return player.isUnderWater() || qi.p(player.getEyeLocation().getBlock());
    }

    private static boolean p(Block block) {
        return qr.p(block);
    }

    public static void a(ud ud2, Player player, Location location, nM nM2, qj qj2, int n2, double d2, boolean bl2, long l2) {
        boolean bl3;
        boolean bl4;
        ub ub2;
        if (ud2 == null || player == null || nM2 == null || qj2 == null) {
            return;
        }
        if (ud2.NX().isNavigating()) {
            ud2.NX().cancelNavigation();
        }
        if ((ub2 = ud2.ah(ub.class)) != null && ub2.getFollowing() != null) {
            ub2.follow(null);
        }
        Location location2 = player.getLocation();
        Location location3 = location == null ? location2 : location;
        nM2.ceY = bl4 = qi.g1(player);
        qi.m(player, nM2);
        boolean bl5 = qi.h1(player);
        boolean bl6 = location != null && qi.ag(location3);
        qj qj3 = bl6 ? qi.a(bl4, qj2) : qj2;
        Vector vector = location3.toVector().subtract(location2.toVector()).setY(0.0);
        if (vector.lengthSquared() < 1.0E-5) {
            vector = location2.getDirection().setY(0.0);
        }
        if (vector.lengthSquared() < 1.0E-5) {
            vector = new Vector(0.0, 0.0, 1.0);
        }
        vector.normalize();
        Vector vector2 = player.getEyeLocation().getDirection().setY(0.0);
        if (vector2.lengthSquared() < 1.0E-5) {
            vector2 = vector.clone();
        }
        vector2.normalize();
        if (qj3.GA() > 0.35 && vector2.dot(vector) < 0.45) {
            vector2 = vector.clone();
        }
        Vector vector3 = new Vector(-vector2.getZ(), 0.0, vector2.getX()).multiply(n2 < 0 ? -1.0 : 1.0);
        boolean bl7 = player.isSneaking();
        double d3 = Math.hypot(qj3.GA(), qj3.Gw());
        boolean bl8 = bl6 && qi.d(location2, vector);
        boolean bl9 = !bl8 && qi.a(bl4, bl5, bl7, bl2, qj3.GB(), qj3.GA(), d3);
        Vector vector4 = vector2.clone().multiply(qj3.GA()).add(vector3.multiply(qj3.Gw() * Math.max(0.0, d2)));
        if (vector4.lengthSquared() > 1.0) {
            vector4.normalize();
        }
        double d4 = (bl9 ? 0.125 : 0.095) * (bl2 ? 0.2 : 1.0);
        vector4.multiply(d4);
        Vector vector5 = player.getVelocity();
        boolean bl10 = qi.a(nM2, l2);
        if (!bl10) {
            vector5.setX(vector5.getX() * 0.58 + vector4.getX() * 0.42);
            vector5.setZ(vector5.getZ() * 0.58 + vector4.getZ() * 0.42);
            qi.c(vector5, d4);
        }
        if (bl7) {
            vector5.setY(Math.min(vector5.getY(), -0.08));
        }
        player.setSprinting(bl9);
        nM2.cfb = player.isSwimming();
        double d5 = location3.getY() - location2.getY();
        if (bl8 && !bl7 && !bl10) {
            Vector vector6 = vector.clone().multiply(0.24);
            vector5.setX(vector6.getX());
            vector5.setZ(vector6.getZ());
            vector5.setY(Math.max(vector5.getY(), 0.42));
        }
        boolean bl11 = bl3 = !bl10 && (bl8 || qi.a(bl4, bl5, bl6, d5));
        if (bl3 && !bl8) {
            vector5.setY(qi.af(vector5.getY()));
        }
        player.setJumping(bl3);
        player.setVelocity(vector5);
    }

    static boolean a(boolean bl2, boolean bl3, boolean bl4, boolean bl5, boolean bl6, double d2, double d3) {
        return bl2 && bl3 && bl6 && d2 > 0.05 && d3 > 0.35 && !bl4 && !bl5;
    }

    static boolean a(nM nM2, long l2) {
        return nM2 != null && (nM2.an(l2) || nM2.aq(l2));
    }

    static boolean a(boolean bl2, boolean bl3, boolean bl4, double d2) {
        return bl2 && d2 > 0.65 && (bl3 || bl4);
    }

    static qj a(boolean bl2, qj qj2) {
        return bl2 ? new qj(1.0, 0.0, true) : qj2;
    }

    static double af(double d2) {
        return d2 < (double)0.04f ? d2 + (double)0.04f : d2;
    }

    public static void m(Player player, nM nM2) {
        if (player == null || nM2 == null || !qi.g1(player)) {
            return;
        }
        nM2.ceY = true;
        player.setGravity(true);
        player.setFallDistance(0.0f);
        nM2.cfb = player.isSwimming();
    }

    public static void n(Player player, nM nM2) {
        if (player == null || nM2 == null || qi.g1(player)) {
            return;
        }
        nM2.cfb = false;
        nM2.ceZ = 0L;
        nM2.cfa = 0L;
    }

    private static boolean d(Location location, Vector vector) {
        Block block;
        Location location2 = location.clone().add(vector.clone().multiply(1.3));
        Block block2 = location2.getBlock();
        Block block3 = location2.clone().add(0.0, -0.35, 0.0).getBlock();
        Object object = block2.getType().isSolid() ? block2 : (block = block3.getType().isSolid() ? block3 : null);
        if (block == null) {
            return false;
        }
        Block block4 = block.getRelative(BlockFace.UP);
        Block block5 = block4.getRelative(BlockFace.UP);
        return block4.isPassable() && block5.isPassable();
    }

    private static boolean ag(Location location) {
        return !qi.p(location.getBlock()) && !qi.p(location.clone().add(0.0, 0.9, 0.0).getBlock());
    }

    private static void c(Vector vector, double d2) {
        double d3 = vector.getX() * vector.getX() + vector.getZ() * vector.getZ();
        if (d3 <= d2 * d2 || d3 < 1.0E-8) {
            return;
        }
        double d4 = d2 / Math.sqrt(d3);
        vector.setX(vector.getX() * d4);
        vector.setZ(vector.getZ() * d4);
    }
}

