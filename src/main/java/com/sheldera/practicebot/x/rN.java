/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.Location
 *  org.bukkit.Material
 *  org.bukkit.World
 *  org.bukkit.block.Block
 *  org.bukkit.block.BlockFace
 *  org.bukkit.entity.EnderCrystal
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.Player
 *  org.bukkit.util.Vector
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.PracticeBotPlugin;
import com.sheldera.practicebot.x.qQ;
import com.sheldera.practicebot.x.rF;
import com.sheldera.practicebot.x.rM;
import com.sheldera.practicebot.x.rO;
import com.sheldera.practicebot.x.rP;
import com.sheldera.practicebot.x.rQ;
import com.sheldera.practicebot.x.rR;
import com.sheldera.practicebot.x.rY;
import com.sheldera.practicebot.x.rl;
import com.sheldera.practicebot.x.sR;
import com.sheldera.practicebot.x.sw;
import com.sheldera.practicebot.x.ud;
import java.util.Random;
import java.util.UUID;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.entity.EnderCrystal;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.util.Vector;

public final class rN {
    private static final double cSk = 4.5;
    private static final double cSl = 4.5;
    private static final long cSm = 260L;
    private static final double cSn = 0.45;
    private static final double cSo = 12.0;
    private static final double cSp = 13.0;
    private static final double cSq = 26.0;
    private static final double cSr = 2.85;
    private static final long cSs = 50L;
    private static final long cSt = 30L;
    private static final long cSu = 420L;
    private static final long cSv = 980L;
    private static final int cSw = 3;
    private static final long cSx = 600L;
    private static final int cSy = 2;
    private static final int cSz = 2;
    private static final long cSA = 50L;
    private static final double cSB = 3.25;
    private static final double cSC = 6.0;
    private static final double cSD = -0.18;
    private static final double cSE = 2.25;
    private static final double cSF = 0.09;
    private static final double cSG = 3.0;
    private static final double cSH = 15.0;
    private static final double cSI = 2.35;
    private static final double cSJ = 18.0;
    private static final double cSK = 4.75;
    private static final long cSL = 2500L;
    private static final long cSM = 200L;
    private static final long cSN = 700L;
    private static final int cSO = 3;
    private static final double cSP = 3.0;
    private static final int cSQ = 1;
    private static final double cSR = 3.0;
    private static final int cSS = 4;
    private static final int cST = 3;
    private final rl cSU;
    private final PracticeBotPlugin cSV;
    private final Random cSW;
    private final rM cSX;
    private final rY cSY;
    private final sw cSZ;
    private final ThreadLocal<rO> cTa = ThreadLocal.withInitial(rO::new);
    private final ThreadLocal<rQ> cTb = ThreadLocal.withInitial(rQ::new);

    public rN(rl rl2) {
        this.cSU = rl2;
        this.cSV = rl2.Ia();
        this.cSW = rl2.Ib();
        this.cSX = rl2.Iq();
        this.cSY = rl2.Ir();
        this.cSZ = rl2.Io();
    }

    private int V(boolean bl2) {
        if (!this.cSU.IG()) {
            return 4;
        }
        int n2 = this.cSU.Cu();
        if (n2 >= 150) {
            return bl2 ? 3 : 2;
        }
        if (n2 >= 100) {
            return 3;
        }
        return bl2 ? 4 : 3;
    }

    private int W(boolean bl2) {
        if (!this.cSU.IG()) {
            return Integer.MAX_VALUE;
        }
        int n2 = this.cSU.Cu();
        if (n2 >= 150) {
            return bl2 ? 28 : 14;
        }
        if (n2 >= 100) {
            return bl2 ? 36 : 18;
        }
        return bl2 ? 48 : 24;
    }

    private boolean ah(Block block) {
        return block != null && this.u(block.getType());
    }

    private boolean u(Material material) {
        if (material == null) {
            return false;
        }
        return material.isAir() || material == Material.FIRE || material == Material.SOUL_FIRE || material == Material.SHORT_GRASS || material == Material.TALL_GRASS || material == Material.SNOW;
    }

    public boolean d(Player player, Player player2, sR sR2) {
        if (player == null || player2 == null || sR2 == null) {
            return false;
        }
        if (player2.isOnGround()) {
            return false;
        }
        return sR2.def || sR2.dbw || this.cSU.aa(player, player2);
    }

    public boolean a(Block block, Player player, Player player2) {
        int n2;
        if (block == null || player == null || player2 == null) {
            return false;
        }
        Location location = player.getLocation();
        Location location2 = player2.getLocation();
        int n3 = (int)Math.floor(location2.getY());
        int n4 = (int)Math.floor(location.getY());
        int n5 = block.getY();
        if ((n5 == n3 || n5 == n3 - 1) && (n2 = this.cSU.c(location2, 1, n3)) >= 3) {
            return false;
        }
        Location location3 = block.getLocation().add(0.5, 0.5, 0.5);
        return !this.cSU.b(location3, location, 1.0) || this.cSU.c(location, 1, n4) < 2;
    }

    private boolean p(Player player, Block block) {
        if (player == null || block == null || block.getWorld() == null) {
            return true;
        }
        Location location = player.getLocation();
        if (!block.getWorld().equals((Object)location.getWorld())) {
            return true;
        }
        double d2 = (double)block.getX() + 0.5 - location.getX();
        double d3 = (double)block.getZ() + 0.5 - location.getZ();
        int n2 = block.getY();
        int n3 = (int)Math.floor(location.getY());
        if (d2 * d2 + d3 * d3 <= 0.81 && n2 >= n3 - 1 && n2 <= n3 + 1) {
            return true;
        }
        Location location2 = block.getLocation().add(0.5, 1.0, 0.5);
        double d4 = this.cSU.h(location, location2);
        double d5 = location2.getY() - location.getY();
        return d4 < 1.25 && d5 > -0.75 && d5 < 2.05;
    }

    public int p(qQ qQ2) {
        return qQ2 != null && this.cSU.k(qQ2) ? 2 : 3;
    }

    public boolean a(Block block, qQ qQ2) {
        if (block == null) {
            return false;
        }
        if (this.cSU.b(block, 1, 1) >= this.p(qQ2)) {
            return false;
        }
        int n2 = qQ2 != null && this.cSU.k(qQ2) ? 5 : 6;
        return this.cSU.b(block, 2, 1) < n2;
    }

    private boolean ai(Player player, Player player2) {
        int n2;
        if (player == null || player2 == null || !player2.isOnGround()) {
            return false;
        }
        int n3 = (int)Math.floor(player.getLocation().getY());
        return Math.abs(n3 - (n2 = (int)Math.floor(player2.getLocation().getY()))) <= 1;
    }

    private boolean a(Player player, Player player2, Block block, Location location) {
        if (player == null || player2 == null || block == null || location == null || block.getWorld() == null) {
            return false;
        }
        if (!block.getWorld().equals((Object)player2.getWorld()) || !block.getWorld().equals((Object)location.getWorld())) {
            return false;
        }
        if (block.getType() != Material.OBSIDIAN && block.getType() != Material.BEDROCK) {
            return false;
        }
        int n2 = (int)Math.floor(player.getLocation().getY());
        int n3 = (int)Math.floor(player2.getLocation().getY());
        int n4 = Math.min(n2, n3);
        int n5 = Math.max(n2, n3) + 1;
        if (block.getY() < n4 || block.getY() > n5) {
            return false;
        }
        Location location2 = block.getLocation().add(0.5, 1.0, 0.5);
        double d2 = this.cSU.h(location2, player2.getLocation());
        if (d2 < 0.65) {
            return false;
        }
        if (this.cSU.h(location2, location) > 2.85 && d2 > 2.85) {
            return false;
        }
        if (!this.cSU.e((double)block.getY() + 1.0, player2.getLocation().getY())) {
            return false;
        }
        Block block2 = this.cSU.a(block, BlockFace.UP);
        Block block3 = this.cSU.a(block2, BlockFace.UP);
        return block2.getType().isAir() && block3.getType().isAir();
    }

    private int a(Player player, Player player2, Location location, int n2) {
        if (!this.ai(player, player2) || location == null || location.getWorld() == null) {
            return 0;
        }
        if (!player.getWorld().equals((Object)player2.getWorld()) || !player.getWorld().equals((Object)location.getWorld())) {
            return 0;
        }
        World world = location.getWorld();
        Location location2 = player2.getLocation();
        int n3 = (int)Math.floor(player.getLocation().getY());
        int n4 = (int)Math.floor(location2.getY());
        int n5 = Math.max(world.getMinHeight(), Math.min(n3, n4));
        int n6 = Math.min(world.getMaxHeight() - 1, Math.max(n3, n4) + 1);
        int n7 = Math.min(location2.getBlockX(), location.getBlockX()) - 3;
        int n8 = Math.max(location2.getBlockX(), location.getBlockX()) + 3;
        int n9 = Math.min(location2.getBlockZ(), location.getBlockZ()) - 3;
        int n10 = Math.max(location2.getBlockZ(), location.getBlockZ()) + 3;
        int n11 = 0;
        for (int i2 = n7; i2 <= n8; ++i2) {
            for (int i3 = n9; i3 <= n10; ++i3) {
                for (int i4 = n5; i4 <= n6; ++i4) {
                    if (!this.a(player, player2, this.cSU.c(world, i2, i4, i3), location) || ++n11 < n2) continue;
                    return n11;
                }
            }
        }
        return n11;
    }

    public boolean c(Player player, Player player2, Location location) {
        return this.a(player, player2, location, 1) >= 1;
    }

    private boolean m(Player player, Player player2, sR sR2, long l2) {
        return this.ai(player, player2) && !this.cSU.Iq().j(player2, sR2, l2);
    }

    private void c(sR sR2, Player player, Block block, long l2) {
        if (sR2 == null || block == null || block.getWorld() == null) {
            return;
        }
        this.cSU.c(sR2, block, l2);
        sR2.dbb = block.getLocation().clone();
        sR2.dbc = l2;
        sR2.dbd = player == null ? null : player.getUniqueId();
        sR2.dbe = player == null ? null : player.getLocation().clone();
        Location location = block.getLocation().add(0.5, 1.0, 0.5);
        sR2.dbf = location.clone();
        sR2.dbg = Math.max(sR2.dbg, l2 + 260L);
        if (player != null && this.cSU.h(player, sR2) && l2 >= sR2.dbW && l2 <= sR2.dbV + 120L) {
            sR2.dcb = block.getLocation().clone();
            sR2.dcc = Math.max(sR2.dcc, sR2.dbW + 980L);
        }
    }

    public boolean b(Player player, Player player2, Block block, boolean bl2) {
        if (block == null || player2 == null) {
            return false;
        }
        int n2 = this.cSU.y(player, player2);
        if (n2 == Integer.MIN_VALUE) {
            return true;
        }
        if (block.getY() <= n2) {
            return true;
        }
        return bl2 && this.m(player, player2, block);
    }

    public boolean a(Block block, Player player, Player player2, qQ qQ2, boolean bl2) {
        return this.a(block, player, player2, qQ2, bl2, true);
    }

    public boolean a(Block block, Player player, Player player2, qQ qQ2, boolean bl2, boolean bl3) {
        if (!this.a(block, player, player2)) {
            return false;
        }
        if (!this.b(player, player2, block, bl2)) {
            return false;
        }
        if (!this.a(block, qQ2)) {
            return false;
        }
        return !bl3 || this.cSU.a(player, block, qQ2);
    }

    public boolean a(Player player, Player player2, qQ qQ2, sR sR2, long l2, Location location) {
        if (player == null || player2 == null || qQ2 == null || location == null || location.getWorld() == null) {
            return false;
        }
        if (!player.getWorld().equals((Object)player2.getWorld()) || !player.getWorld().equals((Object)location.getWorld())) {
            return false;
        }
        if (this.c(player, player2, location)) {
            return true;
        }
        boolean bl2 = sR2 != null && !player2.isOnGround() && (sR2.def || player2.getVelocity().getY() < -0.06 || this.cSU.v1(player2) <= 3.25);
        Location location2 = sR2 != null && sR2.ddW != null ? sR2.ddW : location;
        Block block = this.cSU.Iw().ao(player, player2, qQ2, sR2, l2);
        if (block != null && block.getWorld() != null && block.getWorld().equals((Object)location.getWorld())) {
            double d2;
            double d3 = this.cSU.h(block.getLocation().add(0.5, 1.0, 0.5), location);
            double d4 = d2 = this.cSU.aa(player, player2) ? 2.85 : 12.0;
            if (d3 <= d2 && (!bl2 || this.a(block, player2, location2))) {
                return true;
            }
        }
        World world = location.getWorld();
        int n2 = location.getBlockX();
        int n3 = location.getBlockY();
        int n4 = location.getBlockZ();
        boolean bl3 = this.cSU.aa(player, player2);
        int n5 = bl3 ? n3 - 13 : n3 - 2;
        int n6 = bl3 ? n3 : n3 + 2;
        double d5 = -999.0;
        for (int i2 = -4; i2 <= 4; ++i2) {
            for (int i3 = n5; i3 <= n6; ++i3) {
                if (i3 < world.getMinHeight() || i3 >= world.getMaxHeight()) continue;
                for (int i4 = -4; i4 <= 4; ++i4) {
                    rF rF2;
                    Block block2 = this.cSU.c(world, n2 + i2, i3, n4 + i4);
                    if (block2.getType() != Material.OBSIDIAN && block2.getType() != Material.BEDROCK || bl2 && !this.a(block2, player2, location2) || !this.cSU.a(player, player2, block2, sR2, l2) || !this.cSU.a(block2, player2, sR2, l2)) continue;
                    double d6 = this.cSU.h(block2.getLocation().add(0.5, 1.0, 0.5), player2.getLocation());
                    if (bl3 && d6 > 2.85 || !(rF2 = this.cSU.h(player, player2, block2)).Jh()) continue;
                    double d7 = this.cSU.a(player, player2, qQ2, block2);
                    if (bl3) {
                        d7 += 2.0;
                    }
                    d5 = Math.max(d5, d7);
                }
            }
        }
        if (this.q(sR2, l2)) {
            Block block3 = this.cSU.ak(sR2.ddw);
            if (!bl2 || this.a(block3, player2, location2)) {
                d5 = Math.max(d5, this.cSU.a(player, player2, qQ2, block3) + 2.0);
            }
        }
        if (l2 < sR2.dbH && sR2.dbI != null) {
            Block block4 = this.cSU.ak(sR2.dbI);
            if (!bl2 || this.a(block4, player2, location2)) {
                d5 = Math.max(d5, this.cSU.a(player, player2, qQ2, block4) + 2.0);
            }
        }
        return bl3 ? d5 > -900.0 : d5 > 1.0;
    }

    public boolean b(Block block, Player player, Player player2) {
        if (block == null || player == null || player2 == null) {
            return false;
        }
        if (!this.m(player, player2, block)) {
            return false;
        }
        Location location = player.getLocation();
        Location location2 = player2.getLocation();
        Location location3 = block.getLocation().add(0.5, 0.5, 0.5);
        int n2 = this.cSU.b(block, 1, 1);
        if (n2 >= 2) {
            return false;
        }
        if (this.cSU.b(location3, location2, 1.2) && n2 >= 2) {
            return false;
        }
        if (this.cSU.b(location3, location, 1.2) && n2 >= 2) {
            return false;
        }
        return (double)block.getY() < Math.floor(location2.getY());
    }

    public boolean a(Block block, Player player, Player player2, qQ qQ2) {
        return this.b(block, player, player2) && this.a(block, qQ2) && this.cSU.a(player, block, qQ2);
    }

    public boolean l(Player player, Player player2, Block block) {
        if (player == null || player2 == null || block == null) {
            return false;
        }
        if (!this.ah(block) || this.cSU.ab(block)) {
            return false;
        }
        if (!this.m(player, player2, block)) {
            return false;
        }
        Block block2 = this.cSU.a(block, BlockFace.DOWN);
        if (block2.getType() == Material.OBSIDIAN) {
            return false;
        }
        if (!block2.getType().isSolid() || this.cSU.ab(block2)) {
            boolean bl2 = false;
            for (BlockFace blockFace : new BlockFace[]{BlockFace.NORTH, BlockFace.SOUTH, BlockFace.EAST, BlockFace.WEST, BlockFace.DOWN}) {
                Block block3 = this.cSU.a(block, blockFace);
                if (!block3.getType().isSolid() || this.cSU.ab(block3) || block3.getType() == Material.OBSIDIAN) continue;
                bl2 = true;
                break;
            }
            if (!bl2) {
                return false;
            }
        }
        Location location = block.getLocation().add(0.5, 0.5, 0.5);
        double d2 = player.getEyeLocation().distance(location);
        if (d2 > 4.5 || d2 < 0.5) {
            return false;
        }
        if (!this.cSU.b(player, block, 4.5)) {
            return false;
        }
        return this.e(block, player2);
    }

    public boolean e(Block block, Player player) {
        Location location = block.getLocation().add(0.5, 0.5, 0.5);
        if (!Bukkit.isOwnedByCurrentRegion((Location)location, (int)1)) {
            return false;
        }
        for (Entity entity : block.getWorld().getNearbyEntities(location, 0.5, 0.5, 0.5)) {
            if (!Bukkit.isOwnedByCurrentRegion((Entity)entity)) continue;
            if (entity instanceof EnderCrystal) {
                return false;
            }
            if (!(entity instanceof Player)) continue;
            Player player2 = (Player)entity;
            if (player != null && player2.getUniqueId().equals(player.getUniqueId()) && player.getLocation().getY() >= (double)block.getY() + 1.04) continue;
            return false;
        }
        return true;
    }

    public boolean a(Player player, Player player2, qQ qQ2, Block block, double d2) {
        return this.a(player, player2, qQ2, block, d2, false, false, true);
    }

    public boolean a(Player player, Player player2, qQ qQ2, Block block, double d2, boolean bl2) {
        return this.a(player, player2, qQ2, block, d2, bl2, false, true);
    }

    public boolean a(Player player, Player player2, qQ qQ2, Block block, double d2, boolean bl2, boolean bl3) {
        return this.a(player, player2, qQ2, block, d2, bl2, bl3, true);
    }

    public boolean a(Player player, Player player2, qQ qQ2, Block block, double d2, boolean bl2, boolean bl3, boolean bl4) {
        rR rR2 = this.a(0, player, player2, qQ2, block, d2, bl2, bl3, bl4);
        Boolean bl5 = this.a(rR2);
        if (bl5 != null) {
            return bl5;
        }
        boolean bl6 = this.b(player, player2, qQ2, block, d2, bl2, bl3, bl4);
        this.a(rR2, bl6);
        return bl6;
    }

    private boolean b(Player player, Player player2, qQ qQ2, Block block, double d2, boolean bl2, boolean bl3, boolean bl4) {
        double d3;
        boolean bl5;
        if (player == null || player2 == null || qQ2 == null || block == null) {
            return false;
        }
        boolean bl6 = bl5 = block.getType() == Material.OBSIDIAN || block.getType() == Material.BEDROCK;
        if (!bl5 && !this.ah(block)) {
            return false;
        }
        if (!bl5 && !this.a(block, qQ2)) {
            return false;
        }
        if (!this.b(player, player2, block, bl3)) {
            return false;
        }
        Block block2 = this.cSU.a(block, BlockFace.UP);
        Block block3 = this.cSU.a(block2, BlockFace.UP);
        if (!block2.getType().isAir() || !block3.getType().isAir()) {
            return false;
        }
        int n2 = this.cSU.y(player, player2);
        if (!(n2 == Integer.MIN_VALUE || block.getY() <= n2 || bl3 && this.m(player, player2, block))) {
            return false;
        }
        Location location = block.getLocation().add(0.5, 1.0, 0.5);
        double d4 = (double)block.getY() + 1.0;
        double d5 = player2.getLocation().getY();
        if (bl2 && this.n(player, player2, block)) {
            d5 = Math.max(d5, d4);
        }
        if (!this.cSU.f(player, player2, block) && !this.cSU.e(d4, d5)) {
            return false;
        }
        if (player.getEyeLocation().distance(location) > 4.5) {
            return false;
        }
        if (player.getEyeLocation().distance(location) < 0.8) {
            return false;
        }
        if (bl4 && !this.cSU.a(player, location, qQ2)) {
            return false;
        }
        if (!this.cSU.n(player.getEyeLocation(), location)) {
            return false;
        }
        double d6 = this.cSU.c(location, player2);
        double d7 = d5 - d4;
        double d8 = d3 = bl3 ? Math.min(Math.max(0.01, d2), this.cSU.am(d7)) : Math.max(d2, this.cSU.am(d7));
        if (d6 < d3) {
            return false;
        }
        if (this.cSU.e(player2, location)) {
            return false;
        }
        return this.cSU.h(player, player2, block).Jh();
    }

    private boolean b(Player player, Player player2, qQ qQ2, Block block, double d2, boolean bl2, boolean bl3) {
        rR rR2 = this.a(1, player, player2, qQ2, block, d2, false, bl2, bl3);
        Boolean bl4 = this.a(rR2);
        if (bl4 != null) {
            return bl4;
        }
        boolean bl5 = this.c(player, player2, qQ2, block, d2, bl2, bl3);
        this.a(rR2, bl5);
        return bl5;
    }

    private boolean c(Player player, Player player2, qQ qQ2, Block block, double d2, boolean bl2, boolean bl3) {
        double d3;
        boolean bl4;
        if (player == null || player2 == null || qQ2 == null || block == null) {
            return false;
        }
        boolean bl5 = bl4 = block.getType() == Material.OBSIDIAN || block.getType() == Material.BEDROCK;
        if (!bl4 && !this.ah(block)) {
            return false;
        }
        if (!bl4 && !this.a(block, qQ2)) {
            return false;
        }
        if (!this.b(player, player2, block, bl2)) {
            return false;
        }
        Block block2 = this.cSU.a(block, BlockFace.UP);
        Block block3 = this.cSU.a(block2, BlockFace.UP);
        if (!block2.getType().isAir() || !block3.getType().isAir()) {
            return false;
        }
        Location location = block.getLocation().add(0.5, 1.0, 0.5);
        double d4 = (double)block.getY() + 1.0;
        double d5 = player2.getLocation().getY();
        if (!this.cSU.f(player, player2, block) && !this.cSU.e(d4, d5)) {
            return false;
        }
        if (player.getEyeLocation().distance(location) > 4.5) {
            return false;
        }
        if (player.getEyeLocation().distance(location) < 0.8) {
            return false;
        }
        if (bl3 && !this.cSU.a(player, location, qQ2)) {
            return false;
        }
        if (!this.cSU.n(player.getEyeLocation(), location)) {
            return false;
        }
        double d6 = this.cSU.c(location, player2);
        double d7 = d5 - d4;
        double d8 = d3 = bl2 ? Math.min(Math.max(0.01, d2), this.cSU.am(d7)) : Math.max(d2, this.cSU.am(d7));
        if (d6 < d3) {
            return false;
        }
        return !this.cSU.e(player2, location);
    }

    private rR a(int n2, Player player, Player player2, qQ qQ2, Block block, double d2, boolean bl2, boolean bl3, boolean bl4) {
        if (player == null || player2 == null || qQ2 == null || block == null || block.getWorld() == null) {
            return null;
        }
        Location location = player.getLocation();
        Location location2 = player2.getLocation();
        Block block2 = this.cSU.a(block, BlockFace.UP);
        Block block3 = this.cSU.a(block2, BlockFace.UP);
        return new rR(n2, block.getWorld().getUID(), block.getX(), block.getY(), block.getZ(), block.getType(), block2.getType(), block3.getType(), player.getUniqueId(), Double.doubleToLongBits(location.getX()), Double.doubleToLongBits(location.getY()), Double.doubleToLongBits(location.getZ()), Float.floatToIntBits(location.getYaw()), Float.floatToIntBits(location.getPitch()), player2.getUniqueId(), Double.doubleToLongBits(location2.getX()), Double.doubleToLongBits(location2.getY()), Double.doubleToLongBits(location2.getZ()), qQ2, Double.doubleToLongBits(d2), bl2, bl3, bl4);
    }

    private Boolean a(rR rR2) {
        if (rR2 == null) {
            return null;
        }
        rQ rQ2 = this.JK();
        return rQ2.cTp.get(rR2);
    }

    private void a(rR rR2, boolean bl2) {
        if (rR2 == null) {
            return;
        }
        rQ rQ2 = this.JK();
        if (rQ2.cTp.size() >= 4096) {
            rQ2.cTp.clear();
        }
        rQ2.cTp.put(rR2, bl2);
    }

    private rQ JK() {
        rQ rQ2 = this.cTb.get();
        int n2 = Bukkit.getCurrentTick();
        long l2 = this.cSU.II();
        if (rQ2.tick != n2 || rQ2.cNr != l2) {
            rQ2.tick = n2;
            rQ2.cNr = l2;
            rQ2.cTp.clear();
        }
        return rQ2;
    }

    public boolean m(Player player, Player player2, Block block) {
        if (player == null || player2 == null || block == null || !player.getWorld().equals((Object)player2.getWorld())) {
            return false;
        }
        if (player2.isOnGround() || this.cSU.v1(player2) < 0.45) {
            return false;
        }
        Location location = player2.getLocation();
        if ((double)block.getY() >= Math.floor(location.getY())) {
            return false;
        }
        Location location2 = block.getLocation().add(0.5, 1.0, 0.5);
        double d2 = location.getY() - (double)block.getY();
        return this.cSU.h(location2, location) <= 2.75 && location.getY() >= (double)block.getY() + 0.85 && d2 <= 13.0;
    }

    public boolean n(Player player, Player player2, Block block) {
        if (player == null || player2 == null || block == null || !player.getWorld().equals((Object)player2.getWorld())) {
            return false;
        }
        int n2 = this.cSU.y(player, player2);
        if (n2 == Integer.MIN_VALUE || block.getY() > n2) {
            return false;
        }
        Location location = block.getLocation().add(0.5, 0.5, 0.5);
        return this.cSU.h(location, player2.getLocation()) <= 1.75;
    }

    public void f(sR sR2, Block block, long l2) {
        this.cSX.c(sR2, block, l2);
    }

    public void n(sR sR2) {
        this.cSX.n(sR2);
    }

    public boolean q(sR sR2, long l2) {
        return this.cSX.q(sR2, l2);
    }

    public boolean d(Player player, sR sR2, qQ qQ2, long l2) {
        return this.cSY.d(player, sR2, qQ2, l2);
    }

    public Location p(Player player, int n2) {
        return this.cSZ.p(player, n2);
    }

    public Location q(Player player, int n2) {
        return this.cSZ.q(player, n2);
    }

    private boolean ap(Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        if (player == null || player2 == null || qQ2 == null || sR2 == null) {
            return false;
        }
        if (!this.cSU.aa(player, player2)) {
            return false;
        }
        if (this.q(sR2, l2) && sR2.ddw != null && this.c(player, player2, sR2, l2, this.cSU.ak(sR2.ddw))) {
            return true;
        }
        if (sR2.dbb != null && sR2.dbd != null && sR2.dbd.equals(player2.getUniqueId()) && l2 - sR2.dbc <= 1200L) {
            return this.c(player, player2, sR2, l2, this.cSU.ak(sR2.dbb));
        }
        return false;
    }

    private boolean c(Player player, Player player2, sR sR2, long l2, Block block) {
        if (player == null || player2 == null || block == null || block.getWorld() == null) {
            return false;
        }
        if (!player.getWorld().equals((Object)player2.getWorld()) || !player.getWorld().equals((Object)block.getWorld())) {
            return false;
        }
        if (block.getType() != Material.OBSIDIAN && block.getType() != Material.BEDROCK) {
            return false;
        }
        if (!this.cSU.a(block, player2, sR2, l2)) {
            return false;
        }
        if (!this.cSU.a(player, player2, block, sR2, l2) && !this.cSU.e((double)block.getY() + 1.0, player2.getLocation().getY())) {
            return false;
        }
        Location location = block.getLocation().add(0.5, 1.0, 0.5);
        double d2 = player.getEyeLocation().distance(location);
        if (d2 > 4.5 || d2 < 0.8) {
            return false;
        }
        if (!this.cSU.n(player.getEyeLocation(), location)) {
            return false;
        }
        rF rF2 = this.cSU.h(player, player2, block);
        return rF2.Jh() && !this.cSU.e(player2, location);
    }

    public boolean w(ud ud2, Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        boolean bl2;
        boolean bl3 = this.cSU.aa(player, player2);
        boolean bl4 = bl2 = !bl3 && this.cSU.ab(player, player2);
        if (!bl3 && !bl2) {
            return false;
        }
        if (this.cSU.r(sR2, l2)) {
            this.cSU.q(sR2);
        }
        if (bl3 && !this.cSU.n(sR2, l2)) {
            if (this.cSU.l(ud2, player, player2, qQ2, sR2, l2)) {
                return true;
            }
            if (this.c(ud2, player, player2, player2.getLocation(), qQ2, sR2, l2)) {
                return true;
            }
            if (this.ap(player, player2, qQ2, sR2, l2)) {
                return true;
            }
        }
        if (this.cSU.d(sR2, qQ2, l2) && this.cSU.k(player, Material.OBSIDIAN)) {
            if (this.cSU.k(ud2, player, player2, qQ2, sR2, l2)) {
                return true;
            }
            if (bl3 && this.cSU.q(ud2, player, player2, qQ2, sR2, l2)) {
                return true;
            }
            if (bl3 && this.cSU.r(ud2, player, player2, qQ2, sR2, l2)) {
                return true;
            }
        }
        return false;
    }

    public boolean p(ud ud2, Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        Location location;
        double d2;
        if (this.cSU.r(sR2, l2)) {
            if (this.cSU.aa(player, player2) || this.d(player, player2, sR2)) {
                this.cSU.q(sR2);
            } else {
                return false;
            }
        }
        double d3 = d2 = player2.isOnGround() ? 0.0 : this.cSU.v1(player2);
        if (!player2.isOnGround() && d2 > 0.45) {
            location = player2.getLocation();
            Vector vector = player2.getVelocity();
            boolean bl2 = sR2.def || d2 <= 3.25 || vector.getY() <= -0.18 && d2 <= 6.0;
            long l3 = rN.a(this.cSU.Cu(), this.cSU.IG(), bl2);
            boolean bl3 = this.cSU.c(player, bl2);
            if (this.a(player2, sR2, l2, l3, location, vector) && bl3) {
                sR2.ddW = this.q(player2, 80);
                sR2.ddV = l2;
                this.a(player2, sR2, location, vector);
            }
            if (sR2.ddW != null) {
                Location location2 = sR2.ddW;
                double d4 = player.getLocation().distance(location2);
                double d5 = player.getLocation().distance(player2.getLocation());
                boolean bl4 = this.b(player, player2, location2, sR2, l2);
                if (bl4 && d4 <= 4.75) {
                    sR2.def = true;
                    sR2.deg = l2;
                    if (bl3 && this.a(ud2, player, player2, location2, qQ2, sR2, l2)) {
                        return true;
                    }
                    if (!this.cSU.n(sR2, l2)) {
                        if (this.cSU.l(ud2, player, player2, qQ2, sR2, l2)) {
                            return true;
                        }
                        if (this.c(ud2, player, player2, location2, qQ2, sR2, l2)) {
                            return true;
                        }
                    }
                }
                double d6 = bl4 ? 2.35 : 3.0;
                double d7 = bl4 ? 18.0 : 15.0;
                boolean bl5 = this.cSU.t(player, player2, qQ2, sR2, l2);
                if (d4 > d6 && d4 < d7 && this.cSU.C(player) && this.cSU.a(sR2, qQ2, l2) && !this.cSU.c(sR2, qQ2, l2) && this.cSU.k(player, Material.ENDER_PEARL) && this.cSU.f(qQ2) && !this.cSU.l(sR2, l2) && (!bl5 || bl4)) {
                    Vector vector2 = this.cSU.p(player.getEyeLocation(), location2);
                    if (vector2 == null && this.cSU.o(player.getEyeLocation(), location2.clone().add(0.0, 1.0, 0.0))) {
                        vector2 = this.cSU.q(player.getEyeLocation(), location2);
                    }
                    if (vector2 != null && this.cSU.p(vector2)) {
                        long l4 = sR2.cZL;
                        if (this.cSU.a(ud2, player, player2, qQ2, sR2, location2, vector2)) {
                            if (sR2.cZL > l4) {
                                sR2.def = true;
                                sR2.deg = sR2.cZL;
                            }
                            return true;
                        }
                    }
                }
                if (this.w(ud2, player, player2, qQ2, sR2, l2)) {
                    return true;
                }
                if (d4 <= 4.5) {
                    sR2.def = true;
                    sR2.deg = l2;
                    this.cSU.a(ud2, player, player2, sR2, l2);
                    if (bl4 && bl3 && this.a(ud2, player, player2, location2, qQ2, sR2, l2)) {
                        return true;
                    }
                    if (!this.cSU.n(sR2, l2)) {
                        boolean bl6;
                        if (this.cSU.l(ud2, player, player2, qQ2, sR2, l2)) {
                            return true;
                        }
                        if (this.c(ud2, player, player2, location2, qQ2, sR2, l2)) {
                            return true;
                        }
                        if (bl3 && this.cSU.d(sR2, qQ2, l2) && this.cSU.k(player, Material.OBSIDIAN) && !(bl6 = this.a(player, player2, location2, sR2, l2)) && this.b(ud2, player, player2, location2, qQ2, sR2, l2)) {
                            return true;
                        }
                    }
                }
            }
        } else {
            sR2.def = false;
            sR2.ddW = null;
            this.z(sR2);
        }
        if (!sR2.dbw) {
            if (this.cSU.c(player, false) && this.aq(player, player2, qQ2, sR2, l2)) {
                sR2.dbw = true;
                sR2.dbx = l2 + 2500L;
                sR2.dby = this.q(player2, 60);
                sR2.dbz = l2;
            }
            return false;
        }
        if (l2 > sR2.dbx || player2.isOnGround() || sR2.dby == null) {
            sR2.dbw = false;
            sR2.dby = null;
            return false;
        }
        if (l2 - sR2.dbz > 200L && this.cSU.c(player, false)) {
            sR2.dby = this.q(player2, 60);
            sR2.dbz = l2;
            if (sR2.dby == null) {
                sR2.dbw = false;
                return false;
            }
        }
        location = sR2.dby;
        double d8 = player.getLocation().distance(location);
        if (d8 > 4.5 && this.cSU.C(player) && l2 - sR2.dbA > 700L && this.cSU.a(sR2, qQ2, l2) && this.cSU.k(player, Material.ENDER_PEARL) && !this.cSU.t(player, player2, qQ2, sR2, l2)) {
            Vector vector = this.cSU.p(player.getEyeLocation(), location);
            if (vector == null && this.cSU.o(player.getEyeLocation(), location.clone().add(0.0, 1.0, 0.0))) {
                vector = this.cSU.q(player.getEyeLocation(), location);
            }
            if (vector != null && this.cSU.p(vector)) {
                long l5 = sR2.cZL;
                if (this.cSU.a(ud2, player, player2, qQ2, sR2, location, vector)) {
                    if (sR2.cZL > l5) {
                        sR2.dbA = sR2.cZL;
                    }
                    return true;
                }
            }
        }
        if (d8 <= 4.5) {
            this.cSU.a(ud2, player, player2, sR2, l2);
            if (!this.cSU.n(sR2, l2)) {
                Block block;
                if (this.cSU.l(ud2, player, player2, qQ2, sR2, l2)) {
                    return true;
                }
                if (this.q(sR2, l2) && (block = this.cSU.ak(sR2.ddw)).getType() == Material.OBSIDIAN && this.cSU.a(block, player2, sR2, l2)) {
                    double d9 = (double)block.getY() + 1.0;
                    double d10 = player2.getLocation().getY();
                    if (this.cSU.f(player, player2, block) && this.c(ud2, player, player2, location, qQ2, sR2, l2)) {
                        return true;
                    }
                }
                if (this.c(ud2, player, player2, location, qQ2, sR2, l2)) {
                    return true;
                }
                if (this.cSU.d(sR2, qQ2, l2) && !this.q(sR2, l2)) {
                    if (!this.cSU.c(player, false)) {
                        return false;
                    }
                    boolean bl7 = this.a(player, player2, location, sR2, l2);
                    if (!bl7 && this.b(ud2, player, player2, location, qQ2, sR2, l2)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    static long a(int n2, boolean bl2, boolean bl3) {
        if (!bl2 || bl3) {
            return 50L;
        }
        if (n2 >= 300) {
            return 250L;
        }
        if (n2 >= 200) {
            return 200L;
        }
        if (n2 >= 100) {
            return 150L;
        }
        if (n2 >= 20) {
            return 100L;
        }
        return 50L;
    }

    private boolean a(Player player, sR sR2, long l2, long l3, Location location, Vector vector) {
        double d2;
        double d3;
        double d4;
        double d5;
        UUID uUID;
        if (sR2.ddW == null || l2 - sR2.ddV > l3) {
            return true;
        }
        UUID uUID2 = uUID = location.getWorld() == null ? null : location.getWorld().getUID();
        if (!player.getUniqueId().equals(sR2.ddX) || uUID == null || !uUID.equals(sR2.ddY)) {
            return true;
        }
        double d6 = location.getX() - sR2.ddZ;
        if (d6 * d6 + (d5 = location.getY() - sR2.dea) * d5 + (d4 = location.getZ() - sR2.deb) * d4 > 2.25) {
            return true;
        }
        double d7 = vector.getX() - sR2.dec;
        return d7 * d7 + (d3 = vector.getY() - sR2.ded) * d3 + (d2 = vector.getZ() - sR2.dee) * d2 > 0.09;
    }

    private void a(Player player, sR sR2, Location location, Vector vector) {
        sR2.ddX = player.getUniqueId();
        sR2.ddY = location.getWorld() == null ? null : location.getWorld().getUID();
        sR2.ddZ = location.getX();
        sR2.dea = location.getY();
        sR2.deb = location.getZ();
        sR2.dec = vector.getX();
        sR2.ded = vector.getY();
        sR2.dee = vector.getZ();
    }

    private void z(sR sR2) {
        sR2.ddX = null;
        sR2.ddY = null;
        sR2.ddZ = Double.NaN;
        sR2.dea = Double.NaN;
        sR2.deb = Double.NaN;
        sR2.dec = Double.NaN;
        sR2.ded = Double.NaN;
        sR2.dee = Double.NaN;
    }

    private boolean a(Player player, Player player2, Location location, sR sR2, long l2) {
        if (player == null || player2 == null || location == null || location.getWorld() == null) {
            return false;
        }
        int n2 = Bukkit.getCurrentTick();
        long l3 = this.cSU.II();
        rO rO2 = this.cTa.get();
        if (rO2.tick != n2 || rO2.cNr != l3) {
            rO2.tick = n2;
            rO2.cNr = l3;
            rO2.cTc.clear();
        }
        Location location2 = player.getLocation();
        Location location3 = player2.getLocation();
        rP rP2 = new rP(location.getWorld().getUID(), location.getBlockX(), location.getBlockY(), location.getBlockZ(), player.getUniqueId(), location2.getBlockX(), location2.getBlockY(), location2.getBlockZ(), player2.getUniqueId(), location3.getBlockX(), location3.getBlockY(), location3.getBlockZ());
        Boolean bl2 = rO2.cTc.get(rP2);
        if (bl2 != null) {
            return bl2;
        }
        World world = location.getWorld();
        boolean bl3 = false;
        for (int i2 = -2; i2 <= 2 && !bl3; ++i2) {
            for (int i3 = -2; i3 <= 2 && !bl3; ++i3) {
                for (int i4 = -2; i4 <= 0 && !bl3; ++i4) {
                    Block block;
                    int n3;
                    int n4;
                    int n5 = rP2.JL() + i2;
                    Material material = world.getType(n5, n4 = rP2.JM() + i4, n3 = rP2.JN() + i3);
                    if (material != Material.OBSIDIAN && material != Material.BEDROCK || !this.cSU.a(block = this.cSU.c(world, n5, n4, n3), player2, sR2, l2) || !this.cSU.f(player, player2, block) || !this.cSU.h(player, player2, block).Jh()) continue;
                    bl3 = true;
                }
            }
        }
        rO2.cTc.put(rP2, bl3);
        return bl3;
    }

    public boolean b(ud ud2, Player player, Player player2, sR sR2, long l2, qQ qQ2) {
        return this.cSY.b(ud2, player, player2, sR2, l2, qQ2);
    }

    public boolean aq(Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        boolean bl2;
        if (!this.cSU.f(qQ2)) {
            return false;
        }
        if (!this.cSU.g(qQ2)) {
            return false;
        }
        if (player2.isOnGround()) {
            return false;
        }
        double d2 = this.cSU.v1(player2);
        if (d2 < 1.5 || d2 > 20.0) {
            return false;
        }
        double d3 = player2.getVelocity().getY();
        boolean bl3 = bl2 = d3 >= 0.15 || d3 < 0.0 && d2 > 2.0;
        if (!bl2) {
            return false;
        }
        if (!this.cSU.k(player, Material.ENDER_PEARL)) {
            return false;
        }
        if (!this.cSU.k(player, Material.OBSIDIAN)) {
            return false;
        }
        return this.cSU.k(player, Material.END_CRYSTAL);
    }

    private boolean b(Player player, Player player2, Location location, sR sR2, long l2) {
        if (player == null || player2 == null || location == null || sR2 == null) {
            return false;
        }
        if (!player.getWorld().equals((Object)player2.getWorld()) || !player.getWorld().equals((Object)location.getWorld())) {
            return false;
        }
        if (player2.isOnGround()) {
            return false;
        }
        double d2 = this.cSU.v1(player2);
        double d3 = player2.getLocation().getY() - player.getLocation().getY();
        double d4 = player2.getVelocity().getY();
        boolean bl2 = d4 < -0.06 || d2 <= 3.25;
        boolean bl3 = d3 >= 0.45 && d3 <= 14.0;
        return bl2 && bl3;
    }

    private boolean a(Block block, Player player, Location location) {
        if (block == null || player == null || location == null || block.getWorld() == null || location.getWorld() == null) {
            return false;
        }
        if (!block.getWorld().equals((Object)player.getWorld()) || !block.getWorld().equals((Object)location.getWorld())) {
            return false;
        }
        if (block.getType() != Material.OBSIDIAN && block.getType() != Material.BEDROCK) {
            return false;
        }
        Location location2 = block.getLocation().add(0.5, 1.0, 0.5);
        Location location3 = player.getLocation();
        double d2 = this.cSU.h(location2, location3);
        double d3 = this.cSU.h(location2, location);
        double d4 = Math.min(location3.getY(), location.getY() + 1.0);
        double d5 = Math.abs(location2.getY() - d4);
        boolean bl2 = block.getX() == location3.getBlockX() && block.getZ() == location3.getBlockZ();
        boolean bl3 = block.getX() == location.getBlockX() && block.getZ() == location.getBlockZ();
        boolean bl4 = d2 <= 0.95 || d3 <= 0.95;
        return (bl2 || bl3 || bl4) && d2 <= 1.55 && d3 <= 1.75 && d5 <= 2.35;
    }

    public boolean b(Player player, Player player2, qQ qQ2, sR sR2, long l2, Location location) {
        return this.a(player, player2, qQ2, sR2, l2, location, 1) >= 1;
    }

    public boolean aj(Player player, Player player2) {
        if (player == null || player2 == null || player.getWorld() == null || !player.getWorld().equals((Object)player2.getWorld())) {
            return false;
        }
        if (player2.isOnGround() || !this.cSU.aa(player, player2)) {
            return false;
        }
        World world = player.getWorld();
        Location location = player.getLocation();
        int n2 = location.getBlockX();
        int n3 = (int)Math.floor(location.getY());
        int n4 = location.getBlockZ();
        int n5 = 3;
        int n6 = Math.max(world.getMinHeight(), n3 - n5);
        int n7 = Math.min(world.getMaxHeight() - 1, n3 + n5);
        int n8 = 0;
        for (int i2 = n2 - n5; i2 <= n2 + n5; ++i2) {
            for (int i3 = n6; i3 <= n7; ++i3) {
                for (int i4 = n4 - n5; i4 <= n4 + n5; ++i4) {
                    if (world.getType(i2, i3, i4) != Material.OBSIDIAN || ++n8 < 4) continue;
                    return true;
                }
            }
        }
        return false;
    }

    private int a(Player player, Player player2, qQ qQ2, sR sR2, long l2, Location location, int n2) {
        int n3;
        if (player == null || player2 == null || qQ2 == null || location == null || location.getWorld() == null) {
            return 0;
        }
        if (!player.getWorld().equals((Object)player2.getWorld()) || !player.getWorld().equals((Object)location.getWorld())) {
            return 0;
        }
        if (player2.isOnGround() || !this.cSU.aa(player, player2)) {
            return 0;
        }
        World world = player2.getWorld();
        Location location2 = player2.getLocation();
        int n4 = (int)Math.floor(player.getLocation().getY());
        int n5 = (int)Math.floor(location2.getY());
        int n6 = Math.max(world.getMinHeight(), Math.max(n4 - 2, (int)Math.ceil(location2.getY() - 13.0)));
        if (n6 > (n3 = Math.min(world.getMaxHeight() - 1, Math.min(n4 + 4, n5 - 1)))) {
            return 0;
        }
        int n7 = Math.min(location2.getBlockX(), location.getBlockX()) - 3;
        int n8 = Math.max(location2.getBlockX(), location.getBlockX()) + 3;
        int n9 = Math.min(location2.getBlockZ(), location.getBlockZ()) - 3;
        int n10 = Math.max(location2.getBlockZ(), location.getBlockZ()) + 3;
        int n11 = 0;
        for (int i2 = n7; i2 <= n8; ++i2) {
            for (int i3 = n9; i3 <= n10; ++i3) {
                for (int i4 = n6; i4 <= n3; ++i4) {
                    Material material = world.getType(i2, i4, i3);
                    if (material != Material.OBSIDIAN && material != Material.BEDROCK) continue;
                    Block block = this.cSU.c(world, i2, i4, i3);
                    Location location3 = block.getLocation().add(0.5, 1.0, 0.5);
                    double d2 = this.cSU.h(location3, location2);
                    double d3 = this.cSU.h(location3, location);
                    if (d2 > 3.0 && d3 > 3.0 || !this.cSU.a(player, player2, block, sR2, l2) && !this.cSU.e((double)block.getY() + 1.0, location2.getY()) || !this.b(player, player2, qQ2, block, 0.01, true, true) || ++n11 < n2) continue;
                    return n11;
                }
            }
        }
        return n11;
    }

    private void b(ud ud2, Player player, Block block, sR sR2) {
        if (player == null || block == null) {
            return;
        }
        this.cSU.c(ud2, player, block.getLocation().add(0.5, 0.5, 0.5), sR2);
    }

    private boolean a(ud ud2, Player player, Player player2, Location location, qQ qQ2, sR sR2, long l2) {
        Block block;
        if (this.cSU.l(sR2)) {
            return false;
        }
        if (!this.cSU.k(player, Material.OBSIDIAN)) {
            return false;
        }
        if (!this.cSU.k(player, Material.END_CRYSTAL)) {
            return false;
        }
        if (!this.cSU.d(sR2, qQ2, l2)) {
            return false;
        }
        if (sR2.daH) {
            return false;
        }
        if (!this.cSU.c(player, true)) {
            return false;
        }
        if (this.aj(player, player2) || this.b(player, player2, qQ2, sR2, l2, location)) {
            return false;
        }
        if (l2 < sR2.dbH && sR2.dbI != null && this.a(block = this.cSU.ak(sR2.dbI), player2, location) && block.getType() == Material.OBSIDIAN && this.cSU.a(block, player2, sR2, l2) && this.cSU.a(player, player2, block, sR2, l2) && this.cSU.h(player, player2, block).Jh()) {
            return false;
        }
        if (this.cSU.q(sR2, l2)) {
            block = this.cSU.ak(sR2.ddw);
            if (this.a(block, player2, location) && block.getType() == Material.OBSIDIAN && this.cSU.a(block, player2, sR2, l2) && this.cSU.a(player, player2, block, sR2, l2) && this.cSU.h(player, player2, block).Jh()) {
                return false;
            }
            this.n(sR2);
        }
        if ((block = this.a(player, player2, location, qQ2, sR2, l2)) == null) {
            return false;
        }
        this.cSU.a(sR2, qQ2, player2, l2);
        this.cSU.o(sR2, l2);
        sR2.def = true;
        sR2.deg = l2;
        sR2.dbH = l2 + 600L;
        sR2.dbI = block.getLocation().add(0.5, 0.5, 0.5);
        this.c(sR2, player2, block, l2);
        this.cSU.a(player, Material.OBSIDIAN);
        if (!(this.ah(block) && this.cSU.k(player, block) && this.a(block, player, player2, qQ2, true, true) && this.b(player, player2, qQ2, block, 0.01, true, true))) {
            sR2.dbH = 0L;
            sR2.dbI = null;
            this.n(sR2);
            sR2.daB = false;
            return false;
        }
        this.b(ud2, player, block, sR2);
        block.setType(Material.OBSIDIAN);
        this.cSU.IH();
        player.swingMainHand();
        this.cSU.m(player, Material.OBSIDIAN);
        this.cSV.BD().b((Entity)player, () -> {
            this.cSU.v0(player);
            sR2.daB = false;
        }, 1L);
        return true;
    }

    private Block a(Player player, Player player2, Location location, qQ qQ2, sR sR2, long l2) {
        if (player == null || player2 == null || location == null || location.getWorld() == null) {
            return null;
        }
        World world = location.getWorld();
        Location location2 = player2.getLocation();
        Location location3 = player.getLocation();
        Location location4 = player.getEyeLocation();
        int n2 = (int)Math.floor(location3.getY());
        int n3 = location.getBlockY();
        int n4 = (int)Math.floor(location2.getY());
        int n5 = Math.max(world.getMinHeight(), Math.min(n2 - 1, n3 - 1));
        int n6 = Math.min(world.getMaxHeight() - 1, Math.max(n2 + 2, n4 - 1));
        n5 = Math.max(n5, (int)Math.ceil(location4.getY() - 4.5 - 1.0));
        n6 = Math.min(n6, (int)Math.floor(location4.getY() + 4.5 - 1.0));
        Block block = null;
        double d2 = -9999.0;
        int n7 = Math.max(Math.min(location.getBlockX(), location2.getBlockX()) - 3, (int)Math.ceil(location4.getX() - 4.5 - 0.5));
        int n8 = Math.min(Math.max(location.getBlockX(), location2.getBlockX()) + 3, (int)Math.floor(location4.getX() + 4.5 - 0.5));
        int n9 = Math.max(Math.min(location.getBlockZ(), location2.getBlockZ()) - 3, (int)Math.ceil(location4.getZ() - 4.5 - 0.5));
        int n10 = Math.min(Math.max(location.getBlockZ(), location2.getBlockZ()) + 3, (int)Math.floor(location4.getZ() + 4.5 - 0.5));
        for (int i2 = n7; i2 <= n8; ++i2) {
            for (int i3 = n9; i3 <= n10; ++i3) {
                for (int i4 = n5; i4 <= n6; ++i4) {
                    Location location5;
                    Block block2;
                    Material material;
                    double d3;
                    double d4;
                    double d5 = (double)i2 + 0.5;
                    double d6 = (double)i4 + 1.0;
                    double d7 = (double)i3 + 0.5;
                    double d8 = d5 - location4.getX();
                    double d9 = d8 * d8 + (d4 = d6 - location4.getY()) * d4 + (d3 = d7 - location4.getZ()) * d3;
                    if (d9 > 20.25 || d9 < 0.64 || !this.u(material = world.getType(i2, i4, i3)) || !this.cSU.k(player, block2 = this.cSU.c(world, i2, i4, i3)) || !this.a(block2, player, player2, qQ2, true, true)) continue;
                    Location location6 = new Location(world, d5, d6, d7);
                    double d10 = this.cSU.h(location6, location2);
                    double d11 = this.cSU.h(location6, location);
                    boolean bl2 = block2.getX() == location2.getBlockX() && block2.getZ() == location2.getBlockZ();
                    boolean bl3 = block2.getX() == location.getBlockX() && block2.getZ() == location.getBlockZ();
                    boolean bl4 = bl2 || bl3 || d10 <= 0.95 || d11 <= 0.95;
                    int n11 = this.cSU.b(block2, 1, 1);
                    if (n11 >= 1) continue;
                    Block block3 = this.cSU.a(block2, BlockFace.UP);
                    Block block4 = this.cSU.a(block3, BlockFace.UP);
                    if (!block3.getType().isAir() || !block4.getType().isAir() || !this.cSU.n(location4, location5 = location6) || !this.b(player, player2, qQ2, block2, 0.01, true, true)) continue;
                    rF rF2 = this.cSU.h(player, player2, block2);
                    double d12 = this.cSU.h(location5, location2);
                    double d13 = this.cSU.h(location5, location);
                    double d14 = this.cSU.h(location5, location3);
                    double d15 = Math.abs((double)block2.getY() + 1.0 - Math.min(location2.getY(), location.getY() + 1.0));
                    double d16 = rF2.Jr() * 3.0 - rF2.Js() * (qQ2 == null ? 1.0 : qQ2.Hw()) - d12 * 2.45 - d13 * 1.65 - d15 * 0.35 - (double)n11 * 1.1;
                    if (bl2) {
                        d16 += 18.0;
                    }
                    if (bl3) {
                        d16 += 12.0;
                    }
                    if (d12 <= 0.95) {
                        d16 += 14.0;
                    } else if (d12 <= 1.35) {
                        d16 += 8.0;
                    }
                    if (d13 <= 0.95) {
                        d16 += 8.0;
                    }
                    if (block2.getY() == n2 || block2.getY() == n2 + 1) {
                        d16 += 3.0;
                    }
                    if (d14 < 1.55) {
                        d16 -= 2.5;
                    }
                    if (sR2 != null && sR2.ddW != null && this.cSU.h(location5, sR2.ddW) <= 1.75) {
                        d16 += 2.0;
                    }
                    if (!(d16 > d2)) continue;
                    d2 = d16;
                    block = block2;
                }
            }
        }
        return d2 > -20.0 ? block : null;
    }

    public boolean b(ud ud2, Player player, Player player2, Location location, qQ qQ2, sR sR2, long l2) {
        int n2;
        int n3;
        double d2;
        boolean bl2;
        boolean bl3;
        if (this.cSU.l(sR2)) {
            return false;
        }
        if (this.cSU.r(sR2, l2) && !this.cSU.aa(player, player2)) {
            return false;
        }
        if (!this.cSU.k(player, Material.OBSIDIAN)) {
            return false;
        }
        if (!this.cSU.k(player, Material.END_CRYSTAL)) {
            return false;
        }
        if (!this.cSU.d(sR2, qQ2, l2)) {
            return false;
        }
        if (sR2.daH) {
            return false;
        }
        World world = location.getWorld();
        if (world == null) {
            return false;
        }
        boolean bl4 = this.cSU.aa(player, player2);
        boolean bl5 = !bl4 && this.cSU.ab(player, player2);
        boolean bl6 = bl3 = bl4 || bl5;
        if (bl5) {
            if (l2 - sR2.cZz < 90L) {
                return false;
            }
            sR2.cZz = l2;
        }
        if (bl4 && this.aj(player, player2)) {
            return false;
        }
        if (bl3 && this.b(player, player2, qQ2, sR2, l2, location)) {
            return false;
        }
        Location location2 = player2.getLocation();
        if (!bl3 && this.c(player, player2, location2)) {
            return false;
        }
        double d3 = location2.getY();
        int n4 = (int)Math.floor(d3);
        int n5 = (int)Math.floor(player.getLocation().getY());
        boolean bl7 = bl2 = player2.isOnGround() && Math.abs(n4 - n5) <= 1;
        if (bl2 && this.m(player, player2, sR2, l2)) {
            return false;
        }
        double d4 = d2 = bl5 ? 26.0 : 13.0;
        int n6 = bl3 ? Math.max(world.getMinHeight(), Math.max((int)Math.ceil(d3 - d2), n5 - 2)) : (n3 = bl2 ? Math.max(world.getMinHeight(), Math.min(n4, n5)) : location.getBlockY() - 1);
        int n7 = bl3 ? Math.min(world.getMaxHeight() - 1, Math.min((int)Math.floor(d3 - 0.85), n5 + 4)) : (bl2 ? Math.min(world.getMaxHeight() - 1, Math.max(n4, n5) + 1) : location.getBlockY() + 1);
        Block block = null;
        double d5 = -999.0;
        int n8 = this.V(bl3);
        int n9 = this.W(bl3);
        int n10 = 0;
        Location location3 = player.getEyeLocation();
        block0: for (n2 = -n8; n2 <= n8; ++n2) {
            for (int i2 = -n8; i2 <= n8; ++i2) {
                for (int i3 = n3; i3 <= n7; ++i3) {
                    double d6;
                    double d7;
                    double d8;
                    double d9;
                    Block block2 = this.cSU.c(world, location2.getBlockX() + n2, i3, location2.getBlockZ() + i2);
                    if (!this.ah(block2) || !this.cSU.k(player, block2) || !this.a(block2, player, player2, qQ2, bl3, true) || (d9 = Math.sqrt((d8 = (double)block2.getX() + 0.5 - location3.getX()) * d8 + (d7 = (double)block2.getY() + 0.5 - location3.getY()) * d7 + (d6 = (double)block2.getZ() + 0.5 - location3.getZ()) * d6)) > 4.5 || d9 < 0.5) continue;
                    Block block3 = this.cSU.a(block2, BlockFace.UP);
                    Block block4 = this.cSU.a(block3, BlockFace.UP);
                    if (!block3.getType().isAir() || !block4.getType().isAir()) continue;
                    if (++n10 > n9) break block0;
                    if (bl3 ? !this.b(player, player2, qQ2, block2, bl4 ? 0.01 : 0.05, bl3, true) : !this.a(player, player2, qQ2, block2, 0.5, false, false, true)) continue;
                    double d10 = this.cSU.h(block2.getLocation().add(0.5, 1.0, 0.5), location2);
                    double d11 = 20.0 - d10;
                    if (block2.getY() == n5) {
                        d11 += 14.0;
                    }
                    if (bl2 && block2.getY() >= Math.min(n4, n5)) {
                        d11 += 8.0;
                    }
                    if (bl5) {
                        d11 += 6.0;
                    }
                    d11 -= (double)Math.max(0, block2.getY() - n5) * 4.0;
                    d11 -= (double)Math.max(0, n5 - block2.getY()) * (bl2 ? 8.0 : 1.25);
                    if (!((d11 -= (double)Math.abs(block2.getY() - n5) * 0.1) > d5)) continue;
                    d5 = d11;
                    block = block2;
                }
            }
        }
        if (block == null) {
            return false;
        }
        this.cSU.a(sR2, qQ2, player2, l2);
        this.cSU.o(sR2, l2);
        this.c(sR2, player2, block, l2);
        this.cSU.a(player, Material.OBSIDIAN);
        n2 = (bl3 ? this.b(player, player2, qQ2, block, bl4 ? 0.01 : 0.05, bl3, true) : this.a(player, player2, qQ2, block, 0.5, false, false, true)) ? 1 : 0;
        if (!(this.ah(block) && this.cSU.k(player, block) && this.a(block, player, player2, qQ2, bl3, true) && n2 != 0)) {
            this.n(sR2);
            sR2.daB = false;
            return false;
        }
        this.b(ud2, player, block, sR2);
        block.setType(Material.OBSIDIAN);
        this.cSU.IH();
        player.swingMainHand();
        this.cSU.m(player, Material.OBSIDIAN);
        this.cSV.BD().b((Entity)player, () -> {
            this.cSU.v0(player);
            sR2.daB = false;
        }, 1L);
        return true;
    }

    public boolean c(ud ud2, Player player, Player player2, Location location, qQ qQ2, sR sR2, long l2) {
        Object object;
        Block block;
        boolean bl2;
        if (this.cSU.l(sR2)) {
            return false;
        }
        if (this.cSU.r(sR2, l2)) {
            return false;
        }
        if (sR2.dbC) {
            return false;
        }
        if (this.cSU.n(sR2, l2)) {
            return false;
        }
        long l3 = this.cSU.a(qQ2, sR2);
        boolean bl3 = bl2 = this.cSU.aa(player, player2) && this.ap(player, player2, qQ2, sR2, l2) && (l2 - sR2.ddx <= 520L || l2 - sR2.dbc <= 520L);
        if (!bl2 && l2 - sR2.cZu < l3) {
            return false;
        }
        if (this.cSU.a(location, 3.0, player, player2, sR2, qQ2, l2) >= 3) {
            return false;
        }
        double d2 = player2.getLocation().getY();
        if (this.q(sR2, l2)) {
            block = this.cSU.ak(sR2.ddw);
            if (block.getType() == Material.OBSIDIAN && this.cSU.a(block, player2, sR2, l2)) {
                double d3;
                Location location2 = block.getLocation().add(0.5, 1.0, 0.5);
                double d4 = (double)block.getY() + 1.0;
                if (this.cSU.e(d4, d2) && (d3 = player.getEyeLocation().distance(location2)) <= 4.5 && d3 >= 0.8) {
                    if (!this.cSU.a(player, location2, qQ2)) {
                        this.n(sR2);
                    } else {
                        object = this.cSU.h(player, player2, block);
                        if (((rF)object).Jh() && !this.cSU.j(player, block)) {
                            boolean bl4 = this.cSU.a(ud2, player, block, player2, qQ2, sR2, l2);
                            if (bl4) {
                                this.n(sR2);
                            }
                            return bl4;
                        }
                        this.n(sR2);
                    }
                }
            } else {
                this.n(sR2);
            }
        }
        if (!this.cSU.c(player, this.cSU.aa(player, player2))) {
            return false;
        }
        block = null;
        double d5 = -999.0;
        int n2 = location.getBlockY();
        Location location3 = player.getEyeLocation();
        Location location4 = player2.getLocation();
        object = location.getWorld();
        int n3 = Math.max(n2 - 13, (int)Math.ceil(location3.getY() - 4.5 - 1.0));
        int n4 = Math.min(n2, (int)Math.floor(location3.getY() + 4.5 - 1.0));
        int n5 = Math.max(location.getBlockX() - 3, (int)Math.ceil(location3.getX() - 4.5 - 0.5));
        int n6 = Math.min(location.getBlockX() + 3, (int)Math.floor(location3.getX() + 4.5 - 0.5));
        int n7 = Math.max(location.getBlockZ() - 3, (int)Math.ceil(location3.getZ() - 4.5 - 0.5));
        int n8 = Math.min(location.getBlockZ() + 3, (int)Math.floor(location3.getZ() + 4.5 - 0.5));
        for (int i2 = n5; i2 <= n6; ++i2) {
            for (int i3 = n7; i3 <= n8; ++i3) {
                for (int i4 = n3; i4 <= n4; ++i4) {
                    rF rF2;
                    Location location5;
                    double d6;
                    double d7;
                    Block block2;
                    double d8;
                    Material material = object.getType(i2, i4, i3);
                    if (material != Material.OBSIDIAN && material != Material.BEDROCK || !this.cSU.e(d8 = (double)(block2 = this.cSU.c((World)object, i2, i4, i3)).getY() + 1.0, d2)) continue;
                    double d9 = (double)i2 + 0.5;
                    double d10 = (double)i3 + 0.5;
                    double d11 = d9 - location3.getX();
                    double d12 = d11 * d11 + (d7 = d8 - location3.getY()) * d7 + (d6 = d10 - location3.getZ()) * d6;
                    if (d12 > 20.25 || d12 < 0.64 || !this.cSU.a(player, location5 = new Location((World)object, d9, d8, d10), qQ2) || !this.cSU.a(block2, player2, sR2, l2) || !(rF2 = this.cSU.h(player, player2, block2)).Jh()) continue;
                    double d13 = rF2.Jr();
                    double d14 = rF2.Js();
                    double d15 = this.cSU.h(location5, location4);
                    double d16 = d2 - d8;
                    double d17 = d13 * 2.0 - d15 * 0.65 - Math.max(0.0, d16) * 0.05 - d14 * qQ2.Hw();
                    if (this.cSU.aa(player, player2)) {
                        d17 += 4.0;
                    }
                    if (!(d17 > d5)) continue;
                    d5 = d17;
                    block = block2;
                }
            }
        }
        if (block != null) {
            double d18 = this.cSU.aa(player, player2) ? -50.0 : 0.0;
            if (d5 > d18) {
                return this.cSU.a(ud2, player, block, player2, qQ2, sR2, l2);
            }
        }
        return false;
    }
}

