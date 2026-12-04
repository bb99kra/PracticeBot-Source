/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.block.Block
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.Player
 *  org.bukkit.util.BoundingBox
 *  org.bukkit.util.Vector
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.PracticeBotPlugin;
import com.sheldera.practicebot.x.nM;
import com.sheldera.practicebot.x.nO;
import com.sheldera.practicebot.x.qd;
import com.sheldera.practicebot.x.qi;
import com.sheldera.practicebot.x.qk;
import com.sheldera.practicebot.x.ub;
import com.sheldera.practicebot.x.ud;
import com.sheldera.practicebot.x.uf;
import com.sheldera.practicebot.x.uk;
import org.bukkit.Location;
import org.bukkit.block.Block;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.util.BoundingBox;
import org.bukkit.util.Vector;

public class qh {
    private static final double cHq = 0.4;
    private static final double cHr = 0.215;
    private static final double cHs = 0.19;
    private static final double cHt = 0.2;
    private static final double cHu = 0.12;
    private static final double cHv = 0.42;
    private static final double cHw = -0.0784;
    private static final double cHx = 0.91;
    private static final double cHy = 0.08;
    private final PracticeBotPlugin cHz;
    private final nO cHA;

    public qh(PracticeBotPlugin practiceBotPlugin) {
        this.cHz = practiceBotPlugin;
        this.cHA = practiceBotPlugin.Bs();
    }

    public static boolean am(Entity entity) {
        Location location;
        Block block;
        if (entity.isOnGround()) {
            return true;
        }
        double d2 = entity.getVelocity().getY();
        return Math.abs(d2) < 0.08 && (block = (location = entity.getLocation()).clone().add(0.0, -0.3, 0.0).getBlock()).getType().isSolid();
    }

    private static boolean an(Entity entity) {
        BoundingBox boundingBox = entity.getBoundingBox();
        BoundingBox boundingBox2 = new BoundingBox(boundingBox.getMinX() + 0.01, boundingBox.getMinY() - 0.08, boundingBox.getMinZ() + 0.01, boundingBox.getMaxX() - 0.01, boundingBox.getMinY() + 0.01, boundingBox.getMaxZ() - 0.01);
        Location location = entity.getLocation();
        int n2 = (int)Math.floor(boundingBox2.getMinX());
        int n3 = (int)Math.floor(boundingBox2.getMaxX());
        int n4 = (int)Math.floor(boundingBox2.getMinY());
        int n5 = (int)Math.floor(boundingBox2.getMaxY());
        int n6 = (int)Math.floor(boundingBox2.getMinZ());
        int n7 = (int)Math.floor(boundingBox2.getMaxZ());
        for (int i2 = n2; i2 <= n3; ++i2) {
            for (int i3 = n4; i3 <= n5; ++i3) {
                for (int i4 = n6; i4 <= n7; ++i4) {
                    Block block = location.getWorld().getBlockAt(i2, i3, i4);
                    if (block.isPassable()) continue;
                    for (BoundingBox boundingBox3 : block.getCollisionShape().getBoundingBoxes()) {
                        BoundingBox boundingBox4 = boundingBox3.clone().shift((double)i2, (double)i3, (double)i4);
                        if (!boundingBox4.overlaps(boundingBox2)) continue;
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public boolean b(ud ud2, Player player, nM nM2, long l2) {
        boolean bl2;
        boolean bl3;
        if (ud2 == null || player == null) {
            return false;
        }
        boolean bl4 = qh.an((Entity)player);
        boolean bl5 = bl3 = qi.g1(player) || player.isFlying() || player.isGliding() || player.isRiptiding() || player.isClimbing() || !player.hasGravity();
        if (bl4 || bl3) {
            if (nM2 != null) {
                nM2.cfq = false;
            }
            return false;
        }
        if (nM2 != null && ud2.NX().isNavigating() && player.getVelocity().getY() > 0.08) {
            nM2.cfo = l2;
        }
        boolean bl6 = bl2 = nM2 != null && nM2.cfq;
        if (!bl2 && !qh.a(player.getVelocity().getY(), l2, nM2 != null ? nM2.cfo : 0L, nM2 != null && nM2.ceg)) {
            return false;
        }
        if (nM2 != null) {
            nM2.cfq = true;
        }
        Vector vector = player.getVelocity().clone();
        ub ub2 = ud2.ah(ub.class);
        if (ub2 != null && ub2.getFollowing() != null) {
            ub2.follow(null);
        }
        if (ud2.NX().isNavigating()) {
            ud2.NX().cancelNavigation();
        }
        vector.setY(qh.ad(vector.getY()));
        player.setGravity(true);
        player.setVelocity(vector);
        return true;
    }

    static boolean a(double d2, long l2, long l3, boolean bl2) {
        if (Math.abs(d2) >= 0.02 || bl2) {
            return false;
        }
        return l3 <= 0L || l2 - l3 >= 900L;
    }

    static double ad(double d2) {
        return Math.abs(d2) < 0.02 ? -0.0784 : d2;
    }

    public void a(Player player, Player player2, nM nM2, ud ud2) {
        qk qk2;
        Location location;
        Location location2 = null;
        boolean bl2 = false;
        if (nM.am(player2) && player.getWorld().equals((Object)player2.getWorld()) && (nM2.tO() || nM2.tX())) {
            location2 = player2.getLocation();
            bl2 = true;
        }
        Location location3 = location = bl2 ? location2 : player.getLocation();
        if (!bl2) {
            ud2.NX().cancelNavigation();
            ub ub2 = ud2.ah(ub.class);
            if (ub2 != null && ub2.getFollowing() != null) {
                ub2.follow(null);
            }
            qi.m(player, nM2);
            player.setSprinting(false);
            player.setJumping(false);
            return;
        }
        double d2 = location.getX() - player.getLocation().getX();
        double d3 = location.getZ() - player.getLocation().getZ();
        double d4 = Math.sqrt(d2 * d2 + d3 * d3);
        qk qk3 = qk2 = bl2 ? qk.APPROACH : qk.HOLD;
        if (bl2) {
            Location location4 = player.getEyeLocation();
            Location location5 = qd.f0(player2);
            double d5 = location5.getX() - location4.getX();
            double d6 = location5.getY() - location4.getY();
            double d7 = location5.getZ() - location4.getZ();
            double d8 = Math.sqrt(d5 * d5 + d7 * d7);
            if (d8 < 0.001) {
                d8 = 0.001;
            }
            float f2 = (float)Math.toDegrees(Math.atan2(-d5, d7));
            float f3 = (float)(-Math.toDegrees(Math.atan2(d6, d8)));
            f3 = Math.max(-90.0f, Math.min(90.0f, f3));
            uk.applyPlayerRotation(player, f2, f3);
        }
        qi.a(ud2, player, location, nM2, qi.a(qk2, d4), nM2.cdP ? 1 : -1, 1.0, nM2.cdG, System.currentTimeMillis());
    }

    public void c(Player player, Player player2, nM nM2, long l2) {
        if (!qh.am((Entity)player)) {
            return;
        }
        if (l2 - nM2.cfo < 350L) {
            return;
        }
        Location location = player.getLocation();
        double d2 = location.getX() - nM2.cfl;
        double d3 = location.getZ() - nM2.cfm;
        double d4 = d2 * d2 + d3 * d3;
        nM2.cfl = location.getX();
        nM2.cfm = location.getZ();
        Vector vector = this.p(player, player2);
        if (vector != null && this.c(location, vector)) {
            Vector vector2 = player.getVelocity();
            Vector vector3 = vector.clone().multiply(0.2);
            this.a(vector2, vector3, 0.72);
            this.b(vector2, 0.215);
            vector2.setY(0.42);
            player.setGravity(true);
            player.setVelocity(vector2);
            nM2.cfo = l2;
            nM2.cfn = 0;
            return;
        }
        if (d4 > 0.01) {
            nM2.cfn = 0;
            return;
        }
        ++nM2.cfn;
        if (nM2.cfn < 5) {
            return;
        }
    }

    public void d(Player player, Player player2, nM nM2, long l2) {
        if (!qh.am((Entity)player)) {
            return;
        }
        if (l2 < nM2.cdX) {
            return;
        }
        if (nM2.cdV) {
            return;
        }
        Vector vector = player.getLocation().toVector().subtract(player2.getLocation().toVector());
        vector.setY(0);
        if (vector.lengthSquared() < 0.01) {
            vector = player.getLocation().getDirection().multiply(-1);
            vector.setY(0);
        }
        vector.normalize();
        nM2.cdV = true;
        nM2.cdW = l2 + 150L;
        nM2.cdY = vector.clone();
        nM2.cdX = l2 + 350L;
        player.setSprinting(false);
        Vector vector2 = player.getVelocity();
        double d2 = vector2.getY();
        Vector vector3 = vector.multiply(0.12);
        this.a(vector2, vector3, 0.45);
        this.b(vector2, 0.215);
        vector2.setY(d2);
        player.setVelocity(vector2);
    }

    public void a(Player player, nM nM2, uf uf2) {
        if (!qh.am((Entity)player)) {
            nM2.cdV = false;
            nM2.cdY = null;
            return;
        }
        if (nM2.cdY == null) {
            return;
        }
        uf2.cancelNavigation();
        player.setSprinting(false);
        Vector vector = player.getVelocity();
        double d2 = vector.getY();
        Vector vector2 = nM2.cdY.clone().multiply(0.12);
        this.a(vector, vector2, 0.45);
        this.b(vector, 0.215);
        vector.setY(d2);
        player.setVelocity(vector);
    }

    public void c(Player player, Player player2, nM nM2, long l2, double d2, double d3) {
        double d4;
        long l3;
        if (!qh.am((Entity)player)) {
            return;
        }
        if (nM2.cdV) {
            return;
        }
        switch (nM2.wM()) {
            case 0: {
                long l4 = this.cHA.yo();
                break;
            }
            case 2: {
                long l4 = this.cHA.yq();
                break;
            }
            default: {
                long l4 = l3 = this.cHA.yp();
            }
        }
        if (l2 - nM2.cdQ > l3) {
            nM2.cdP = !nM2.cdP;
            nM2.cdQ = l2;
        }
        Vector vector = player2.getLocation().toVector().subtract(player.getLocation().toVector());
        vector.setY(0);
        if (vector.lengthSquared() < 0.01) {
            return;
        }
        vector.normalize();
        Vector vector2 = nM2.cdP ? new Vector(-vector.getZ(), 0.0, vector.getX()) : new Vector(vector.getZ(), 0.0, -vector.getX());
        double d5 = switch (nM2.wM()) {
            case 0 -> this.cHA.yl();
            case 2 -> this.cHA.yn();
            default -> this.cHA.ym();
        };
        double d6 = vector2.getX() * d5;
        double d7 = vector2.getZ() * d5;
        double d8 = d2 - d3;
        switch (nM2.wM()) {
            case 0: {
                double d9 = 0.08;
                break;
            }
            case 2: {
                double d9 = 0.14;
                break;
            }
            default: {
                double d9 = d4 = 0.11;
            }
        }
        if (d8 > 0.4) {
            d6 += vector.getX() * d4;
            d7 += vector.getZ() * d4;
        } else if (d8 < -0.2) {
            d6 -= vector.getX() * (d4 * 0.6);
            d7 -= vector.getZ() * (d4 * 0.6);
        }
        if (Math.random() < 0.15) {
            double d10 = (Math.random() - 0.5) * 0.06;
            d6 += d10;
            d7 += d10;
        }
        Vector vector3 = player.getVelocity();
        vector3.setX(d6);
        vector3.setZ(d7);
        this.b(vector3, 0.215);
        player.setVelocity(vector3);
    }

    public void e(Player player, Player player2, nM nM2, long l2) {
        long l3;
        if (!qh.am((Entity)player)) {
            return;
        }
        switch (nM2.wM()) {
            case 0: {
                long l4 = this.cHA.yu();
                break;
            }
            case 2: {
                long l4 = this.cHA.yw();
                break;
            }
            default: {
                long l4 = l3 = this.cHA.yv();
            }
        }
        if (l2 - nM2.cdQ > l3) {
            nM2.cdP = !nM2.cdP;
            nM2.cdQ = l2;
        }
        Vector vector = player2.getLocation().toVector().subtract(player.getLocation().toVector());
        vector.setY(0);
        if (vector.lengthSquared() < 0.01) {
            return;
        }
        vector.normalize();
        Vector vector2 = nM2.cdP ? new Vector(-vector.getZ(), 0.0, vector.getX()) : new Vector(vector.getZ(), 0.0, -vector.getX());
        double d2 = switch (nM2.wM()) {
            case 0 -> this.cHA.yr();
            case 2 -> this.cHA.yt();
            default -> this.cHA.ys();
        };
        double d3 = switch (nM2.wM()) {
            case 0 -> this.cHA.yx();
            case 2 -> this.cHA.yz();
            default -> this.cHA.yy();
        };
        double d4 = vector.getX() * d3 + vector2.getX() * d2;
        double d5 = vector.getZ() * d3 + vector2.getZ() * d2;
        Vector vector3 = player.getVelocity();
        vector3.setX(d4);
        vector3.setZ(d5);
        this.b(vector3, 0.215);
        player.setVelocity(vector3);
    }

    public void a(Player player, Player player2, double d2, double d3) {
        Vector vector = player2.getLocation().toVector().subtract(player.getLocation().toVector());
        vector.setY(0);
        if (vector.lengthSquared() < 0.01) {
            return;
        }
        vector.normalize();
        Vector vector2 = player.getVelocity();
        double d4 = vector2.getY();
        double d5 = d2 - d3;
        double d6 = qh.ae(d5);
        if (d6 != 0.0) {
            Vector vector3 = vector.multiply(d6);
            this.a(vector2, vector3, 0.72);
            this.b(vector2, 0.215);
        } else {
            vector2.setX(vector2.getX() * 0.35);
            vector2.setZ(vector2.getZ() * 0.35);
        }
        vector2.setY(d4);
        player.setVelocity(vector2);
    }

    public void a(Player player, Player player2, nM nM2, double d2, double d3) {
        long l2 = System.currentTimeMillis();
        Location location = this.b(player, player2, nM2, d2, l2);
        if (location == null) {
            return;
        }
        Vector vector = location.toVector().subtract(player.getLocation().toVector());
        vector.setY(0.0);
        if (vector.lengthSquared() < 1.0E-6) {
            return;
        }
        if (this.a(player.getLocation(), vector) && l2 >= nM2.cft - 120L) {
            nM2.cfs = !nM2.cfs;
            nM2.cft = l2 + 650L;
            location = this.b(player, player2, nM2, d2, l2);
            if (location == null) {
                return;
            }
            vector = location.toVector().subtract(player.getLocation().toVector());
            vector.setY(0.0);
            if (vector.lengthSquared() < 1.0E-6) {
                return;
            }
        }
        Vector vector2 = vector.normalize().multiply(d3);
        Vector vector3 = player.getVelocity();
        if (qh.am((Entity)player)) {
            this.a(vector3, vector2, 0.55);
            this.b(vector3, 0.215);
        } else {
            this.b(vector3, vector2, 0.215);
        }
        player.setVelocity(vector3);
    }

    public void a(Player player, Player player2, nM nM2, uf uf2, long l2, double d2, double d3) {
        double d4;
        long l3;
        uf2.cancelNavigation();
        boolean bl2 = qh.am((Entity)player);
        Vector vector = player.getLocation().toVector().subtract(player2.getLocation().toVector());
        vector.setY(0);
        if (vector.lengthSquared() < 0.01) {
            vector = player2.getLocation().getDirection().multiply(-1);
            vector.setY(0);
        }
        vector.normalize();
        switch (nM2.wM()) {
            case 0: {
                long l4 = 340L;
                break;
            }
            case 2: {
                long l4 = 220L;
                break;
            }
            default: {
                long l4 = l3 = 280L;
            }
        }
        if (l2 - nM2.cdQ > l3) {
            nM2.cdP = !nM2.cdP;
            nM2.cdQ = l2;
        }
        Vector vector2 = nM2.cdP ? new Vector(-vector.getZ(), 0.0, vector.getX()) : new Vector(vector.getZ(), 0.0, -vector.getX());
        boolean bl3 = nM2.cdG;
        double d5 = qh.E(bl3);
        double d6 = d4 = d2 >= d3 ? 0.03 : 0.055;
        if (bl3) {
            d4 *= 0.4;
        }
        Vector vector3 = vector.clone().multiply(d5).add(vector2.clone().multiply(d4));
        if (this.a(player.getLocation(), vector3)) {
            nM2.cdP = !nM2.cdP;
            vector2 = nM2.cdP ? new Vector(-vector.getZ(), 0.0, vector.getX()) : new Vector(vector.getZ(), 0.0, -vector.getX());
            vector3 = vector.clone().multiply(d5 * 0.9).add(vector2.clone().multiply(d4 * 0.5));
        }
        Vector vector4 = player.getVelocity();
        if (bl2 && this.b(player.getLocation(), vector3) && l2 - nM2.cfo >= 350L) {
            vector4.setY(0.42);
            player.setGravity(true);
            nM2.cfo = l2;
        }
        if (bl2) {
            this.a(vector4, vector3, 0.68);
            this.b(vector4, bl3 ? 0.12 : 0.215);
        } else {
            long l5;
            long l6 = l5 = nM2.cee ? l2 - nM2.cef : Long.MAX_VALUE;
            if (l5 >= 0L && l5 < 300L) {
                return;
            }
            this.b(vector4, vector3, bl3 ? 0.12 : 0.215);
        }
        player.setVelocity(vector4);
    }

    public void o(Player player, Player player2) {
        if (player == null || player2 == null || !player.getWorld().equals((Object)player2.getWorld())) {
            return;
        }
        Vector vector = player.getLocation().toVector().subtract(player2.getLocation().toVector()).setY(0.0);
        if (vector.lengthSquared() < 1.0E-6) {
            vector = player.getLocation().getDirection().multiply(-1.0).setY(0.0);
        }
        if (vector.lengthSquared() < 1.0E-6) {
            return;
        }
        double d2 = qh.Gz();
        Vector vector2 = vector.normalize().multiply(d2);
        Vector vector3 = player.getVelocity();
        double d3 = vector3.getY();
        if (this.a(player.getLocation(), vector2)) {
            vector3.setX(vector3.getX() * 0.25);
            vector3.setZ(vector3.getZ() * 0.25);
        } else if (qh.am((Entity)player)) {
            this.a(vector3, vector2, 0.72);
            this.b(vector3, d2);
        } else {
            this.b(vector3, vector2, d2);
        }
        vector3.setY(d3);
        player.setSprinting(false);
        player.setVelocity(vector3);
    }

    static double ae(double d2) {
        if (d2 > 0.2) {
            return 0.215;
        }
        if (d2 < -0.2) {
            return -0.19;
        }
        return 0.0;
    }

    static double E(boolean bl2) {
        return 0.215 * (bl2 ? 0.4 : 1.0);
    }

    static double Gz() {
        return 0.038000000000000006;
    }

    public void g0(Player player) {
        Vector vector = player.getVelocity();
        this.b(vector, 0.215);
        vector.setY(0.42);
        player.setGravity(true);
        player.setVelocity(vector);
    }

    public void a(Player player, Player player2, double d2, long l2) {
        if (player == null || player2 == null || l2 < 75L) {
            return;
        }
        Vector vector = player2.getLocation().toVector().subtract(player.getLocation().toVector()).setY(0.0);
        if (vector.lengthSquared() < 1.0E-6) {
            return;
        }
        double d3 = Math.max(0.7, Math.min(1.35, d2));
        Vector vector2 = vector.normalize().multiply(0.215 * d3);
        Vector vector3 = player.getVelocity();
        double d4 = vector3.getY();
        if (qh.am((Entity)player)) {
            this.a(vector3, vector2, 0.28);
            this.b(vector3, 0.215 * d3);
        } else {
            this.b(vector3, vector2, 0.215 * d3);
        }
        vector3.setY(d4);
        player.setVelocity(vector3);
    }

    private Location b(Player player, Player player2, nM nM2, double d2, long l2) {
        if (player == null || player2 == null || nM2 == null) {
            return null;
        }
        Location location = player.getLocation();
        Location location2 = player2.getLocation();
        if (l2 >= nM2.cft) {
            nM2.cfs = nM2.cdP;
            nM2.cft = l2 + 650L;
        } else {
            nM2.cft = Math.max(nM2.cft, l2 + 220L);
        }
        Vector vector = location.toVector().subtract(location2.toVector()).setY(0.0);
        double d3 = Math.sqrt(vector.getX() * vector.getX() + vector.getZ() * vector.getZ());
        if (d3 < 1.0E-4) {
            vector = this.a(location, location2, nM2);
        } else {
            vector.normalize();
        }
        Vector vector2 = nM2.cfs ? new Vector(-vector.getZ(), 0.0, vector.getX()) : new Vector(vector.getZ(), 0.0, -vector.getX());
        double d4 = Math.max(d2, 1.0);
        if (d3 < d4 * 0.7) {
            d4 += 0.18;
        }
        double d5 = d3 < d4 ? 0.65 : 0.45;
        return location2.clone().add(vector.clone().multiply(d4)).add(vector2.multiply(d5));
    }

    private void b(Vector vector, double d2) {
        double d3 = Math.sqrt(vector.getX() * vector.getX() + vector.getZ() * vector.getZ());
        if (d3 <= d2 || d3 < 1.0E-6) {
            return;
        }
        double d4 = d2 / d3;
        vector.setX(vector.getX() * d4);
        vector.setZ(vector.getZ() * d4);
    }

    private void a(Vector vector, Vector vector2, double d2) {
        double d3 = Math.max(0.0, Math.min(1.0, d2));
        double d4 = 1.0 - d3;
        vector.setX(vector.getX() * d4 + vector2.getX() * d3);
        vector.setZ(vector.getZ() * d4 + vector2.getZ() * d3);
    }

    private void b(Vector vector, Vector vector2, double d2) {
        double d3 = Math.sqrt(vector.getX() * vector.getX() + vector.getZ() * vector.getZ());
        vector.setX(vector.getX() * 0.91 + vector2.getX() * 0.08);
        vector.setZ(vector.getZ() * 0.91 + vector2.getZ() * 0.08);
        double d4 = d3 * 0.91 + 0.02;
        this.b(vector, Math.max(d2, d4));
    }

    private boolean a(Location location, Vector vector) {
        Vector vector2 = vector.clone().setY(0.0);
        if (vector2.lengthSquared() < 1.0E-6) {
            return false;
        }
        vector2.normalize().multiply(0.55);
        Location location2 = location.clone().add(vector2);
        Block block = location2.getBlock();
        Block block2 = location2.clone().add(0.0, 1.0, 0.0).getBlock();
        return block.getType().isSolid() || block2.getType().isSolid();
    }

    private boolean b(Location location, Vector vector) {
        Vector vector2 = vector.clone().setY(0.0);
        if (vector2.lengthSquared() < 1.0E-6) {
            return false;
        }
        vector2.normalize().multiply(0.6);
        Location location2 = location.clone().add(vector2);
        Block block = location2.getBlock();
        Block block2 = location2.clone().add(0.0, 1.0, 0.0).getBlock();
        Block block3 = location2.clone().add(0.0, 2.0, 0.0).getBlock();
        return block.getType().isSolid() && !block2.getType().isSolid() && !block3.getType().isSolid();
    }

    private Vector p(Player player, Player player2) {
        Vector vector;
        Vector vector2 = player.getVelocity().clone().setY(0.0);
        if (vector2.lengthSquared() > 0.0036) {
            return vector2.normalize();
        }
        if (nM.al(player2) && player.getWorld().equals((Object)player2.getWorld())) {
            vector = player.getLocation();
            Location location = player2.getLocation();
            double d2 = this.h((Location)vector, location);
            double d3 = location.getY() - vector.getY();
            if (!(!(d2 > 0.35) || d3 > 0.9 && d2 < 1.2)) {
                Vector vector3 = location.toVector().subtract(vector.toVector()).setY(0.0);
                if (vector3.lengthSquared() > 0.01) {
                    return vector3.normalize();
                }
            } else {
                return null;
            }
        }
        if ((vector = player.getLocation().getDirection().setY(0.0)).lengthSquared() > 0.01) {
            return vector.normalize();
        }
        return null;
    }

    private boolean c(Location location, Vector vector) {
        if (location == null || vector == null || vector.lengthSquared() < 1.0E-6) {
            return false;
        }
        Vector vector2 = vector.clone().setY(0.0).normalize().multiply(0.55);
        Location location2 = location.clone().add(vector2);
        Block block = location2.getBlock();
        Block block2 = location2.clone().add(0.0, 1.0, 0.0).getBlock();
        Block block3 = location2.clone().add(0.0, 2.0, 0.0).getBlock();
        if (!block.getType().isSolid() || block2.getType().isSolid() || block3.getType().isSolid()) {
            return false;
        }
        Block block4 = location2.clone().add(0.0, 0.9, 0.0).getBlock();
        return block4.getType().isSolid();
    }

    private Vector a(Location location, Location location2, nM nM2) {
        Vector vector = location2.getDirection().clone().setY(0.0);
        if (vector.lengthSquared() < 1.0E-4) {
            vector = location.getDirection().clone().setY(0.0);
        }
        if (vector.lengthSquared() < 1.0E-4) {
            vector = new Vector(1.0, 0.0, 0.0);
        }
        vector.normalize();
        return nM2.cfs ? new Vector(-vector.getZ(), 0.0, vector.getX()) : new Vector(vector.getZ(), 0.0, -vector.getX());
    }

    private double h(Location location, Location location2) {
        double d2 = location.getX() - location2.getX();
        double d3 = location.getZ() - location2.getZ();
        return Math.sqrt(d2 * d2 + d3 * d3);
    }
}

