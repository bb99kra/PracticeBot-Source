/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.FluidCollisionMode
 *  org.bukkit.Location
 *  org.bukkit.Material
 *  org.bukkit.block.Block
 *  org.bukkit.block.BlockFace
 *  org.bukkit.entity.Player
 *  org.bukkit.util.RayTraceResult
 *  org.bukkit.util.Vector
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.qQ;
import com.sheldera.practicebot.x.rF;
import com.sheldera.practicebot.x.rd;
import com.sheldera.practicebot.x.rl;
import com.sheldera.practicebot.x.sR;
import com.sheldera.practicebot.x.sb;
import org.bukkit.FluidCollisionMode;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.entity.Player;
import org.bukkit.util.RayTraceResult;
import org.bukkit.util.Vector;

final class qZ {
    private static final BlockFace[] cME = new BlockFace[]{BlockFace.NORTH, BlockFace.SOUTH, BlockFace.EAST, BlockFace.WEST};
    private final rd cMF;
    private final rl cMG;

    qZ(rd rd2) {
        this.cMF = rd2;
        this.cMG = rd2.HZ();
    }

    boolean a(double d2, double d3, double d4, boolean bl2, boolean bl3, boolean bl4, boolean bl5) {
        if (!bl3) {
            return false;
        }
        if (!bl2) {
            return true;
        }
        double d5 = d2 - d3;
        if (d5 < 1.25) {
            return false;
        }
        if (bl4 && d2 >= 3.25) {
            return true;
        }
        if (bl5 && d2 >= 4.25 && d4 >= 1.5) {
            return true;
        }
        return d2 >= 5.25 && d4 >= 2.0;
    }

    boolean a(sb sb2, double d2, Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        boolean bl2;
        rl rl2 = this.cMF.HZ();
        if (sb2 == null) {
            return false;
        }
        if (sb2.Jr() >= player2.getHealth()) {
            return true;
        }
        boolean bl3 = this.t(player, player2);
        boolean bl4 = sb2.Kq() || this.q1(player2) || this.r0(player2);
        boolean bl5 = bl2 = rl2.h(player2, sR2) && sR2.dbW > 0L && l2 - sR2.dbW <= 980L;
        if (bl2 && d2 > 1.5 && !bl4 && !bl3) {
            return false;
        }
        if (!bl4 && !bl3 && d2 > 1.5 && !this.a(sb2, sR2, l2)) {
            return false;
        }
        double d3 = sb2.Dk();
        if (sb2.Ks()) {
            d3 += 9.5;
        }
        if (sb2.Kq()) {
            d3 += 7.5;
        }
        if (bl3) {
            d3 += 6.0;
        }
        if (sb2.Kp()) {
            d3 += 4.0;
        }
        if (sb2.Ko()) {
            d3 += 3.0;
        }
        if (sb2.Kj()) {
            d3 += 0.75;
        }
        if (!sb2.Kj()) {
            d3 += 1.25;
        }
        if (rl2.h(player.getLocation(), player2.getLocation()) <= 3.25) {
            d3 += 1.25;
        }
        if (d2 <= 0.0) {
            return true;
        }
        if (sb2.Kp() && !bl4 && !bl3 && d2 >= d3 + 2.0) {
            return false;
        }
        double d4 = sb2.Ks() ? -2.5 : (sb2.Kq() || bl3 ? -1.5 : (sb2.Kp() ? -0.5 : (sb2.Ko() ? 0.0 : 4.0)));
        return d3 + d4 >= d2;
    }

    boolean a(sb sb2, sR sR2, long l2) {
        long l3;
        if (sb2 == null || sR2 == null) {
            return false;
        }
        if (sb2.Ko() || sb2.Ks() || sb2.Kp() || l2 < sR2.dbM) {
            return true;
        }
        long l4 = Math.floorDiv(l2, 750L);
        return Math.floorMod(l4 + (l3 = (long)sb2.Km().getX() * 31L + (long)sb2.Km().getY() * 17L + (long)sb2.Km().getZ() * 13L), 2L) == 0L;
    }

    double a(Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        Block block;
        rl rl2 = this.cMF.HZ();
        double d2 = this.b(player, player2, qQ2);
        if (rl2.q(sR2, l2)) {
            block = rl2.ak(sR2.ddw);
            d2 = Math.max(d2, this.a(player, player2, qQ2, block) + 1.5);
        }
        if (l2 < sR2.dbH && sR2.dbI != null) {
            block = rl2.ak(sR2.dbI);
            d2 = Math.max(d2, this.a(player, player2, qQ2, block) + 2.0);
        }
        if (rl2.i(qQ2) && rl2.d(sR2, qQ2, l2) && rl2.k(player, Material.OBSIDIAN) && !sR2.daH && !rl2.a(player, player2, sR2, qQ2, l2)) {
            d2 = Math.max(d2, this.a(player, player2, qQ2));
        }
        if (rl2.h(player, player2, qQ2, sR2, l2)) {
            d2 = Math.max(d2, 18.0);
        }
        return d2;
    }

    double a(Player player, Player player2, qQ qQ2, Block block) {
        rl rl2 = this.cMF.HZ();
        if (block == null) {
            return -999.0;
        }
        if (block.getType() != Material.OBSIDIAN && block.getType() != Material.BEDROCK) {
            return -999.0;
        }
        if (!rl2.a(block, player2, null, 0L) || rl2.j(player, block) || rl2.c(block, player2)) {
            return -999.0;
        }
        Location location = block.getLocation().add(0.5, 1.0, 0.5);
        if (player.getEyeLocation().distance(location) > 4.5 || player.getEyeLocation().distance(location) < 0.8 || !rl2.n(player.getEyeLocation(), location)) {
            return -999.0;
        }
        rF rF2 = rl2.h(player, player2, block);
        if (!rF2.Jh()) {
            return -999.0;
        }
        double d2 = rF2.Jr();
        double d3 = rF2.Js();
        double d4 = rl2.g(player, player2, block);
        if (d2 < rl2.am(d4)) {
            return -999.0;
        }
        double d5 = d2 * qQ2.Hv() * 2.0 - d3 * qQ2.Hw() * 2.0;
        if (d4 <= 1.0) {
            d5 += 5.0;
        }
        if (d2 >= player2.getHealth()) {
            d5 += 150.0;
        }
        return d5;
    }

    double a(Player player, Player player2, qQ qQ2) {
        rl rl2 = this.cMF.HZ();
        Location location = player2.getLocation();
        double d2 = location.getY();
        double d3 = -999.0;
        for (int i2 = -3; i2 <= 3; ++i2) {
            for (int i3 = -3; i3 <= 3; ++i3) {
                for (int i4 = -3; i4 <= 2; ++i4) {
                    double d4;
                    Block block = rl2.c(location.getWorld(), location.getBlockX() + i2, location.getBlockY() + i4, location.getBlockZ() + i3);
                    if (!block.getType().isAir() || !rl2.k(player, block) || !rl2.a(block, player, player2, qQ2, true, false) || !rl2.a(player, player2, qQ2, block, 0.75, false, false, false) || (d4 = player.getEyeLocation().distance(block.getLocation().add(0.5, 0.5, 0.5))) > 4.5 || d4 < 0.8) continue;
                    Block block2 = rl2.a(block, BlockFace.UP);
                    Block block3 = rl2.a(block2, BlockFace.UP);
                    if (!block2.getType().isAir() || !block3.getType().isAir()) continue;
                    Location location2 = block.getLocation().add(0.5, 1.0, 0.5);
                    rF rF2 = rl2.h(player, player2, block);
                    if (!rF2.Jh()) continue;
                    double d5 = rF2.Jr();
                    double d6 = rF2.Js();
                    double d7 = rl2.g(player, player2, block);
                    if (d5 < rl2.am(d7)) continue;
                    double d8 = 1.75;
                    double d9 = d5 * qQ2.Hv() * 1.9 - d6 * qQ2.Hw() * 1.75 - rl2.h(block.getLocation(), location) * 0.8 - d8;
                    if (this.q1(player2) || this.r0(player2)) {
                        d9 += 2.0;
                    }
                    if (rl2.h(player.getLocation(), location) <= 3.0) {
                        d9 += 1.25;
                    }
                    d3 = Math.max(d3, d9);
                }
            }
        }
        return d3;
    }

    boolean a(Player player, Player player2, qQ qQ2, sR sR2, long l2, Block block, double d2) {
        boolean bl2;
        rl rl2 = this.cMF.HZ();
        if (d2 < 1.75) {
            return false;
        }
        boolean bl3 = this.u(player, player2);
        boolean bl4 = bl2 = this.q1(player2) || this.r0(player2) || bl3 || this.a(block, 1) >= 3;
        if (!bl2) {
            return false;
        }
        double d3 = rl2.h(player.getLocation(), player2.getLocation());
        if (bl3) {
            return d3 <= 7.0;
        }
        if (!rl2.a(sR2, qQ2, l2) || rl2.c(sR2, qQ2, l2)) {
            return false;
        }
        if (rl2.l(sR2, l2)) {
            return false;
        }
        if (!rl2.k(player, Material.ENDER_PEARL)) {
            return false;
        }
        return d3 >= 2.2 && d3 <= 7.0 && l2 >= sR2.ddy;
    }

    int a(Block block, int n2) {
        rl rl2 = this.cMF.HZ();
        if (block == null) {
            return 0;
        }
        int n3 = 0;
        for (int i2 = -n2; i2 <= n2; ++i2) {
            for (int i3 = -n2; i3 <= n2; ++i3) {
                for (int i4 = -n2; i4 <= n2; ++i4) {
                    Block block2 = rl2.a(block, i2, i3, i4);
                    Material material = block2.getType();
                    if (material.isAir() || rl2.ab(block2) || this.o(material) || !material.isSolid()) continue;
                    ++n3;
                }
            }
        }
        return n3;
    }

    boolean o(Material material) {
        return material == Material.OBSIDIAN || material == Material.BEDROCK || material == Material.CRYING_OBSIDIAN || material == Material.ANCIENT_DEBRIS || material == Material.RESPAWN_ANCHOR || material == Material.NETHERITE_BLOCK || material == Material.REINFORCED_DEEPSLATE;
    }

    boolean a(double d2, double d3, double d4, boolean bl2) {
        double d5;
        rl rl2 = this.cMF.HZ();
        double d6 = d5 = bl2 ? 5.0 : 4.0;
        if (d2 >= d3 - d5) {
            return false;
        }
        if (d2 > 9.0) {
            return false;
        }
        return rl2.j(d2, d3, d4);
    }

    double b(Location location, Player player) {
        return this.cMF.HZ().b(location, player);
    }

    double b(Player player, Player player2, qQ qQ2) {
        Block block;
        rl rl2 = this.cMF.HZ();
        Location location = player2.getLocation();
        int n2 = (int)Math.floor(location.getY());
        double d2 = -999.0;
        Block block2 = rl2.w1(player2);
        if (block2 != null) {
            d2 = Math.max(d2, this.a(player, player2, qQ2, block2) + 2.5);
        }
        if ((block = rl2.z(player, player2)) != null) {
            d2 = Math.max(d2, this.a(player, player2, qQ2, block) + 2.0);
        }
        for (int i2 = -3; i2 <= 3; ++i2) {
            for (int i3 = -3; i3 <= 3; ++i3) {
                for (int i4 = n2 - 5; i4 <= n2; ++i4) {
                    rF rF2;
                    Block block3 = rl2.c(player2.getWorld(), location.getBlockX() + i2, i4, location.getBlockZ() + i3);
                    if (block3.getType() != Material.OBSIDIAN && block3.getType() != Material.BEDROCK || !rl2.a(block3, player2, null, 0L) || rl2.j(player, block3) || rl2.c(block3, player2)) continue;
                    Location location2 = block3.getLocation().add(0.5, 1.0, 0.5);
                    if (!rl2.f(player, player2, block3) || player.getEyeLocation().distance(location2) > 4.5 || !rl2.n(player.getEyeLocation(), location2) || !(rF2 = rl2.h(player, player2, block3)).Jh()) continue;
                    double d3 = rF2.Jr();
                    double d4 = rF2.Js();
                    double d5 = d3 * qQ2.Hv() * 2.0 - d4 * qQ2.Hw() * 2.0;
                    if (d3 >= player2.getHealth()) {
                        d5 += 150.0;
                    }
                    d2 = Math.max(d2, d5);
                }
            }
        }
        return d2;
    }

    boolean q1(Player player) {
        Location location = player.getLocation();
        Block block = this.cMG.ak(location);
        Block block2 = this.cMG.a(block, BlockFace.DOWN);
        if (!block2.getType().isSolid()) {
            return false;
        }
        int n2 = 0;
        for (BlockFace blockFace : cME) {
            Block block3 = this.cMG.a(block, blockFace);
            if (!block3.getType().isSolid()) continue;
            ++n2;
        }
        return n2 >= 3;
    }

    boolean r0(Player player) {
        Location location = player.getLocation();
        Block block = this.cMG.ak(location);
        int n2 = 0;
        for (BlockFace blockFace : cME) {
            Block block2 = this.cMG.a(block, blockFace);
            Block block3 = this.cMG.a(block2, BlockFace.UP);
            if (!block2.getType().isSolid() && !block3.getType().isSolid()) continue;
            ++n2;
        }
        Block block4 = this.cMG.a(block, BlockFace.UP);
        return n2 >= 2 || this.cMG.a(block4, BlockFace.UP).getType().isSolid();
    }

    boolean t(Player player, Player player2) {
        rl rl2 = this.cMF.HZ();
        if (player == null || player2 == null || !player.getWorld().equals((Object)player2.getWorld())) {
            return false;
        }
        if (this.q1(player2) || this.r0(player2)) {
            return true;
        }
        if (!rl2.o(player.getEyeLocation(), player2.getEyeLocation())) {
            return true;
        }
        return this.r1(player2) >= 3;
    }

    int r1(Player player) {
        if (player == null) {
            return 0;
        }
        Block block = this.cMG.ak(player.getLocation());
        int n2 = 0;
        for (BlockFace blockFace : cME) {
            Block block2 = this.cMG.a(block, blockFace);
            Block block3 = this.cMG.a(block2, BlockFace.UP);
            if (!this.p(block2.getType()) && !this.p(block3.getType())) continue;
            ++n2;
        }
        Block block4 = this.cMG.a(block, BlockFace.UP);
        if (this.p(this.cMG.a(block4, BlockFace.UP).getType())) {
            ++n2;
        }
        return n2;
    }

    boolean p(Material material) {
        return material.isSolid() && !material.isAir();
    }

    boolean q(Material material) {
        if (material == null || material.isAir() || !material.isSolid()) {
            return false;
        }
        if (this.o(material)) {
            return false;
        }
        return material != Material.BARRIER && material != Material.COMMAND_BLOCK && material != Material.CHAIN_COMMAND_BLOCK && material != Material.REPEATING_COMMAND_BLOCK && material != Material.STRUCTURE_BLOCK && material != Material.JIGSAW && material != Material.END_PORTAL_FRAME;
    }

    boolean u(Player player, Player player2) {
        return this.v(player, player2) != null;
    }

    boolean g(Player player, Block block) {
        if (player == null || block == null || !this.q(block.getType())) {
            return false;
        }
        Location location = player.getLocation();
        return location.getBlockX() == block.getX() && (location.getBlockY() == block.getY() || location.getBlockY() + 1 == block.getY()) && location.getBlockZ() == block.getZ();
    }

    boolean a(Player player, Player player2, Block block) {
        double d2;
        rl rl2 = this.cMF.HZ();
        if (player == null || player2 == null || block == null) {
            return false;
        }
        Location location = player.getEyeLocation();
        Location location2 = player2.getEyeLocation();
        Location location3 = block.getLocation().add(0.5, 0.5, 0.5);
        double d3 = location.distance(location2);
        double d4 = location.distance(location3);
        if (d4 > Math.min(d3 + 0.35, 6.0)) {
            return false;
        }
        if (!this.cMF.b(location, location3, block)) {
            return false;
        }
        Vector vector = location2.toVector().subtract(location.toVector());
        Vector vector2 = location3.toVector().subtract(location.toVector());
        if (vector.lengthSquared() < 0.01 || vector2.lengthSquared() < 0.01) {
            return false;
        }
        double d5 = vector.normalize().dot(vector2.normalize());
        if (d5 < 0.72) {
            return false;
        }
        Vector vector3 = location.toVector().subtract(player2.getLocation().toVector()).setY(0.0);
        Vector vector4 = location3.toVector().subtract(player2.getLocation().toVector()).setY(0.0);
        return !(vector3.lengthSquared() > 0.01) || !(vector4.lengthSquared() > 0.01) || !((d2 = vector3.normalize().dot(vector4.normalize())) < 0.35);
    }

    Block v(Player player, Player player2) {
        RayTraceResult rayTraceResult;
        rl rl2 = this.cMF.HZ();
        if (player == null || player2 == null || !player.getWorld().equals((Object)player2.getWorld())) {
            return null;
        }
        Location location = player2.getLocation();
        Block block = rl2.ak(location);
        Block block2 = rl2.a(block, BlockFace.UP);
        if (this.g(player2, block)) {
            return block;
        }
        if (this.g(player2, block2)) {
            return block2;
        }
        Location location2 = player.getEyeLocation();
        Location location3 = player2.getEyeLocation();
        Vector vector = location3.toVector().subtract(location2.toVector());
        double d2 = vector.length();
        if (d2 > 0.1 && (rayTraceResult = player.getWorld().rayTraceBlocks(location2, vector.normalize(), Math.min(d2, 6.5), FluidCollisionMode.NEVER, true)) != null && rayTraceResult.getHitBlock() != null && this.q(rayTraceResult.getHitBlock().getType()) && this.a(player, player2, rayTraceResult.getHitBlock())) {
            return rayTraceResult.getHitBlock();
        }
        rayTraceResult = null;
        double d3 = -999.0;
        for (BlockFace blockFace : new BlockFace[]{BlockFace.NORTH, BlockFace.SOUTH, BlockFace.EAST, BlockFace.WEST}) {
            for (int i2 = 0; i2 <= 1; ++i2) {
                double d4;
                Block block3 = rl2.a(block, blockFace);
                Block block4 = rl2.a(block3, 0, i2, 0);
                if (!this.q(block4.getType()) || !this.a(player, player2, block4)) continue;
                Location location4 = block4.getLocation().add(0.5, 0.5, 0.5);
                double d5 = player.getEyeLocation().distance(location4);
                double d6 = rl2.h(location4, location);
                Vector vector2 = player.getLocation().toVector().subtract(location.toVector()).setY(0.0);
                Vector vector3 = location4.toVector().subtract(location.toVector()).setY(0.0);
                double d7 = 0.0;
                if (vector2.lengthSquared() > 0.01 && vector3.lengthSquared() > 0.01) {
                    d7 = vector2.normalize().dot(vector3.normalize());
                }
                if (!((d4 = 7.0 - d5 - d6 * 1.35 + d7 * 2.5) > d3)) continue;
                d3 = d4;
                rayTraceResult = block4;
            }
        }
        return d3 > -4.0 ? rayTraceResult : null;
    }

    boolean a(Player player, Player player2, sb sb2) {
        if (sb2 == null) {
            return false;
        }
        if (this.u(player, player2) && !sb2.Kq()) {
            return false;
        }
        return sb2.Kq() || this.q1(player2) || this.r0(player2);
    }
}

