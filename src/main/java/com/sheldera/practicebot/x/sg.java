/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.World
 *  org.bukkit.block.Block
 *  org.bukkit.block.BlockFace
 *  org.bukkit.entity.Player
 *  org.bukkit.util.Vector
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.rl;
import com.sheldera.practicebot.x.sR;
import com.sheldera.practicebot.x.sS;
import com.sheldera.practicebot.x.sm;
import com.sheldera.practicebot.x.so;
import com.sheldera.practicebot.x.ud;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.entity.Player;
import org.bukkit.util.Vector;

final class sg {
    private final so cVp;
    private final rl cVq;

    sg(so so2) {
        this.cVp = so2;
        this.cVq = so2.HZ();
    }

    boolean a(Player player, Vector vector, double d2) {
        return this.cVp.KT().b(player, vector, d2, true);
    }

    Vector a(Player player, Vector vector, sR sR2) {
        double[] dArray;
        Vector vector2;
        rl rl2 = this.cVp.HZ();
        if (player == null || vector == null || vector.lengthSquared() < 0.01) {
            return null;
        }
        Vector vector3 = vector.clone().setY(0).normalize();
        Vector vector4 = null;
        double d2 = -999.0;
        Vector vector5 = vector2 = sR2 == null || sR2.deu == null ? null : sR2.deu.clone().setY(0.0);
        if (vector2 != null && vector2.lengthSquared() > 0.01) {
            vector2.normalize();
        } else {
            vector2 = null;
        }
        for (double d3 : dArray = new double[]{35.0, -35.0, 55.0, -55.0, 75.0, -75.0, 95.0, -95.0, 115.0, -115.0, 145.0, -145.0}) {
            Vector vector6 = rl2.d(vector3.clone(), Math.toRadians(d3)).setY(0);
            if (vector6.lengthSquared() < 0.01) continue;
            vector6.normalize();
            sm sm2 = this.cVp.KT().a(player, vector6, 0.9, true);
            if (!sm2.KO()) continue;
            sm sm3 = this.cVp.KT().a(player, vector6, 1.8, true);
            double d4 = vector6.dot(vector3) * 3.2;
            d4 += sm3.KO() ? 6.0 : 1.5 + sm3.KR() * 1.5;
            d4 -= Math.abs(sm3.KQ()) * 1.2;
            if (vector2 != null) {
                d4 += Math.max(-1.0, vector2.dot(vector6)) * 3.0;
            }
            if (!(d4 > d2)) continue;
            d2 = d4;
            vector4 = vector6;
        }
        return vector4;
    }

    boolean a(ud ud2, Player player, Player player2, Vector vector, sR sR2, long l2) {
        Vector vector2;
        rl rl2 = this.cVp.HZ();
        if (player == null || player2 == null || vector == null || vector.lengthSquared() < 0.01) {
            return false;
        }
        World world = player.getWorld();
        Vector vector3 = vector.clone().setY(0.0);
        if (world != null && vector3.lengthSquared() > 0.01) {
            vector3.normalize();
            double d2 = this.cVp.HZ().h(player.getLocation(), player2.getLocation());
            double d3 = Math.max(0.35, Math.min(1.35, d2));
            boolean bl2 = this.cVp.KT().b(player, vector3, d3, true);
            if (bl2) {
                sR2.deu = null;
                sR2.dev = 0L;
                return false;
            }
        }
        if (sR2.deu != null && l2 < sR2.dev) {
            vector2 = sR2.deu.clone();
            if (!this.a(player, vector2, 0.9)) {
                sR2.deu = null;
                sR2.dev = 0L;
                vector2 = null;
            }
        } else {
            vector2 = null;
        }
        if (vector2 == null) {
            vector2 = this.a(player, vector, sR2);
            if (vector2 == null || vector2.lengthSquared() < 0.01) {
                vector2 = rl2.ac(player, player2);
            }
            if (vector2 == null || vector2.lengthSquared() < 0.01) {
                return false;
            }
            sR2.deu = vector2.clone();
            sR2.dev = l2 + 700L;
        }
        this.cVp.a(ud2, sR2, sS.BYPASS, l2);
        vector2.setY(0);
        if (vector2.lengthSquared() < 0.01) {
            return false;
        }
        vector2.normalize();
        if (l2 - sR2.dew < 50L) {
            return true;
        }
        Vector vector4 = player.getVelocity();
        vector4.setX(vector4.getX() * 0.55 + vector2.getX() * 0.19);
        vector4.setZ(vector4.getZ() * 0.55 + vector2.getZ() * 0.19);
        player.setVelocity(vector4);
        sR2.cZA = l2;
        sR2.dew = l2;
        return true;
    }

    boolean a(ud ud2, Player player, Player player2, Location location, sR sR2, long l2) {
        double[] dArray;
        rl rl2 = this.cVp.HZ();
        if (ud2 == null || player == null || player2 == null || location == null || sR2 == null || location.getWorld() == null || !location.getWorld().equals((Object)player.getWorld()) || sR2.cew || sR2.dae || sR2.del || rl2.z0(player) || !rl2.C(player) || rl2.n(player.getEyeLocation(), location)) {
            return false;
        }
        Vector vector = location.toVector().subtract(player.getLocation().toVector()).setY(0.0);
        if (vector.lengthSquared() < 0.01) {
            return false;
        }
        vector.normalize();
        Vector vector2 = player2.getLocation().toVector().subtract(player.getLocation().toVector()).setY(0.0);
        if (vector2.lengthSquared() > 0.01) {
            vector2.normalize();
        } else {
            vector2 = vector.clone();
        }
        Vector vector3 = null;
        double d2 = -999.0;
        for (double d3 : dArray = new double[]{62.0, -62.0, 82.0, -82.0}) {
            boolean bl2;
            Vector vector4 = rl2.d(vector.clone(), Math.toRadians(d3)).setY(0.0);
            if (vector4.lengthSquared() < 0.01) continue;
            vector4.normalize();
            if (!this.a(player, vector4, 0.9)) continue;
            Location location2 = player.getEyeLocation().clone().add(vector4.clone().multiply(0.85));
            Location location3 = player.getEyeLocation().clone().add(vector4.clone().multiply(1.25));
            boolean bl3 = rl2.n(location2, location);
            boolean bl4 = rl2.n(location3, location);
            if (!bl3 && !bl4) continue;
            double d4 = (bl3 ? 7.0 : 3.0) + ((bl2 = this.a(player, vector4, 1.8)) ? 3.0 : 0.5) + vector4.dot(vector2) * 0.8 - (this.d(player, vector4) ? 8.0 : 0.0);
            if (!(d4 > d2)) continue;
            d2 = d4;
            vector3 = vector4;
        }
        if (vector3 == null) {
            return false;
        }
        this.cVp.a(ud2, sR2, sS.BYPASS, l2);
        sR2.deu = vector3.clone();
        sR2.dev = l2 + 700L;
        if (l2 - sR2.dew >= 50L) {
            Vector vector5 = player.getVelocity();
            vector5.setX(vector5.getX() * 0.55 + vector3.getX() * 0.18);
            vector5.setZ(vector5.getZ() * 0.55 + vector3.getZ() * 0.18);
            player.setSprinting(true);
            player.setVelocity(vector5);
            sR2.cZA = l2;
            sR2.ddG = l2;
            sR2.dew = l2;
        }
        return true;
    }

    boolean c(Player player, Vector vector) {
        if (vector == null || vector.lengthSquared() < 0.01) {
            return false;
        }
        Location location = player.getLocation();
        World world = location.getWorld();
        if (world == null) {
            return false;
        }
        Vector vector2 = vector.clone().setY(0).normalize();
        Location location2 = location.clone().add(vector2.multiply(0.5));
        Block block = this.cVq.ak(location2);
        Block block2 = this.cVq.a(block, BlockFace.UP);
        return block.getType().isSolid() && block2.getType().isSolid();
    }

    boolean d(Player player, Vector vector) {
        if (vector == null || vector.lengthSquared() < 0.01) {
            return false;
        }
        Location location = player.getLocation();
        Vector vector2 = vector.clone().setY(0).normalize();
        Location location2 = location.clone().add(vector2.multiply(1.0));
        Block block = this.cVq.ak(location2);
        Block block2 = this.cVq.a(block, BlockFace.DOWN);
        Block block3 = this.cVq.a(block2, BlockFace.DOWN);
        return !block.getType().isSolid() && !block2.getType().isSolid() && !block3.getType().isSolid();
    }

    boolean a(Player player, Player player2, sR sR2, double d2) {
        rl rl2 = this.cVp.HZ();
        if (d2 < 4.0 || d2 > 10.0) {
            return false;
        }
        long l2 = rl2.o(player.getEyeLocation(), player2.getEyeLocation()) ? 600L : Math.max(900L, 600L);
        return sR2.dai > l2;
    }

    boolean S(Player player) {
        double[][] dArrayArray;
        rl rl2 = this.cVp.HZ();
        Location location = player.getLocation();
        World world = location.getWorld();
        if (world == null) {
            return player.isOnGround();
        }
        if (rl2.z0(player)) {
            return false;
        }
        for (double[] dArray : dArrayArray = new double[][]{{0.0, 0.0}, {0.3, 0.0}, {-0.3, 0.0}, {0.0, 0.3}, {0.0, -0.3}, {0.2, 0.2}, {-0.2, 0.2}, {0.2, -0.2}, {-0.2, -0.2}}) {
            Location location2 = location.clone().add(dArray[0], -0.1, dArray[1]);
            Block block = rl2.ak(location2);
            if (!block.getType().isSolid()) continue;
            double d2 = (double)block.getY() + 1.0;
            if (!(location.getY() >= d2 - 0.1) || !(location.getY() <= d2 + 0.5)) continue;
            return true;
        }
        return player.isOnGround();
    }

    boolean B(Player player) {
        rl rl2 = this.cVp.HZ();
        Location location = player.getLocation();
        Block block = rl2.c(location.getWorld(), location.getBlockX(), (int)Math.floor(location.getY() - 0.1), location.getBlockZ());
        Block block2 = rl2.a(location, 0, -1, 0);
        return rl2.s(block.getType()) || rl2.s(block2.getType());
    }

    boolean b(Player player, Player player2, double d2) {
        if (!this.B(player)) {
            return false;
        }
        return !(d2 > 5.0);
    }
}

