/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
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
import com.sheldera.practicebot.x.sm;
import com.sheldera.practicebot.x.sn;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.util.BoundingBox;
import org.bukkit.util.Vector;

final class sl {
    private static final double cVP = 0.45;
    private static final double cVQ = 0.6;
    private static final double cVR = 1.25;
    private static final double cVS = 1.0E-4;
    private final rl cVT;

    sl(rl rl2) {
        this.cVT = rl2;
    }

    sm a(Player player, Vector vector, double d2, boolean bl2) {
        double d3;
        if (player == null || vector == null || vector.lengthSquared() < 1.0E-4 || d2 <= 0.0) {
            return sm.KN();
        }
        Location location = player.getLocation();
        World world = location.getWorld();
        if (world == null) {
            return sm.KN();
        }
        Vector vector2 = vector.clone().setY(0.0);
        if (vector2.lengthSquared() < 1.0E-4) {
            return sm.KN();
        }
        vector2.normalize();
        double d4 = Math.min(3.0, d2);
        int n2 = Math.max(1, (int)Math.ceil(d4 / 0.45));
        double d5 = d3 = location.getY();
        double d6 = 0.0;
        for (int i2 = 1; i2 <= n2; ++i2) {
            double d7;
            double d8 = d4 * (double)i2 / (double)n2;
            double d9 = location.getX() + vector2.getX() * d8;
            sn sn2 = this.a(world, d9, d7 = location.getZ() + vector2.getZ() * d8, d3);
            if (sn2 == null || sl.aa(sn2.JI().getType()) || bl2 && this.cVT.r(sn2.JI().getType()) || this.b(world, d9, sn2.KS(), d7) || !this.a(player, world, d9, sn2.KS(), d7)) {
                return new sm(false, d3, d3 - d5, d6);
            }
            d3 = sn2.KS();
            d6 = d8;
        }
        return new sm(true, d3, d3 - d5, d6);
    }

    boolean b(Player player, Vector vector, double d2, boolean bl2) {
        return this.a(player, vector, d2, bl2).KO();
    }

    private sn a(World world, double d2, double d3, double d4) {
        int n2 = sl.floor(d2);
        int n3 = sl.floor(d3);
        int n4 = sl.floor(d4 + 0.6);
        int n5 = sl.floor(d4 - 1.25 - 0.01);
        sn sn2 = null;
        for (int i2 = n4; i2 >= n5; --i2) {
            Block block = this.cVT.c(world, n2, i2, n3);
            if (block.isPassable()) continue;
            for (BoundingBox boundingBox : block.getCollisionShape().getBoundingBoxes()) {
                double d5;
                double d6;
                BoundingBox boundingBox2 = boundingBox.clone().shift((double)n2, (double)i2, (double)n3);
                if (d2 < boundingBox2.getMinX() - 1.0E-4 || d2 > boundingBox2.getMaxX() + 1.0E-4 || d3 < boundingBox2.getMinZ() - 1.0E-4 || d3 > boundingBox2.getMaxZ() + 1.0E-4 || (d6 = (d5 = boundingBox2.getMaxY()) - d4) > 0.6001 || d6 < -1.2501 || sn2 != null && !(d5 > sn2.KS())) continue;
                sn2 = new sn(block, d5);
            }
        }
        return sn2;
    }

    private boolean a(Player player, World world, double d2, double d3, double d4) {
        BoundingBox boundingBox = player.getBoundingBox();
        double d5 = Math.max(0.25, (boundingBox.getMaxX() - boundingBox.getMinX()) * 0.5);
        double d6 = Math.max(0.25, (boundingBox.getMaxZ() - boundingBox.getMinZ()) * 0.5);
        double d7 = Math.max(1.75, boundingBox.getMaxY() - boundingBox.getMinY());
        BoundingBox boundingBox2 = new BoundingBox(d2 - d5 + 0.01, d3 + 0.001, d4 - d6 + 0.01, d2 + d5 - 0.01, d3 + d7, d4 + d6 - 0.01);
        for (int i2 = sl.floor(boundingBox2.getMinX()); i2 <= sl.floor(boundingBox2.getMaxX()); ++i2) {
            for (int i3 = sl.floor(boundingBox2.getMinY()); i3 <= sl.floor(boundingBox2.getMaxY()); ++i3) {
                for (int i4 = sl.floor(boundingBox2.getMinZ()); i4 <= sl.floor(boundingBox2.getMaxZ()); ++i4) {
                    Block block = this.cVT.c(world, i2, i3, i4);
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

    private boolean b(World world, double d2, double d3, double d4) {
        int n2 = sl.floor(d2);
        int n3 = sl.floor(d4);
        int n4 = sl.floor(d3 + 0.05);
        return sl.aa(this.cVT.c(world, n2, n4, n3).getType()) || sl.aa(this.cVT.c(world, n2, n4 + 1, n3).getType());
    }

    static boolean aa(Material material) {
        return material == Material.LAVA || material == Material.FIRE || material == Material.SOUL_FIRE || material == Material.CACTUS || material == Material.MAGMA_BLOCK || material == Material.CAMPFIRE || material == Material.SOUL_CAMPFIRE || material == Material.COBWEB || material == Material.POWDER_SNOW || material == Material.SWEET_BERRY_BUSH || material == Material.WITHER_ROSE || material == Material.POINTED_DRIPSTONE;
    }

    private static int floor(double d2) {
        return (int)Math.floor(d2);
    }
}

