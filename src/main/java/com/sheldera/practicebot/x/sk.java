/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.Material
 *  org.bukkit.block.Block
 *  org.bukkit.block.BlockFace
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.Player
 *  org.bukkit.util.Vector
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.PracticeBotPlugin;
import com.sheldera.practicebot.x.qQ;
import com.sheldera.practicebot.x.rl;
import com.sheldera.practicebot.x.sR;
import com.sheldera.practicebot.x.sS;
import com.sheldera.practicebot.x.so;
import com.sheldera.practicebot.x.ud;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.util.Vector;

final class sk {
    private final so cVN;
    private final rl cVO;

    sk(so so2) {
        this.cVN = so2;
        this.cVO = so2.HZ();
    }

    private boolean ah(Block block) {
        if (block == null) {
            return false;
        }
        Material material = block.getType();
        return material.isAir() || material == Material.FIRE || material == Material.SOUL_FIRE || material == Material.SHORT_GRASS || material == Material.TALL_GRASS || material == Material.SNOW;
    }

    Vector f(Player player, Player player2, sR sR2) {
        Vector vector;
        if (player == null) {
            return new Vector(1, 0, 0);
        }
        if (player2 != null && (vector = player2.getLocation().toVector().subtract(player.getLocation().toVector()).setY(0)).lengthSquared() > 0.01) {
            return vector.normalize();
        }
        if (sR2 != null && sR2.deu != null && (vector = sR2.deu.clone().setY(0)).lengthSquared() > 0.01) {
            return vector.normalize();
        }
        vector = player.getLocation().getDirection().setY(0);
        if (vector.lengthSquared() > 0.01) {
            return vector.normalize();
        }
        return new Vector(1, 0, 0);
    }

    Location e(Player player, Player player2, sR sR2) {
        double d2;
        Vector vector;
        double d3;
        boolean bl2;
        rl rl2 = this.cVN.HZ();
        if (player == null || player2 == null) {
            return null;
        }
        Location location = player.getLocation();
        Location location2 = player2.getLocation();
        long l2 = System.currentTimeMillis();
        double d4 = location2.getY() - location.getY();
        double d5 = rl2.h(location, location2);
        if (d4 <= 1.15) {
            if (sR2 != null) {
                sR2.cft = 0L;
            }
            return null;
        }
        boolean bl3 = bl2 = sR2 != null && l2 < sR2.cft;
        if (!(!(d5 >= 1.55) || bl2 && d5 <= 2.55)) {
            return null;
        }
        if (sR2 != null) {
            if (!bl2) {
                sR2.cfs = sR2.dam;
            }
            sR2.cft = l2 + 900L;
        }
        if ((d3 = Math.sqrt((vector = location.toVector().subtract(location2.toVector()).setY(0.0)).getX() * vector.getX() + vector.getZ() * vector.getZ())) < 1.0E-4) {
            vector = this.a(location, location2, sR2);
        } else {
            vector.normalize();
        }
        double d6 = d2 = d3 < 1.47 ? 2.2800000000000002 : 2.1;
        if (d3 >= d2 - 0.12) {
            Vector vector2;
            Vector vector3 = vector2 = sR2 == null || sR2.cfs ? new Vector(-vector.getZ(), 0.0, vector.getX()) : new Vector(vector.getZ(), 0.0, -vector.getX());
            if (vector2.lengthSquared() < 1.0E-4) {
                vector2 = this.a(location, location2, sR2);
            } else {
                vector2.normalize();
            }
            return location.clone().add(vector2.multiply(1.15));
        }
        return location2.clone().add(vector.clone().multiply(d2));
    }

    Vector b(Location location, Location location2, Vector vector) {
        Vector vector2;
        if (location != null && location2 != null && (vector2 = location2.toVector().subtract(location.toVector()).setY(0.0)).lengthSquared() > 0.01) {
            return vector2.normalize();
        }
        if (vector != null && vector.lengthSquared() > 0.01) {
            return vector.clone().setY(0.0).normalize();
        }
        return new Vector(1.0, 0.0, 0.0);
    }

    boolean a(ud ud2, Player player, Player player2, sR sR2, Location location, double d2) {
        Vector vector;
        rl rl2 = this.cVN.HZ();
        if (ud2 == null || player == null || location == null) {
            return false;
        }
        Vector vector2 = location.toVector().subtract(player.getLocation().toVector()).setY(0.0);
        if (vector2.lengthSquared() < 1.0E-6) {
            return false;
        }
        long l2 = System.currentTimeMillis();
        this.cVN.a(ud2, sR2, sS.OVERHEAD, l2);
        boolean bl2 = rl2.C(player);
        if (sR2 != null && this.cVN.a(player, vector2, player.getWorld()) && l2 >= sR2.cft - 120L) {
            sR2.cfs = !sR2.cfs;
            sR2.cft = l2 + 900L;
            vector = this.e(player, player2, sR2);
            if (vector != null && (vector2 = vector.toVector().subtract(player.getLocation().toVector()).setY(0.0)).lengthSquared() < 1.0E-6) {
                return false;
            }
        }
        if (bl2 && !this.cVN.KT().b(player, vector2, 1.25, false)) {
            vector = this.cVN.a(player, vector2, sR2);
            if (vector == null || vector.lengthSquared() < 1.0E-4) {
                Vector vector3 = player.getVelocity();
                vector3.setX(vector3.getX() * 0.45);
                vector3.setZ(vector3.getZ() * 0.45);
                player.setVelocity(vector3);
                return true;
            }
            vector2 = vector;
        }
        vector = vector2.normalize().multiply(d2);
        Vector vector4 = player.getVelocity();
        if (bl2) {
            vector4.setX(vector4.getX() * 0.55 + vector.getX() * 0.82);
            vector4.setZ(vector4.getZ() * 0.55 + vector.getZ() * 0.82);
        } else {
            vector4.setX(vector4.getX() * 0.88 + vector.getX() * 0.26);
            vector4.setZ(vector4.getZ() * 0.88 + vector.getZ() * 0.26);
        }
        player.setVelocity(vector4);
        if (sR2 != null) {
            sR2.cZA = System.currentTimeMillis();
            sR2.deu = vector2.clone().setY(0.0).normalize();
            sR2.dev = System.currentTimeMillis() + 700L;
        }
        return true;
    }

    Vector a(Location location, Location location2, sR sR2) {
        Vector vector;
        if (sR2 != null && sR2.deu != null && (vector = sR2.deu.clone().setY(0.0)).lengthSquared() > 1.0E-4) {
            return vector.normalize();
        }
        vector = location2.getDirection().clone().setY(0.0);
        if (vector.lengthSquared() < 1.0E-4) {
            vector = location.getDirection().clone().setY(0.0);
        }
        if (vector.lengthSquared() < 1.0E-4) {
            vector = new Vector(1.0, 0.0, 0.0);
        }
        vector.normalize();
        boolean bl2 = sR2 == null || sR2.cfs;
        return bl2 ? new Vector(-vector.getZ(), 0.0, vector.getX()) : new Vector(vector.getZ(), 0.0, -vector.getX());
    }

    boolean q(ud ud2, Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        Block block;
        PracticeBotPlugin practiceBotPlugin;
        rl rl2;
        block20: {
            block19: {
                int n2;
                rl2 = this.cVN.HZ();
                practiceBotPlugin = this.cVN.Ia();
                if (rl2.l(sR2)) {
                    return false;
                }
                if (rl2.r(sR2, l2) && !rl2.aa(player, player2)) {
                    return false;
                }
                if (!rl2.k(player, Material.OBSIDIAN)) {
                    return false;
                }
                if (!rl2.k(player, Material.END_CRYSTAL)) {
                    return false;
                }
                if (!rl2.d(sR2, qQ2, l2)) {
                    return false;
                }
                if (rl2.q(sR2, l2)) {
                    return false;
                }
                if (sR2.daH) {
                    return false;
                }
                Location location = player.getLocation();
                Location location2 = player2.getLocation();
                double d2 = location2.getY() - location.getY();
                if (d2 < 0.8) {
                    return false;
                }
                if (!rl2.C(player)) {
                    return false;
                }
                double d3 = rl2.h(location, location2);
                if (d3 > 12.0) {
                    return false;
                }
                block = null;
                double d4 = -999.0;
                double d5 = location2.getY();
                int n3 = (int)Math.floor(location.getY());
                int n4 = Math.min(n3 + 1, (int)Math.floor(d5) - 1);
                if (n4 < (n2 = Math.max(player.getWorld().getMinHeight(), n3 - 1))) {
                    return false;
                }
                for (int i2 = n2; i2 <= n4; ++i2) {
                    for (int i3 = -2; i3 <= 2; ++i3) {
                        for (int i4 = -2; i4 <= 2; ++i4) {
                            double d6;
                            Block block2 = rl2.c(player.getWorld(), location2.getBlockX() + i3, i2, location2.getBlockZ() + i4);
                            if (!this.ah(block2) || !rl2.a(block2, player, player2, qQ2, true) || !rl2.k(player, block2) || !rl2.a(player, player2, qQ2, block2, 0.5, false, true, true) || (d6 = player.getEyeLocation().distance(block2.getLocation().add(0.5, 0.5, 0.5))) > 4.5 || d6 < 0.5) continue;
                            Block block3 = rl2.a(block2, BlockFace.UP);
                            Block block4 = rl2.a(block3, BlockFace.UP);
                            if (!block3.getType().isAir() || !block4.getType().isAir()) continue;
                            Location location3 = block2.getLocation().add(0.5, 1.0, 0.5);
                            double d7 = (double)block2.getY() + 1.0;
                            if (!rl2.a(player, player2, block2, sR2, l2) && !rl2.e(d7, d5)) continue;
                            double d8 = rl2.c(location3, player2);
                            double d9 = rl2.c(location3, player);
                            if (d8 < (rl2.aa(player, player2) ? 0.01 : 0.5) || !rl2.j(d9, player.getHealth() + Math.max(0.0, player.getAbsorptionAmount()), d8)) continue;
                            double d10 = Math.sqrt(Math.pow((double)block2.getX() + 0.5 - location2.getX(), 2.0) + Math.pow((double)block2.getZ() + 0.5 - location2.getZ(), 2.0));
                            double d11 = d8 * 4.0 - d9 * 3.0 - d10 * 2.0 - (double)Math.max(0, block2.getY() - n3) * 1.25;
                            if (d10 < 1.0) {
                                d11 += 10.0;
                            }
                            if (!(d11 > d4)) continue;
                            d4 = d11;
                            block = block2;
                        }
                    }
                }
                if (block == null) break block19;
                double d12 = rl2.aa(player, player2) ? -50.0 : 2.0;
                if (!(d4 < d12)) break block20;
            }
            return false;
        }
        rl2.a(sR2, qQ2, player2, l2);
        rl2.o(sR2, l2);
        sR2.dbH = l2 + 600L;
        sR2.dbI = block.getLocation().add(0.5, 0.5, 0.5);
        rl2.c(sR2, block, l2);
        rl2.a(player, Material.OBSIDIAN);
        if (!(this.ah(block) && rl2.k(player, block) && rl2.a(block, player, player2, qQ2, true) && rl2.a(player, player2, qQ2, block, 0.5, false, true, true))) {
            sR2.dbH = 0L;
            sR2.dbI = null;
            rl2.n(sR2);
            sR2.daB = false;
            return false;
        }
        rl2.c(ud2, player, block.getLocation().add(0.5, 0.5, 0.5), sR2);
        block.setType(Material.OBSIDIAN);
        rl2.IH();
        player.swingMainHand();
        rl2.m(player, Material.OBSIDIAN);
        practiceBotPlugin.BD().b((Entity)player, () -> {
            rl2.v0(player);
            sR2.daB = false;
        }, 1L);
        return true;
    }

    boolean r(ud ud2, Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        int n2;
        rl rl2 = this.cVN.HZ();
        PracticeBotPlugin practiceBotPlugin = this.cVN.Ia();
        if (rl2.l(sR2)) {
            return false;
        }
        if (rl2.r(sR2, l2) && !rl2.aa(player, player2)) {
            return false;
        }
        if (!rl2.k(player, Material.OBSIDIAN)) {
            return false;
        }
        if (!rl2.k(player, Material.END_CRYSTAL)) {
            return false;
        }
        if (!rl2.d(sR2, qQ2, l2)) {
            return false;
        }
        if (rl2.q(sR2, l2)) {
            return false;
        }
        if (sR2.daH) {
            return false;
        }
        Location location = player2.getLocation();
        Location location2 = player.getLocation();
        double d2 = location2.distance(location);
        if (d2 > 4.5 || d2 < 1.0) {
            return false;
        }
        if (rl2.a(player, player2, qQ2, sR2, l2, location)) {
            return false;
        }
        Block block = null;
        double d3 = -999.0;
        double d4 = location.getY();
        int n3 = (int)Math.floor(location2.getY());
        int n4 = (int)Math.floor(d4);
        for (int i2 = n2 = player2.isOnGround() && Math.abs(n4 - n3) <= 1 ? 0 : -1; i2 <= 0; ++i2) {
            for (int i3 = -1; i3 <= 1; ++i3) {
                for (int i4 = -1; i4 <= 1; ++i4) {
                    double d5;
                    double d6;
                    double d7;
                    Location location3 = location.clone().add((double)i3, (double)i2, (double)i4);
                    Block block2 = rl2.ak(location3);
                    if (!this.ah(block2) || !rl2.k(player, block2) || !rl2.a(block2, player, player2, qQ2, false) || !rl2.a(player, player2, qQ2, block2, 1.0, false, false, true) || (d7 = player.getEyeLocation().distance(block2.getLocation().add(0.5, 0.5, 0.5))) > 4.5 || d7 < 0.5) continue;
                    Block block3 = rl2.a(block2, BlockFace.UP);
                    Block block4 = rl2.a(block3, BlockFace.UP);
                    if (!block3.getType().isAir() || !block4.getType().isAir()) continue;
                    Location location4 = block2.getLocation().add(0.5, 1.0, 0.5);
                    double d8 = (double)block2.getY() + 1.0;
                    if (!rl2.a(player, player2, block2, sR2, l2) && !rl2.e(d8, d4)) continue;
                    double d9 = rl2.c(location4, player2);
                    double d10 = rl2.c(location4, player);
                    if (d9 < 1.0 || !rl2.j(d10, player.getHealth() + Math.max(0.0, player.getAbsorptionAmount()), d9) || !((d6 = d9 * 3.0 - d10 * 2.0 - (d5 = Math.sqrt(i3 * i3 + i4 * i4))) > d3)) continue;
                    d3 = d6;
                    block = block2;
                }
            }
        }
        if (block == null || d3 < 1.0) {
            return false;
        }
        rl2.a(sR2, qQ2, player2, l2);
        rl2.o(sR2, l2);
        sR2.dbH = l2 + 600L;
        sR2.dbI = block.getLocation().add(0.5, 0.5, 0.5);
        rl2.c(sR2, block, l2);
        rl2.a(player, Material.OBSIDIAN);
        if (!(this.ah(block) && rl2.k(player, block) && rl2.a(block, player, player2, qQ2, false) && rl2.a(player, player2, qQ2, block, 1.0, false, false, true))) {
            sR2.dbH = 0L;
            sR2.dbI = null;
            rl2.n(sR2);
            sR2.daB = false;
            return false;
        }
        rl2.c(ud2, player, block.getLocation().add(0.5, 0.5, 0.5), sR2);
        block.setType(Material.OBSIDIAN);
        rl2.IH();
        player.swingMainHand();
        rl2.m(player, Material.OBSIDIAN);
        practiceBotPlugin.BD().b((Entity)player, () -> {
            rl2.v0(player);
            sR2.daB = false;
        }, 1L);
        return true;
    }

    boolean b(Player player, Player player2, Vector vector) {
        Vector vector2;
        rl rl2 = this.cVN.HZ();
        if (player2 == null || player == null || vector == null) {
            return false;
        }
        if (vector.lengthSquared() < 0.01) {
            return false;
        }
        Location location = player.getLocation();
        Location location2 = player2.getLocation();
        if (location == null || location2 == null) {
            return false;
        }
        if (location2.getY() >= location.getY() - 0.5) {
            return false;
        }
        Vector vector3 = location2.toVector().subtract(location.toVector());
        vector3.setY(0);
        if (vector3.lengthSquared() < 0.01) {
            return false;
        }
        Vector vector4 = vector.clone().setY(0).normalize();
        double d2 = vector4.dot(vector2 = vector3.clone().normalize());
        if (d2 < 0.5) {
            return false;
        }
        double d3 = rl2.h(location, location2);
        return d3 < 5.0;
    }
}

