/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.Location
 *  org.bukkit.Material
 *  org.bukkit.attribute.Attribute
 *  org.bukkit.attribute.AttributeInstance
 *  org.bukkit.block.Block
 *  org.bukkit.entity.EnderCrystal
 *  org.bukkit.entity.Player
 *  org.bukkit.util.Vector
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.PracticeBotPlugin;
import com.sheldera.practicebot.x.nM;
import com.sheldera.practicebot.x.qQ;
import com.sheldera.practicebot.x.qU;
import com.sheldera.practicebot.x.qi;
import com.sheldera.practicebot.x.rl;
import com.sheldera.practicebot.x.sR;
import com.sheldera.practicebot.x.sS;
import com.sheldera.practicebot.x.sc;
import com.sheldera.practicebot.x.sd;
import com.sheldera.practicebot.x.ub;
import com.sheldera.practicebot.x.ud;
import java.util.Random;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.attribute.Attribute;
import org.bukkit.attribute.AttributeInstance;
import org.bukkit.block.Block;
import org.bukkit.entity.EnderCrystal;
import org.bukkit.entity.Player;
import org.bukkit.util.Vector;

public final class rj {
    private static final int cNH = 2;
    private static final int cNI = 3;
    private static final double cNJ = 4.0;
    private static final double cNK = 8.0;
    private static final long cNL = 1400L;
    private static final double cNM = 5.0;
    private static final double cNN = 3.0;
    private static final double cNO = 4.0;
    private static final double cNP = 0.65;
    private static final double cNQ = 0.9;
    private static final double cNR = 2.25;
    private static final double cNS = 100.0;
    private static final long cNT = 100L;
    private static final long cNU = 180L;
    private static final long cNV = 400L;
    private static final double cNW = 2.25;
    private static final int cNX = 10;
    private static final double cNY = 0.215;
    private static final double cNZ = 0.91;
    private static final double cOa = 0.08;
    private final rl cOb;
    private final PracticeBotPlugin cOc;
    private final Random cOd;

    private static boolean h(sR sR2) {
        if (sR2 == null || sR2.dcR == null) {
            return false;
        }
        return switch (sR2.dcR) {
            default -> throw new MatchException(null, null);
            case sS.NATIVE_PATH, sS.MANUAL_CHASE, sS.STEP, sS.BYPASS, sS.OVERHEAD, sS.RETREAT, sS.SWIM -> true;
            case sS.IDLE, sS.COMBAT_POSITIONING -> false;
        };
    }

    public rj(rl rl2) {
        this.cOb = rl2;
        this.cOc = rl2.Ia();
        this.cOd = rl2.Ib();
    }

    public Location p1(Player player) {
        return this.cOb.p1(player);
    }

    private void i(ud ud2, Player player) {
        ub ub2;
        if (ud2 != null) {
            ud2.NX().cancelNavigation();
            ub2 = ud2.ah(ub.class);
            if (ub2 != null && ub2.getFollowing() != null) {
                ub2.follow(null);
            }
            ud2.NZ();
        }
        if (player != null) {
            player.setSprinting(false);
            ub2 = player.getVelocity();
            ub2.setX(ub2.getX() * 0.35);
            ub2.setZ(ub2.getZ() * 0.35);
            player.setVelocity((Vector)ub2);
        }
    }

    private boolean a(ud ud2, Player player, Player player2, sR sR2, long l2, qQ qQ2) {
        boolean bl2;
        boolean bl3 = bl2 = this.cOd.nextInt(100) < 60;
        if (bl2) {
            if (this.cOb.b(ud2, player, player2, sR2, l2, qQ2)) {
                return true;
            }
            return this.cOb.c(ud2, player, player2, sR2, l2, qQ2);
        }
        if (this.cOb.c(ud2, player, player2, sR2, l2, qQ2)) {
            return true;
        }
        return this.cOb.b(ud2, player, player2, sR2, l2, qQ2);
    }

    private long i(sR sR2) {
        if (sR2 == null) {
            return 0L;
        }
        long l2 = Math.max(sR2.cZu, sR2.cZv);
        l2 = Math.max(l2, sR2.cZy);
        l2 = Math.max(l2, sR2.dbK);
        l2 = Math.max(l2, sR2.cZB);
        l2 = Math.max(l2, sR2.dbW);
        l2 = Math.max(l2, sR2.ddx);
        l2 = Math.max(l2, sR2.dbc);
        return l2;
    }

    private boolean h(sR sR2, long l2) {
        return sR2 != null && (sR2.daB || sR2.daJ || sR2.dbC || sR2.dbS || sR2.dbT || sR2.dbs || sR2.daC || sR2.daG || sR2.dao || sR2.ddJ || this.cOb.r(sR2, l2));
    }

    private boolean i(sR sR2, long l2) {
        return sR2 != null && (this.h(sR2, l2) || sR2.dbB != null || sR2.dbg > l2 || sR2.daK > l2 || sR2.ddP > l2 || sR2.ddQ > l2 || this.cOb.q(sR2, l2));
    }

    private void a(Location location, Vector vector, sR sR2, long l2, boolean bl2) {
        if (bl2) {
            double d2;
            sR2.cZY = location.getY();
            sR2.ced = l2;
            sR2.ceb = 0;
            ++sR2.cZZ;
            sR2.ddH = 0;
            sR2.ddA = 0L;
            if (sR2.cew && sR2.cZZ >= 3 && (d2 = Math.sqrt(vector.getX() * vector.getX() + vector.getZ() * vector.getZ())) < 0.15 && Math.abs(vector.getY()) < 0.08) {
                sR2.cew = false;
                sR2.daa = 0L;
                sR2.dae = true;
                sR2.dad = l2;
            }
            return;
        }
        ++sR2.ceb;
        sR2.cZZ = 0;
        double d3 = vector.length();
        sR2.ddH = d3 < 0.03 ? ++sR2.ddH : 0;
    }

    private boolean t1(Player player) {
        int n2 = this.cOb.Cu();
        int n3 = n2 >= 150 ? 5 : (n2 >= 100 ? 4 : 3);
        return Math.floorMod(Bukkit.getCurrentTick() + player.getEntityId(), n3) == 0;
    }

    private boolean a(Player player, Player player2, qQ qQ2, Vector vector, Location location) {
        if (!this.cOb.g(qQ2) || !this.cOb.k(player, Material.MACE)) {
            return false;
        }
        if (vector.getY() >= -0.08) {
            return false;
        }
        Location location2 = player2.getLocation();
        double d2 = location.getX() - location2.getX();
        double d3 = location.getY() - location2.getY();
        double d4 = location.getZ() - location2.getZ();
        double d5 = 5.5;
        double d6 = 6.5;
        double d7 = d2 * d2 + d4 * d4;
        return d7 < d5 * d5 && d7 + d3 * d3 < d6 * d6;
    }

    private boolean a(Player player, Player player2, qQ qQ2, sR sR2, Vector vector, Location location, boolean bl2, boolean bl3, long l2) {
        if (bl2 || bl3 || !this.cOb.IG()) {
            return false;
        }
        if (sR2.cew || sR2.dae || sR2.ddC || sR2.daf <= 10) {
            return false;
        }
        if (sR2.ceb <= 1 || sR2.del || this.i(sR2, l2)) {
            return false;
        }
        if (this.t1(player)) {
            return false;
        }
        return !this.a(player, player2, qQ2, vector, location);
    }

    private void a(ud ud2, Player player, Player player2, sR sR2, Vector vector, long l2) {
        this.cOb.a(ud2, player, this.p1(player2), sR2, true);
        sR2.dab = vector.clone();
        sR2.ddB = vector.length();
    }

    private void j(Player player, Player player2, sR sR2, long l2) {
        if (player == null || player2 == null || sR2 == null || sR2.del || this.i(sR2, l2)) {
            return;
        }
        this.c(player, player2, sR2);
    }

    private void c(Player player, Player player2, sR sR2) {
        int n2 = Bukkit.getCurrentTick();
        if (sR2.ddI == n2) {
            return;
        }
        sR2.ddI = n2;
        Vector vector = player2.getLocation().toVector().subtract(player.getLocation().toVector()).setY(0.0);
        if (vector.lengthSquared() < 0.01) {
            return;
        }
        vector.normalize();
        Vector vector2 = player.getVelocity();
        double d2 = Math.sqrt(vector2.getX() * vector2.getX() + vector2.getZ() * vector2.getZ());
        Vector vector3 = vector.multiply(0.215);
        vector2.setX(vector2.getX() * 0.91 + vector3.getX() * 0.08);
        vector2.setZ(vector2.getZ() * 0.91 + vector3.getZ() * 0.08);
        double d3 = Math.sqrt(vector2.getX() * vector2.getX() + vector2.getZ() * vector2.getZ());
        double d4 = Math.max(0.215, d2 * 0.91 + 0.02);
        if (d3 > d4 && d3 > 1.0E-6) {
            double d5 = d4 / d3;
            vector2.setX(vector2.getX() * d5);
            vector2.setZ(vector2.getZ() * d5);
        }
        player.setVelocity(vector2);
    }

    private void a(ud ud2, Player player, Player player2, qQ qQ2, sR sR2) {
        if (player == null || sR2 == null || !nM.al(player2) || !player.getWorld().equals((Object)player2.getWorld()) || this.cOb.z0(player) || this.cOb.d(player, false)) {
            return;
        }
        if (!(sR2.cew || sR2.dae || sR2.ddC || sR2.daf <= 10)) {
            return;
        }
        this.cOb.a(ud2, player, player2, qQ2);
        if (!(sR2.del || sR2.ddJ || sR2.daC || sR2.daG)) {
            this.c(player, player2, sR2);
        }
    }

    private boolean a(ud ud2, Player player, Player player2, qQ qQ2, sR sR2, Vector vector, long l2) {
        boolean bl2;
        if (ud2 == null || player == null || player2 == null || qQ2 == null || sR2 == null) {
            return false;
        }
        if (vector.getY() >= -0.1 || sR2.del || sR2.daC || sR2.daG || sR2.dbs) {
            return false;
        }
        if (sR2.cew && sR2.ceb <= 3) {
            return false;
        }
        double d2 = this.cOb.v1(player);
        if (sR2.ceb < 3 || d2 < 2.25) {
            return false;
        }
        if (l2 < sR2.ddA || l2 - sR2.ddz < 180L || !this.cOb.a(sR2, qQ2, l2) || !this.cOb.k(player, Material.ENDER_PEARL) || this.cOb.c(sR2, qQ2, l2) || this.cOb.l(sR2, l2)) {
            return false;
        }
        double d3 = player.getLocation().distance(player2.getLocation());
        boolean bl3 = this.cOb.g(player, sR2);
        AttributeInstance attributeInstance = player.getAttribute(Attribute.MAX_HEALTH);
        double d4 = attributeInstance == null ? 20.0 : attributeInstance.getValue();
        boolean bl4 = d4 > 0.0 && player.getHealth() / d4 < this.cOb.m(qQ2);
        boolean bl5 = d2 >= 4.5;
        boolean bl6 = bl2 = d3 >= this.cOb.n(qQ2) || sR2.dai > 1400L;
        if (!(bl3 || bl5 || bl2)) {
            return false;
        }
        if (!bl3 && this.a(qQ2, sR2, l2, "FALLING_RECOVERY")) {
            return false;
        }
        sR2.ddz = l2;
        if ((bl4 && bl3 || bl5) && this.cOb.d(ud2, player, player2, qQ2, sR2, l2)) {
            sR2.ddA = 0L;
            return true;
        }
        if (bl2 && this.cOb.c(ud2, player, player2, qQ2, sR2, l2)) {
            sR2.ddA = 0L;
            return true;
        }
        sR2.ddA = l2 + 400L;
        return false;
    }

    private boolean a(qQ qQ2, sR sR2, long l2, String string) {
        if (qQ2 == null || sR2 == null || string == null) {
            return false;
        }
        int n2 = qQ2.HU();
        if (n2 <= 0) {
            sR2.dbo = 0L;
            sR2.dbp = 0L;
            sR2.dbq = 0L;
            sR2.dbr = "";
            return false;
        }
        if (string.equals(sR2.dbr) && l2 < sR2.dbo) {
            return true;
        }
        if (string.equals(sR2.dbr) && l2 < sR2.dbp) {
            return false;
        }
        if (l2 < sR2.dbq) {
            return false;
        }
        sR2.dbq = l2 + 180L;
        if (this.cOd.nextInt(100) >= n2) {
            return false;
        }
        long l3 = Math.max(90L, qQ2.c(this.cOd));
        if (l3 <= 0L) {
            l3 = 120L + (long)this.cOd.nextInt(121);
        }
        sR2.dbr = string;
        sR2.dbo = l2 + l3;
        sR2.dbp = sR2.dbo + 420L;
        return true;
    }

    private boolean a(ud ud2, Player player, Player player2, qQ qQ2, sR sR2, long l2, double d2) {
        if (sR2 == null || d2 > 3.45) {
            return false;
        }
        if (this.h(sR2, l2)) {
            return false;
        }
        if (l2 - sR2.dch < 950L) {
            return false;
        }
        long l3 = this.i(sR2);
        if (l3 > 0L && l2 - l3 < 1000L) {
            return false;
        }
        sR2.dch = l2;
        this.cOb.o(sR2);
        this.cOb.n(sR2);
        sR2.daB = false;
        if (this.cOb.k(qQ2) && this.cOb.a(ud2, player, player2, qQ2, sR2, l2)) {
            return true;
        }
        return this.cOb.i(ud2, player, player2, qQ2, sR2, l2);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void a(ud ud2, Player player, Player player2, nM nM2, qQ qQ2, sR sR2, long l2) {
        try {
            this.cOb.o(sR2);
            this.cOb.n(sR2);
            this.cOb.r(sR2);
            this.cOb.m(sR2);
            this.cOb.j(sR2);
            this.cOb.p(sR2);
            sR2.daB = false;
            sR2.daC = false;
            sR2.dbs = false;
            sR2.daG = false;
            sR2.daJ = false;
            sR2.daH = false;
            if (sR2.dao && player.getHealth() >= 10.0) {
                this.cOb.m(player, sR2);
            }
            if (!sR2.dao && player.getHealth() < 10.0 && this.cOb.h(qQ2)) {
                this.cOb.g(player, sR2, l2);
            }
            if (!sR2.dao && !this.cOb.a(player, Material.NETHERITE_SWORD)) {
                this.cOb.a(player, Material.DIAMOND_SWORD);
            }
            if (sR2.dao) {
                double d2 = player.getLocation().distance(player2.getLocation());
                if (player.getHealth() >= 10.0 && this.cOb.b(player, player2, sR2, l2, d2)) {
                    this.cOb.m(player, sR2);
                } else if (this.cOb.h(player, sR2, l2)) {
                    return;
                }
            }
            if (this.cOb.b(ud2, player, player2, qQ2, sR2, l2)) {
                return;
            }
            if (this.cOb.k(qQ2) && this.cOb.a(ud2, player, player2, qQ2, sR2, l2)) {
                return;
            }
            this.cOb.i(ud2, player, player2, qQ2, sR2, l2);
        }
        finally {
            this.cOb.u(ud2, player, player2, qQ2, sR2, l2);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void b(ud ud2, Player player, Player player2, nM nM2) {
        if (!nM2.wP()) {
            return;
        }
        if (player == null || player.isDead()) {
            return;
        }
        sR sR2 = this.cOb.Ii().b(player.getUniqueId(), uUID -> new sR());
        long l2 = System.currentTimeMillis();
        qU qU2 = this.cOc.Bw();
        if (qU2 != null && qU2.cy(ud2.mY())) {
            ud2.NX().cancelNavigation();
            return;
        }
        if (!nM.al(player2)) {
            player2 = this.t(player, nM2);
        }
        if (player2 == null) {
            return;
        }
        if (!this.cOb.F(player2)) {
            return;
        }
        if (!player.getWorld().equals((Object)player2.getWorld())) {
            return;
        }
        qQ qQ2 = nM2.wQ();
        this.cOb.x(player, player2);
        try {
            boolean bl2;
            boolean bl3;
            boolean bl4;
            boolean bl5;
            boolean bl6;
            sR2.daJ = false;
            sR2.daH = false;
            sR2.dbJ = false;
            sR2.dbT = false;
            if (sR2.dbS && l2 - sR2.dbK > 1500L) {
                this.cOb.e(player, sR2);
            }
            this.cOb.u(player, player2, qQ2, sR2, l2);
            this.cOb.a(player, player2, sR2, l2);
            if (this.cOb.q(sR2, l2) && !sR2.dbC && !this.cOb.g(player, player2, qQ2, sR2, l2) && l2 - sR2.ddx > 180L) {
                this.cOb.n(sR2);
                sR2.daB = false;
            }
            if (sR2.ddJ && (sR2.ddK <= 0L || l2 - sR2.ddK > 100L)) {
                this.cOb.j(sR2);
            }
            if (sR2.ddJ) {
                ud2.NX().cancelNavigation();
                player.setSprinting(false);
                return;
            }
            boolean bl7 = qi.g1(player);
            nM2.cfc = qi.h0(player);
            if (bl7) {
                this.a(ud2, player, player2, nM2, qQ2, sR2, l2);
                return;
            }
            if (sR2.dao) {
                double d2 = player.getLocation().distance(player2.getLocation());
                if (this.cOb.b(player, player2, sR2, l2, d2)) {
                    this.cOb.m(player, sR2);
                } else {
                    this.i(ud2, player);
                    if (this.cOb.h(player, sR2, l2)) {
                        return;
                    }
                }
            }
            this.cOb.d(player, sR2, l2);
            this.cOb.c(player, sR2, l2);
            this.cOb.i(player, sR2, l2);
            player.setGravity(true);
            Vector vector = player.getVelocity();
            Location location = player.getLocation();
            if (sR2.dag == null) {
                sR2.dag = location.clone();
                sR2.dah = l2;
            }
            boolean bl8 = this.cOb.z0(player);
            boolean bl9 = this.cOb.d(player, bl8);
            this.a(location, vector, sR2, l2, bl9);
            this.cOb.k(player, sR2);
            this.cOb.a(player, sR2, vector, l2, bl9);
            if (!bl9 && !bl8 && this.a(ud2, player, player2, qQ2, sR2, vector, l2)) {
                sR2.dab = vector.clone();
                sR2.ddB = vector.length();
                return;
            }
            if (this.a(player, player2, qQ2, sR2, vector, location, bl9, bl8, l2)) {
                this.a(ud2, player, player2, sR2, vector, l2);
                return;
            }
            if (this.cOb.a(ud2, player, player2, qQ2, sR2, nM2, l2)) {
                return;
            }
            if (this.cOb.b(ud2, player, player2, qQ2, sR2, l2)) {
                return;
            }
            if (this.cOb.k(qQ2) && (this.cOb.Iy().q1(player) || this.cOb.Iy().r0(player)) && this.cOb.a(ud2, player, player2, qQ2, sR2, l2)) {
                return;
            }
            sc sc2 = this.cOb.k(player, player2, qQ2, sR2, l2);
            boolean bl10 = bl6 = sc2.KB() == sd.NONE && "HIGH_LOAD_THROTTLED".equals(sc2.hk());
            if (sc2.Kv()) {
                player.setGravity(true);
                this.cOb.p(sR2);
                if (sc2.Kw()) {
                    boolean bl11 = this.cOb.t(ud2, player, player2, qQ2, sR2, l2);
                    if (!bl11 && this.cOb.o(ud2, player, player2, qQ2, sR2, l2)) {
                        return;
                    }
                    if (!bl11) {
                        this.cOb.a(ud2, player, player2, sR2, l2);
                    }
                } else {
                    boolean bl12;
                    boolean bl13 = bl12 = sc2.KB() == sd.BREAK_SAFE ? this.cOb.l(ud2, player, player2, qQ2, sR2, l2) : this.cOb.j(ud2, player, player2, qQ2, sR2, l2);
                    if (!bl12) {
                        if (this.cOb.o(ud2, player, player2, qQ2, sR2, l2)) {
                            return;
                        }
                        Location location2 = sc2.Kz();
                        if (location2 != null && (sR2.daJ || sR2.dbC)) {
                            this.cOb.d(ud2, player, location2, sR2);
                        }
                        this.cOb.v0(player);
                        this.cOb.a(ud2, player, player2, sR2, l2);
                    }
                }
                return;
            }
            if (!bl9 && !bl8) {
                Block block;
                double d3;
                Location location3;
                double d4;
                if (sR2.cew) {
                    this.cOb.a(ud2, player, player2, qQ2);
                }
                if (sR2.del && this.cOb.e(player, sR2, l2)) {
                    if (!this.cOb.m(player, player2, qQ2, sR2, l2)) {
                        this.cOb.a(ud2, player, this.p1(player2), sR2, true);
                    }
                    sR2.dab = player.getVelocity().clone();
                    sR2.ddB = sR2.dab.length();
                    return;
                }
                double d5 = vector.getY();
                if (d5 < -0.08 && this.cOb.g(qQ2) && this.cOb.k(player, Material.MACE)) {
                    Location location4 = player2.getLocation();
                    double d6 = location.getX() - location4.getX();
                    double d7 = location.getY() - location4.getY();
                    double d8 = location.getZ() - location4.getZ();
                    double d9 = 5.5;
                    double d10 = 6.5;
                    double d11 = d6 * d6 + d8 * d8;
                    double d12 = d11 + d7 * d7;
                    if (d11 < d9 * d9 && d12 < d10 * d10 && this.cOb.v1(player) >= 2.0 && !this.cOb.q(player, player2, qQ2, sR2, l2)) {
                        this.cOb.g(ud2, player, player2, qQ2, sR2, l2);
                    }
                }
                if (!(sR2.daC || sR2.daG || this.cOb.m(player, player2, qQ2, sR2, l2))) {
                    this.cOb.a(ud2, player, this.p1(player2), sR2, true);
                }
                if (sR2.daC) {
                    this.cOb.h(ud2, player, player2, qQ2, sR2, l2);
                }
                this.j(player, player2, sR2, l2);
                if (sR2.ceb > 20 && sR2.ddH > 10 && sR2.dag != null && (d4 = sR2.dag.distance(location)) < 0.01) {
                    location3 = player.getVelocity();
                    location3.setY(-0.15);
                    player.setVelocity((Vector)location3);
                    sR2.ddH = 0;
                }
                if (sR2.ceb > 10 && (d3 = vector.length()) < 0.03 && (block = this.cOb.ak(location3 = location.clone().add(0.0, -0.5, 0.0))).getType().isSolid()) {
                    sR2.ceb = 0;
                    sR2.ddH = 0;
                    sR2.cZZ = 1;
                    if (sR2.cew) {
                        sR2.cew = false;
                        sR2.dae = false;
                        sR2.ddC = false;
                    }
                }
                sR2.dab = vector.clone();
                sR2.ddB = vector.length();
                return;
            }
            if (bl8) {
                if (sR2.dao && player.getHealth() >= 10.0) {
                    this.cOb.m(player, sR2);
                }
                if (!sR2.dao && player.getHealth() < 10.0 && this.cOb.h(qQ2)) {
                    this.cOb.g(player, sR2, l2);
                }
                if (sR2.dao && this.cOb.h(player, sR2, l2)) {
                    this.cOb.u(ud2, player, player2, qQ2, sR2, l2);
                    return;
                }
                if (!this.cOb.n(sR2, l2)) {
                    EnderCrystal enderCrystal = this.cOb.y0(player);
                    if (enderCrystal != null) {
                        this.cOb.a(ud2, player, player2, enderCrystal, qQ2, sR2, l2);
                    }
                    this.cOb.l(ud2, player, player2, qQ2, sR2, l2);
                }
                this.cOb.u(ud2, player, player2, qQ2, sR2, l2);
                return;
            }
            if (this.cOb.p(ud2, player, player2, qQ2, sR2, l2)) {
                return;
            }
            double d13 = sR2.dag.distance(location);
            if (l2 - sR2.dah > 500L) {
                sR2.dai = rj.h(sR2) && d13 < 0.5 ? (sR2.dai += l2 - sR2.dah) : 0L;
                sR2.dag = location.clone();
                sR2.dah = l2;
            }
            Location location5 = player2.getLocation();
            double d14 = location.distance(location5);
            double d15 = player.getAttribute(Attribute.MAX_HEALTH).getValue();
            double d16 = player.getHealth();
            double d17 = d16 / d15;
            boolean bl14 = d17 < this.cOb.m(qQ2);
            boolean bl15 = this.cOb.y1(player2);
            if (sR2.dbs && this.cOb.f(ud2, player, player2, qQ2, sR2, l2)) {
                return;
            }
            if (sR2.daC) {
                this.cOb.h(ud2, player, player2, qQ2, sR2, l2);
                if (sR2.daC || sR2.daE != null || sR2.daF > 0 || sR2.daG) {
                    return;
                }
            }
            if (sR2.dao) {
                if (this.cOb.b(player, player2, sR2, l2, d14)) {
                    this.cOb.m(player, sR2);
                } else {
                    this.i(ud2, player);
                    if (this.cOb.h(player, sR2, l2)) {
                        return;
                    }
                }
            }
            if (this.cOb.r(sR2, l2)) {
                boolean bl16 = this.cOb.o(player, player2, qQ2, sR2, l2) || this.cOb.m(player, player2, qQ2, sR2, l2);
                boolean bl17 = bl5 = this.cOb.k(qQ2) && (sR2.dbS || sR2.dbT || sR2.dci > l2 || sR2.dbK > 0L && l2 - sR2.dbK <= 900L);
                if (bl16 || bl5) {
                    this.cOb.p(sR2);
                    this.cOb.v0(player);
                } else {
                    if (!this.cOb.b(player, player2, sR2)) {
                        this.cOb.a(ud2, player, player2, sR2, 0.0);
                    }
                    sR2.dab = vector.clone();
                    sR2.ddB = vector.length();
                    return;
                }
            }
            if (this.cOb.g(qQ2) && this.cOb.e(ud2, player, player2, qQ2, sR2, l2)) {
                return;
            }
            if (!bl14) {
                if (sR2.day) {
                    sR2.day = false;
                    sR2.daz = false;
                    sR2.daA = false;
                }
                if (sR2.dav > 0 || sR2.daw > 0) {
                    sR2.dav = 0;
                    sR2.daw = 0;
                }
            }
            if (sR2.dbS) {
                if (sR2.dai > 900L || l2 - sR2.dbK > 1500L) {
                    this.cOb.e(player, sR2);
                } else {
                    Location location6 = sR2.dbN != null ? sR2.dbN : this.p1(player2);
                    this.cOb.b(ud2, player, location6, sR2);
                    return;
                }
            }
            if (!this.cOb.n(sR2, l2) && !this.cOb.r(sR2, l2)) {
                if (!sR2.dbC && this.cOb.a(ud2, player, qQ2, sR2, l2)) {
                    return;
                }
                EnderCrystal enderCrystal = this.cOb.y0(player);
                if (enderCrystal != null) {
                    this.cOb.a(ud2, player, player2, enderCrystal, qQ2, sR2, l2);
                }
                if (this.cOb.q(sR2, l2)) {
                    Block block = this.cOb.ak(sR2.ddw);
                    if (block.getType() == Material.OBSIDIAN && this.cOb.a(block, player2, sR2, l2)) {
                        if (this.cOb.a(ud2, player, player2, block, qQ2, sR2, l2)) {
                            this.cOb.n(sR2);
                            return;
                        }
                    } else {
                        this.cOb.n(sR2);
                    }
                }
                if (l2 < sR2.dbH && sR2.dbI != null && !sR2.daH) {
                    Block block = this.cOb.ak(sR2.dbI);
                    if (block.getType() == Material.OBSIDIAN && this.cOb.a(block, player2, sR2, l2)) {
                        if (this.cOb.a(ud2, player, player2, block, qQ2, sR2, l2)) {
                            return;
                        }
                    } else {
                        sR2.dbH = 0L;
                        sR2.dbI = null;
                    }
                }
                if (this.cOb.m(ud2, player, player2, qQ2, sR2, l2)) {
                    return;
                }
                if (this.cOb.a(ud2, player, player2, qQ2, sR2, l2)) {
                    return;
                }
                if (this.cOb.j(player, player2, qQ2, sR2, l2) && this.cOb.l(ud2, player, player2, qQ2, sR2, l2)) {
                    return;
                }
                if (!bl6 && !this.cOb.a(player, player2, sR2, qQ2, l2) && this.cOb.j(ud2, player, player2, qQ2, sR2, l2)) {
                    return;
                }
                if (this.cOb.l(ud2, player, player2, qQ2, sR2, l2)) {
                    return;
                }
            }
            if (!(!bl14 || !this.cOb.h(qQ2) || sR2.daA || this.h(sR2, l2) || sR2.daJ || sR2.dbT || this.cOb.m(player, player2, qQ2, sR2, l2) || !(d14 <= 6.5) && !this.cOb.g(player, sR2))) {
                if (!sR2.day) {
                    sR2.day = true;
                    boolean bl18 = sR2.daz = this.cOd.nextInt(100) < this.cOb.o(qQ2);
                }
                if (sR2.daz && this.cOb.a(sR2, qQ2, l2) && this.cOb.k(player, Material.ENDER_PEARL)) {
                    long l3 = sR2.cZL;
                    if (this.cOb.d(ud2, player, player2, qQ2, sR2, l2)) {
                        if (sR2.cZL > l3) {
                            sR2.daA = true;
                        }
                        return;
                    }
                    sR2.daA = true;
                }
            }
            if (!(!bl14 || !this.cOb.h(qQ2) || !(d14 > 4.0) || sR2.dao || sR2.dbw || sR2.daJ || sR2.daB || sR2.dbC || sR2.dbS || sR2.dbT || this.cOb.m(player, player2, qQ2, sR2, l2) || sR2.dav >= Math.max(1, sR2.daw <= 0 ? 2 : sR2.daw) || !this.cOb.g(player, sR2, l2))) {
                this.i(ud2, player);
                return;
            }
            if (this.cOb.t(ud2, player, player2, qQ2, sR2, l2)) {
                return;
            }
            boolean bl19 = this.cOb.k(qQ2) && (this.cOb.Iy().q1(player) || this.cOb.Iy().r0(player));
            boolean bl20 = bl5 = !bl19 && this.cOb.ab(player, player2) && !this.cOb.q(sR2, l2) && !this.cOb.n(sR2, l2) && this.cOb.d(sR2, qQ2, l2) && this.cOb.k(player, Material.OBSIDIAN) && this.cOb.k(player, Material.END_CRYSTAL);
            if (bl5 && this.cOb.k(ud2, player, player2, qQ2, sR2, l2)) {
                return;
            }
            if (this.cOb.q(sR2, l2) && !this.cOb.g(player, player2, qQ2, sR2, l2)) {
                this.cOb.n(sR2);
                sR2.daB = false;
            }
            if (this.cOb.k(qQ2) && sR2.dcf >= 3 && !sR2.dbS && !sR2.dbT) {
                sR2.dci = l2 + 2200L;
                this.cOb.q(sR2);
                this.cOb.o(sR2);
                this.cOb.n(sR2);
                sR2.daB = false;
                sR2.dbC = false;
                if (this.cOb.a(ud2, player, player2, qQ2, sR2, l2)) {
                    return;
                }
            }
            if (this.cOb.k(qQ2) && !sR2.dbS && !sR2.dbT && !this.cOb.g(player, player2, qQ2, sR2, l2) && this.cOb.a(ud2, player, player2, qQ2, sR2, l2)) {
                return;
            }
            if (this.a(ud2, player, player2, qQ2, sR2, l2, d14)) {
                return;
            }
            if (!this.cOb.n(sR2, l2) && !this.cOb.r(sR2, l2) && !bl6 && this.cOb.d(sR2, qQ2, l2) && this.cOb.k(player, Material.OBSIDIAN) && this.cOb.k(player, Material.END_CRYSTAL) && this.cOb.k(ud2, player, player2, qQ2, sR2, l2)) {
                return;
            }
            if (this.cOb.o(ud2, player, player2, qQ2, sR2, l2)) {
                return;
            }
            if (bl9) {
                player.setSprinting(true);
            }
            boolean bl21 = sR2.dai > 1400L && d14 > 4.0;
            boolean bl22 = !bl14 && player2.isOnGround() && this.cOb.a(player, player2, sR2, d14);
            boolean bl23 = !bl14 && !player2.isOnGround() && this.cOb.v1(player2) > 1.5 && this.cOb.g(qQ2);
            boolean bl24 = bl4 = !bl14 && player2.isOnGround() && d14 >= this.cOb.n(qQ2) && !this.a(qQ2, sR2, l2, "GROUND_CHASE");
            if (bl9 && this.cOb.a(sR2, qQ2, l2) && this.cOb.k(player, Material.ENDER_PEARL) && !this.cOb.c(sR2, qQ2, l2) && !this.cOb.l(sR2, l2) && (bl21 || bl22 || bl23 || bl4) && this.cOb.c(ud2, player, player2, qQ2, sR2, l2)) {
                if (sR2.cZL > 0L) {
                    sR2.dai = 0L;
                }
                return;
            }
            if (!bl9) {
                sR2.dab = vector.clone();
                sR2.ddB = vector.length();
                return;
            }
            if (d14 > 4.0) {
                boolean bl25;
                boolean bl26;
                this.cOb.s(ud2, player, player2, qQ2, sR2, l2);
                boolean bl27 = this.cOb.A(player2);
                boolean bl28 = this.cOb.q(player, player2, qQ2, sR2, l2);
                boolean bl29 = bl26 = bl28 && !sR2.daJ && !sR2.dbC && !sR2.dbT && !sR2.dbS && d14 <= 3.5;
                if (d14 <= 3.5 && (!bl28 || bl26)) {
                    bl25 = this.a(ud2, player, player2, sR2, l2, qQ2);
                    if (!bl25) {
                        bl25 = this.cOb.i(ud2, player, player2, qQ2, sR2, l2);
                    }
                    if (bl25) {
                        sR2.dab = vector.clone();
                        sR2.ddB = vector.length();
                        return;
                    }
                }
                if (!(this.cOb.n(sR2, l2) || this.cOb.q(sR2, l2) || this.cOb.r(sR2, l2))) {
                    boolean bl30;
                    bl25 = this.cOb.ab(player, player2);
                    boolean bl31 = bl30 = bl25 || !bl6 && l2 - sR2.cZy >= (long)(250 + this.cOd.nextInt(40));
                    if (bl30 && this.cOb.d(sR2, qQ2, l2) && !this.cOb.q(ud2, player, player2, qQ2, sR2, l2) && !this.cOb.r(ud2, player, player2, qQ2, sR2, l2)) {
                        this.cOb.k(ud2, player, player2, qQ2, sR2, l2);
                    }
                }
                return;
            }
            this.cOb.an(ud2);
            if (this.cOb.g(qQ2) && this.cOb.d(player, sR2, qQ2, l2) && d14 <= 4.2 && !this.cOb.c(sR2, qQ2, l2) && !sR2.daB && !sR2.dbs && this.cOb.k(player, Material.MACE) && this.cOb.o(player.getEyeLocation(), player2.getEyeLocation()) && l2 - sR2.dbv > 2000L && !sR2.dbw && !this.cOb.q(player, player2, qQ2, sR2, l2)) {
                this.cOb.p(sR2);
                sR2.dbs = true;
                sR2.dbt = l2 + 450L;
                sR2.dbu = 0;
            }
            boolean bl32 = this.cOb.A(player2);
            boolean bl33 = this.cOb.q(player, player2, qQ2, sR2, l2);
            boolean bl34 = bl3 = bl33 && !sR2.daJ && !sR2.dbC && !sR2.dbT && !sR2.dbS && d14 <= 3.35;
            if (!sR2.dbs && (!bl33 || bl3) && d14 <= 3.0 && this.cOb.o(player.getEyeLocation(), player2.getEyeLocation())) {
                bl2 = this.a(ud2, player, player2, sR2, l2, qQ2);
                if (!bl2) {
                    bl2 = this.cOb.i(ud2, player, player2, qQ2, sR2, l2);
                }
                if (bl2) {
                    sR2.dab = vector.clone();
                    sR2.ddB = vector.length();
                    return;
                }
            }
            if (!(this.cOb.n(sR2, l2) || this.cOb.q(sR2, l2) || this.cOb.r(sR2, l2))) {
                boolean bl35;
                bl2 = this.cOb.ab(player, player2);
                boolean bl36 = bl35 = bl2 || !bl6 && l2 - sR2.cZy >= (long)(300 + this.cOd.nextInt(60));
                if (bl35 && this.cOb.d(sR2, qQ2, l2) && !this.cOb.q(ud2, player, player2, qQ2, sR2, l2) && !this.cOb.r(ud2, player, player2, qQ2, sR2, l2)) {
                    this.cOb.k(ud2, player, player2, qQ2, sR2, l2);
                }
            }
            if (this.a(ud2, player, player2, qQ2, sR2, l2, d14)) {
                return;
            }
            this.cOb.a(ud2, player, player2, qQ2, sR2, l2, bl14);
            sR2.dab = vector.clone();
            sR2.ddB = vector.length();
        }
        finally {
            this.a(ud2, player, player2, qQ2, sR2);
            this.cOb.IE();
        }
    }

    public Player t(Player player, nM nM2) {
        Player player2 = nM2.tK();
        if (!nM.al(player2)) {
            return null;
        }
        if (!player.getWorld().equals((Object)player2.getWorld())) {
            return null;
        }
        double d2 = player.getLocation().distance(player2.getLocation());
        if (d2 > 100.0) {
            return null;
        }
        qU qU2 = this.cOc.Bw();
        if (qU2 != null && qU2.cy(this.cOb.G(player))) {
            return null;
        }
        return player2;
    }
}

