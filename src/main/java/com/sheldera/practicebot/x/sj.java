/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.Material
 *  org.bukkit.World
 *  org.bukkit.attribute.Attribute
 *  org.bukkit.block.Block
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.Player
 *  org.bukkit.util.Vector
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.nM;
import com.sheldera.practicebot.x.qQ;
import com.sheldera.practicebot.x.qi;
import com.sheldera.practicebot.x.qk;
import com.sheldera.practicebot.x.rl;
import com.sheldera.practicebot.x.sR;
import com.sheldera.practicebot.x.sS;
import com.sheldera.practicebot.x.sc;
import com.sheldera.practicebot.x.sm;
import com.sheldera.practicebot.x.ub;
import com.sheldera.practicebot.x.ud;
import java.util.Random;
import java.util.function.Supplier;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.attribute.Attribute;
import org.bukkit.block.Block;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.util.Vector;

public final class sj {
    private static final double cVA = 3.0;
    private static final double cVB = 4.0;
    private static final double cVC = 4.0;
    private static final double cVD = 2.25;
    private static final double cVE = 0.9;
    private static final double cVF = 0.22;
    private static final double cVG = 0.105;
    private static final double cVH = 1.35;
    private static final double cVI = 1.8;
    private static final long cVJ = 400L;
    private static final double[][] cVK = new double[][]{{0.0, 0.0}, {0.85, 0.0}, {-0.85, 0.0}, {0.0, 0.85}, {0.0, -0.85}, {0.65, 0.65}, {-0.65, 0.65}, {0.65, -0.65}, {-0.65, -0.65}};
    private final rl cVL;
    private final Random cVM;

    public sj(rl rl2) {
        this.cVL = rl2;
        this.cVM = rl2.Ib();
    }

    private boolean a(Player player, Player player2, sR sR2, long l2, float f2, boolean bl2) {
        if (player == null || player2 == null || sR2 == null) {
            return true;
        }
        long l3 = this.cVL.b(player, player2, sR2, bl2);
        Location location = player2.getLocation();
        boolean bl3 = sR2.dcM != null && sR2.dcM.equals(player2.getUniqueId());
        boolean bl4 = sR2.dcN == null || sR2.dcN.getWorld() == null || !sR2.dcN.getWorld().equals((Object)location.getWorld()) || this.cVL.h(sR2.dcN, location) > 0.85 || Math.abs(sR2.dcN.getY() - location.getY()) > 0.75;
        boolean bl5 = Math.abs(sR2.dcQ - f2) > 0.05f;
        return !bl3 || bl4 || bl5 || l2 - sR2.dcO >= l3;
    }

    private void b(Player player, sR sR2, long l2, float f2) {
        if (player == null || sR2 == null) {
            return;
        }
        sR2.dcM = player.getUniqueId();
        sR2.dcN = player.getLocation().clone();
        sR2.dcO = l2;
        sR2.dcQ = f2;
        sR2.cfr = l2;
    }

    private void ad(sR sR2) {
        if (sR2 == null) {
            return;
        }
        sR2.dcM = null;
        sR2.dcN = null;
    }

    private void a(ud ud2, sR sR2, long l2, sS sS2) {
        this.cVL.Iz().a(ud2, sR2, sS2, l2);
    }

    private void a(Player player, Vector vector, double d2, double d3, float f2) {
        if (player == null || vector == null || vector.lengthSquared() < 1.0E-4) {
            return;
        }
        double d4 = Math.max(0.75, Math.min(1.35, (double)f2));
        Vector vector2 = player.getVelocity();
        vector2.setX(vector2.getX() * d2 + vector.getX() * d3 * d4);
        vector2.setZ(vector2.getZ() * d2 + vector.getZ() * d3 * d4);
        player.setVelocity(vector2);
    }

    private boolean a(Player player, Player player2, sR sR2, double d2, double d3, boolean bl2) {
        if (bl2) {
            return false;
        }
        if (!this.cVL.a(player, player2, sR2, d2, false)) {
            return false;
        }
        if (!this.cVL.o(player.getEyeLocation(), player2.getEyeLocation())) {
            return false;
        }
        return Math.abs(d3) <= 1.4 || d2 <= 5.0 && d3 <= 2.2 || d2 <= 12.0;
    }

    private boolean y(sR sR2, long l2) {
        return sR2 != null && (sR2.daB || sR2.daJ || sR2.dbC || sR2.dbS || sR2.dbT || sR2.dbs || sR2.daC || sR2.daG || sR2.ddJ || this.cVL.r(sR2, l2));
    }

    private void d(ud ud2, Player player, Player player2, sR sR2, long l2) {
        if (ud2 == null || player == null || player2 == null || sR2 == null || !nM.al(player2) || !player.getWorld().equals((Object)player2.getWorld()) || this.cVL.f(player, sR2) || this.cVL.c(player, sR2) || this.y(sR2, l2)) {
            return;
        }
        this.cVL.a(ud2, player, this.cVL.p1(player2), sR2, true);
    }

    private void c(ud ud2, Player player, Player player2) {
        if (ud2 == null || player == null || player2 == null) {
            return;
        }
        Supplier<Location> supplier = () -> {
            Location location;
            if (nM.al(player2) && player.getWorld().equals((Object)player2.getWorld()) && (location = this.cVL.p1(player2)) != null) {
                return location;
            }
            return player.getEyeLocation().add(player.getEyeLocation().getDirection());
        };
        ud2.NX().getDefaultParameters().lookAt(supplier);
        ud2.NX().getLocalParameters().lookAt(supplier);
    }

    private void e(Player player, Vector vector) {
        if (player == null || vector == null) {
            return;
        }
        Vector vector2 = vector.clone().setY(0.0);
        if (vector2.lengthSquared() <= 1.0E-4) {
            return;
        }
        vector2.normalize().multiply(0.105);
        Vector vector3 = player.getVelocity();
        vector3.setX(vector3.getX() * 0.35 + vector2.getX() * 0.65);
        vector3.setZ(vector3.getZ() * 0.35 + vector2.getZ() * 0.65);
        player.setSprinting(false);
        player.setVelocity(vector3);
    }

    private void a(ud ud2, Player player, Player player2, sR sR2, long l2, Vector vector, Location location) {
        if (ud2 == null || player == null || sR2 == null) {
            return;
        }
        this.a(ud2, sR2, l2, sS.STEP);
        Vector vector2 = this.cVL.a(player, vector);
        player.setSprinting(true);
        player.setJumping(true);
        player.setVelocity(vector2);
        sR2.dac = l2;
        sR2.del = true;
        sR2.dem = vector == null ? null : vector.clone().setY(0.0);
        sR2.den = location == null ? null : location.clone();
        sR2.deo = l2;
        sR2.dep = 0;
        sR2.deq = Integer.MIN_VALUE;
        sR2.der = player.getLocation().getY();
        sR2.cZA = l2;
        sR2.ddG = l2;
        sR2.deu = null;
        sR2.dev = 0L;
        this.d(ud2, player, player2, sR2, l2);
    }

    public void s(ud ud2, Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        boolean bl2;
        boolean bl3;
        double d2;
        boolean bl4;
        long l3;
        double d3;
        boolean bl5;
        boolean bl6;
        boolean bl7;
        sc sc2 = this.cVL.k(player, player2, qQ2, sR2, l2);
        if (sc2.Kv()) {
            this.a(ud2, sR2, l2, sS.COMBAT_POSITIONING);
            if (sc2.Kw()) {
                this.t(ud2, player, player2, qQ2, sR2, l2);
            }
            return;
        }
        if (sR2.cew || sR2.dae) {
            this.a(ud2, sR2, l2, sS.COMBAT_POSITIONING);
            this.cVL.a(ud2, player, player2, qQ2);
            return;
        }
        if (sR2.dbw) {
            this.a(ud2, sR2, l2, sS.COMBAT_POSITIONING);
            this.cVL.a(ud2, player, player2, sR2, l2);
            return;
        }
        if (this.cVL.z0(player)) {
            this.u(ud2, player, player2, qQ2, sR2, l2);
            return;
        }
        Location location = player.getLocation();
        Location location2 = player2.getLocation();
        World world = location.getWorld();
        if (world == null) {
            return;
        }
        Location location3 = this.cVL.e(player, player2, sR2);
        Vector vector = this.cVL.b(location, location3 != null ? location3 : location2, this.cVL.f(player, player2, sR2));
        boolean bl8 = this.cVL.C(player);
        double d4 = location2.getY() - location.getY();
        double d5 = this.cVL.h(location, location2);
        boolean bl9 = location3 == null && this.cVL.ad(player, player2);
        boolean bl10 = d4 > 1.35;
        Block block = location3 == null ? this.cVL.a(player, player2, vector, world) : null;
        boolean bl11 = this.cVL.a(block, sR2, l2);
        boolean bl12 = bl7 = location3 == null && block != null;
        Block block2 = location3 == null ? (block != null ? block : this.cVL.c(player, vector, world)) : null;
        boolean bl13 = bl6 = block2 != null;
        if (location3 == null && bl8 && this.cVL.a(player, vector, world) && this.cVL.a(ud2, player, player2, vector, sR2, l2)) {
            return;
        }
        boolean bl14 = bl5 = bl8 && (this.d(player, vector, world) || !bl6 && bl10 && this.cVL.b(player, vector, world) || !bl6 && !bl7 && !bl9 && this.e(player, vector, world));
        if (sR2.del && !bl8 && this.cVL.e(player, sR2, l2)) {
            return;
        }
        if (sR2.del && bl8) {
            this.cVL.f(player, sR2, l2);
        }
        if (!bl8) {
            this.a(ud2, sR2, l2, sS.MANUAL_CHASE);
            Vector vector2 = player.getVelocity();
            if (vector2.getY() > -0.5) {
                vector2.setX(vector2.getX() * 0.95 + vector.getX() * 0.05);
                vector2.setZ(vector2.getZ() * 0.95 + vector.getZ() * 0.05);
                player.setVelocity(vector2);
            }
            return;
        }
        if (location3 != null && this.cVL.a(ud2, player, player2, sR2, location3, 0.19)) {
            return;
        }
        if (sR2.ddF == null) {
            sR2.ddF = location.clone();
            sR2.ddG = l2;
        }
        if ((d3 = this.cVL.h(sR2.ddF, location)) > 0.28) {
            sR2.ddF = location.clone();
            sR2.ddG = l2;
            sR2.ddE = 0;
        }
        if ((l3 = l2 - sR2.ddG) <= 900L) {
            sR2.ddE = 0;
        }
        boolean bl15 = l2 - sR2.dac > 400L;
        Vector vector3 = bl7 ? this.cVL.a(player, block, vector) : null;
        boolean bl16 = bl4 = bl7 && !bl11 && this.cVL.c(player, block, vector3);
        if (bl15 && bl4 && !sR2.daB && !sR2.dbC && !sR2.daJ && !this.d(player, vector, world)) {
            Location location4 = this.cVL.b(player, block, vector3);
            this.a(ud2, player, player2, sR2, l2, vector3, location4);
            return;
        }
        if (bl7 && !sR2.daB && !sR2.dbC && !sR2.daJ && (d2 = this.cVL.h(player.getLocation(), block.getLocation().add(0.5, 0.0, 0.5))) < 2.5 && this.cVL.a(ud2, player, block, vector, sR2, l2)) {
            this.d(ud2, player, player2, sR2, l2);
            return;
        }
        player.setSprinting(true);
        boolean bl17 = bl3 = !player2.isOnGround() && d4 > 1.5 && d5 < 2.5 || player2.isOnGround() && d4 > 2.5 && d5 < 2.0;
        if (!(bl3 || !bl8 || !bl15 || sR2.del || sR2.daB || sR2.dbC || sR2.daJ || bl7 || block2 == null || this.d(player, vector, world))) {
            Vector vector4 = this.cVL.a(player, block2, vector);
            Location location5 = this.cVL.b(player, block2, vector4);
            this.a(ud2, player, player2, sR2, l2, vector4, location5);
            return;
        }
        float f2 = 1.0f;
        if (l2 < sR2.daj) {
            f2 = 1.2f;
        }
        boolean bl18 = location3 == null && !bl5 && this.a(player, player2, sR2, d5, d4, bl7);
        boolean bl19 = bl2 = bl18 || location3 == null && !bl5 && !bl7 && d5 <= 8.5 && this.cVL.o(player.getEyeLocation(), player2.getEyeLocation());
        if (location3 == null && d4 > 2.5 && d5 < 2.0) {
            this.a(ud2, sR2, l2, sS.MANUAL_CHASE);
            Vector vector5 = player.getVelocity();
            vector5.setX(vector5.getX() * 0.6 + vector.getX() * 0.2);
            vector5.setZ(vector5.getZ() * 0.6 + vector.getZ() * 0.2);
            player.setVelocity(vector5);
            this.d(ud2, player, player2, sR2, l2);
        } else if (this.cVL.m(player, player2, qQ2, sR2, l2)) {
            this.a(ud2, sR2, l2, sS.COMBAT_POSITIONING);
            Vector vector6 = player.getVelocity();
            vector6.setX(vector6.getX() * 0.7 + vector.getX() * 0.15);
            vector6.setZ(vector6.getZ() * 0.7 + vector.getZ() * 0.15);
            player.setVelocity(vector6);
        } else if (bl2) {
            this.a(ud2, sR2, l2, sS.MANUAL_CHASE);
            double d6 = bl18 && l3 <= 450L ? 0.2 : (l3 > 450L ? 0.22 : 0.18);
            this.a(player, vector, 0.62, d6, f2);
            this.d(ud2, player, player2, sR2, l2);
            sR2.cfr = l2;
        } else {
            ub ub2 = ud2.ag(ub.class);
            this.cVL.Iz().aa(sR2, l2);
            boolean bl20 = this.a(player, player2, sR2, l2, f2, false);
            if (ub2.getFollowing() != player2 || bl20) {
                if (this.cVL.c(player, "cpvp-follow-target", false)) {
                    this.c(ud2, player, player2);
                    if (ub2.getFollowing() != player2) {
                        ub2.follow((Entity)player2);
                        try {
                            ub2.getClass().getMethod("setFollowingMargin", Double.TYPE).invoke((Object)ub2, 0.5);
                        }
                        catch (Exception exception) {
                            // empty catch block
                        }
                    }
                    ud2.NX().getDefaultParameters().speedModifier(f2);
                    this.b(player2, sR2, l2, f2);
                } else if (ub2.getFollowing() != player2) {
                    this.a(ud2, sR2, l2, sS.MANUAL_CHASE);
                    this.a(player, vector, 0.72, 0.12, f2);
                    this.d(ud2, player, player2, sR2, l2);
                    sR2.cfr = l2;
                }
            }
        }
        if (l3 > 900L && !bl7 && !bl9) {
            ++sR2.ddE;
            if (sR2.ddE > 4 && l2 - sR2.cZA > 220L && this.cVL.a(ud2, player, player2, vector, sR2, l2)) {
                return;
            }
            return;
        }
    }

    public boolean e(Player player, Vector vector, World world) {
        if (vector == null || vector.lengthSquared() < 0.01) {
            return false;
        }
        if (!this.cVL.C(player)) {
            return false;
        }
        Location location = player.getLocation();
        Vector vector2 = vector.clone().setY(0);
        if (vector2.lengthSquared() < 0.01) {
            return false;
        }
        vector2.normalize();
        Vector vector3 = player.getVelocity();
        double d2 = Math.sqrt(vector3.getX() * vector3.getX() + vector3.getZ() * vector3.getZ());
        if (d2 > 0.1) {
            return false;
        }
        Block block = this.cVL.a(player, vector2, world, 0.35);
        if (block == null) {
            return false;
        }
        if (this.cVL.r(block.getType())) {
            return false;
        }
        return this.cVL.l(player, block);
    }

    public boolean d(Player player, Vector vector, World world) {
        if (vector == null || vector.lengthSquared() < 0.01) {
            return false;
        }
        Location location = player.getLocation();
        Vector vector2 = vector.clone().setY(0).normalize();
        Location location2 = location.clone().add(vector2.multiply(0.5));
        int n2 = location2.getBlockX();
        int n3 = location2.getBlockZ();
        int n4 = location.getBlockY();
        Block block = this.cVL.c(world, n2, n4, n3);
        Block block2 = this.cVL.c(world, n2, n4 + 1, n3);
        return block.getType().isSolid() && block2.getType().isSolid();
    }

    public boolean t(ud ud2, Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        sc sc2 = this.cVL.k(player, player2, qQ2, sR2, l2);
        if (!sc2.Kw()) {
            return false;
        }
        Block block = sc2.KE();
        if (!sc.aj(block)) {
            return false;
        }
        this.cVL.p(sR2);
        this.cVL.v0(player);
        this.cVL.a(sR2, player2, l2 + 320L);
        sR2.dbf = null;
        sR2.dbg = 0L;
        sR2.daB = false;
        sR2.daJ = false;
        Location location = sc2.Kz();
        if (location == null) {
            location = block.getLocation().add(0.5, 1.0, 0.5);
        }
        if (this.cVL.h(qQ2) && sR2.dav < 3 && !sR2.dao && player.getHealth() / player.getAttribute(Attribute.MAX_HEALTH).getValue() < this.cVL.m(qQ2) && player.getLocation().distance(player2.getLocation()) > 4.0 && this.cVL.g(player, sR2, l2)) {
            return true;
        }
        if (this.cVL.i(qQ2) && this.cVL.d(sR2, qQ2, l2) && this.cVL.k(player, Material.OBSIDIAN) && this.cVL.k(player, Material.END_CRYSTAL) && !sR2.daH && this.cVL.e(player, player2, qQ2, sR2, l2) != null && this.cVL.k(ud2, player, player2, qQ2, sR2, l2)) {
            return true;
        }
        this.a(ud2, sR2, l2, sS.COMBAT_POSITIONING);
        Location location2 = player.getLocation();
        Vector vector = location2.toVector().subtract(location.toVector()).setY(0.0);
        if (vector.lengthSquared() < 0.01) {
            vector = location2.toVector().subtract(player2.getLocation().toVector()).setY(0.0);
        }
        if (vector.lengthSquared() < 0.01) {
            vector = this.cVL.f(player, player2, sR2).multiply(-1.0);
        } else {
            vector.normalize();
        }
        Vector vector2 = vector.clone().multiply(this.cVL.j(qQ2) ? 0.1 : 0.16);
        if (this.cVL.j(qQ2)) {
            Vector vector3 = new Vector(-vector.getZ(), 0.0, vector.getX());
            if (!sR2.dam) {
                vector3.multiply(-1.0);
            }
            vector2.add(vector3.multiply(0.18));
        }
        if (vector2.lengthSquared() > 0.01) {
            this.e(player, vector2);
        }
        sR2.cZA = l2;
        return true;
    }

    public void a(ud ud2, Player player, Player player2, qQ qQ2, sR sR2, long l2, boolean bl2) {
        boolean bl3;
        boolean bl4;
        boolean bl5;
        boolean bl6;
        sc sc2 = this.cVL.k(player, player2, qQ2, sR2, l2);
        if (sc2.Kv()) {
            this.a(ud2, sR2, l2, sS.COMBAT_POSITIONING);
            if (sc2.Kw()) {
                this.t(ud2, player, player2, qQ2, sR2, l2);
            }
            return;
        }
        if (sR2.cew || sR2.dae) {
            this.a(ud2, sR2, l2, sS.COMBAT_POSITIONING);
            this.cVL.a(ud2, player, player2, qQ2);
            return;
        }
        if (sR2.dbw) {
            this.a(ud2, sR2, l2, sS.COMBAT_POSITIONING);
            this.cVL.a(ud2, player, player2, sR2, l2);
            return;
        }
        if (this.cVL.z0(player)) {
            this.u(ud2, player, player2, qQ2, sR2, l2);
            return;
        }
        Location location = player.getLocation();
        Location location2 = player2.getLocation();
        World world = location.getWorld();
        if (world == null) {
            return;
        }
        boolean bl7 = this.cVL.C(player);
        Location location3 = this.cVL.e(player, player2, sR2);
        Vector vector = (location3 != null ? location3.toVector() : location2.toVector()).subtract(location.toVector());
        vector.setY(0);
        Vector vector2 = vector.lengthSquared() < 0.01 ? this.cVL.b(location, location3 != null ? location3 : location2, this.cVL.f(player, player2, sR2)) : vector.clone().normalize();
        double d2 = location.distance(location2);
        boolean bl8 = this.a(qQ2, sR2, l2);
        double d3 = bl8 ? this.t(player, player2, sR2, l2) : 1.8;
        double d4 = location2.getY() - location.getY();
        double d5 = this.cVL.h(location, location2);
        boolean bl9 = location3 == null && this.cVL.ad(player, player2);
        boolean bl10 = d4 > 1.35;
        Block block = location3 == null ? this.cVL.a(player, player2, vector2, world) : null;
        boolean bl11 = this.cVL.a(block, sR2, l2);
        boolean bl12 = bl6 = location3 == null && block != null;
        Block block2 = location3 == null ? (block != null ? block : this.cVL.c(player, vector2, world)) : null;
        boolean bl13 = bl5 = block2 != null;
        if (location3 == null && bl7 && this.cVL.a(player, vector2, world) && this.cVL.a(ud2, player, player2, vector2, sR2, l2)) {
            return;
        }
        if (sR2.del && !bl7 && this.cVL.e(player, sR2, l2)) {
            return;
        }
        if (sR2.del && bl7) {
            this.cVL.f(player, sR2, l2);
        }
        if (!bl7) {
            this.a(ud2, sR2, l2, sS.COMBAT_POSITIONING);
            Vector vector3 = player.getVelocity();
            if (vector3.getY() > -0.4) {
                vector3.setX(vector3.getX() * 0.92 + vector2.getX() * 0.04);
                vector3.setZ(vector3.getZ() * 0.92 + vector2.getZ() * 0.04);
                player.setVelocity(vector3);
            }
            return;
        }
        if (location3 != null && this.cVL.a(ud2, player, player2, sR2, location3, 0.17)) {
            return;
        }
        if (this.a(player, player2, sR2, l2, d2, vector2)) {
            Vector vector4 = this.u(player, player2, sR2, l2);
            if (vector4 != null && vector4.lengthSquared() > 0.01) {
                this.a(ud2, sR2, l2, sS.BYPASS);
                if (l2 - sR2.dez >= 85L) {
                    Vector vector5 = player.getVelocity();
                    vector5.setX(vector5.getX() * 0.45 + vector4.getX() * 0.18);
                    vector5.setZ(vector5.getZ() * 0.45 + vector4.getZ() * 0.18);
                    player.setVelocity(vector5);
                    sR2.cZA = l2;
                    sR2.dez = l2;
                }
                return;
            }
        } else if (sR2.dey > 0L && l2 >= sR2.dey) {
            sR2.dex = null;
            sR2.dey = 0L;
        }
        player.setSprinting(true);
        boolean bl14 = l2 - sR2.dac > 400L && this.cVL.C(player);
        Vector vector6 = bl6 ? this.cVL.a(player, block, vector2) : null;
        boolean bl15 = bl4 = bl6 && !bl11 && this.cVL.c(player, block, vector6);
        if (!bl5 && bl10 && d5 < 2.2 && this.cVL.a(ud2, player, player2, vector2, sR2, l2)) {
            return;
        }
        if ((this.cVL.c(player, vector2) || !bl5 && bl10 && this.cVL.b(player, vector2, world) || !bl5 && !bl6 && !bl9 && this.cVL.b(player, vector2)) && this.cVL.a(ud2, player, player2, vector2, sR2, l2)) {
            return;
        }
        if (bl14 && bl4 && !sR2.daB && !sR2.daJ && !sR2.dbC && !this.cVL.c(player, vector2)) {
            Location location4 = this.cVL.b(player, block, vector6);
            this.a(ud2, player, player2, sR2, l2, vector6, location4);
            return;
        }
        if (bl6 && this.cVL.a(ud2, player, block, vector2, sR2, l2)) {
            this.d(ud2, player, player2, sR2, l2);
            return;
        }
        boolean bl16 = bl3 = !player2.isOnGround() && d4 > 1.5 || player2.isOnGround() && d4 > 2.5 && d5 < 2.0;
        if (!(bl3 || bl6 || !bl7 || !bl14 || sR2.del || sR2.daB || sR2.dbC || sR2.daJ || block2 == null || this.cVL.c(player, vector2))) {
            Vector vector7 = this.cVL.a(player, block2, vector2);
            Location location5 = this.cVL.b(player, block2, vector7);
            this.a(ud2, player, player2, sR2, l2, vector7, location5);
            return;
        }
        this.a(ud2, sR2, l2, sS.COMBAT_POSITIONING);
        if (l2 - sR2.cZA > 60L) {
            boolean bl17;
            Vector vector8 = new Vector(0, 0, 0);
            boolean bl18 = d2 < d3 - 0.5;
            boolean bl19 = bl17 = d2 > d3 + 0.3;
            if (d2 > d3 + 0.3) {
                var40_41 = bl8 ? 0.26 : 0.32;
                vector8.add(vector2.clone().multiply(var40_41));
            } else if (d2 < d3 - 0.5) {
                var40_41 = bl8 ? -0.13 : -0.1;
                vector8.add(vector2.clone().multiply(var40_41));
            }
            if (this.cVL.j(qQ2)) {
                double d6;
                Vector vector9 = new Vector(-vector2.getZ(), 0.0, vector2.getX());
                if (this.cVM.nextInt(100) < 1) {
                    boolean bl20 = sR2.dam = !sR2.dam;
                }
                if (!sR2.dam) {
                    vector9.multiply(-1);
                }
                Location location6 = location.clone().add(vector9.clone().multiply(1.0));
                Block block3 = this.cVL.c(location6.getWorld(), location6.getBlockX(), (int)Math.floor(location6.getY() - 0.1), location6.getBlockZ());
                if (!(this.T(player) || block3.getType() != Material.OBSIDIAN && block3.getType() != Material.BEDROCK)) {
                    vector9.multiply(-1);
                    sR2.dam = !sR2.dam;
                    Location location7 = location.clone().add(vector9.clone().multiply(1.0));
                    Block block4 = this.cVL.c(location7.getWorld(), location7.getBlockX(), (int)Math.floor(location7.getY() - 0.1), location7.getBlockZ());
                    if (block4.getType() == Material.OBSIDIAN || block4.getType() == Material.BEDROCK) {
                        vector9 = new Vector(0, 0, 0);
                        vector8.add(vector2.clone().multiply(0.2));
                    }
                }
                double d7 = d6 = d2 > d3 + 0.5 ? 0.15 : 0.3;
                if (bl8) {
                    d6 *= this.an(player, player2);
                }
                vector8.add(vector9.multiply(d6));
            }
            if (vector8.lengthSquared() <= 0.01 && this.z(sR2, l2) && !this.cVL.n(sR2, l2)) {
                if (this.cVL.j(qQ2)) {
                    Vector vector10 = new Vector(-vector2.getZ(), 0.0, vector2.getX());
                    if (!sR2.dam) {
                        vector10.multiply(-1);
                    }
                    vector8.add(vector10.multiply(0.18));
                    if (d2 > d3 - 0.15) {
                        vector8.add(vector2.clone().multiply(bl8 ? 0.09 : 0.12));
                    }
                } else if (d2 > d3 + 0.15) {
                    vector8.add(vector2.clone().multiply(bl8 ? 0.14 : 0.18));
                } else if (d2 < d3 - 0.35) {
                    vector8.add(vector2.clone().multiply(bl8 ? -0.1 : -0.12));
                    bl18 = true;
                }
            }
            if (vector8.lengthSquared() > 0.01) {
                if (!this.cVL.m(player, player2, qQ2, sR2, l2) && !this.cVL.aa(player, player2)) {
                    vector8 = this.a(player, player2, vector8);
                }
                if (vector8.lengthSquared() > 0.01) {
                    if (bl18) {
                        this.a(ud2, sR2, l2, sS.RETREAT);
                        this.e(player, vector8);
                    } else {
                        vector8.normalize().multiply(0.22);
                        Vector vector11 = player.getVelocity();
                        vector11.setX(vector11.getX() * 0.4 + vector8.getX());
                        vector11.setZ(vector11.getZ() * 0.4 + vector8.getZ());
                        player.setVelocity(vector11);
                        if (bl17) {
                            this.d(ud2, player, player2, sR2, l2);
                        }
                    }
                }
            }
            sR2.cZA = l2;
        }
    }

    private boolean a(qQ qQ2, sR sR2, long l2) {
        return this.cVL.k(qQ2) && sR2 != null && (sR2.dbS || sR2.dbT || l2 - sR2.dbK <= 900L || l2 < sR2.dbM || sR2.dbO != null && l2 <= sR2.dbP);
    }

    private double t(Player player, Player player2, sR sR2, long l2) {
        long l3 = 0L;
        if (player != null && player.getUniqueId() != null) {
            l3 ^= player.getUniqueId().getMostSignificantBits();
            l3 ^= Long.rotateLeft(player.getUniqueId().getLeastSignificantBits(), 17);
        }
        if (player2 != null && player2.getUniqueId() != null) {
            l3 ^= Long.rotateLeft(player2.getUniqueId().getMostSignificantBits(), 7);
            l3 ^= Long.rotateLeft(player2.getUniqueId().getLeastSignificantBits(), 29);
        }
        double d2 = (double)Math.floorMod(l3, 1000L) / 1000.0;
        double d3 = 1.62 + d2 * 0.58;
        double d4 = d2 * Math.PI * 2.0;
        double d5 = Math.sin((double)l2 / 950.0 + d4) * 0.06;
        if (sR2 != null && (sR2.dbS || sR2.dbT || l2 - sR2.dbK <= 900L)) {
            d3 += 0.08 + (d2 - 0.5) * 0.08;
        }
        return Math.max(1.55, Math.min(2.35, d3 + d5));
    }

    private double an(Player player, Player player2) {
        long l2 = 0L;
        if (player != null && player.getUniqueId() != null) {
            l2 ^= player.getUniqueId().getLeastSignificantBits();
        }
        if (player2 != null && player2.getUniqueId() != null) {
            l2 ^= Long.rotateLeft(player2.getUniqueId().getLeastSignificantBits(), 11);
        }
        double d2 = (double)Math.floorMod(l2, 1000L) / 1000.0;
        return 0.82 + d2 * 0.36;
    }

    private boolean z(Material material) {
        return material == Material.OBSIDIAN || material == Material.BEDROCK || material == Material.RESPAWN_ANCHOR;
    }

    private Block am(Location location) {
        if (location == null || location.getWorld() == null) {
            return null;
        }
        return this.cVL.c(location.getWorld(), location.getBlockX(), (int)Math.floor(location.getY() - 0.1), location.getBlockZ());
    }

    private boolean d(Location location, Block block) {
        return location != null && block != null && location.getWorld() != null && location.getWorld().equals((Object)block.getWorld()) && location.getBlockX() == block.getX() && location.getBlockY() == block.getY() && location.getBlockZ() == block.getZ();
    }

    private boolean T(Player player) {
        if (player == null) {
            return false;
        }
        Location location = player.getLocation();
        Block block = this.am(location);
        if (block == null || !this.z(block.getType())) {
            return false;
        }
        int n2 = 0;
        int n3 = 0;
        double d2 = block.getY();
        for (double[] dArray : cVK) {
            Location location2 = location.clone().add(dArray[0], 0.0, dArray[1]);
            Block block2 = this.cVL.ak(location2);
            Block block3 = this.cVL.a(block2, 0, 1, 0);
            Block block4 = this.am(location2);
            if (block4 == null || block2.getType().isSolid() || block3.getType().isSolid()) continue;
            ++n3;
            if ((double)block4.getY() != d2 || !this.z(block4.getType())) continue;
            ++n2;
        }
        return n2 >= 5 && n3 >= 5;
    }

    private boolean l(Player player, sR sR2, long l2) {
        if (player == null || sR2 == null) {
            return false;
        }
        Block block = this.am(player.getLocation());
        if (block == null || !this.z(block.getType())) {
            return false;
        }
        return this.d(sR2.dbb, block) && l2 - sR2.dbc <= 1800L || this.d(sR2.ddw, block) && l2 - sR2.ddx <= 1800L || this.d(sR2.dcb, block) && l2 <= sR2.dcc || this.d(sR2.dbI, block) && l2 <= sR2.dbH || this.d(sR2.dbO, block) && l2 <= sR2.dbP || this.d(sR2.dbQ, block) && l2 <= sR2.dbR;
    }

    private boolean a(Player player, Player player2, sR sR2, long l2, double d2, Vector vector) {
        if (player == null || player2 == null || sR2 == null || d2 > 5.8) {
            return false;
        }
        Block block = this.am(player.getLocation());
        if (block == null || !this.z(block.getType())) {
            return false;
        }
        if (block.getType() == Material.BEDROCK && !this.l(player, sR2, l2)) {
            return false;
        }
        if (this.T(player) && !this.l(player, sR2, l2)) {
            return false;
        }
        if (sR2.dbS || sR2.dbT || sR2.daB || sR2.daJ || sR2.dbC) {
            return false;
        }
        if (vector == null || vector.lengthSquared() < 0.01) {
            return false;
        }
        return block.getType() == Material.OBSIDIAN || block.getType() == Material.RESPAWN_ANCHOR || this.l(player, sR2, l2);
    }

    private Vector u(Player player, Player player2, sR sR2, long l2) {
        Vector vector;
        if (sR2.dex != null && l2 < sR2.dey && (vector = sR2.dex.clone().setY(0.0)).lengthSquared() > 0.01) {
            return vector.normalize();
        }
        vector = this.ac(player, player2);
        if (vector == null || vector.lengthSquared() < 0.01) {
            return null;
        }
        if ((vector = vector.clone().setY(0.0)).lengthSquared() < 0.01) {
            return null;
        }
        vector.normalize();
        sR2.dex = vector.clone();
        sR2.dey = l2 + 420L;
        return vector;
    }

    private boolean f(Player player, Vector vector) {
        if (player == null || vector == null || vector.lengthSquared() <= 0.01) {
            return false;
        }
        if (!this.T(player)) {
            return false;
        }
        Location location = player.getLocation();
        Block block = this.am(location);
        Location location2 = location.clone().add(vector.clone().setY(0.0).normalize().multiply(0.9));
        Block block2 = this.am(location2);
        if (block == null || block2 == null) {
            return false;
        }
        Block block3 = this.cVL.ak(location2);
        return block.getY() == block2.getY() && this.z(block.getType()) && this.z(block2.getType()) && !block3.getType().isSolid() && !this.cVL.a(block3, 0, 1, 0).getType().isSolid();
    }

    private Vector a(Player player, Player player2, Vector vector) {
        Vector vector2;
        if (player == null || vector == null || vector.lengthSquared() <= 0.01) {
            return new Vector(0, 0, 0);
        }
        Vector vector3 = vector.clone().setY(0.0);
        if (vector3.lengthSquared() <= 0.01) {
            return vector;
        }
        vector3.normalize();
        if (this.f(player, vector3)) {
            return vector;
        }
        Location location = player.getLocation().clone().add(vector3.clone().multiply(0.9));
        Block block = this.cVL.ak(location);
        Block block2 = this.cVL.c(location.getWorld(), location.getBlockX(), (int)Math.floor(location.getY() - 0.1), location.getBlockZ());
        if (!this.cVL.r(block.getType()) && !this.cVL.r(block2.getType())) {
            return vector;
        }
        Vector vector4 = vector2 = player2 == null ? null : this.ac(player, player2);
        if (vector2 != null && vector2.lengthSquared() > 0.01) {
            return vector2;
        }
        return new Vector(0, 0, 0);
    }

    public boolean z(sR sR2, long l2) {
        if (sR2 == null) {
            return false;
        }
        if (sR2.daB || sR2.daJ || sR2.dbC || sR2.dbS || sR2.dbT) {
            return false;
        }
        long l3 = Math.max(Math.max(Math.max(sR2.cZu, sR2.cZv), Math.max(sR2.cZB, sR2.dbK)), Math.max(Math.max(sR2.cZL, sR2.cZy), sR2.ddx));
        return l2 - l3 > 450L;
    }

    public Vector ac(Player player, Player player2) {
        double[] dArray;
        Location location = player.getLocation();
        Location location2 = player2.getLocation();
        Vector vector = location2.toVector().subtract(location.toVector()).setY(0);
        if (vector.lengthSquared() > 0.01) {
            vector.normalize();
        } else {
            vector = new Vector(1, 0, 0);
        }
        Vector vector2 = null;
        double d2 = -999.0;
        for (double d3 : dArray = new double[]{0.0, 45.0, -45.0, 90.0, -90.0, 135.0, -135.0, 180.0}) {
            double d4;
            Vector vector3 = this.cVL.d(vector.clone(), Math.toRadians(d3)).setY(0.0);
            if (vector3.lengthSquared() < 0.01) continue;
            vector3.normalize();
            sm sm2 = this.cVL.Iz().KT().a(player, vector3, 1.2, true);
            if (!sm2.KO() || !((d4 = 8.0 + vector3.dot(vector) * 3.0 - Math.abs(sm2.KQ()) * 1.5) > d2)) continue;
            d2 = d4;
            vector2 = vector3;
        }
        if (vector2 != null) {
            return vector2;
        }
        return null;
    }

    public void u(ud ud2, Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        nM nM2 = ud2.ah(nM.class);
        if (nM2 == null) {
            ud2.NX().cancelNavigation();
            return;
        }
        this.a(ud2, sR2, l2, sS.SWIM);
        Location location = player.getLocation();
        Location location2 = player2.getLocation();
        double d2 = location2.getX() - location.getX();
        double d3 = location2.getZ() - location.getZ();
        double d4 = Math.sqrt(d2 * d2 + d3 * d3);
        qk qk2 = d4 <= 2.6 ? qk.STRAFE : qk.APPROACH;
        this.cVL.a(ud2, player, player2, qQ2);
        qi.a(ud2, player, location2, nM2, qi.a(qk2, d4), sR2.dam ? 1 : -1, 1.0, sR2.dao || nM2.cdG, l2);
        this.ad(sR2);
        sR2.dai = 0L;
    }
}

