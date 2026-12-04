/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.FluidCollisionMode
 *  org.bukkit.Location
 *  org.bukkit.Material
 *  org.bukkit.Sound
 *  org.bukkit.SoundCategory
 *  org.bukkit.World
 *  org.bukkit.block.Block
 *  org.bukkit.block.BlockFace
 *  org.bukkit.block.data.BlockData
 *  org.bukkit.block.data.type.RespawnAnchor
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.Player
 *  org.bukkit.util.RayTraceResult
 *  org.bukkit.util.Vector
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.PracticeBotPlugin;
import com.sheldera.practicebot.x.qQ;
import com.sheldera.practicebot.x.qT;
import com.sheldera.practicebot.x.rd;
import com.sheldera.practicebot.x.rl;
import com.sheldera.practicebot.x.sL;
import com.sheldera.practicebot.x.sR;
import com.sheldera.practicebot.x.sb;
import com.sheldera.practicebot.x.ud;
import java.util.UUID;
import org.bukkit.Bukkit;
import org.bukkit.FluidCollisionMode;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.Sound;
import org.bukkit.SoundCategory;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.block.data.BlockData;
import org.bukkit.block.data.type.RespawnAnchor;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.util.RayTraceResult;
import org.bukkit.util.Vector;

final class ra {
    private static final long cMH = 1200L;
    private static final long cMI = 12000L;
    private static final long cMJ = 900L;
    private static final long cMK = 650L;
    private static final long cML = 500L;
    private static final long cMM = 650L;
    private static final long cMN = 500L;
    private static final int cMO = 4096;
    private static final BlockFace[] cMP = new BlockFace[]{BlockFace.DOWN, BlockFace.NORTH, BlockFace.SOUTH, BlockFace.EAST, BlockFace.WEST};
    private static final double[][] cMQ = new double[][]{{0.0, 0.0, 0.0}, {0.28, 0.0, 0.0}, {-0.28, 0.0, 0.0}, {0.0, 0.0, 0.28}, {0.0, 0.0, -0.28}, {0.0, 0.28, 0.0}, {0.0, -0.28, 0.0}};
    private static final double[][] cMR = new double[][]{{0.0, 0.0}, {0.24, 0.0}, {-0.24, 0.0}, {0.0, 0.24}, {0.0, -0.24}};
    private final sL cMS = new sL(4096);
    private final rd cMT;

    ra(rd rd2) {
        this.cMT = rd2;
    }

    boolean a(ud ud2, Player player, Player player2, qQ qQ2, sR sR2, sb sb2, long l2) {
        rl rl2 = this.cMT.HZ();
        PracticeBotPlugin practiceBotPlugin = this.cMT.Ia();
        if (!this.b(player, player2, sb2)) {
            return false;
        }
        boolean bl2 = sb2.Km().getType() == Material.RESPAWN_ANCHOR;
        this.a(sR2, sb2.Kj() ? sb2.Kk() : sb2.Kn());
        rl2.b(ud2, player, sR2.dbN, sR2);
        if (!bl2 && !rl2.a(player, sb2.Kj() ? sb2.Kk() : sb2.Kn(), qQ2)) {
            return false;
        }
        boolean bl3 = sR2 != null && l2 <= sR2.dci;
        this.a(sR2, sb2.Km(), l2, 1200L);
        rl2.a(sR2, qQ2, player2, l2);
        sR2.dbS = true;
        sR2.dbT = true;
        sR2.daB = true;
        sR2.dbK = l2;
        sR2.cZu = l2;
        sR2.dcf = 0;
        sR2.dcg = 0L;
        rl2.o(sR2);
        rl2.n(sR2);
        this.a(sR2, sb2.Kj() ? sb2.Kk() : sb2.Kn());
        boolean bl4 = sb2.Km().getType() == Material.RESPAWN_ANCHOR && this.z(sb2.Km());
        long l3 = this.c(qQ2);
        long l4 = bl4 ? 0L : this.d(qQ2);
        long l5 = bl4 ? this.g(sR2, l2) : this.e(qQ2);
        Runnable runnable = () -> {
            boolean bl3;
            if (!sR2.dbS || !rl2.F(player2)) {
                this.e(player, sR2);
                return;
            }
            this.a(sR2, sb2.Kn());
            rl2.b(ud2, player, sR2.dbN, sR2);
            boolean bl4 = bl3 = sb2.Km().getType() != Material.RESPAWN_ANCHOR;
            if (bl3 && !rl2.a(player, sb2.Kn(), qQ2)) {
                this.e(player, sR2);
                return;
            }
            if (!this.a(player, player2, sb2, true)) {
                this.e(player, sR2);
                return;
            }
            if (sb2.Km().getType() != Material.RESPAWN_ANCHOR) {
                rl2.a(player, Material.RESPAWN_ANCHOR);
                sb2.Km().setType(Material.RESPAWN_ANCHOR, false);
                this.cMT.Ic();
                long l4 = System.currentTimeMillis();
                this.a(sR2, sb2.Km(), l4, 1200L);
                this.b(sR2, sb2.Km(), l4, 12000L);
                sR2.dci = Math.max(sR2.dci, l4 + 900L);
                player.swingMainHand();
            }
            practiceBotPlugin.BD().b((Entity)player, () -> {
                if (!sR2.dbS || !rl2.F(player2)) {
                    this.e(player, sR2);
                    return;
                }
                if (!this.a(player, player2, sb2, false)) {
                    if (this.a(ud2, player, player2, sb2, qQ2, sR2, bl3)) {
                        sR2.cZv = System.currentTimeMillis();
                    }
                    this.e(player, sR2);
                    return;
                }
                this.a(sR2, sb2.Kn());
                rl2.b(ud2, player, sR2.dbN, sR2);
                if (!this.z(sb2.Km())) {
                    rl2.a(player, Material.GLOWSTONE);
                    this.x(sb2.Km());
                    player.swingMainHand();
                }
                long l4 = System.currentTimeMillis();
                this.a(sR2, sb2.Km(), l4, 1200L);
                if (this.a(sR2, sb2.Km(), l4) || this.b(sR2, sb2.Km(), l4)) {
                    this.b(sR2, sb2.Km(), l4, 12000L);
                }
                sR2.dcj = Math.max(sR2.dcj, l4 + this.ab(l5));
                sR2.dci = Math.max(sR2.dci, l4 + 650L);
                practiceBotPlugin.BD().b((Entity)player, () -> {
                    if (!sR2.dbS || !rl2.F(player2)) {
                        this.e(player, sR2);
                        return;
                    }
                    boolean bl3 = this.a(player, player2, sb2, false);
                    if (!bl3) {
                        rl2.q(sR2);
                    }
                    this.a(sR2, sb2.Kn());
                    rl2.b(ud2, player, sR2.dbN, sR2);
                    boolean bl4 = this.a(ud2, player, player2, sb2, qQ2, sR2, bl3);
                    if (bl4 && bl3 && sR2 != null) {
                        sR2.dci = 0L;
                    }
                    if (bl4 && sb2.Jr() >= 2.75) {
                        sR2.dbM = System.currentTimeMillis() + 900L;
                    }
                    if (bl4) {
                        sR2.cZv = System.currentTimeMillis();
                        if (sb2.Ks() && this.cMT.a(player, player2, sb2)) {
                            practiceBotPlugin.BD().b((Entity)player, () -> this.a(ud2, player, player2, qQ2, sR2, sb2), 2L);
                        }
                    }
                    this.e(player, sR2);
                }, l5);
            }, l4);
        };
        if (sb2.Kj()) {
            this.a(sR2, sb2.Kk());
            if (!rl2.a(player, sR2.dbN, qQ2)) {
                this.e(player, sR2);
                return false;
            }
            rl2.b(ud2, player, sR2.dbN, sR2);
            rl2.a(player, Material.GLOWSTONE);
            sb2.Kl().setType(Material.GLOWSTONE, false);
            player.swingMainHand();
            practiceBotPlugin.BD().b((Entity)player, runnable, l3);
        } else {
            runnable.run();
        }
        return true;
    }

    long c(qQ qQ2) {
        return switch (qQ2.Hs()) {
            case qT.PRO -> this.af(2L, 3L);
            case qT.HARD -> this.af(3L, 4L);
            case qT.MEDIUM -> this.af(4L, 5L);
            default -> this.af(5L, 7L);
        };
    }

    long d(qQ qQ2) {
        return switch (qQ2.Hs()) {
            case qT.PRO -> this.af(2L, 3L);
            case qT.HARD -> this.af(3L, 4L);
            case qT.MEDIUM -> this.af(4L, 6L);
            default -> this.af(6L, 8L);
        };
    }

    long e(qQ qQ2) {
        return switch (qQ2.Hs()) {
            case qT.PRO -> this.af(2L, 4L);
            case qT.HARD -> this.af(3L, 5L);
            case qT.MEDIUM -> this.af(5L, 7L);
            default -> this.af(7L, 10L);
        };
    }

    private long g(sR sR2, long l2) {
        if (sR2 == null || sR2.dcj <= l2) {
            return 0L;
        }
        long l3 = sR2.dcj - l2;
        return Math.max(1L, (l3 + 49L) / 50L);
    }

    private long ab(long l2) {
        return Math.max(0L, l2) * 50L;
    }

    long af(long l2, long l3) {
        if (l3 <= l2) {
            return l2;
        }
        return l2 + (long)this.cMT.Ib().nextInt((int)(l3 - l2 + 1L));
    }

    boolean b(Player player, Player player2, Block block) {
        return this.a(player, player2, block, true);
    }

    boolean a(Player player, Player player2, Block block, boolean bl2) {
        rl rl2 = this.cMT.HZ();
        if (block == null || !this.w(block)) {
            return false;
        }
        if (rl2.ab(block) || rl2.ac(block) && !this.v(block)) {
            return false;
        }
        if (!this.u(block)) {
            return false;
        }
        if (!this.a(player, block, 4.15)) {
            return false;
        }
        if (!rl2.aa(block)) {
            return false;
        }
        if (this.a(block, player) || this.a(block, player2)) {
            return false;
        }
        return !bl2 || this.cMT.a(block, 1, 1) < 2;
    }

    boolean c(Player player, Player player2, Block block) {
        if (player == null || player2 == null || block == null || block.getType() != Material.RESPAWN_ANCHOR) {
            return false;
        }
        if (!this.w(player, player2)) {
            return false;
        }
        if (this.a(block, player) || this.a(block, player2)) {
            return false;
        }
        return this.h(player, block) || this.i(player, block);
    }

    boolean d(Player player, Player player2, Block block) {
        rl rl2 = this.cMT.HZ();
        if (block == null || !this.w(block)) {
            return false;
        }
        if (rl2.ab(block) || rl2.ac(block) && !this.v(block)) {
            return false;
        }
        if (!this.u(block)) {
            return false;
        }
        if (!rl2.aa(block)) {
            return false;
        }
        if (this.a(block, player) || this.a(block, player2)) {
            return false;
        }
        return this.a(player, block, 3.15);
    }

    boolean a(Player player, Block block, double d2) {
        rl rl2 = this.cMT.HZ();
        if (player == null || block == null || block.getWorld() == null || !player.getWorld().equals((Object)block.getWorld())) {
            return false;
        }
        Location location = block.getLocation().add(0.5, 0.5, 0.5);
        double d3 = player.getEyeLocation().distance(location);
        if (d3 > d2 || d3 < 0.95) {
            return false;
        }
        if (rl2.h(player.getLocation(), location) > d2) {
            return false;
        }
        return this.b(player, block, d2);
    }

    boolean h(Player player, Block block) {
        rl rl2 = this.cMT.HZ();
        if (player == null || block == null || block.getType() != Material.RESPAWN_ANCHOR) {
            return false;
        }
        if (block.getWorld() == null || !player.getWorld().equals((Object)block.getWorld())) {
            return false;
        }
        Location location = block.getLocation().add(0.5, 0.5, 0.5);
        double d2 = player.getEyeLocation().distance(location);
        if (d2 > 4.15 || d2 < 0.95) {
            return false;
        }
        if (rl2.h(player.getLocation(), location) > 4.15) {
            return false;
        }
        return this.a(player.getEyeLocation(), block, 4.15);
    }

    boolean i(Player player, Block block) {
        if (player == null || block == null || block.getWorld() == null || !player.getWorld().equals((Object)block.getWorld())) {
            return false;
        }
        Location location = block.getLocation().add(0.5, 0.5, 0.5);
        double d2 = 5.050000000000001;
        return player.getEyeLocation().distance(location) <= d2 && this.cMT.HZ().h(player.getLocation(), location) <= d2 && this.a(player.getEyeLocation(), block, d2);
    }

    boolean a(Player player, sb sb2) {
        if (this.h(player, sb2.Km())) {
            return true;
        }
        return sb2.Kj() && this.a(player, sb2.Km(), sb2.Kl());
    }

    boolean a(Player player, Block block, Block block2) {
        rl rl2 = this.cMT.HZ();
        if (player == null || block == null || block2 == null) {
            return false;
        }
        if (block.getWorld() == null || !player.getWorld().equals((Object)block.getWorld())) {
            return false;
        }
        if (block2.getWorld() == null || !player.getWorld().equals((Object)block2.getWorld())) {
            return false;
        }
        Location location = block.getLocation().add(0.5, 0.5, 0.5);
        Location location2 = block2.getLocation().add(0.5, 0.5, 0.5);
        if (player.getEyeLocation().distance(location) > 4.15 || rl2.h(player.getLocation(), location) > 4.15) {
            return false;
        }
        if (player.getEyeLocation().distance(location2) > 3.9) {
            return false;
        }
        if (!this.b(player, block2, block)) {
            return false;
        }
        return this.a(player.getEyeLocation(), block2, 3.9);
    }

    boolean b(Player player, Block block, double d2) {
        rl rl2 = this.cMT.HZ();
        if (player == null || block == null || block.getWorld() == null || !player.getWorld().equals((Object)block.getWorld())) {
            return false;
        }
        Location location = player.getEyeLocation();
        double d3 = d2 * d2;
        for (BlockFace blockFace : cMP) {
            Block block2 = rl2.a(block, blockFace);
            if (!block2.getType().isSolid() || rl2.ab(block2)) continue;
            BlockFace blockFace2 = blockFace.getOppositeFace();
            double d4 = (double)block2.getX() + 0.5 + (double)blockFace2.getModX() * 0.5;
            double d5 = (double)block2.getY() + 0.5 + (double)blockFace2.getModY() * 0.5;
            double d6 = (double)block2.getZ() + 0.5 + (double)blockFace2.getModZ() * 0.5;
            for (double[] dArray : cMR) {
                double d7 = d4;
                double d8 = d5;
                double d9 = d6;
                if (blockFace2 == BlockFace.UP || blockFace2 == BlockFace.DOWN) {
                    d7 += dArray[0];
                    d9 += dArray[1];
                } else if (blockFace2 == BlockFace.NORTH || blockFace2 == BlockFace.SOUTH) {
                    d7 += dArray[0];
                    d8 += dArray[1];
                } else {
                    d9 += dArray[0];
                    d8 += dArray[1];
                }
                if (!(ra.a(location, d7, d8, d9) <= d3) || !this.a(location, d7, d8, d9, block2, blockFace2)) continue;
                return true;
            }
        }
        return false;
    }

    boolean a(Location location, Block block, double d2) {
        double d3 = (double)block.getX() + 0.5;
        double d4 = (double)block.getY() + 0.5;
        double d5 = (double)block.getZ() + 0.5;
        double d6 = d2 * d2;
        for (double[] dArray : cMQ) {
            double d7 = d3 + dArray[0];
            double d8 = d4 + dArray[1];
            double d9 = d5 + dArray[2];
            if (!(ra.a(location, d7, d8, d9) <= d6) || !this.a(location, d7, d8, d9, block, null, false)) continue;
            return true;
        }
        return false;
    }

    boolean b(Location location, Location location2, Block block) {
        if (location == null || location2 == null || block == null || location.getWorld() == null || location.getWorld() != location2.getWorld()) {
            return false;
        }
        return this.a(location, location2.getX(), location2.getY(), location2.getZ(), block, null, false);
    }

    private boolean a(Location location, double d2, double d3, double d4, Block block, BlockFace blockFace, boolean bl2) {
        boolean bl3;
        double d5;
        double d6;
        if (location == null || block == null || location.getWorld() == null || location.getWorld() != block.getWorld()) {
            return false;
        }
        double d7 = d2 - location.getX();
        double d8 = Math.sqrt(d7 * d7 + (d6 = d3 - location.getY()) * d6 + (d5 = d4 - location.getZ()) * d5);
        if (d8 < 0.1) {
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
        double d9 = d8 + (blockFace == null ? 0.02 : 0.03);
        int n9 = sL.an(d9);
        int n10 = blockFace == null ? Integer.MIN_VALUE : blockFace.ordinal();
        int n11 = bl2 ? 1 : 0;
        int n12 = this.cMS.a(n2, uUID, n3, n4, n5, n6, n7, n8, n9, block.getX(), block.getY(), block.getZ(), n10, n11);
        if (n12 != -1) {
            return n12 == 1;
        }
        RayTraceResult rayTraceResult = location.getWorld().rayTraceBlocks(location, new Vector(d7 / d8, d6 / d8, d5 / d8), d9, FluidCollisionMode.NEVER, true);
        boolean bl4 = bl3 = rayTraceResult == null && bl2;
        if (rayTraceResult != null) {
            Block block2 = rayTraceResult.getHitBlock();
            bl3 = block2 != null && block2.getWorld().equals((Object)block.getWorld()) && block2.getX() == block.getX() && block2.getY() == block.getY() && block2.getZ() == block.getZ() && (blockFace == null || rayTraceResult.getHitBlockFace() == blockFace);
        }
        this.cMS.a(n2, uUID, n3, n4, n5, n6, n7, n8, n9, block.getX(), block.getY(), block.getZ(), n10, n11, bl3);
        return bl3;
    }

    private boolean b(Location location, Location location2, Block block, BlockFace blockFace) {
        if (location == null || location2 == null || block == null || blockFace == null || location.getWorld() == null || location.getWorld() != location2.getWorld()) {
            return false;
        }
        return this.a(location, location2.getX(), location2.getY(), location2.getZ(), block, blockFace, false);
    }

    private boolean a(Location location, double d2, double d3, double d4, Block block, BlockFace blockFace) {
        return this.a(location, d2, d3, d4, block, blockFace, false);
    }

    private static double a(Location location, double d2, double d3, double d4) {
        double d5 = d2 - location.getX();
        double d6 = d3 - location.getY();
        double d7 = d4 - location.getZ();
        return d5 * d5 + d6 * d6 + d7 * d7;
    }

    int a(Block block, int n2, int n3) {
        if (block == null || block.getWorld() == null) {
            return 0;
        }
        int n4 = 0;
        World world = block.getWorld();
        int n5 = Math.max(world.getMinHeight(), block.getY() - Math.max(0, n3));
        int n6 = Math.min(world.getMaxHeight() - 1, block.getY() + Math.max(0, n3));
        int n7 = Math.max(0, n2);
        for (int i2 = -n7; i2 <= n7; ++i2) {
            for (int i3 = n5; i3 <= n6; ++i3) {
                for (int i4 = -n7; i4 <= n7; ++i4) {
                    if (this.cMT.HZ().c(world, block.getX() + i2, i3, block.getZ() + i4).getType() != Material.RESPAWN_ANCHOR) continue;
                    ++n4;
                }
            }
        }
        return n4;
    }

    Block e(Player player, Player player2, Block block) {
        Location location = block.getLocation().add(0.5, 0.5, 0.5);
        BlockFace blockFace = this.m(location, player.getLocation());
        if (blockFace == null) {
            return null;
        }
        Block block2 = this.cMT.HZ().a(block, blockFace);
        if (!this.d(player, player2, block2)) {
            return null;
        }
        if (!this.b(player, block2, block)) {
            return null;
        }
        Vector vector = block2.getLocation().add(0.5, 0.5, 0.5).toVector().subtract(location.toVector());
        Vector vector2 = player2.getLocation().toVector().subtract(location.toVector());
        vector.setY(0.0);
        vector2.setY(0.0);
        if (vector.lengthSquared() > 0.0 && vector2.lengthSquared() > 0.0 && vector.normalize().dot(vector2.normalize()) > 0.25) {
            return null;
        }
        return block2;
    }

    boolean b(Player player, Block block, Block block2) {
        rl rl2 = this.cMT.HZ();
        Location location = player.getLocation();
        Location location2 = block.getLocation().add(0.5, 0.5, 0.5);
        Location location3 = block2.getLocation().add(0.5, 0.5, 0.5);
        double d2 = rl2.h(location, location2);
        if (d2 < 0.55 || d2 > 1.85) {
            return false;
        }
        Vector vector = location2.toVector().subtract(location.toVector());
        Vector vector2 = location3.toVector().subtract(location2.toVector());
        vector.setY(0.0);
        vector2.setY(0.0);
        if (vector.lengthSquared() < 0.01 || vector2.lengthSquared() < 0.01) {
            return false;
        }
        return vector.normalize().dot(vector2.normalize()) >= 0.88;
    }

    BlockFace m(Location location, Location location2) {
        if (location == null || location2 == null || location.getWorld() != location2.getWorld()) {
            return null;
        }
        double d2 = location2.getX() - location.getX();
        double d3 = location2.getZ() - location.getZ();
        if (Math.abs(d2) < 0.001 && Math.abs(d3) < 0.001) {
            return null;
        }
        if (Math.abs(d2) >= Math.abs(d3)) {
            return d2 >= 0.0 ? BlockFace.EAST : BlockFace.WEST;
        }
        return d3 >= 0.0 ? BlockFace.SOUTH : BlockFace.NORTH;
    }

    boolean u(Block block) {
        rl rl2 = this.cMT.HZ();
        for (BlockFace blockFace : cMP) {
            Block block2 = rl2.a(block, blockFace);
            if (!block2.getType().isSolid() || rl2.ab(block2)) continue;
            return true;
        }
        return false;
    }

    private boolean v(Block block) {
        Material material = block.getType();
        return material == Material.FIRE || material == Material.SOUL_FIRE;
    }

    boolean w(Block block) {
        Material material = block.getType();
        return material.isAir() || material == Material.FIRE || material == Material.SOUL_FIRE || material == Material.SHORT_GRASS || material == Material.TALL_GRASS || material == Material.SNOW;
    }

    boolean a(Block block, Player player) {
        int n2;
        if (block == null || player == null) {
            return false;
        }
        Location location = player.getLocation();
        double d2 = (double)block.getX() + 0.5;
        double d3 = (double)block.getZ() + 0.5;
        double d4 = Math.sqrt(Math.pow(d2 - location.getX(), 2.0) + Math.pow(d3 - location.getZ(), 2.0));
        if (d4 > 0.82) {
            return false;
        }
        int n3 = block.getY();
        return n3 >= (n2 = (int)Math.floor(location.getY())) && n3 <= n2 + 1;
    }

    private void a(sR sR2, Block block, long l2, long l3) {
        if (sR2 == null || block == null || block.getWorld() == null) {
            return;
        }
        sR2.dbO = block.getLocation().clone();
        sR2.dbP = Math.max(sR2.dbP, l2 + Math.max(500L, l3));
    }

    private void b(sR sR2, Block block, long l2, long l3) {
        if (sR2 == null || block == null || block.getWorld() == null) {
            return;
        }
        sR2.dbQ = block.getLocation().clone();
        sR2.dbR = Math.max(sR2.dbR, l2 + Math.max(1000L, l3));
    }

    private boolean a(sR sR2, Block block, long l2) {
        if (sR2 == null || block == null || sR2.dbQ == null) {
            return false;
        }
        if (l2 > sR2.dbR || sR2.dbQ.getWorld() == null || block.getWorld() == null || !sR2.dbQ.getWorld().equals((Object)block.getWorld())) {
            return false;
        }
        return sR2.dbQ.getBlockX() == block.getX() && sR2.dbQ.getBlockY() == block.getY() && sR2.dbQ.getBlockZ() == block.getZ();
    }

    private boolean b(sR sR2, Block block, long l2) {
        if (sR2 == null || block == null || sR2.dbO == null) {
            return false;
        }
        if (l2 > sR2.dbP || sR2.dbO.getWorld() == null || block.getWorld() == null || !sR2.dbO.getWorld().equals((Object)block.getWorld())) {
            return false;
        }
        return sR2.dbO.getBlockX() == block.getX() && sR2.dbO.getBlockY() == block.getY() && sR2.dbO.getBlockZ() == block.getZ();
    }

    private void a(sR sR2, Block block) {
        if (sR2 == null || block == null || !this.b(sR2, block, System.currentTimeMillis())) {
            return;
        }
        if (block.getType() != Material.RESPAWN_ANCHOR) {
            sR2.dbO = null;
            sR2.dbP = 0L;
            if (sR2.dbQ != null && sR2.dbQ.getWorld() != null && sR2.dbQ.getWorld().equals((Object)block.getWorld()) && sR2.dbQ.getBlockX() == block.getX() && sR2.dbQ.getBlockY() == block.getY() && sR2.dbQ.getBlockZ() == block.getZ()) {
                sR2.dbQ = null;
                sR2.dbR = 0L;
            }
        }
    }

    boolean b(Player player, Player player2, sb sb2) {
        boolean bl2;
        rl rl2 = this.cMT.HZ();
        rl2.E(player);
        boolean bl3 = sb2.Km().getType() == Material.RESPAWN_ANCHOR;
        boolean bl4 = bl3 && this.z(sb2.Km());
        boolean bl5 = bl2 = bl4 || rl2.l(player, Material.GLOWSTONE) >= 1;
        return this.w(player, player2) && bl2 && (bl3 ? this.c(player, player2, sb2.Km()) : rl2.l(player, Material.RESPAWN_ANCHOR) >= 1 && this.b(player, player2, sb2.Km())) && (!sb2.Kj() || this.d(player, player2, sb2.Kl()));
    }

    boolean a(Player player, Player player2, sb sb2, boolean bl2) {
        rl rl2 = this.cMT.HZ();
        if (!this.w(player, player2)) {
            return false;
        }
        rl2.E(player);
        if (bl2) {
            return (!sb2.Kj() || sb2.Kl().getType() == Material.GLOWSTONE) && (sb2.Km().getType() == Material.RESPAWN_ANCHOR ? this.c(player, player2, sb2.Km()) : this.b(player, player2, sb2.Km()));
        }
        boolean bl3 = sb2.Km().getType() == Material.RESPAWN_ANCHOR && this.z(sb2.Km());
        return !(sb2.Kj() && sb2.Kl().getType() != Material.GLOWSTONE || sb2.Km().getType() != Material.RESPAWN_ANCHOR || !this.a(player, sb2) || !bl3 && rl2.l(player, Material.GLOWSTONE) < 1);
    }

    boolean w(Player player, Player player2) {
        return player != null && player2 != null && Bukkit.isOwnedByCurrentRegion((Entity)player2) && player.isValid() && player2.isValid() && !player.isDead() && !player2.isDead() && player.getWorld().equals((Object)player2.getWorld()) && this.cMT.i(player.getWorld());
    }

    boolean a(Player player, Player player2, sb sb2, qQ qQ2) {
        boolean bl2;
        rl rl2 = this.cMT.HZ();
        if (player == null || player2 == null || sb2 == null) {
            return false;
        }
        if (!this.w(player, player2)) {
            return false;
        }
        if (sb2.Km().getType() != Material.RESPAWN_ANCHOR || !this.z(sb2.Km())) {
            return false;
        }
        if (sb2.Kn().distance(player2.getLocation().add(0.0, 1.0, 0.0)) > 8.0) {
            return sb2.Kj() ? this.a(player, sb2.Km(), sb2.Kl()) : this.h(player, sb2.Km());
        }
        double d2 = this.cMT.b(sb2.Kn(), player2);
        double d3 = this.cMT.b(sb2.Kn(), player);
        double d4 = sb2.Kj() ? d3 * 0.48 : d3;
        double d5 = player.getHealth() + Math.max(0.0, player.getAbsorptionAmount());
        double d6 = Math.max(d2, sb2.Jr());
        boolean bl3 = bl2 = this.s0(player) && d6 >= 0.05;
        if (!bl2) {
            double d7 = sb2.Ko() ? 2.0 : 1.0;
            if (d4 >= d5 - d7) {
                return false;
            }
        }
        if (!bl2 && !this.cMT.a(d4, d5, d6, sb2.Ko()) && d4 > Math.max(1.5, d2 * 1.35)) {
            return false;
        }
        return d6 >= 0.05 || d4 <= 0.75;
    }

    private boolean s0(Player player) {
        if (player == null) {
            return false;
        }
        return player.getInventory().getItemInMainHand().getType() == Material.TOTEM_OF_UNDYING || player.getInventory().getItemInOffHand().getType() == Material.TOTEM_OF_UNDYING;
    }

    private boolean a(ud ud2, Player player, Player player2, sb sb2, qQ qQ2, sR sR2, boolean bl2) {
        boolean bl3;
        long l2;
        boolean bl4;
        rl rl2 = this.cMT.HZ();
        if (player == null || sb2 == null || sb2.Km() == null) {
            return false;
        }
        if (sb2.Km().getType() != Material.RESPAWN_ANCHOR) {
            return false;
        }
        if (!this.cMT.i(sb2.Km().getWorld())) {
            return false;
        }
        boolean bl5 = this.b(player, sb2);
        boolean bl6 = bl4 = this.a(player, sb2) || bl5;
        if (!bl4) {
            if (sR2 != null) {
                long l3 = System.currentTimeMillis();
                this.a(sR2, sb2.Km(), l3, 1200L);
                if (this.z(sb2.Km())) {
                    sR2.dci = Math.max(sR2.dci, l3 + 500L);
                }
            }
            return false;
        }
        boolean bl7 = sR2 != null && (this.a(sR2, sb2.Km(), System.currentTimeMillis()) || this.b(sR2, sb2.Km(), System.currentTimeMillis()));
        boolean bl8 = false;
        if (!this.z(sb2.Km())) {
            if (rl2.l(player, Material.GLOWSTONE) < 1) {
                return false;
            }
            rl2.b(ud2, player, sb2.Kn(), sR2);
            rl2.a(player, Material.GLOWSTONE);
            this.x(sb2.Km());
            player.swingMainHand();
            if (bl7) {
                this.b(sR2, sb2.Km(), System.currentTimeMillis(), 12000L);
            }
            bl8 = true;
        }
        if (sR2 != null) {
            l2 = System.currentTimeMillis();
            this.a(sR2, sb2.Km(), l2, 1200L);
            if (bl8) {
                long l4 = this.ab(this.e(qQ2));
                sR2.dcj = Math.max(sR2.dcj, l2 + l4);
            }
            sR2.dci = Math.max(sR2.dci, l2 + 650L);
        }
        if (!this.z(sb2.Km())) {
            return false;
        }
        l2 = System.currentTimeMillis();
        if (sR2 != null && sR2.dcj > l2) {
            sR2.dci = Math.max(sR2.dci, sR2.dcj + 500L);
            return false;
        }
        boolean bl9 = this.c(player, player2, sb2);
        boolean bl10 = sR2 != null && (this.b(sR2, sb2.Km(), l2) || this.a(sR2, sb2.Km(), l2));
        boolean bl11 = bl3 = this.a(player, player2, sb2, qQ2) || this.d(player, player2, sb2) || bl10 && bl9 || bl2 && bl9;
        if (!bl3) {
            if (sR2 != null && bl9) {
                sR2.dci = Math.max(sR2.dci, System.currentTimeMillis() + 650L);
            }
            return false;
        }
        rl2.b(ud2, player, sb2.Kn(), sR2);
        rl2.a(player, Material.RESPAWN_ANCHOR, Material.GLOWSTONE, Material.END_CRYSTAL);
        player.swingMainHand();
        boolean bl12 = this.c(player, sb2);
        if (bl12) {
            if (sR2 != null) {
                sR2.dcj = 0L;
            }
            this.a(sR2, sb2.Km());
        }
        if (!bl12 && sR2 != null && sb2.Km().getType() == Material.RESPAWN_ANCHOR) {
            sR2.dci = Math.max(sR2.dci, System.currentTimeMillis() + 500L);
        }
        return bl12;
    }

    private boolean b(Player player, sb sb2) {
        if (player == null || sb2 == null || sb2.Km() == null || sb2.Km().getWorld() == null) {
            return false;
        }
        if (!player.getWorld().equals((Object)sb2.Km().getWorld())) {
            return false;
        }
        Location location = sb2.Kn();
        if (location == null) {
            location = sb2.Km().getLocation().add(0.5, 0.5, 0.5);
        }
        double d2 = 5.050000000000001;
        return player.getEyeLocation().distance(location) <= d2 && this.cMT.HZ().h(player.getLocation(), location) <= d2 && this.a(player.getEyeLocation(), sb2.Km(), d2);
    }

    private boolean c(Player player, Player player2, sb sb2) {
        if (player == null || sb2 == null || sb2.Km() == null || sb2.Km().getType() != Material.RESPAWN_ANCHOR) {
            return false;
        }
        Location location = sb2.Kn();
        if (location == null) {
            location = sb2.Km().getLocation().add(0.5, 0.5, 0.5);
        }
        double d2 = player2 != null && player2.isValid() && !player2.isDead() && player.getWorld().equals((Object)player2.getWorld()) ? this.cMT.b(location, player2) : 0.0;
        double d3 = this.cMT.b(location, player);
        double d4 = sb2.Kj() ? d3 * 0.48 : d3;
        double d5 = player.getHealth() + Math.max(0.0, player.getAbsorptionAmount());
        double d6 = sb2.Ko() ? 2.0 : 1.0;
        if (d4 >= d5 - d6) {
            return false;
        }
        return this.cMT.a(d4, d5, Math.max(d2, sb2.Jr()), sb2.Ko()) || d4 <= Math.max(1.5, Math.max(d2, sb2.Jr()) * 1.35);
    }

    private boolean d(Player player, Player player2, sb sb2) {
        if (player == null || sb2 == null || sb2.Km() == null || sb2.Km().getType() != Material.RESPAWN_ANCHOR) {
            return false;
        }
        Location location = sb2.Kn();
        if (location == null) {
            location = sb2.Km().getLocation().add(0.5, 0.5, 0.5);
        }
        double d2 = player2 != null && player2.isValid() && !player2.isDead() && player.getWorld().equals((Object)player2.getWorld()) ? this.cMT.b(location, player2) : 0.0;
        double d3 = this.cMT.b(location, player);
        double d4 = sb2.Kj() ? d3 * 0.48 : d3;
        double d5 = player.getHealth() + Math.max(0.0, player.getAbsorptionAmount());
        double d6 = sb2.Ko() ? 2.0 : 1.0;
        if (d4 >= d5 - d6) {
            return false;
        }
        if (!this.cMT.a(d4, d5, Math.max(d2, sb2.Jr()), sb2.Ko()) && d4 > Math.max(1.5, Math.max(d2, sb2.Jr()) * 1.35)) {
            return false;
        }
        return sb2.Jr() >= 0.05 || d2 >= 0.05 || d4 <= 0.75 || sb2.Ks() || sb2.Kq() || sb2.Kp();
    }

    boolean c(Player player, sb sb2) {
        World world = sb2.Kn().getWorld();
        if (world == null || !this.cMT.i(world)) {
            return false;
        }
        if (sb2.Km().getType() != Material.RESPAWN_ANCHOR || !this.z(sb2.Km())) {
            return false;
        }
        BlockData blockData = sb2.Km().getBlockData();
        sb2.Km().setType(Material.AIR, false);
        this.cMT.Ic();
        this.cMT.HZ().ai(sb2.Kn());
        boolean bl2 = world.createExplosion(sb2.Kn(), 5.0f, true, true);
        if (!bl2 && sb2.Km().getType().isAir()) {
            sb2.Km().setBlockData(blockData, false);
            this.cMT.Ic();
        }
        return bl2;
    }

    void x(Block block) {
        if (block.getType() != Material.RESPAWN_ANCHOR) {
            return;
        }
        BlockData blockData = block.getBlockData();
        if (blockData instanceof RespawnAnchor) {
            RespawnAnchor respawnAnchor = (RespawnAnchor)blockData;
            boolean bl2 = respawnAnchor.getCharges() > 0;
            respawnAnchor.setCharges(Math.max(1, respawnAnchor.getCharges()));
            block.setBlockData((BlockData)respawnAnchor, false);
            if (!bl2) {
                this.y(block);
            }
        }
    }

    private void y(Block block) {
        if (block == null || block.getWorld() == null) {
            return;
        }
        block.getWorld().playSound(block.getLocation().add(0.5, 0.5, 0.5), Sound.BLOCK_RESPAWN_ANCHOR_CHARGE, SoundCategory.BLOCKS, 1.0f, 1.0f);
    }

    boolean z(Block block) {
        RespawnAnchor respawnAnchor;
        BlockData blockData;
        return block.getType() == Material.RESPAWN_ANCHOR && (blockData = block.getBlockData()) instanceof RespawnAnchor && (respawnAnchor = (RespawnAnchor)blockData).getCharges() > 0;
    }

    void a(sR sR2, Location location) {
        sR2.dbN = location != null ? location.clone() : null;
    }

    void e(Player player, sR sR2) {
        rl rl2 = this.cMT.HZ();
        if (player != null && player.isValid() && !player.isDead() && !rl2.u1(player)) {
            rl2.E(player);
            rl2.a(player, Material.END_CRYSTAL, Material.RESPAWN_ANCHOR);
        }
        sR2.dbS = false;
        sR2.dbT = false;
        sR2.dbN = null;
        sR2.daB = false;
        sR2.dbC = false;
        rl2.f(sR2);
    }

    Location b(Player player, Player player2, Location location) {
        rl rl2 = this.cMT.HZ();
        if (location == null || location.getWorld() == null) {
            return null;
        }
        World world = location.getWorld();
        Location location2 = null;
        double d2 = -999.0;
        for (int i2 = -2; i2 <= 2; ++i2) {
            for (int i3 = -2; i3 <= 2; ++i3) {
                Location location3 = location.clone().add((double)i2, -1.0, (double)i3);
                Location location4 = rl2.a(world, location3, location.getY() - 3.0);
                if (location4 == null || location4.distance(player.getLocation()) > 12.0 || !rl2.o(player.getEyeLocation(), location4.clone().add(0.0, 1.0, 0.0))) continue;
                double d3 = rl2.h(location4, player2.getLocation());
                double d4 = rl2.h(location4, location);
                double d5 = 8.0 - d3 - d4 * 0.5;
                if (this.cMT.q1(player2) && d3 <= 2.2) {
                    d5 += 3.0;
                }
                if (!(d5 > d2)) continue;
                d2 = d5;
                location2 = location4;
            }
        }
        return location2;
    }

    void a(ud ud2, Player player, Player player2, qQ qQ2, sR sR2, sb sb2) {
        rl rl2 = this.cMT.HZ();
        long l2 = System.currentTimeMillis();
        if (!this.w(player, player2)) {
            return;
        }
        if (!rl2.a(sR2, qQ2, l2) || rl2.c(sR2, qQ2, l2)) {
            return;
        }
        if (rl2.l(sR2, l2)) {
            return;
        }
        if (!rl2.k(player, Material.ENDER_PEARL)) {
            return;
        }
        Location location = this.b(player, player2, sb2.Kn());
        if (location == null) {
            return;
        }
        Vector vector = rl2.p(player.getEyeLocation(), location);
        if (vector == null && rl2.o(player.getEyeLocation(), location.clone().add(0.0, 1.0, 0.0))) {
            vector = rl2.q(player.getEyeLocation(), location);
        }
        if (vector == null || !rl2.p(vector)) {
            return;
        }
        rl2.a(ud2, player, player2, qQ2, sR2, location, vector);
    }
}

