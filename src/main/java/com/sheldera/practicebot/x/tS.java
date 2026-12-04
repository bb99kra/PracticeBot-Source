/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.Material
 *  org.bukkit.World
 *  org.bukkit.block.Block
 *  org.bukkit.entity.Player
 *  org.bukkit.util.Vector
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.tT;
import com.sheldera.practicebot.x.tU;
import com.sheldera.practicebot.x.tV;
import com.sheldera.practicebot.x.tW;
import com.sheldera.practicebot.x.tX;
import com.sheldera.practicebot.x.tY;
import com.sheldera.practicebot.x.tZ;
import com.sheldera.practicebot.x.ua;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.PriorityQueue;
import java.util.concurrent.atomic.AtomicLong;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.util.Vector;

public final class tS {
    private static final int dnK = 112;
    private static final int dnL = 7;
    private static final int dnM = 3;
    private static final int dnN = 3;
    private static final int dnO = 64;
    private static final int dnP = 4;
    private static final int dnQ = 6;
    private static final long dnR = 950L;
    private static final long dnS = 250L;
    private static final long dnT = 650L;
    private static final double dnU = 0.0256;
    private static final double dnV = 0.2304;
    private static final int[][] dnW = new int[][]{{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
    private static final double[] dnX = new double[]{35.0, -35.0, 60.0, -60.0, 90.0, -90.0, 125.0, -125.0, 180.0};
    private static final double[] dnY = new double[]{0.78, 1.35, 1.9, 2.35};
    private static final AtomicLong dnZ = new AtomicLong(-1L);

    public tU a(Player player, Location location, tY tY2, tV tV2, long l2) {
        return this.a(player, location, tY2, tV2, l2, null);
    }

    public tU a(Player player, Location location, Vector vector, tY tY2, tV tV2, long l2) {
        if (vector == null || vector.lengthSquared() < 1.0E-8) {
            return this.NH();
        }
        return this.a(player, location, tY2, tV2, l2, vector.clone().setY(0.0).normalize());
    }

    private tU a(Player player, Location location, tY tY2, tV tV2, long l2, Vector vector) {
        tU tU2;
        tU tU3;
        boolean bl2;
        boolean bl3;
        if (player == null || location == null || tY2 == null || tV2 == null || location.getWorld() == null || !location.getWorld().equals((Object)player.getWorld())) {
            return this.NH();
        }
        this.a(player, tY2);
        Location location2 = player.getLocation();
        Vector vector2 = location.toVector().subtract(location2.toVector()).setY(0.0);
        boolean bl4 = bl3 = Math.abs(location.getY() - location2.getY()) >= 0.75;
        if (vector2.lengthSquared() < 1.0E-8 && !bl3) {
            this.b(tY2);
            return new tU(new Vector(), false, false, tW.DIRECT);
        }
        if (vector2.lengthSquared() < 1.0E-8 && (vector2 = location2.getDirection().setY(0.0)).lengthSquared() < 1.0E-8) {
            vector2 = new Vector((double)tY2.dov, 0.0, 0.0);
        }
        vector2.normalize();
        boolean bl5 = this.a(location2, tY2, l2);
        if (bl5) {
            this.b(tY2);
            ++tY2.dou;
            tY2.dov *= -1;
            tY2.cAs = l2 + Math.min(1250L, 500L + (long)tY2.dou * 175L);
            tY2.dor = 0L;
        }
        tZ tZ2 = this.b(player, vector2, tV2, 0.78);
        boolean bl6 = bl2 = !bl3 && tZ2 != tZ.BLOCKED && tZ2 != tZ.DROP && this.a(player, vector2, tV2, 2.35);
        if (!bl5 && bl2 && tY2.don.isEmpty()) {
            tY2.dou = Math.max(0, tY2.dou - 1);
            return new tU(vector2, tZ2 == tZ.JUMP, false, tW.DIRECT);
        }
        if (!this.a(tY2, location, vector, l2)) {
            this.b(tY2);
        }
        if (!((tU3 = this.a(player, tY2, tV2)) == null || bl2 && tY2.don.size() <= 1)) {
            return tU3;
        }
        if (bl2 && tU3 != null) {
            this.b(tY2);
            return new tU(vector2, tZ2 == tZ.JUMP, false, tW.DIRECT);
        }
        if (l2 >= tY2.dor && tS.bw(l2)) {
            tY2.dor = l2 + 250L + Math.floorMod((long)player.getEntityId() * 37L, 151L);
            if (this.a(player, location, tY2, tV2, vector, l2) && (tU2 = this.a(player, tY2, tV2)) != null) {
                return new tU(tU2.NK(), tU2.NL(), tU2.NM(), true, tW.LOCAL_ROUTE);
            }
        }
        if ((tU2 = this.a(player, vector2, vector, tY2, tV2, bl5, l2)).NJ()) {
            return tU2;
        }
        return this.NH();
    }

    public void a(tY tY2) {
        if (tY2 == null) {
            return;
        }
        tY2.reset();
    }

    private void a(Player player, tY tY2) {
        if (tY2.dov != 0) {
            return;
        }
        tY2.dov = (player.getUniqueId().hashCode() & 1) == 0 ? 1 : -1;
    }

    private boolean a(Location location, tY tY2, long l2) {
        double d2;
        if (tY2.dos == null || tY2.dos.getWorld() == null || !tY2.dos.getWorld().equals((Object)location.getWorld())) {
            tY2.dos = location.clone();
            tY2.dot = l2;
            return false;
        }
        double d3 = location.getX() - tY2.dos.getX();
        tT tT2 = tY2.don.peekFirst();
        boolean bl2 = tT2 != null && Math.abs((double)tT2.Gq() - tY2.dos.getY()) >= 0.35 || tY2.dop != null && Math.abs(tY2.dop.getY() - location.getY()) >= 0.75;
        double d4 = 0.0;
        if (bl2) {
            d2 = tT2 != null ? (double)tT2.Gq() : tY2.dop.getY();
            double d5 = Math.signum(d2 - tY2.dos.getY());
            d4 = Math.max(0.0, (location.getY() - tY2.dos.getY()) * d5);
        }
        if (d3 * d3 + d4 * d4 + (d2 = location.getZ() - tY2.dos.getZ()) * d2 >= 0.0256) {
            tY2.dos = location.clone();
            tY2.dot = l2;
            tY2.dou = 0;
            return false;
        }
        if (l2 - tY2.dot < 650L) {
            return false;
        }
        tY2.dos = location.clone();
        tY2.dot = l2;
        return true;
    }

    private boolean a(tY tY2, Location location, Vector vector, long l2) {
        double d2;
        if (tY2.don.isEmpty() || tY2.doo == null || !tY2.doo.equals(location.getWorld().getUID()) || tY2.dop == null || l2 >= tY2.doq) {
            return false;
        }
        if (vector == null ? tY2.dow != null : tY2.dow == null || tY2.dow.dot(vector) < 0.94) {
            return false;
        }
        double d3 = location.getX() - tY2.dop.getX();
        return d3 * d3 + (d2 = location.getZ() - tY2.dop.getZ()) * d2 <= 9.0 && Math.abs(location.getY() - tY2.dop.getY()) <= 1.5;
    }

    private tU a(Player player, tY tY2, tV tV2) {
        Location location = player.getLocation();
        while (!tY2.don.isEmpty()) {
            boolean bl2;
            double d2;
            tT tT2 = tY2.don.peekFirst();
            double d3 = (double)tT2.Gp() + 0.5 - location.getX();
            if (d3 * d3 + (d2 = (double)tT2.Gr() + 0.5 - location.getZ()) * d2 <= 0.2304 && Math.abs((double)tT2.Gq() - location.getY()) <= 0.65) {
                tY2.don.removeFirst();
                continue;
            }
            Vector vector = new Vector(d3, 0.0, d2);
            if (vector.lengthSquared() < 1.0E-8) {
                tY2.don.removeFirst();
                continue;
            }
            vector.normalize();
            tZ tZ2 = this.b(player, vector, tV2, 0.78);
            boolean bl3 = bl2 = tV2.maximumControlledDrop > 1 && (double)tT2.Gq() < location.getY() - 0.35;
            if (tZ2 == tZ.BLOCKED || tZ2 == tZ.DROP && !bl2) {
                this.b(tY2);
                return null;
            }
            boolean bl4 = (double)tT2.Gq() > location.getY() + 0.35 || tZ2 == tZ.JUMP;
            return new tU(vector, bl4, bl2, true, tW.CACHED_ROUTE);
        }
        this.b(tY2);
        return null;
    }

    private boolean a(Player player, Location location, tY tY2, tV tV2, Vector vector, long l2) {
        Object object;
        World world = player.getWorld();
        Location location2 = player.getLocation();
        tT tT2 = new tT(location2.getBlockX(), location2.getBlockY(), location2.getBlockZ());
        PriorityQueue<tX> priorityQueue = new PriorityQueue<tX>(Comparator.comparingDouble(tX::NS).thenComparingInt(tX::NT));
        HashMap<tT, tX> hashMap = new HashMap<tT, tX>();
        int n2 = 0;
        tX tX2 = new tX(tT2, null, 0.0, this.a(tT2, location), n2++);
        priorityQueue.add(tX2);
        hashMap.put(tT2, tX2);
        Object object2 = tX2;
        double d2 = this.a(tT2, location);
        int n3 = 0;
        while (!priorityQueue.isEmpty() && n3++ < 112) {
            object = priorityQueue.poll();
            if (hashMap.get(((tX)object).NP()) != object) continue;
            double d3 = this.a(((tX)object).NP(), location);
            if (d3 + 0.001 < d2 || Math.abs(d3 - d2) < 0.001 && ((tX)object).NR() < ((tX)object2).NR()) {
                object2 = object;
                d2 = d3;
            }
            if (d3 <= 1.15) {
                object2 = object;
                break;
            }
            for (int[] nArray : this.a(((tX)object).NP(), location, tY2.dov)) {
                tT tT3;
                if (!this.a(nArray[0], nArray[1], vector) || (tT3 = this.a(world, ((tX)object).NP(), nArray[0], nArray[1], tT2, location, tV2)) == null) continue;
                int n4 = Math.max(Math.abs(tT3.Gp() - tT2.Gp()), Math.abs(tT3.Gr() - tT2.Gr()));
                int n5 = Math.max(3, tV2.maximumControlledDrop);
                if (n4 > 7 || Math.abs(tT3.Gq() - tT2.Gq()) > n5) continue;
                double d4 = 1.0 + (double)Math.abs(tT3.Gq() - ((tX)object).NP().Gq()) * 0.35;
                double d5 = ((tX)object).NR() + d4;
                tX tX3 = (tX)hashMap.get(tT3);
                if (tX3 != null && tX3.NR() <= d5) continue;
                tX tX4 = new tX(tT3, (tX)object, d5, d5 + this.a(tT3, location) * 0.78, n2++);
                hashMap.put(tT3, tX4);
                priorityQueue.add(tX4);
            }
        }
        if (object2 == tX2) {
            return false;
        }
        object = new ArrayDeque();
        for (tX tX5 = object2; tX5 != null && tX5 != tX2; tX5 = tX5.NQ()) {
            ((ArrayDeque)object).addFirst(tX5.NP());
        }
        if (((ArrayDeque)object).isEmpty()) {
            return false;
        }
        tY2.don.clear();
        tY2.don.addAll((Collection<tT>)object);
        tY2.doo = world.getUID();
        tY2.dop = location.clone();
        tY2.dow = vector == null ? null : vector.clone();
        tY2.doq = l2 + (tV2 == tV.UHC_MLG ? 2400L : 950L);
        tY2.cAs = Math.max(tY2.cAs, l2 + 450L);
        return true;
    }

    private int[][] a(tT tT2, Location location, int n2) {
        double d2;
        double d3 = location.getX() - ((double)tT2.Gp() + 0.5);
        double d4 = d3 * d3 + (d2 = location.getZ() - ((double)tT2.Gr() + 0.5)) * d2;
        if (d4 > 1.0E-8) {
            double d5 = 1.0 / Math.sqrt(d4);
            d3 *= d5;
            d2 *= d5;
        }
        int[][] nArray = (int[][])dnW.clone();
        for (int i2 = 1; i2 < nArray.length; ++i2) {
            int[] nArray2;
            double d6;
            int[] nArray3 = nArray[i2];
            double d7 = this.a(nArray3[0], nArray3[1], d3, d2, n2);
            for (int i3 = i2; i3 > 0 && !(d7 <= (d6 = this.a((nArray2 = nArray[i3 - 1])[0], nArray2[1], d3, d2, n2))); --i3) {
                nArray[i3] = nArray2;
            }
            nArray[i3] = nArray3;
        }
        return nArray;
    }

    private double a(int n2, int n3, double d2, double d3, int n4) {
        double d4 = (double)n2 * d2 + (double)n3 * d3;
        double d5 = d2 * (double)n3 - d3 * (double)n2;
        return d4 * 3.0 + d5 * (double)n4 * 0.08;
    }

    private tT a(World world, tT tT2, int n2, int n3, tT tT3, Location location, tV tV2) {
        int n4;
        int n5 = tT2.Gp() + n2;
        if (!this.c(world, n5, n4 = tT2.Gr() + n3)) {
            return null;
        }
        tT tT4 = new tT(n5, tT2.Gq(), n4);
        if (this.a(world, tT4, tV2)) {
            return tT4;
        }
        tT tT5 = new tT(n5, tT2.Gq() + 1, n4);
        if (tT2.Gq() + 1 - tT3.Gq() <= 3 && this.a(world.getBlockAt(tT2.Gp(), tT2.Gq() + 2, tT2.Gr()), tV2) && this.a(world, tT5, tV2)) {
            return tT5;
        }
        boolean bl2 = location.getY() <= (double)tT2.Gq() - 0.75;
        int n6 = tV2 == tV.CART || bl2 ? tV2.maximumControlledDrop : 1;
        for (int i2 = 1; i2 <= n6; ++i2) {
            tT tT6 = new tT(n5, tT2.Gq() - i2, n4);
            int n7 = Math.max(3, tV2.maximumControlledDrop);
            if (tT3.Gq() - tT6.Gq() > n7) break;
            if (!this.a(world, tT6, tV2) || tV2 == tV.UHC_MLG && !this.a(world, tT6)) continue;
            return tT6;
        }
        return null;
    }

    private boolean a(World world, tT tT2) {
        Block block = world.getBlockAt(tT2.Gp(), tT2.Gq(), tT2.Gr());
        return block.getType() == Material.WATER || block.isReplaceable();
    }

    private boolean a(World world, tT tT2, tV tV2) {
        if (!this.c(world, tT2.Gp(), tT2.Gr())) {
            return false;
        }
        Block block = world.getBlockAt(tT2.Gp(), tT2.Gq(), tT2.Gr());
        Block block2 = world.getBlockAt(tT2.Gp(), tT2.Gq() + 1, tT2.Gr());
        Block block3 = world.getBlockAt(tT2.Gp(), tT2.Gq() - 1, tT2.Gr());
        return this.a(block, tV2) && this.a(block2, tV2) && this.ao(block3);
    }

    private tU a(Player player, Vector vector, Vector vector2, tY tY2, tV tV2, boolean bl2, long l2) {
        Vector vector3 = null;
        tZ tZ2 = tZ.BLOCKED;
        double d2 = Double.NEGATIVE_INFINITY;
        for (double d3 : dnX) {
            tZ tZ3;
            Vector vector4 = this.h(vector, d3 * (double)tY2.dov);
            if (!this.a(vector4.getX(), vector4.getZ(), vector2) || (tZ3 = this.b(player, vector4, tV2, 0.78)) == tZ.BLOCKED || tZ3 == tZ.DROP) continue;
            tZ tZ4 = this.b(player, vector4, tV2, 1.45);
            double d4 = vector4.dot(vector);
            double d5 = vector.getX() * vector4.getZ() - vector.getZ() * vector4.getX();
            double d6 = d4 * (bl2 ? 1.4 : 3.2) + d5 * (double)tY2.dov * 0.8 + (tZ4 == tZ.SAFE ? 3.0 : (tZ4 == tZ.JUMP ? 2.2 : 0.0)) + (tZ3 == tZ.JUMP ? 0.25 : 0.75);
            if (bl2 && d4 < 0.1) {
                d6 += 1.2;
            }
            if (!(d6 > d2)) continue;
            d2 = d6;
            vector3 = vector4;
            tZ2 = tZ3;
        }
        if (vector3 == null) {
            return this.NH();
        }
        tY2.cAs = Math.max(tY2.cAs, l2 + 350L);
        tW tW2 = vector3.dot(vector) < -0.15 ? tW.ESCAPE : tW.WALL_FOLLOW;
        return new tU(vector3, tZ2 == tZ.JUMP, true, tW2);
    }

    private boolean a(double d2, double d3, Vector vector) {
        if (vector == null) {
            return true;
        }
        return ua.c(vector.getX(), vector.getZ(), d2, d3);
    }

    private boolean a(Player player, Vector vector, tV tV2, double d2) {
        for (int i2 = 0; i2 < dnY.length; ++i2) {
            double d3 = i2 == dnY.length - 1 ? d2 : dnY[i2];
            tZ tZ2 = this.b(player, vector, tV2, d3);
            if (tZ2 != tZ.BLOCKED && tZ2 != tZ.DROP) continue;
            return false;
        }
        return true;
    }

    private tZ b(Player player, Vector vector, tV tV2, double d2) {
        if (vector == null || vector.lengthSquared() < 1.0E-8) {
            return tZ.BLOCKED;
        }
        Location location = player.getLocation();
        Vector vector2 = vector.clone().setY(0.0).normalize();
        Location location2 = location.clone().add(vector2.multiply(d2));
        if (!this.c(player.getWorld(), location2.getBlockX(), location2.getBlockZ())) {
            return tZ.BLOCKED;
        }
        Block block = location2.getBlock();
        Block block2 = block.getRelative(0, 1, 0);
        if (this.a(block, tV2) && this.a(block2, tV2)) {
            Block block3 = block.getRelative(0, -1, 0);
            if (this.ao(block3)) {
                return this.k(player, vector2) ? tZ.BLOCKED : tZ.SAFE;
            }
            Block block4 = block3.getRelative(0, -1, 0);
            if (this.a(block3, tV2) && this.ao(block4)) {
                return this.k(player, vector2) ? tZ.BLOCKED : tZ.SAFE;
            }
            return tZ.DROP;
        }
        Block block5 = block.getRelative(0, 1, 0);
        Block block6 = block.getRelative(0, 2, 0);
        Block block7 = location.clone().add(0.0, 2.0, 0.0).getBlock();
        if (this.ao(block) && this.a(block7, tV2) && this.a(block5, tV2) && this.a(block6, tV2)) {
            return tZ.JUMP;
        }
        return tZ.BLOCKED;
    }

    private boolean k(Player player, Vector vector) {
        try {
            Vector vector2 = vector.clone().setY(0.0).normalize().multiply(0.16);
            return player.wouldCollideUsing(player.getBoundingBox().clone().shift(vector2));
        }
        catch (RuntimeException runtimeException) {
            return false;
        }
    }

    private boolean a(Block block, tV tV2) {
        Material material = block.getType();
        if (!block.isPassable() || this.ag(material) || material == Material.COBWEB) {
            return false;
        }
        return !tV2.avoidWater || material != Material.WATER;
    }

    private boolean ao(Block block) {
        Material material = block.getType();
        return material.isSolid() && !this.ag(material) && material != Material.COBWEB;
    }

    private boolean ag(Material material) {
        return material == Material.LAVA || material == Material.FIRE || material == Material.SOUL_FIRE || material == Material.CACTUS || material == Material.SWEET_BERRY_BUSH || material == Material.POWDER_SNOW || material == Material.MAGMA_BLOCK || material == Material.CAMPFIRE || material == Material.SOUL_CAMPFIRE;
    }

    private boolean c(World world, int n2, int n3) {
        return world.isChunkLoaded(n2 >> 4, n3 >> 4);
    }

    private double a(tT tT2, Location location) {
        double d2 = (double)tT2.Gp() + 0.5 - location.getX();
        double d3 = (double)tT2.Gr() + 0.5 - location.getZ();
        double d4 = Math.abs((double)tT2.Gq() - location.getY());
        return Math.sqrt(d2 * d2 + d3 * d3) + d4 * 1.35;
    }

    private Vector h(Vector vector, double d2) {
        double d3 = Math.toRadians(d2);
        double d4 = Math.cos(d3);
        double d5 = Math.sin(d3);
        double d6 = vector.getX() * d4 - vector.getZ() * d5;
        double d7 = vector.getX() * d5 + vector.getZ() * d4;
        return new Vector(d6, 0.0, d7).normalize();
    }

    private void b(tY tY2) {
        tY2.don.clear();
        tY2.doo = null;
        tY2.dop = null;
        tY2.doq = 0L;
        tY2.dow = null;
    }

    private tU NH() {
        return new tU(new Vector(), false, true, tW.BLOCKED);
    }

    private static boolean bw(long l2) {
        long l3;
        long l4;
        long l5 = Math.floorDiv(l2, 50L);
        do {
            l4 = dnZ.get();
            long l6 = l4 >>> 8;
            int n2 = (int)(l4 & 0xFFL);
            if (l6 != l5) {
                l3 = l5 << 8 | 1L;
                continue;
            }
            if (n2 >= 6) {
                return false;
            }
            l3 = l5 << 8 | (long)n2 + 1L;
        } while (!dnZ.compareAndSet(l4, l3));
        return true;
    }
}

