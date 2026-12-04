/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.Material
 *  org.bukkit.World
 *  org.bukkit.block.Block
 *  org.bukkit.block.BlockFace
 *  org.bukkit.entity.Player
 *  org.bukkit.util.Vector
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.qQ;
import com.sheldera.practicebot.x.rF;
import com.sheldera.practicebot.x.rl;
import com.sheldera.practicebot.x.sR;
import java.lang.invoke.CallSite;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.entity.Player;
import org.bukkit.util.Vector;

public final class rL {
    private static final double cRP = 4.5;
    private static final double cRQ = 4.5;
    private static final double cRR = 0.31;
    private static final double cRS = 1.85;
    private static final double cRT = 2.6;
    private static final long cRU = 900L;
    private static final int cRV = 2;
    private static final int cRW = 4;
    private final rl cRX;

    public rL(rl rl2) {
        this.cRX = rl2;
    }

    private boolean af(Player player, Player player2) {
        int n2;
        if (player == null || player2 == null || !player2.isOnGround()) {
            return false;
        }
        int n3 = (int)Math.floor(player.getLocation().getY());
        return Math.abs(n3 - (n2 = (int)Math.floor(player2.getLocation().getY()))) <= 1;
    }

    private boolean ah(Block block) {
        if (block == null) {
            return false;
        }
        Material material = block.getType();
        return material.isAir() || material == Material.FIRE || material == Material.SOUL_FIRE || material == Material.SHORT_GRASS || material == Material.TALL_GRASS || material == Material.SNOW;
    }

    public boolean b(Block block, Player player) {
        int n2;
        if (block == null || player == null) {
            return false;
        }
        Location location = player.getLocation();
        Location location2 = block.getLocation().add(0.5, 0.5, 0.5);
        double d2 = Math.sqrt(Math.pow(location2.getX() - location.getX(), 2.0) + Math.pow(location2.getZ() - location.getZ(), 2.0));
        if (d2 > 1.0) {
            return false;
        }
        int n3 = block.getY();
        if (n3 == (n2 = (int)Math.floor(location.getY())) - 1) {
            return true;
        }
        if (n3 == n2) {
            return true;
        }
        int n4 = n2 + 1;
        return n3 >= n4 && n3 <= n4 + 2;
    }

    public boolean w0(Player player) {
        return this.K(player) != null;
    }

    public Block w1(Player player) {
        if (player == null || player.getWorld() == null) {
            return null;
        }
        Block block = this.K(player);
        if (block != null) {
            return block;
        }
        Location location = player.getLocation();
        World world = location.getWorld();
        int n2 = (int)Math.floor(location.getY());
        Integer n3 = this.cRX.o(player, 3);
        return this.a(world, location, n3, n2);
    }

    public Block x0(Player player) {
        if (player == null || player.getWorld() == null) {
            return null;
        }
        Location location = player.getLocation();
        World world = location.getWorld();
        int n2 = (int)Math.floor(location.getY());
        Integer n3 = this.cRX.o(player, 3);
        int n4 = n3 != null ? n3 - 1 : n2 - 1;
        int[] nArray = this.as(location.getX());
        int[] nArray2 = this.as(location.getZ());
        Block block = null;
        double d2 = Double.MAX_VALUE;
        for (int n5 : nArray) {
            for (int n6 : nArray2) {
                double d3;
                double d4;
                double d5;
                Block block2 = this.cRX.c(world, n5, n4, n6);
                if (!block2.getType().isSolid() || this.cRX.ab(block2) || !((d5 = (d4 = (double)block2.getX() + 0.5 - location.getX()) * d4 + (d3 = (double)block2.getZ() + 0.5 - location.getZ()) * d3) < d2)) continue;
                d2 = d5;
                block = block2;
            }
        }
        return block;
    }

    public boolean c(Block block, Player player) {
        int n2;
        if (block == null || player == null) {
            return false;
        }
        Location location = player.getLocation();
        int n3 = block.getY();
        if (n3 != (n2 = (int)Math.floor(location.getY())) - 1) {
            return false;
        }
        int[] nArray = this.as(location.getX());
        int[] nArray2 = this.as(location.getZ());
        for (int n4 : nArray) {
            for (int n5 : nArray2) {
                if (block.getX() != n4 || block.getZ() != n5) continue;
                return true;
            }
        }
        return false;
    }

    public Block z(Player player, Player player2) {
        Block block = this.w1(player2);
        if (block == null) {
            return null;
        }
        Block block2 = null;
        double d2 = -999.0;
        for (int i2 = -2; i2 <= 2; ++i2) {
            for (int i3 = -2; i3 <= 2; ++i3) {
                for (int i4 = -1; i4 <= 1; ++i4) {
                    Block block3 = this.cRX.a(block, i2, i4, i3);
                    double d3 = this.j(player, player2, block3);
                    if (d3 <= -900.0 || !(d3 > d2)) continue;
                    d2 = d3;
                    block2 = block3;
                }
            }
        }
        return block2;
    }

    public Block ah(Player player, Player player2) {
        return this.e(player, player2, null, null, 0L);
    }

    public Block e(Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        boolean bl2;
        if (player == null || player2 == null || player2.getWorld() == null) {
            return null;
        }
        Location location = player2.getLocation();
        World world = location.getWorld();
        double d2 = location.getY();
        Block block = this.w1(player2);
        Block block2 = null;
        double d3 = -999.0;
        boolean bl3 = sR2 != null && this.cRX.h(player2, sR2) && l2 <= sR2.dbV;
        boolean bl4 = this.cRX.aa(player, player2);
        boolean bl5 = !bl4 && this.cRX.ab(player, player2);
        boolean bl6 = bl4 || bl5;
        boolean bl7 = bl2 = bl3 || bl4 || sR2 != null && (sR2.daJ || sR2.dbC || sR2.dbB != null || this.cRX.q(sR2, l2));
        if (!bl6 && this.af(player, player2) && !bl3) {
            return null;
        }
        if (!bl6 && this.cRX.Iv().c(player, player2, location)) {
            return null;
        }
        if (!bl2 && this.cRX.IG() && !this.cRX.b(player, "adjacent-obsidian-search", false)) {
            return null;
        }
        List<Location> list = this.s(player, player2, sR2, l2);
        Set<Integer> set = this.r(player, player2, sR2, l2);
        HashSet<CallSite> hashSet = new HashSet<CallSite>();
        for (int n2 : set) {
            if (n2 < world.getMinHeight() || n2 >= world.getMaxHeight()) continue;
            for (Location location2 : list) {
                int n3 = location2.getBlockX();
                int n4 = location2.getBlockZ();
                int n5 = this.f(bl2, bl6);
                for (int i2 = -n5; i2 <= n5; ++i2) {
                    for (int i3 = -n5; i3 <= n5; ++i3) {
                        double d4;
                        double d5;
                        Block block3 = this.cRX.c(world, n3 + i2, n2, n4 + i3);
                        String string = block3.getX() + ":" + block3.getY() + ":" + block3.getZ();
                        if (!hashSet.add((CallSite)((Object)string)) || !this.ah(block3) || this.a(block3, location) && !this.o(player2, block3) && !this.a(player2, sR2, l2, block3) || this.a(block3, player.getLocation()) || !this.cRX.k(player, block3) || qQ2 != null && !this.cRX.a(block3, player, player2, qQ2, bl6, true) || qQ2 != null && !this.cRX.a(player, player2, qQ2, block3, bl4 ? 0.01 : 1.0, bl3, bl6, true)) continue;
                        Block block4 = this.cRX.a(block3, BlockFace.UP);
                        Block block5 = this.cRX.a(block4, BlockFace.UP);
                        if (!block4.getType().isAir() || !block5.getType().isAir() || !this.c(location, block3)) continue;
                        Location location3 = block3.getLocation().add(0.5, 1.0, 0.5);
                        if (!bl5 && !this.cRX.e((double)block3.getY() + 1.0, d2) || this.h(location, location3) > 2.6 || (d5 = player.getEyeLocation().distance(block3.getLocation().add(0.5, 0.5, 0.5))) > 4.5 || d5 < 0.8) continue;
                        rF rF2 = this.cRX.h(player, player2, block3);
                        double d6 = d4 = bl4 ? 0.01 : 1.0;
                        if (!rF2.Jh() || rF2.Jr() < d4) continue;
                        double d7 = rF2.Jr() * 3.0 - rF2.Js() * 2.0 - this.h(location, location3) + this.b(player2, sR2, l2, block3);
                        if (bl4) {
                            d7 += 4.0;
                        } else if (bl5) {
                            d7 += 2.5;
                        }
                        if (block != null && n2 == block.getY()) {
                            d7 += 1.0;
                        }
                        if (sR2 != null && sR2.dbb != null && sR2.dbd != null && sR2.dbd.equals(player2.getUniqueId()) && l2 > 0L && l2 - sR2.dbc <= 900L && n2 == sR2.dbb.getBlockY()) {
                            d7 += 0.75;
                        }
                        if (!(d7 > d3)) continue;
                        d3 = d7;
                        block2 = block3;
                    }
                }
            }
        }
        return block2;
    }

    private int f(boolean bl2, boolean bl3) {
        if (bl2 || !this.cRX.IG()) {
            return 2;
        }
        int n2 = this.cRX.Cu();
        if (n2 >= 350) {
            return 1;
        }
        if (n2 >= 300) {
            return bl3 ? 2 : 1;
        }
        return 2;
    }

    public Block c(Player player, Player player2, qQ qQ2) {
        return this.z(player, player2);
    }

    private int[] as(double d2) {
        int n2;
        int n3 = (int)Math.floor(d2 - 0.31);
        if (n3 == (n2 = (int)Math.floor(d2 + 0.31))) {
            return new int[]{n3};
        }
        return new int[]{n3, n2};
    }

    private Block K(Player player) {
        if (player == null || player.getWorld() == null) {
            return null;
        }
        Location location = player.getLocation();
        World world = location.getWorld();
        int n2 = (int)Math.floor(location.getY());
        Integer n3 = this.cRX.o(player, 3);
        int[] nArray = this.as(location.getX());
        int[] nArray2 = this.as(location.getZ());
        return this.a(world, location, nArray, nArray2, this.a(n3, n2));
    }

    private Block a(World world, Location location, int[] nArray, int[] nArray2, int[] nArray3) {
        Block block = null;
        double d2 = Double.MAX_VALUE;
        for (int n2 : nArray3) {
            for (int n3 : nArray) {
                for (int n4 : nArray2) {
                    double d3;
                    double d4;
                    double d5;
                    Block block2 = this.cRX.c(world, n3, n2, n4);
                    if (!this.t(block2.getType()) || !((d5 = (d4 = (double)block2.getX() + 0.5 - location.getX()) * d4 + (d3 = (double)block2.getZ() + 0.5 - location.getZ()) * d3) < d2)) continue;
                    d2 = d5;
                    block = block2;
                }
            }
        }
        return block;
    }

    private Block a(World world, Location location, Integer n2, int n3) {
        Block block = null;
        double d2 = -999.0;
        int n4 = n3;
        int n5 = Math.max(world.getMinHeight(), n4);
        int n6 = Math.min(world.getMaxHeight() - 1, n3 + 1);
        for (int i2 = n5; i2 <= n6; ++i2) {
            for (int i3 = -2; i3 <= 2; ++i3) {
                for (int i4 = -2; i4 <= 2; ++i4) {
                    Block block2 = this.cRX.c(world, location.getBlockX() + i3, i2, location.getBlockZ() + i4);
                    double d3 = this.a(location, n2, n3, block2);
                    if (block2.getY() == n3) {
                        d3 += 2.0;
                    }
                    if (!(d3 > d2)) continue;
                    d2 = d3;
                    block = block2;
                }
            }
        }
        return block;
    }

    private double j(Player player, Player player2, Block block) {
        if (player == null || player2 == null || block == null) {
            return -999.0;
        }
        if (!this.t(block.getType())) {
            return -999.0;
        }
        if (!this.c(player2.getLocation(), block)) {
            return -999.0;
        }
        if (this.c(block, player2) || this.cRX.j(player, block)) {
            return -999.0;
        }
        if (!this.cRX.ad(block)) {
            return -999.0;
        }
        Location location = block.getLocation().add(0.5, 1.0, 0.5);
        if (!this.cRX.e((double)block.getY() + 1.0, player2.getLocation().getY())) {
            return -999.0;
        }
        double d2 = player.getEyeLocation().distance(location);
        if (d2 > 4.5 || d2 < 0.8) {
            return -999.0;
        }
        if (!this.cRX.n(player.getEyeLocation(), location)) {
            return -999.0;
        }
        rF rF2 = this.cRX.h(player, player2, block);
        if (!rF2.Jh() || rF2.Jr() < 0.5) {
            return -999.0;
        }
        double d3 = this.h(player2.getLocation(), location);
        double d4 = rF2.Jr() * 4.0 - rF2.Js() * 2.0 - d3;
        if (d3 <= 1.5) {
            d4 += 5.0;
        }
        return d4;
    }

    private double a(Location location, Integer n2, int n3, Block block) {
        if (block == null || !this.t(block.getType())) {
            return -999.0;
        }
        if (!this.c(location, block)) {
            return -999.0;
        }
        if (!this.cRX.e((double)block.getY() + 1.0, location.getY())) {
            return -999.0;
        }
        Location location2 = block.getLocation().add(0.5, 1.0, 0.5);
        double d2 = this.h(location, location2);
        if (d2 > 1.85) {
            return -999.0;
        }
        int n4 = n3;
        double d3 = 8.0 - d2 * 3.0 - (double)Math.abs(block.getY() - n4) * 1.5;
        if (block.getY() == n3) {
            d3 += 1.25;
        }
        if (block.getY() == n3 - 2) {
            d3 += 0.5;
        }
        if (this.a(block, location)) {
            d3 += 0.75;
        }
        return d3;
    }

    private int[] a(Integer n2, int n3) {
        int n4;
        int n5 = n3;
        int n6 = n4 = n2 != null ? n2 - 1 : n3 - 1;
        if (n5 == n4) {
            return new int[]{n5};
        }
        return new int[]{n5, n4};
    }

    private boolean t(Material material) {
        return material == Material.OBSIDIAN || material == Material.BEDROCK;
    }

    private Set<Integer> r(Player player, Player player2, sR sR2, long l2) {
        Block block;
        int n2;
        int n3;
        int n4;
        boolean bl2;
        int n5;
        int n6;
        LinkedHashSet<Integer> linkedHashSet = new LinkedHashSet<Integer>();
        Location location = player2.getLocation();
        World world = location.getWorld();
        int n7 = (int)Math.floor(location.getY());
        Integer n8 = this.cRX.o(player2, 3);
        int n9 = (int)Math.floor(player.getLocation().getY());
        boolean bl3 = player2.isOnGround() && Math.abs(n7 - n9) <= 1;
        linkedHashSet.add(n7);
        linkedHashSet.add(n9);
        if (!bl3) {
            int[] nArray = this.a(n8, n7);
            n6 = nArray.length;
            for (int i2 = 0; i2 < n6; ++i2) {
                n5 = nArray[i2];
                linkedHashSet.add(n5);
            }
            linkedHashSet.add(n7 - 2);
        }
        int n10 = n6 = !(bl2 = this.cRX.aa(player, player2)) && this.cRX.ab(player, player2) ? 1 : 0;
        if (bl2 || n6 != 0) {
            double d2 = n6 != 0 ? 26.0 : 13.0;
            n4 = Math.max(world.getMinHeight(), Math.max((int)Math.ceil(location.getY() - d2), n9 - 2));
            n3 = Math.min(world.getMaxHeight() - 1, Math.min((int)Math.floor(location.getY() - 0.85), n9 + 4));
            for (n2 = n4; n2 <= n3; ++n2) {
                linkedHashSet.add(n2);
            }
        }
        if ((block = this.w1(player2)) != null) {
            linkedHashSet.add(block.getY());
        }
        n5 = Math.max(world.getMinHeight(), bl3 ? n7 : n7 - 4);
        n4 = Math.min(world.getMaxHeight() - 1, bl3 ? n7 + 1 : n7 - 1);
        for (n3 = n5; n3 <= n4; ++n3) {
            for (n2 = -2; n2 <= 2; ++n2) {
                for (int i3 = -2; i3 <= 2; ++i3) {
                    Block block2 = this.cRX.c(world, location.getBlockX() + n2, n3, location.getBlockZ() + i3);
                    if (!this.t(block2.getType()) || !(this.a(location, n8, n7, block2) > -900.0)) continue;
                    linkedHashSet.add(n3);
                }
            }
        }
        if (sR2 != null && sR2.dbb != null && sR2.dbd != null && sR2.dbd.equals(player2.getUniqueId()) && l2 > 0L && l2 - sR2.dbc <= 900L) {
            linkedHashSet.add(sR2.dbb.getBlockY());
        }
        return linkedHashSet;
    }

    private List<Location> s(Player player, Player player2, sR sR2, long l2) {
        ArrayList<Location> arrayList = new ArrayList<Location>();
        arrayList.add(player2.getLocation());
        Block block = this.w1(player2);
        if (block != null) {
            arrayList.add(block.getLocation().add(0.5, 0.5, 0.5));
        }
        arrayList.add(player.getLocation());
        if (sR2 != null && sR2.dbb != null && sR2.dbd != null && sR2.dbd.equals(player2.getUniqueId()) && l2 > 0L && l2 - sR2.dbc <= 900L) {
            arrayList.add(sR2.dbb.clone().add(0.5, 0.5, 0.5));
        }
        return arrayList;
    }

    private boolean c(Location location, Block block) {
        return location != null && block != null && Math.floor(location.getY()) >= (double)block.getY();
    }

    private boolean a(Block block, Location location) {
        if (block == null || location == null) {
            return false;
        }
        int[] nArray = this.as(location.getX());
        int[] nArray2 = this.as(location.getZ());
        for (int n2 : nArray) {
            for (int n3 : nArray2) {
                if (block.getX() != n2 || block.getZ() != n3) continue;
                return true;
            }
        }
        return false;
    }

    private boolean o(Player player, Block block) {
        if (player == null || block == null || player.isOnGround()) {
            return false;
        }
        if (this.cRX.v1(player) < 0.45) {
            return false;
        }
        return Math.floor(player.getLocation().getY()) > (double)block.getY();
    }

    private boolean a(Player player, sR sR2, long l2, Block block) {
        return player != null && sR2 != null && block != null && this.cRX.h(player, sR2) && l2 <= sR2.dbV && Math.floor(player.getLocation().getY()) > (double)block.getY();
    }

    private double b(Player player, sR sR2, long l2, Block block) {
        if (player == null || sR2 == null || block == null || !this.cRX.h(player, sR2) || l2 > sR2.dbV || sR2.dca == null) {
            return 0.0;
        }
        Location location = player.getLocation();
        Vector vector = block.getLocation().add(0.5, 0.5, 0.5).toVector().subtract(location.toVector()).setY(0.0);
        if (vector.lengthSquared() < 0.05) {
            return 0.75;
        }
        Vector vector2 = sR2.dca.clone().setY(0.0);
        if (vector2.lengthSquared() < 0.01) {
            return 0.0;
        }
        vector.normalize();
        vector2.normalize();
        Vector vector3 = new Vector(-vector2.getZ(), 0.0, vector2.getX());
        double d2 = Math.abs(vector.dot(vector3));
        double d3 = Math.abs(vector.dot(vector2));
        if (d2 >= 0.62) {
            return 6.0;
        }
        if (d3 >= 0.62) {
            return 3.0;
        }
        return 1.0;
    }

    private double h(Location location, Location location2) {
        double d2 = location.getX() - location2.getX();
        double d3 = location.getZ() - location2.getZ();
        return Math.sqrt(d2 * d2 + d3 * d3);
    }
}

