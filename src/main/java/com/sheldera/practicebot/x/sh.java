/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.Location
 *  org.bukkit.Material
 *  org.bukkit.World
 *  org.bukkit.block.Block
 *  org.bukkit.entity.Player
 *  org.bukkit.util.BoundingBox
 *  org.bukkit.util.Vector
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.rl;
import com.sheldera.practicebot.x.sR;
import com.sheldera.practicebot.x.sS;
import com.sheldera.practicebot.x.sl;
import com.sheldera.practicebot.x.so;
import com.sheldera.practicebot.x.ud;
import java.lang.invoke.CallSite;
import java.util.HashSet;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.util.BoundingBox;
import org.bukkit.util.Vector;

final class sh {
    private static final double cVr = 0.42;
    private static final double cVs = 0.72;
    private static final double cVt = 0.91;
    private static final double cVu = 0.08;
    private final so cVv;

    sh(so so2) {
        this.cVv = so2;
    }

    private boolean ak(Block block) {
        if (block == null) {
            return true;
        }
        Material material = block.getType();
        return this.cVv.HZ().r(material) || material == Material.CRYING_OBSIDIAN || sl.aa(material);
    }

    Block a(Player player, Vector vector, World world, double d2) {
        if (player == null || world == null || vector == null || vector.lengthSquared() < 0.01) {
            return null;
        }
        Location location = player.getLocation();
        Vector vector2 = vector.clone().setY(0);
        if (vector2.lengthSquared() < 0.01) {
            return null;
        }
        vector2.normalize();
        Location location2 = location.clone().add(vector2.multiply(d2));
        int n2 = location2.getBlockX();
        int n3 = location2.getBlockZ();
        if (n2 == location.getBlockX() && n3 == location.getBlockZ()) {
            return null;
        }
        return this.cVv.HZ().c(world, n2, location.getBlockY(), n3);
    }

    boolean l(Player player, Block block) {
        if (player == null || block == null) {
            return false;
        }
        BoundingBox boundingBox = this.al(block);
        if (boundingBox == null) {
            return false;
        }
        double d2 = boundingBox.getMaxY();
        double d3 = d2 - player.getLocation().getY();
        if (d3 < 0.3 || d3 > 1.0) {
            return false;
        }
        Location location = this.a(block, boundingBox);
        return location != null && this.i(player, location);
    }

    boolean a(Player player, Vector vector, World world) {
        rl rl2 = this.cVv.HZ();
        if (!rl2.C(player)) {
            return false;
        }
        Block block = this.a(player, vector, world, 0.35);
        return block != null && rl2.r(block.getType()) && this.l(player, block);
    }

    boolean ad(Player player, Player player2) {
        if (player == null || player2 == null) {
            return false;
        }
        if (!player2.isOnGround()) {
            return false;
        }
        double d2 = player2.getLocation().getY() - player.getLocation().getY();
        return d2 >= 0.55 && d2 <= 1.35;
    }

    boolean am(Player player, Player player2) {
        if (player == null || player2 == null) {
            return false;
        }
        if (!player2.isOnGround()) {
            return false;
        }
        double d2 = player2.getLocation().getY() - player.getLocation().getY();
        return d2 > 1.35;
    }

    boolean b(Player player, Vector vector, World world) {
        rl rl2 = this.cVv.HZ();
        if (vector == null || vector.lengthSquared() < 0.01) {
            return false;
        }
        if (world == null || !rl2.C(player)) {
            return false;
        }
        Vector vector2 = vector.clone().setY(0);
        if (vector2.lengthSquared() < 0.01) {
            return false;
        }
        vector2.normalize();
        Block block = this.a(player, vector2, world, 0.5);
        if (block == null) {
            return false;
        }
        if (this.ak(block)) {
            return false;
        }
        return this.l(player, block);
    }

    Location ae(Block block) {
        if (block == null) {
            return null;
        }
        BoundingBox boundingBox = this.al(block);
        return boundingBox == null ? null : this.a(block, boundingBox);
    }

    Location b(Player player, Block block, Vector vector) {
        Location location = this.ae(block);
        BoundingBox boundingBox = this.al(block);
        if (location == null || boundingBox == null || vector == null) {
            return location;
        }
        Vector vector2 = vector.clone().setY(0.0);
        if (vector2.lengthSquared() < 0.01) {
            return location;
        }
        vector2.normalize();
        double d2 = boundingBox.getMaxX() - boundingBox.getMinX();
        double d3 = boundingBox.getMaxZ() - boundingBox.getMinZ();
        if (d2 >= 0.9 && d3 >= 0.9) {
            location.subtract(vector2.multiply(0.12));
            double d4 = 0.31;
            location.setX(Math.max(boundingBox.getMinX() + d4, Math.min(boundingBox.getMaxX() - d4, location.getX())));
            location.setZ(Math.max(boundingBox.getMinZ() + d4, Math.min(boundingBox.getMaxZ() - d4, location.getZ())));
        }
        return location;
    }

    private BoundingBox al(Block block) {
        if (block == null || block.isPassable()) {
            return null;
        }
        BoundingBox boundingBox = null;
        double d2 = -1.7976931348623157E308;
        double d3 = -1.0;
        for (BoundingBox boundingBox2 : block.getCollisionShape().getBoundingBoxes()) {
            BoundingBox boundingBox3 = boundingBox2.clone().shift((double)block.getX(), (double)block.getY(), (double)block.getZ());
            double d4 = (boundingBox3.getMaxX() - boundingBox3.getMinX()) * (boundingBox3.getMaxZ() - boundingBox3.getMinZ());
            if (!(boundingBox3.getMaxY() > d2 + 1.0E-6) && (!(Math.abs(boundingBox3.getMaxY() - d2) <= 1.0E-6) || !(d4 > d3))) continue;
            boundingBox = boundingBox3;
            d2 = boundingBox3.getMaxY();
            d3 = d4;
        }
        return boundingBox;
    }

    private Location a(Block block, BoundingBox boundingBox) {
        if (block == null || boundingBox == null) {
            return null;
        }
        return new Location(block.getWorld(), (boundingBox.getMinX() + boundingBox.getMaxX()) * 0.5, boundingBox.getMaxY(), (boundingBox.getMinZ() + boundingBox.getMaxZ()) * 0.5);
    }

    private boolean i(Player player, Location location) {
        if (player == null || location == null || location.getWorld() == null) {
            return false;
        }
        BoundingBox boundingBox = player.getBoundingBox();
        double d2 = Math.max(0.25, (boundingBox.getMaxX() - boundingBox.getMinX()) * 0.5);
        double d3 = Math.max(0.25, (boundingBox.getMaxZ() - boundingBox.getMinZ()) * 0.5);
        double d4 = Math.max(1.75, boundingBox.getMaxY() - boundingBox.getMinY());
        BoundingBox boundingBox2 = new BoundingBox(location.getX() - d2 + 0.01, location.getY() + 0.001, location.getZ() - d3 + 0.01, location.getX() + d2 - 0.01, location.getY() + d4, location.getZ() + d3 - 0.01);
        World world = location.getWorld();
        for (int i2 = (int)Math.floor(boundingBox2.getMinX()); i2 <= (int)Math.floor(boundingBox2.getMaxX()); ++i2) {
            for (int i3 = (int)Math.floor(boundingBox2.getMinY()); i3 <= (int)Math.floor(boundingBox2.getMaxY()); ++i3) {
                for (int i4 = (int)Math.floor(boundingBox2.getMinZ()); i4 <= (int)Math.floor(boundingBox2.getMaxZ()); ++i4) {
                    Block block = this.cVv.HZ().c(world, i2, i3, i4);
                    if (block.isPassable()) continue;
                    for (BoundingBox boundingBox3 : block.getCollisionShape().getBoundingBoxes()) {
                        if (!boundingBox3.clone().shift((double)i2, (double)i3, (double)i4).overlaps(boundingBox2)) continue;
                        return false;
                    }
                }
            }
        }
        return true;
    }

    Block a(Player player, Player player2, Vector vector, World world) {
        double[] dArray;
        double[] dArray2;
        rl rl2 = this.cVv.HZ();
        if (player == null || player2 == null || world == null || vector == null || vector.lengthSquared() < 0.01) {
            return null;
        }
        if (!rl2.C(player)) {
            return null;
        }
        double d2 = player2.getLocation().getY() - player.getLocation().getY();
        if (this.cVv.d(player, vector) || rl2.d(player, vector, world)) {
            return null;
        }
        Location location = player.getLocation();
        Location location2 = player2.getLocation();
        Vector vector2 = location2.toVector().subtract(location.toVector()).setY(0);
        if (vector2.lengthSquared() < 0.04) {
            return null;
        }
        boolean bl2 = player2.isOnGround() && d2 >= 0.55 && d2 <= 1.35;
        Vector vector3 = vector2.clone().normalize();
        Vector vector4 = new Vector(-vector3.getZ(), 0.0, vector3.getX());
        double d3 = vector2.lengthSquared();
        Block block = null;
        double d4 = Double.MAX_VALUE;
        HashSet<CallSite> hashSet = new HashSet<CallSite>();
        double d5 = player.getVelocity().clone().setY(0.0).length();
        if (d5 > 0.2) {
            double[] dArray3 = new double[5];
            dArray3[0] = 0.35;
            dArray3[1] = 0.5;
            dArray3[2] = 0.65;
            dArray3[3] = 0.8;
            dArray2 = dArray3;
            dArray3[4] = 0.95;
        } else {
            double[] dArray4 = new double[4];
            dArray4[0] = 0.35;
            dArray4[1] = 0.5;
            dArray4[2] = 0.65;
            dArray2 = dArray4;
            dArray4[3] = 0.8;
        }
        double[] dArray5 = dArray2;
        for (double d6 : dArray = new double[]{0.0, 18.0, -18.0, 32.0, -32.0}) {
            Vector vector5 = rl2.d(vector.clone(), Math.toRadians(d6));
            for (double d7 : dArray5) {
                boolean bl3;
                Vector vector6;
                Location location3;
                String string;
                Block block2 = this.a(player, vector5, world, d7);
                if (block2 == null || !hashSet.add((CallSite)((Object)(string = block2.getX() + ":" + block2.getY() + ":" + block2.getZ()))) || this.ak(block2) || !this.l(player, block2) || (location3 = this.ae(block2)) == null || (vector6 = location3.toVector().subtract(location.toVector()).setY(0)).lengthSquared() < 0.04) continue;
                Vector vector7 = vector6.clone().normalize();
                double d8 = vector7.dot(vector3);
                double d9 = Math.abs(vector6.dot(vector4));
                boolean bl4 = bl3 = d8 > 0.86 && vector6.lengthSquared() <= d3 + 0.15;
                if (d8 < 0.78 || d9 > 0.85 || !bl2 && !bl3) continue;
                double d10 = Math.sqrt(vector6.lengthSquared());
                double d11 = d9 * 3.0 + Math.abs(d10 - 0.85) + (1.0 - d8) * 2.5 + Math.abs(d6) * 0.004;
                if (!bl3) {
                    d11 += 0.4;
                }
                if (block != null && !(d11 < d4)) continue;
                block = block2;
                d4 = d11;
            }
        }
        return block;
    }

    Vector a(Player player, Block block, Vector vector) {
        if (player == null || block == null) {
            return vector == null ? new Vector(1, 0, 0) : vector.clone().setY(0).normalize();
        }
        Location location = this.ae(block);
        if (location == null) {
            return vector == null ? new Vector(1, 0, 0) : vector.clone().setY(0).normalize();
        }
        Vector vector2 = location.toVector().subtract(player.getLocation().toVector()).setY(0);
        if (vector2.lengthSquared() < 0.01) {
            return vector == null ? new Vector(1, 0, 0) : vector.clone().setY(0).normalize();
        }
        return vector2.normalize();
    }

    Vector a(Player player, Vector vector) {
        Vector vector2;
        Vector vector3 = vector2 = vector == null ? new Vector(1, 0, 0) : vector.clone().setY(0);
        if (vector2.lengthSquared() < 0.01) {
            vector2 = player.getLocation().getDirection().setY(0);
        }
        if (vector2.lengthSquared() < 0.01) {
            vector2 = new Vector(1, 0, 0);
        }
        vector2.normalize();
        return sh.b(player.getVelocity(), vector2);
    }

    boolean a(Block block, sR sR2, long l2) {
        rl rl2 = this.cVv.HZ();
        if (block == null || sR2 == null || l2 >= sR2.det || sR2.des == null) {
            return false;
        }
        Location location = this.ae(block);
        if (location == null || location.getWorld() == null || sR2.des.getWorld() == null) {
            return false;
        }
        if (!location.getWorld().equals((Object)sR2.des.getWorld())) {
            return false;
        }
        return Math.abs(location.getY() - sR2.des.getY()) < 0.6 && rl2.h(location, sR2.des) < 0.35;
    }

    boolean c(Player player, Block block, Vector vector) {
        if (player == null || block == null || vector == null || vector.lengthSquared() < 0.01) {
            return false;
        }
        if (!this.cVv.HZ().C(player)) {
            return false;
        }
        Location location = this.ae(block);
        if (location == null) {
            return false;
        }
        Vector vector2 = vector.clone().setY(0).normalize();
        Vector vector3 = location.toVector().subtract(player.getLocation().toVector()).setY(0);
        double d2 = vector3.dot(vector2);
        Vector vector4 = new Vector(-vector2.getZ(), 0.0, vector2.getX());
        double d3 = Math.abs(vector3.dot(vector4));
        if (d2 < 0.45 || d2 > 1.15) {
            return false;
        }
        return !(d3 > 0.34);
    }

    void ac(sR sR2) {
        if (sR2 == null) {
            return;
        }
        sR2.del = false;
        sR2.dem = null;
        sR2.den = null;
        sR2.deo = 0L;
        sR2.dep = 0;
        sR2.deq = Integer.MIN_VALUE;
        sR2.der = 0.0;
        if (sR2.dcR == sS.STEP) {
            sR2.dcR = sS.IDLE;
            sR2.dcS = 0L;
        }
    }

    void s(sR sR2, long l2) {
        if (sR2 == null) {
            return;
        }
        if (sR2.den != null) {
            sR2.des = sR2.den.clone();
            sR2.det = l2 + 650L;
        }
        this.ac(sR2);
    }

    void f(Player player, sR sR2, long l2) {
        boolean bl2;
        rl rl2 = this.cVv.HZ();
        if (player == null || sR2 == null) {
            return;
        }
        boolean bl3 = bl2 = player.getLocation().getY() >= sR2.der + 0.45;
        if (!bl2 && sR2.den != null && sR2.den.getWorld() != null && sR2.den.getWorld().equals((Object)player.getWorld())) {
            boolean bl4 = bl2 = rl2.h(player.getLocation(), sR2.den) < 0.85 && player.getLocation().getY() >= sR2.den.getY() - 0.35;
        }
        if (!bl2) {
            this.s(sR2, l2);
            return;
        }
        sR2.des = null;
        sR2.det = 0L;
        sR2.ddG = l2;
        sR2.ddF = player.getLocation().clone();
        player.setJumping(false);
        this.ac(sR2);
    }

    boolean e(Player player, sR sR2, long l2) {
        boolean bl2;
        if (player == null || sR2 == null || !sR2.del) {
            return false;
        }
        int n2 = Bukkit.getCurrentTick();
        if (sR2.deq != n2) {
            sR2.deq = n2;
            ++sR2.dep;
        }
        this.j(player, sR2);
        boolean bl3 = sR2.dep > 20 || sR2.deo > 0L && l2 - sR2.deo > 1200L;
        boolean bl4 = bl2 = player.getLocation().getY() < sR2.der - 0.75;
        if (bl3 || bl2) {
            player.setJumping(false);
            this.s(sR2, l2);
            return false;
        }
        return true;
    }

    void j(Player player, sR sR2) {
        Vector vector;
        if (player == null || sR2 == null || sR2.dem == null || sR2.dem.lengthSquared() < 0.01 || sR2.cew || sR2.dae || sR2.ddC) {
            return;
        }
        Vector vector2 = sR2.dem.clone().setY(0);
        if (vector2.lengthSquared() < 0.01) {
            return;
        }
        vector2.normalize();
        Vector vector3 = vector2.clone();
        if (sR2.den != null && sR2.den.getWorld() != null && sR2.den.getWorld().equals((Object)player.getWorld()) && (vector = sR2.den.toVector().subtract(player.getLocation().toVector()).setY(0.0)).lengthSquared() > 0.04 && vector.dot(vector2) > 0.02) {
            vector3 = vector;
        }
        if (vector3.lengthSquared() < 0.01) {
            vector3 = vector2.clone();
        }
        vector3.normalize();
        player.setVelocity(sh.c(player.getVelocity(), vector3));
    }

    boolean a(ud ud2, Player player, Block block, Vector vector, sR sR2, long l2) {
        rl rl2 = this.cVv.HZ();
        if (player == null || block == null) {
            return false;
        }
        Location location = this.b(player, block, vector);
        if (location == null) {
            return false;
        }
        Vector vector2 = this.a(player, block, vector);
        if (vector2.lengthSquared() < 0.01) {
            return false;
        }
        this.cVv.a(ud2, sR2, sS.STEP, l2);
        player.setSprinting(true);
        Vector vector3 = new Vector(-vector2.getZ(), 0.0, vector2.getX());
        Vector vector4 = player.getVelocity();
        Vector vector5 = vector4.clone().setY(0);
        double d2 = vector5.dot(vector2);
        double d3 = vector5.dot(vector3);
        double d4 = rl2.h(player.getLocation(), location);
        double d5 = d4 > 0.9 ? 0.215 : 0.15;
        double d6 = d2 * 0.28 + d5 * 0.72;
        d6 = Math.max(0.0, Math.min(0.215, d6));
        double d7 = d3 * 0.28;
        Vector vector6 = vector2.clone().multiply(d6).add(vector3.multiply(d7));
        vector4.setX(vector6.getX());
        vector4.setZ(vector6.getZ());
        player.setVelocity(vector4);
        sR2.cZA = l2;
        sR2.ddG = l2;
        sR2.deu = null;
        sR2.dev = 0L;
        return true;
    }

    private static void c(Vector vector, Vector vector2, double d2) {
        double d3 = 1.0 - d2;
        vector.setX(vector.getX() * d3 + vector2.getX() * d2);
        vector.setZ(vector.getZ() * d3 + vector2.getZ() * d2);
    }

    private static double q(Vector vector) {
        return Math.sqrt(vector.getX() * vector.getX() + vector.getZ() * vector.getZ());
    }

    private static void c(Vector vector, double d2) {
        double d3 = sh.q(vector);
        if (d3 <= d2 || d3 < 1.0E-6) {
            return;
        }
        double d4 = d2 / d3;
        vector.setX(vector.getX() * d4);
        vector.setZ(vector.getZ() * d4);
    }

    static Vector b(Vector vector, Vector vector2) {
        Vector vector3 = vector.clone();
        Vector vector4 = vector2.clone().setY(0.0).normalize().multiply(0.215);
        sh.c(vector3, vector4, 0.72);
        sh.c(vector3, 0.215);
        vector3.setY(0.42);
        return vector3;
    }

    static Vector c(Vector vector, Vector vector2) {
        Vector vector3 = vector.clone();
        double d2 = sh.q(vector3);
        Vector vector4 = vector2.clone().setY(0.0).normalize().multiply(0.215);
        vector3.setX(vector3.getX() * 0.91 + vector4.getX() * 0.08);
        vector3.setZ(vector3.getZ() * 0.91 + vector4.getZ() * 0.08);
        double d3 = d2 * 0.91 + 0.02;
        sh.c(vector3, Math.max(0.215, d3));
        return vector3;
    }

    boolean b(Player player, Vector vector) {
        rl rl2 = this.cVv.HZ();
        if (vector == null || vector.lengthSquared() < 0.01) {
            return false;
        }
        if (!rl2.C(player)) {
            return false;
        }
        Location location = player.getLocation();
        World world = location.getWorld();
        if (world == null) {
            return false;
        }
        Vector vector2 = vector.clone().setY(0);
        if (vector2.lengthSquared() < 0.01) {
            return false;
        }
        vector2.normalize();
        Vector vector3 = player.getVelocity();
        double d2 = Math.sqrt(vector3.getX() * vector3.getX() + vector3.getZ() * vector3.getZ());
        if (d2 > 0.42) {
            return false;
        }
        Block block = this.a(player, vector2, world, 0.35);
        if (block == null) {
            return false;
        }
        if (this.ak(block)) {
            return false;
        }
        return this.l(player, block);
    }

    Block c(Player player, Vector vector, World world) {
        double[] dArray;
        double[] dArray2;
        rl rl2 = this.cVv.HZ();
        if (!rl2.C(player)) {
            return null;
        }
        Vector vector2 = vector.clone().setY(0);
        if (vector2.lengthSquared() < 0.01) {
            return null;
        }
        vector2.normalize();
        double d2 = player.getVelocity().clone().setY(0.0).length();
        if (d2 > 0.2) {
            double[] dArray3 = new double[5];
            dArray3[0] = 0.35;
            dArray3[1] = 0.5;
            dArray3[2] = 0.65;
            dArray3[3] = 0.8;
            dArray2 = dArray3;
            dArray3[4] = 0.95;
        } else {
            double[] dArray4 = new double[4];
            dArray4[0] = 0.35;
            dArray4[1] = 0.5;
            dArray4[2] = 0.65;
            dArray2 = dArray4;
            dArray4[3] = 0.8;
        }
        for (double d3 : dArray = dArray2) {
            Block block = this.a(player, vector2, world, d3);
            if (block == null || !block.getType().isSolid() || this.ak(block) || !this.l(player, block)) continue;
            return block;
        }
        return null;
    }
}

