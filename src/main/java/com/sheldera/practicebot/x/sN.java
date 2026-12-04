/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.FluidCollisionMode
 *  org.bukkit.Location
 *  org.bukkit.block.Block
 *  org.bukkit.block.BlockFace
 *  org.bukkit.entity.EnderCrystal
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.Player
 *  org.bukkit.util.RayTraceResult
 *  org.bukkit.util.Vector
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.qQ;
import com.sheldera.practicebot.x.rl;
import com.sheldera.practicebot.x.sK;
import com.sheldera.practicebot.x.sL;
import com.sheldera.practicebot.x.sO;
import com.sheldera.practicebot.x.sP;
import java.util.UUID;
import org.bukkit.Bukkit;
import org.bukkit.FluidCollisionMode;
import org.bukkit.Location;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.entity.EnderCrystal;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.util.RayTraceResult;
import org.bukkit.util.Vector;

public final class sN {
    private static final int cZh = 8192;
    private static final int cZi = 4096;
    private static final double[][] cZj = new double[][]{{0.3, 0.5, 0.0}, {-0.3, 0.5, 0.0}, {0.0, 0.5, 0.3}, {0.0, 0.5, -0.3}, {0.0, 0.2, 0.0}, {0.0, 0.8, 0.0}};
    private static final double[][] cZk = new double[][]{{0.0, 0.0, 0.0}, {0.28, 0.0, 0.0}, {-0.28, 0.0, 0.0}, {0.0, 0.0, 0.28}, {0.0, 0.0, -0.28}, {0.0, 0.28, 0.0}, {0.0, -0.28, 0.0}};
    private final sL cZl = new sL(8192);
    private final ThreadLocal<sO> cZm = ThreadLocal.withInitial(sO::new);
    private final rl cZn;

    public sN() {
        this(null);
    }

    public sN(rl rl2) {
        this.cZn = rl2;
    }

    public boolean a(Player player, Location location, qQ qQ2) {
        if (player == null || location == null || qQ2 == null) {
            return false;
        }
        Location location2 = player.getEyeLocation();
        if (location2.getWorld() == null || location.getWorld() == null || !location2.getWorld().equals((Object)location.getWorld())) {
            return false;
        }
        Vector vector = location2.getDirection();
        Vector vector2 = location.toVector().subtract(location2.toVector());
        return sN.d(vector, vector2, qQ2.HH());
    }

    static boolean d(Vector vector, Vector vector2, double d2) {
        double d3;
        if (d2 >= 359.99) {
            return true;
        }
        if (d2 <= 0.0 || vector == null || vector2 == null) {
            return false;
        }
        double d4 = vector2.lengthSquared();
        double d5 = vector.lengthSquared();
        if (d4 < 1.0E-4 || d5 < 1.0E-4) {
            return true;
        }
        double d6 = vector.dot(vector2) / Math.sqrt(d5 * d4);
        return d6 >= (d3 = Math.cos(Math.toRadians(d2 * 0.5 + 1.0E-4)));
    }

    public boolean a(Player player, Block block, qQ qQ2) {
        return block != null && this.a(player, block.getLocation().add(0.5, 0.5, 0.5), qQ2);
    }

    public boolean n(Location location, Location location2) {
        if (this.b(location, location2.getX(), location2.getY() + 0.5, location2.getZ())) {
            return true;
        }
        int n2 = 0;
        for (double[] dArray : cZj) {
            if (!this.b(location, location2.getX() + dArray[0], location2.getY() + dArray[1], location2.getZ() + dArray[2]) || ++n2 < 2) continue;
            return true;
        }
        return false;
    }

    public boolean aa(Block block) {
        if (block == null || block.getWorld() == null) {
            return false;
        }
        int n2 = Bukkit.getCurrentTick();
        sO sO2 = this.cW(n2);
        sP sP2 = new sP(block.getWorld().getUID(), block.getX(), block.getY(), block.getZ());
        Boolean bl2 = sO2.cZo.get(sP2);
        if (bl2 != null) {
            return bl2;
        }
        Location location = block.getLocation().add(0.5, 0.5, 0.5);
        if (!Bukkit.isOwnedByCurrentRegion((Location)location, (int)1)) {
            return false;
        }
        boolean bl3 = true;
        for (Entity entity : block.getWorld().getNearbyEntities(location, 0.5, 0.5, 0.5)) {
            if (!Bukkit.isOwnedByCurrentRegion((Entity)entity) || !(entity instanceof Player) && !(entity instanceof EnderCrystal)) continue;
            bl3 = false;
            break;
        }
        if (sO2.cZo.size() < 4096) {
            sO2.cZo.put(sP2, bl3);
        }
        return bl3;
    }

    public double h(Location location, Location location2) {
        double d2 = location.getX() - location2.getX();
        double d3 = location.getZ() - location2.getZ();
        return Math.sqrt(d2 * d2 + d3 * d3);
    }

    public boolean o(Location location, Location location2) {
        if (location == null || location2 == null || location.getWorld() == null || location.getWorld() != location2.getWorld()) {
            return false;
        }
        return this.b(location, location2.getX(), location2.getY(), location2.getZ());
    }

    public boolean b(Location location, double d2, double d3, double d4) {
        int n2;
        int n3;
        int n4;
        int n5;
        int n6;
        int n7;
        int n8;
        UUID uUID;
        double d5;
        double d6;
        if (location == null || location.getWorld() == null) {
            return false;
        }
        double d7 = d2 - location.getX();
        double d8 = d7 * d7 + (d6 = d3 - location.getY()) * d6 + (d5 = d4 - location.getZ()) * d5;
        if (d8 < 0.01) {
            return true;
        }
        double d9 = Math.sqrt(d8);
        int n9 = Bukkit.getCurrentTick();
        int n10 = this.cZl.a(n9, uUID = location.getWorld().getUID(), n8 = sL.an(location.getX()), n7 = sL.an(location.getY()), n6 = sL.an(location.getZ()), n5 = sL.an(d2), n4 = sL.an(d3), n3 = sL.an(d4), n2 = sL.an(d9), Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, 1);
        if (n10 != -1) {
            return n10 == 1;
        }
        RayTraceResult rayTraceResult = location.getWorld().rayTraceBlocks(location, new Vector(d7 / d9, d6 / d9, d5 / d9), d9, FluidCollisionMode.NEVER, true);
        boolean bl2 = rayTraceResult == null;
        this.cZl.a(n9, uUID, n8, n7, n6, n5, n4, n3, n2, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, 1, bl2);
        return bl2;
    }

    public boolean a(Player player, Block block, double d2, BlockFace[] blockFaceArray, sK sK2) {
        Location location = player.getEyeLocation();
        double d3 = d2 * d2;
        for (BlockFace blockFace : blockFaceArray) {
            double d4;
            double d5;
            double d6;
            Block block2;
            Block block3 = block2 = this.cZn == null ? block.getRelative(blockFace) : this.cZn.a(block, blockFace);
            if (!block2.getType().isSolid() || sK2.ab(block2) || !(sN.a(location, d6 = (double)block.getX() + 0.5 + (double)blockFace.getModX() * 0.5, d5 = (double)block.getY() + 0.5 + (double)blockFace.getModY() * 0.5, d4 = (double)block.getZ() + 0.5 + (double)blockFace.getModZ() * 0.5) <= d3) || !this.a(location, d6, d5, d4, block2, null, true)) continue;
            return true;
        }
        return false;
    }

    public boolean a(Location location, Block block, double d2) {
        double d3 = (double)block.getX() + 0.5;
        double d4 = (double)block.getY() + 0.5;
        double d5 = (double)block.getZ() + 0.5;
        double d6 = d2 * d2;
        for (double[] dArray : cZk) {
            double d7 = d3 + dArray[0];
            double d8 = d4 + dArray[1];
            double d9 = d5 + dArray[2];
            if (!(sN.a(location, d7, d8, d9) <= d6) || !this.a(location, d7, d8, d9, block, null, true)) continue;
            return true;
        }
        return false;
    }

    public boolean b(Location location, Location location2, Block block) {
        if (location == null || location2 == null || block == null || location.getWorld() == null || location.getWorld() != location2.getWorld()) {
            return false;
        }
        return this.a(location, location2.getX(), location2.getY(), location2.getZ(), block, null, true);
    }

    private boolean a(Location location, double d2, double d3, double d4, Block block, BlockFace blockFace, boolean bl2) {
        Block block2;
        double d5;
        double d6;
        if (location == null || block == null || location.getWorld() == null || location.getWorld() != block.getWorld()) {
            return false;
        }
        double d7 = d2 - location.getX();
        double d8 = d7 * d7 + (d6 = d3 - location.getY()) * d6 + (d5 = d4 - location.getZ()) * d5;
        double d9 = Math.sqrt(d8);
        if (d9 < 0.1) {
            return true;
        }
        int n2 = Bukkit.getCurrentTick();
        UUID uUID = location.getWorld().getUID();
        int n3 = sL.an(location.getX());
        int n4 = sL.an(location.getY());
        int n5 = sL.an(location.getZ());
        int n6 = sL.an(d2);
        int n7 = sL.an(d3);
        int n8 = sL.an(d4);
        int n9 = sL.an(d9 + 0.02);
        int n10 = blockFace == null ? Integer.MIN_VALUE : blockFace.ordinal();
        int n11 = bl2 ? 1 : 0;
        int n12 = this.cZl.a(n2, uUID, n3, n4, n5, n6, n7, n8, n9, block.getX(), block.getY(), block.getZ(), n10, n11);
        if (n12 != -1) {
            return n12 == 1;
        }
        RayTraceResult rayTraceResult = location.getWorld().rayTraceBlocks(location, new Vector(d7 / d9, d6 / d9, d5 / d9), d9 + 0.02, FluidCollisionMode.NEVER, true);
        boolean bl3 = rayTraceResult == null ? true : (block2 = rayTraceResult.getHitBlock()) != null && block2.getWorld().equals((Object)block.getWorld()) && block2.getX() == block.getX() && block2.getY() == block.getY() && block2.getZ() == block.getZ();
        this.cZl.a(n2, uUID, n3, n4, n5, n6, n7, n8, n9, block.getX(), block.getY(), block.getZ(), n10, n11, bl3);
        return bl3;
    }

    private sO cW(int n2) {
        sO sO2 = this.cZm.get();
        if (sO2.tick != n2) {
            sO2.tick = n2;
            sO2.cZo.clear();
        }
        return sO2;
    }

    private static double a(Location location, double d2, double d3, double d4) {
        double d5 = d2 - location.getX();
        double d6 = d3 - location.getY();
        double d7 = d4 - location.getZ();
        return d5 * d5 + d6 * d6 + d7 * d7;
    }
}

