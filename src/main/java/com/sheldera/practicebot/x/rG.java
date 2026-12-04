/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.Location
 *  org.bukkit.Material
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
import com.sheldera.practicebot.x.rH;
import com.sheldera.practicebot.x.rI;
import com.sheldera.practicebot.x.rJ;
import com.sheldera.practicebot.x.rK;
import com.sheldera.practicebot.x.rl;
import com.sheldera.practicebot.x.sR;
import com.sheldera.practicebot.x.sc;
import com.sheldera.practicebot.x.sd;
import com.sheldera.practicebot.x.ud;
import java.util.UUID;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.entity.EnderCrystal;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.util.Vector;

public final class rG {
    private static final double cRg = 4.5;
    private static final double cRh = 4.5;
    private static final long cRi = 600L;
    private static final double cRj = 0.45;
    private static final double cRk = 13.0;
    private static final double cRl = 26.0;
    private static final long cRm = 1600L;
    private static final double cRn = 4.5;
    private static final double cRo = 2.25;
    private static final double cRp = 3.25;
    private static final double cRq = 2.85;
    private static final double cRr = 1.85;
    private static final long cRs = 980L;
    private static final long cRt = 260L;
    private static final int cRu = 24;
    private static final long cRv = 260L;
    private final rl cRw;
    private final PracticeBotPlugin cRx;

    public rG(rl rl2) {
        this.cRw = rl2;
        this.cRx = rl2.Ia();
    }

    private boolean p(Player player, Player player2, sR sR2, long l2) {
        if (sR2 == null) {
            return true;
        }
        return sR2.daB || sR2.daJ || sR2.dbC || l2 < sR2.dbH || l2 < sR2.daK || this.cRw.q(sR2, l2) || this.ag(player, player2);
    }

    private boolean ag(Player player, Player player2) {
        if (player == null || player2 == null || !this.cRw.aa(player, player2)) {
            return false;
        }
        return player2.getVelocity().getY() < -0.08 || this.cRw.v1(player2) <= 3.25;
    }

    private boolean a(Player player, Player player2, sR sR2, long l2, boolean bl2, boolean bl3) {
        if (sR2 == null) {
            return true;
        }
        if (sR2.daB || sR2.daJ || sR2.dbC || l2 < sR2.dbH || this.cRw.q(sR2, l2)) {
            return true;
        }
        if (player2 != null && this.cRw.h(player2, sR2) && l2 <= sR2.dbV + 120L) {
            return true;
        }
        if (bl2 && player2 != null) {
            return player2.getVelocity().getY() < -0.08 || this.cRw.v1(player2) <= 3.25;
        }
        return bl3 && player2 != null && player2.getVelocity().getY() < -0.16;
    }

    private boolean a(Player player, sR sR2, long l2, boolean bl2) {
        if (bl2 || !this.cRw.IG()) {
            return true;
        }
        long l3 = Math.max(260L, (long)this.cRw.P(false) * 50L);
        if (sR2 != null && l2 - sR2.cZz < l3) {
            return false;
        }
        boolean bl3 = this.cRw.b(player, "strict-obsidian-search", false);
        if (bl3 && sR2 != null) {
            sR2.cZz = l2;
        }
        return bl3;
    }

    private int e(boolean bl2, boolean bl3) {
        if (bl2 || !this.cRw.IG()) {
            return 4;
        }
        int n2 = this.cRw.Cu();
        if (n2 >= 350) {
            return bl3 ? 1 : 1;
        }
        if (n2 >= 300) {
            return bl3 ? 2 : 1;
        }
        if (n2 >= 250) {
            return bl3 ? 2 : 2;
        }
        if (n2 >= 150) {
            return bl3 ? 2 : 2;
        }
        if (n2 >= 100) {
            return bl3 ? 3 : 2;
        }
        return 3;
    }

    private int T(boolean bl2) {
        if (bl2 || !this.cRw.IG()) {
            return Integer.MAX_VALUE;
        }
        int n2 = this.cRw.Cu();
        if (n2 >= 350) {
            return 5;
        }
        if (n2 >= 300) {
            return 6;
        }
        if (n2 >= 250) {
            return 8;
        }
        if (n2 >= 150) {
            return 10;
        }
        if (n2 >= 100) {
            return 14;
        }
        if (n2 >= 35) {
            return 20;
        }
        return 28;
    }

    private int U(boolean bl2) {
        if (bl2 || !this.cRw.IG()) {
            return 24;
        }
        int n2 = this.cRw.Cu();
        if (n2 >= 350) {
            return 5;
        }
        if (n2 >= 300) {
            return 6;
        }
        if (n2 >= 250) {
            return 7;
        }
        if (n2 >= 150) {
            return 8;
        }
        if (n2 >= 100) {
            return 10;
        }
        if (n2 >= 35) {
            return 14;
        }
        return 18;
    }

    private rJ q(Player player, Player player2, sR sR2, long l2) {
        if (player == null || player2 == null || sR2 == null || !sR2.dcv) {
            return null;
        }
        int n2 = Bukkit.getCurrentTick();
        int n3 = this.cRw.S(this.p(player, player2, sR2, l2));
        if (sR2.dcw == Long.MIN_VALUE || (long)n2 - sR2.dcw >= (long)n3) {
            return null;
        }
        UUID uUID = player2.getUniqueId();
        Location location = player.getLocation();
        Location location2 = player2.getLocation();
        if (sR2.dcx == null || !sR2.dcx.equals(uUID) || sR2.dcy != location.getBlockX() || sR2.dcz != location.getBlockY() || sR2.dcA != location.getBlockZ() || sR2.dcB != location2.getBlockX() || sR2.dcC != location2.getBlockY() || sR2.dcD != location2.getBlockZ() || sR2.dcE != sR2.cZu || sR2.dcF != sR2.cZv || sR2.dcG != sR2.cZy) {
            return null;
        }
        Block block = this.g(player, sR2.dcH);
        Block block2 = this.g(player, sR2.dcI);
        return new rJ(block, block2, sR2.dcJ, sR2.dcK, sR2.dcL);
    }

    private rJ a(Player player, Player player2, sR sR2, rJ rJ2) {
        if (player == null || player2 == null || sR2 == null || rJ2 == null) {
            return rJ2;
        }
        Location location = player.getLocation();
        Location location2 = player2.getLocation();
        sR2.dcv = true;
        sR2.dcw = Bukkit.getCurrentTick();
        sR2.dcx = player2.getUniqueId();
        sR2.dcy = location.getBlockX();
        sR2.dcz = location.getBlockY();
        sR2.dcA = location.getBlockZ();
        sR2.dcB = location2.getBlockX();
        sR2.dcC = location2.getBlockY();
        sR2.dcD = location2.getBlockZ();
        sR2.dcE = sR2.cZu;
        sR2.dcF = sR2.cZv;
        sR2.dcG = sR2.cZy;
        sR2.dcH = rJ2.JE() == null ? null : rJ2.JE().getLocation().clone();
        sR2.dcI = rJ2.JF() == null ? null : rJ2.JF().getLocation().clone();
        sR2.dcJ = rJ2.JG();
        sR2.dcK = rJ2.JH();
        sR2.dcL = rJ2.JD();
        return rJ2;
    }

    private Block g(Player player, Location location) {
        if (player == null || location == null || location.getWorld() == null || !location.getWorld().equals((Object)player.getWorld())) {
            return null;
        }
        return this.cRw.ak(location);
    }

    private boolean a(Player player, int n2, int n3, int n4) {
        double d2;
        double d3;
        double d4;
        if (player == null) {
            return false;
        }
        Location location = player.getEyeLocation();
        double d5 = (double)n2 + 0.5 - location.getX();
        return d5 * d5 + (d4 = (double)n3 + 1.0 - location.getY()) * d4 + (d3 = (double)n4 + 0.5 - location.getZ()) * d3 <= (d2 = 4.62) * d2;
    }

    private boolean b(Player player, int n2, int n3, int n4) {
        double d2;
        double d3;
        double d4;
        if (player == null) {
            return false;
        }
        Location location = player.getEyeLocation();
        double d5 = (double)n2 + 0.5 - location.getX();
        return d5 * d5 + (d4 = (double)n3 + 0.5 - location.getY()) * d4 + (d3 = (double)n4 + 0.5 - location.getZ()) * d3 <= (d2 = 4.65) * d2;
    }

    private boolean af(Player player, Player player2) {
        int n2;
        if (player == null || player2 == null || !player2.isOnGround()) {
            return false;
        }
        int n3 = (int)Math.floor(player.getLocation().getY());
        return Math.abs(n3 - (n2 = (int)Math.floor(player2.getLocation().getY()))) <= 1;
    }

    private boolean m(Player player, Player player2, sR sR2, long l2) {
        return this.af(player, player2) && !this.cRw.Iq().j(player2, sR2, l2);
    }

    private boolean a(Player player, Player player2, sR sR2, long l2, Block block) {
        return this.af(player, player2) && !this.cRw.b(player2, sR2, block, l2);
    }

    private boolean a(sR sR2, Player player, Block block, long l2) {
        if (sR2 == null || block == null || block.getWorld() == null) {
            return false;
        }
        if (!this.cRw.c(sR2, block, l2)) {
            return false;
        }
        this.b(sR2, player, block, l2);
        Location location = block.getLocation().add(0.5, 1.0, 0.5);
        sR2.dbf = location.clone();
        sR2.dbg = Math.max(sR2.dbg, l2 + 260L);
        if (player != null && this.cRw.h(player, sR2) && l2 >= sR2.dbW && l2 <= sR2.dbV + 120L) {
            sR2.dcb = block.getLocation().clone();
            long l3 = sR2.dbW + 980L;
            sR2.dcc = Math.max(sR2.dcc, l3);
        }
        return true;
    }

    private boolean al(Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        boolean bl2;
        if (!this.cRw.r(sR2, l2)) {
            return false;
        }
        boolean bl3 = bl2 = this.cRw.d(player, player2, sR2) || this.cRw.aa(player, player2) || this.cRw.q(sR2, l2) || sR2 != null && l2 < sR2.dbH && sR2.dbI != null || player2 != null && sR2 != null && this.cRw.h(player2, sR2) && (l2 <= sR2.dbV || l2 <= sR2.dcc) || player2 != null && sR2 != null && sR2.dbd != null && sR2.dbd.equals(player2.getUniqueId()) && l2 - sR2.dbc <= 1600L;
        if (bl2) {
            this.cRw.q(sR2);
            return false;
        }
        return true;
    }

    private boolean ah(Block block) {
        if (block == null) {
            return false;
        }
        Material material = block.getType();
        return material.isAir() || material == Material.FIRE || material == Material.SOUL_FIRE || material == Material.SHORT_GRASS || material == Material.TALL_GRASS || material == Material.SNOW;
    }

    public boolean a(ud ud2, Player player, Player player2, Block block, qQ qQ2, sR sR2, long l2) {
        boolean bl2;
        Entity entity;
        if (this.cRw.l(sR2)) {
            return false;
        }
        sc sc2 = this.cRw.k(player, player2, qQ2, sR2, l2);
        if (sc2.Kw() && this.b(sc2.KE(), block)) {
            this.b(sR2, block);
            return false;
        }
        if (this.al(player, player2, qQ2, sR2, l2)) {
            return false;
        }
        if (!this.cRw.k(player, Material.END_CRYSTAL)) {
            return false;
        }
        if (block.getType() != Material.OBSIDIAN && block.getType() != Material.BEDROCK) {
            return false;
        }
        if (!this.cRw.d(sR2, block, l2)) {
            return false;
        }
        if (this.a(player, player2, sR2, l2, block)) {
            return false;
        }
        if (!this.a(block, player2, sR2, l2)) {
            this.b(sR2, block);
            return false;
        }
        if (sR2.dbC) {
            return false;
        }
        if (this.cRw.n(sR2, l2)) {
            return false;
        }
        boolean bl3 = this.cRw.aa(player, player2) && this.cRw.q(sR2, l2) && sR2.ddw != null && this.b(this.cRw.ak(sR2.ddw), block) && l2 - sR2.ddx <= 260L;
        boolean bl4 = this.cRw.aa(player, player2) && l2 < sR2.dbH && sR2.dbI != null && this.b(this.cRw.ak(sR2.dbI), block);
        long l3 = this.cRw.a(qQ2, sR2);
        if (!bl3 && !bl4 && l2 - sR2.cZu < l3) {
            return false;
        }
        if (sR2.dbB != null) {
            entity = Bukkit.getEntity((UUID)sR2.dbB);
            if (entity != null && Bukkit.isOwnedByCurrentRegion((Entity)entity) && entity.isValid() && !entity.isDead()) {
                EnderCrystal enderCrystal2;
                if (this.cRw.a(entity, sR2, qQ2, l2)) {
                    return false;
                }
                if (entity instanceof EnderCrystal && this.cRw.a(player, player2, qQ2, enderCrystal2 = (EnderCrystal)entity, sR2, l2) && l2 - sR2.cZv >= this.cRw.b(qQ2, sR2)) {
                    return this.cRw.a(ud2, player, enderCrystal2, player2, qQ2, sR2, l2);
                }
                return false;
            }
            this.cRw.o(sR2);
        }
        if (this.cRw.a(player, player2, sR2, qQ2, l2)) {
            return false;
        }
        entity = block.getLocation().add(0.5, 1.0, 0.5);
        double d2 = (double)block.getY() + 1.0;
        double d3 = player2.getLocation().getY();
        if (!this.cRw.a(player, (Location)entity, qQ2)) {
            return false;
        }
        if (!this.cRw.a(player, player2, block, sR2, l2) && !this.cRw.e(d2, d3)) {
            return false;
        }
        double d4 = player.getEyeLocation().distance((Location)entity);
        if (d4 > 4.5) {
            return false;
        }
        if (!this.cRw.n(player.getEyeLocation(), (Location)entity)) {
            return false;
        }
        rF rF2 = this.cRw.h(player, player2, block);
        if (this.b(player, player2, block, rF2)) {
            this.b(sR2, block);
            return false;
        }
        if (!rF2.Jh()) {
            this.b(sR2, block);
            return false;
        }
        boolean bl5 = bl2 = this.cRw.aa(player, player2) || this.cRw.d(player, player2, sR2) || sR2.def || this.cRw.h(player2, sR2);
        if (this.cRw.a(qQ2, sR2, l2, "PLACE", bl2)) {
            return false;
        }
        if (!this.cRw.c(player, player2, bl2)) {
            return false;
        }
        if (!this.a(sR2, player2, block, l2)) {
            return false;
        }
        this.cRw.a(sR2, qQ2, player2, l2);
        if (!this.cRw.a(player, Material.END_CRYSTAL)) {
            sR2.daB = false;
            return false;
        }
        this.cRw.x1(player);
        if (!this.a(block, player2, sR2, l2)) {
            sR2.daB = false;
            this.b(sR2, block);
            return false;
        }
        this.cRw.a(ud2, player, block, sR2);
        Location location = block.getLocation().add(0.5, 1.0, 0.5);
        try {
            EnderCrystal enderCrystal3 = (EnderCrystal)player.getWorld().spawn(location, EnderCrystal.class, enderCrystal -> enderCrystal.setShowingBottom(false));
            player.swingMainHand();
            this.cRw.m(player, Material.END_CRYSTAL);
            this.cRw.a(player, Material.END_CRYSTAL);
            if (!this.cRw.a(sR2, enderCrystal3, l2)) {
                enderCrystal3.remove();
                sR2.daB = false;
                return false;
            }
            sR2.dan = enderCrystal3.getUniqueId();
            sR2.cZu = l2;
            this.cRw.c(qQ2, sR2);
            this.a(sR2, player2, block, l2);
            sR2.daB = false;
            sR2.dbC = false;
        }
        catch (Exception exception) {
            sR2.daB = false;
            sR2.dbC = false;
        }
        return true;
    }

    public double am(double d2) {
        if (d2 <= 1.0) {
            return 1.0;
        }
        if (d2 <= 2.0) {
            return 0.8;
        }
        if (d2 <= 4.0) {
            return 0.5;
        }
        if (d2 <= 8.0) {
            return 0.3;
        }
        if (d2 <= 12.0) {
            return 0.2;
        }
        return 0.1;
    }

    public boolean k(ud ud2, Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        int n2;
        boolean bl4;
        if (this.cRw.l(sR2)) {
            return false;
        }
        if (this.al(player, player2, qQ2, sR2, l2)) {
            return false;
        }
        if (!this.cRw.k(player, Material.OBSIDIAN)) {
            return false;
        }
        if (!this.cRw.k(player, Material.END_CRYSTAL)) {
            return false;
        }
        if (!this.cRw.d(sR2, qQ2, l2)) {
            return false;
        }
        if (this.cRw.q(sR2, l2)) {
            return false;
        }
        if (sR2.daH) {
            return false;
        }
        Location location = player2.getLocation();
        double d2 = location.getY();
        boolean bl5 = !player2.isOnGround() && this.cRw.v1(player2) >= 0.45 && this.cRw.aa(player, player2);
        boolean bl6 = !bl5 && !player2.isOnGround() && this.cRw.v1(player2) >= 0.45 && this.cRw.ab(player, player2);
        boolean bl7 = bl5 || bl6;
        boolean bl8 = this.a(player, player2, sR2, l2, bl5, bl6);
        if (!this.a(player, sR2, l2, bl8)) {
            return false;
        }
        Block block = this.ao(player, player2, qQ2, sR2, l2);
        if (block != null || this.cRw.a(player, player2, qQ2, sR2, l2, location)) {
            return false;
        }
        Block block2 = null;
        double d3 = -999.0;
        if (bl6 && (bl8 || !this.cRw.IG())) {
            if (l2 - sR2.cZz < 90L) {
                return false;
            }
            sR2.cZz = l2;
        }
        if (bl5 && this.cRw.Iv().aj(player, player2)) {
            return false;
        }
        if (bl7 && this.cRw.Iv().b(player, player2, qQ2, sR2, l2, location)) {
            return false;
        }
        int n3 = (int)Math.floor(player.getLocation().getY());
        int n4 = (int)Math.floor(d2);
        boolean bl2 = bl4 = player2.isOnGround() && Math.abs(n4 - n3) <= 1;
        if (bl4 && this.m(player, player2, sR2, l2)) {
            return false;
        }
        if (bl7) {
            double d4 = bl6 ? 26.0 : 13.0;
            var22_21 = (int)Math.ceil(d2 - d4);
            n2 = (int)Math.floor(d2 - 0.85);
            var22_21 = Math.max(var22_21, n3 - 2);
            n2 = Math.min(n2, n3 + 4);
        } else if (bl4) {
            var22_21 = Math.max(location.getWorld().getMinHeight(), Math.min(n3, n4));
            n2 = Math.min(location.getWorld().getMaxHeight() - 1, Math.max(n3, n4) + 1);
        } else {
            n2 = n4 - 1;
            var22_21 = n4 - 3;
        }
        Location location2 = player.getEyeLocation();
        int n5 = location.getBlockX();
        int n6 = location.getBlockZ();
        int n7 = this.e(bl8, bl7);
        int n8 = this.T(bl8);
        int n9 = 0;
        block0: for (int i2 = -n7; i2 <= n7; ++i2) {
            for (int i3 = -n7; i3 <= n7; ++i3) {
                int bl3 = n5 + i2;
                int n10 = n6 + i3;
                for (int i4 = var22_21; i4 <= n2; ++i4) {
                    double d4;
                    double d5;
                    boolean bl9;
                    boolean bl10;
                    double d6;
                    double d7;
                    double d8;
                    double d9;
                    Block block3;
                    Block block4;
                    if (!this.b(player, bl3, i4, n10) || !this.ah(block4 = this.cRw.c(location.getWorld(), bl3, i4, n10)) || (block3 = this.cRw.a(block4, BlockFace.DOWN)).getType() == Material.OBSIDIAN) continue;
                    Block block5 = this.cRw.a(block4, BlockFace.UP);
                    Block block6 = this.cRw.a(block5, BlockFace.UP);
                    if (!block5.getType().isAir() || !block6.getType().isAir() || (d9 = Math.sqrt((d8 = (double)bl3 + 0.5 - location2.getX()) * d8 + (d7 = (double)i4 + 0.5 - location2.getY()) * d7 + (d6 = (double)n10 + 0.5 - location2.getZ()) * d6)) > 4.5 || d9 < 0.5) continue;
                    boolean bl11 = this.cRw.h(player2, sR2) && l2 <= sR2.dbV;
                    boolean bl12 = bl10 = bl7 || !player2.isOnGround() || this.cRw.v1(player2) >= 0.45;
                    if (!this.cRw.k(player, block4) || !this.cRw.a(block4, player, player2, qQ2, bl10, true)) continue;
                    if (++n9 > n8) break block0;
                    Location location3 = block4.getLocation().add(0.5, 1.0, 0.5);
                    double d10 = (double)block4.getY() + 1.0;
                    boolean bl13 = bl9 = this.cRw.a(player, player2, block4, sR2, l2) || this.cRw.e(d10, d2);
                    if (!bl9 && !bl6) continue;
                    rF rF2 = this.cRw.h(player, player2, block4);
                    double d11 = rF2.Jr();
                    double d12 = d2 - d10;
                    double d13 = d5 = bl5 ? Math.min(0.05, this.am(d12)) : this.am(d12);
                    if (!bl6 && d11 < d5 || !rF2.Jh() || (!bl6 ? !this.cRw.a(player, player2, qQ2, block4, d5, bl11, bl10, true) : !this.cRw.n(player.getEyeLocation(), location3))) continue;
                    if (!bl6 && this.cRw.e(player2, location3)) continue;
                    double d14 = Math.sqrt(i2 * i2 + i3 * i3);
                    double d15 = d4 = block4.getY() == n3 ? 14.0 : 0.0;
                    if (bl4 && block4.getY() >= Math.min(n3, n4)) {
                        d4 += 8.0;
                    }
                    d4 -= (double)Math.max(0, block4.getY() - n3) * 4.0;
                    double d16 = bl4 ? 8.0 : 1.25;
                    double d17 = Math.max(0.0, 3.0 - this.cRw.h(location3, location)) * 1.8;
                    double d18 = 18.0 - d14 + (d4 -= (double)Math.max(0, n3 - block4.getY()) * d16) + d17 + d11 * 1.5;
                    if (bl6) {
                        d18 += 6.0;
                        d18 -= Math.max(0.0, d2 - ((double)n3 + 13.0)) * 0.12;
                    }
                    if (!(d18 > d3)) continue;
                    d3 = d18;
                    block2 = block4;
                }
            }
        }
        if (block2 != null) {
            double d19 = bl7 ? -50.0 : 5.0;
            if (d3 > d19) {
                boolean bl14;
                Location location4 = block2.getLocation().add(0.5, 0.5, 0.5);
                this.cRw.a(player, Material.OBSIDIAN);
                Block block7 = this.cRw.a(block2, BlockFace.DOWN);
                boolean bl15 = this.cRw.h(player2, sR2) && l2 <= sR2.dbV;
                boolean bl16 = bl7 || !player2.isOnGround() || this.cRw.v1(player2) >= 0.45;
                double d20 = bl5 ? 0.01 : this.am(d2 - ((double)block2.getY() + 1.0));
                boolean bl17 = bl14 = bl6 ? this.cRw.n(player.getEyeLocation(), block2.getLocation().add(0.5, 1.0, 0.5)) : this.cRw.a(player, player2, qQ2, block2, d20, bl15, bl16, true);
                if (this.ah(block2) && this.cRw.k(player, block2) && this.cRw.a(block2, player, player2, qQ2, bl16, true) && block7.getType() != Material.OBSIDIAN && bl14) {
                    this.cRw.c(ud2, player, location4, sR2);
                    block2.setType(Material.OBSIDIAN);
                    this.cRw.IH();
                    player.swingMainHand();
                    this.cRw.m(player, Material.OBSIDIAN);
                    this.cRw.a(sR2, qQ2, player2, l2);
                    this.cRw.o(sR2, l2);
                    sR2.dbH = l2 + 600L;
                    sR2.dbI = block2.getLocation().add(0.5, 0.5, 0.5);
                    this.a(sR2, player2, block2, l2);
                    this.cRx.BD().b((Entity)player, () -> {
                        this.cRw.v0(player);
                        sR2.daB = false;
                    }, 1L);
                    return true;
                }
            }
        }
        return false;
    }

    public boolean j(ud ud2, Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        double d2;
        Block block;
        Object object;
        if (this.cRw.l(sR2)) {
            return false;
        }
        if (this.al(player, player2, qQ2, sR2, l2)) {
            return false;
        }
        if (sR2.dbC) {
            return false;
        }
        if (this.cRw.n(sR2, l2)) {
            return false;
        }
        long l3 = this.cRw.a(qQ2, sR2);
        if (l2 - sR2.cZu < l3) {
            return false;
        }
        if (sR2.dbB != null) {
            Entity entity = Bukkit.getEntity((UUID)sR2.dbB);
            if (entity != null && Bukkit.isOwnedByCurrentRegion((Entity)entity) && entity.isValid() && !entity.isDead()) {
                return false;
            }
            this.cRw.o(sR2);
        }
        double d3 = player2.getLocation().getY();
        sc sc2 = this.cRw.k(player, player2, qQ2, sR2, l2);
        Block block2 = this.ao(player, player2, qQ2, sR2, l2);
        if (block2 != null && this.g(player, player2, qQ2, sR2, l2, block2)) {
            this.w(sR2);
            block2 = null;
            sc2 = this.cRw.k(player, player2, qQ2, sR2, l2);
        }
        if (block2 != null && sc2.KB() != sd.PLACE_SAFE && sc2.KB() != sd.BREAK_SAFE) {
            this.w(sR2);
            block2 = null;
            sc2 = this.cRw.k(player, player2, qQ2, sR2, l2);
        }
        if (sc2.Kw()) {
            return false;
        }
        if (sc2.KB() == sd.PLACE_SAFE && sc2.KE() != null) {
            return this.a(ud2, player, player2, sc2.KE(), qQ2, sR2, l2);
        }
        if (sc2.KB() == sd.CREATE_OBSIDIAN_PRESSURE && sc2.KF() != null && this.a(ud2, player, player2, qQ2, sR2, l2, sc2.KF())) {
            return true;
        }
        Block block3 = sc2.KE();
        if (block3 != null) {
            object = this.cRw.z(player, player2);
            if (object != null) {
                return this.a(ud2, player, player2, (Block)object, qQ2, sR2, l2);
            }
            if (this.cRw.d(sR2, qQ2, l2) && this.cRw.k(player, Material.OBSIDIAN) && this.cRw.k(player, Material.END_CRYSTAL) && !sR2.daH && !this.cRw.Iv().c(player, player2, player2.getLocation()) && (block = this.cRw.e(player, player2, qQ2, sR2, l2)) != null) {
                if (this.m(player, player2, sR2, l2)) {
                    return false;
                }
                if (this.cRw.aa(player, player2) && this.cRw.Iv().aj(player, player2)) {
                    return false;
                }
                if (!this.cRw.a(player, block, qQ2)) {
                    return false;
                }
                if (!this.a(sR2, player2, block, l2)) {
                    return false;
                }
                this.cRw.a(sR2, qQ2, player2, l2);
                this.cRw.o(sR2, l2);
                this.cRw.a(player, Material.OBSIDIAN);
                boolean bl2 = this.cRw.aa(player, player2);
                if (!(this.ah(block) && this.cRw.k(player, block) && this.cRw.a(block, player, player2, qQ2, bl2, true) && this.cRw.a(player, player2, qQ2, block, bl2 ? 0.01 : 0.5, false, bl2, true))) {
                    sR2.daB = false;
                    this.cRw.n(sR2);
                    return false;
                }
                this.cRw.c(ud2, player, block.getLocation().add(0.5, 0.5, 0.5), sR2);
                block.setType(Material.OBSIDIAN);
                this.cRw.IH();
                player.swingMainHand();
                this.cRw.m(player, Material.OBSIDIAN);
                this.a(sR2, player2, block, l2);
                this.cRx.BD().b((Entity)player, () -> {
                    this.cRw.v0(player);
                    sR2.daB = false;
                }, 1L);
                return true;
            }
            if (this.cRw.n(player, player2, qQ2, sR2, l2)) {
                this.cRw.v0(player);
            }
        }
        if (this.cRw.a(player, player2, sR2, qQ2, l2)) {
            return false;
        }
        if (this.cRw.q(sR2, l2)) {
            object = this.cRw.ak(sR2.ddw);
            if (object.getType() == Material.OBSIDIAN && this.a((Block)object, player2, sR2, l2)) {
                block = object.getLocation().add(0.5, 1.0, 0.5);
                d2 = (double)object.getY() + 1.0;
                if (!this.cRw.e(d2, d3)) {
                    this.cRw.n(sR2);
                } else {
                    double d4 = player.getEyeLocation().distance((Location)block);
                    if (d4 <= 4.5 && d4 >= 0.8) {
                        if (!this.cRw.a(player, (Location)block, qQ2)) {
                            this.cRw.n(sR2);
                        } else {
                            rF rF2 = this.cRw.h(player, player2, (Block)object);
                            if (rF2.Jh() && !this.b(player, player2, (Block)object, rF2)) {
                                if (this.a(ud2, player, player2, (Block)object, qQ2, sR2, l2)) {
                                    this.a(sR2, player2, (Block)object, l2);
                                    return true;
                                }
                            } else {
                                this.b(sR2, (Block)object);
                            }
                        }
                    }
                }
            }
            this.cRw.n(sR2);
        }
        if ((block = ((rJ)(object = this.an(player, player2, qQ2, sR2, l2))).JE()) != null) {
            d2 = this.h(player, player2, qQ2, sR2, l2, block);
            return this.cRw.a(ud2, player, block, player2, qQ2, sR2, l2);
        }
        Object object2 = ((rJ)object).JH();
        if (object2 != null && ((String)object2).contains("LOS_FAIL") && ((rJ)object).JF() != null && this.cRw.a(ud2, player, player2, ((rJ)object).JF().getLocation().add(0.5, 1.0, 0.5), sR2, l2)) {
            return true;
        }
        if (this.cRw.r(player, player2, qQ2, sR2, l2)) {
            object2 = "TARGET_BASE_PRESSURE_NEEDS_RECOVERY:" + (String)object2;
        }
        return false;
    }

    public Block am(Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        return this.an(player, player2, qQ2, sR2, l2).JE();
    }

    private boolean a(ud ud2, Player player, Player player2, qQ qQ2, sR sR2, long l2, Block block) {
        if (block == null || !this.cRw.d(sR2, qQ2, l2) || !this.cRw.k(player, Material.OBSIDIAN) || !this.cRw.k(player, Material.END_CRYSTAL) || sR2.daH) {
            return false;
        }
        boolean bl2 = this.cRw.aa(player, player2);
        if (this.m(player, player2, sR2, l2)) {
            return false;
        }
        if (bl2 && this.cRw.Iv().aj(player, player2)) {
            return false;
        }
        if (!bl2 && this.cRw.Iv().c(player, player2, player2.getLocation())) {
            return false;
        }
        if (!this.cRw.a(player, block, qQ2)) {
            return false;
        }
        if (!this.a(sR2, player2, block, l2)) {
            return false;
        }
        this.cRw.a(sR2, qQ2, player2, l2);
        this.cRw.o(sR2, l2);
        this.cRw.a(player, Material.OBSIDIAN);
        if (this.ah(block) && this.cRw.k(player, block) && this.cRw.a(block, player, player2, qQ2, bl2, true) && this.cRw.a(player, player2, qQ2, block, bl2 ? 0.01 : 0.5, false, bl2, true)) {
            this.cRw.c(ud2, player, block.getLocation().add(0.5, 0.5, 0.5), sR2);
            block.setType(Material.OBSIDIAN);
            this.cRw.IH();
            player.swingMainHand();
            this.cRw.m(player, Material.OBSIDIAN);
            this.a(sR2, player2, block, l2);
            this.cRx.BD().b((Entity)player, () -> {
                this.cRw.v0(player);
                sR2.daB = false;
            }, 1L);
            return true;
        }
        sR2.daB = false;
        this.cRw.n(sR2);
        return false;
    }

    public rJ an(Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        Block block;
        Object object;
        if (player == null || player2 == null || qQ2 == null || sR2 == null) {
            return new rJ(null, null, -999.0, "MISSING_CONTEXT", false);
        }
        if (!player.isValid() || player.isDead() || !player2.isValid() || player2.isDead()) {
            return new rJ(null, null, -999.0, "INVALID_ENTITY", false);
        }
        if (!player.getWorld().equals((Object)player2.getWorld())) {
            return new rJ(null, null, -999.0, "DIFFERENT_WORLD", false);
        }
        if (!this.cRw.k(player, Material.END_CRYSTAL)) {
            return new rJ(null, null, -999.0, "NO_END_CRYSTAL", false);
        }
        rJ rJ2 = this.q(player, player2, sR2, l2);
        if (rJ2 != null) {
            return rJ2;
        }
        boolean bl2 = this.p(player, player2, sR2, l2);
        if (!bl2 && this.cRw.IG() && !this.cRw.b(player, "crystal-placement-search", false)) {
            return new rJ(null, null, -999.0, "HIGH_LOAD_THROTTLED", false);
        }
        rI rI2 = new rI();
        rI2.cRG = this.U(bl2);
        Block block2 = this.ao(player, player2, qQ2, sR2, l2);
        if (block2 != null) {
            object = this.j(player, player2, qQ2, sR2, l2, block2);
            if (((rH)object).JB()) {
                double d2 = this.d(block2, player2);
                if (!this.cRw.aa(player, player2) || d2 <= 1.85) {
                    return this.a(player, player2, sR2, new rJ(block2, null, Math.max(((rH)object).Dk(), 2.25), "REUSABLE_PRESSURE_BASE", false));
                }
                this.a(player, player2, qQ2, sR2, l2, block2, 0.65, rI2);
            } else {
                if (!this.cRw.aa(player, player2)) {
                    return this.a(player, player2, sR2, new rJ(null, block2, ((rH)object).Dk(), "LOCKED_SINGLE_PRESSURE_BASE:" + ((rH)object).Jn(), ((rH)object).JD()));
                }
                this.w(sR2);
            }
        }
        if ((object = this.cRw.w1(player2)) != null) {
            this.a(player, player2, qQ2, sR2, l2, (Block)object, 2.5, rI2);
        }
        if ((block = this.cRw.z(player, player2)) != null) {
            this.a(player, player2, qQ2, sR2, l2, block, 2.0, rI2);
        }
        Location location = player2.getLocation();
        int n2 = (int)Math.floor(location.getY());
        int n3 = n2 - 13;
        Location location2 = player.getEyeLocation();
        int n4 = (int)Math.floor(location2.getY() - 4.5 - 1.1);
        int n5 = (int)Math.ceil(location2.getY() + 4.5 - 0.85);
        if ((n3 = Math.max(n3, n4)) <= (n2 = Math.min(n2, n5))) {
            int n6;
            int n7 = location.getBlockX();
            int n8 = location.getBlockZ();
            int n9 = 4;
            if (!bl2 && this.cRw.IG()) {
                n6 = this.cRw.Cu();
                n9 = n6 >= 350 ? 1 : (n6 >= 250 ? 2 : (n6 >= 150 ? 2 : 3));
            }
            for (n6 = -n9; n6 <= n9; ++n6) {
                for (int i2 = -n9; i2 <= n9; ++i2) {
                    int n10 = n7 + n6;
                    int n11 = n8 + i2;
                    for (int i3 = n3; i3 <= n2; ++i3) {
                        if (!this.a(player, n10, i3, n11)) continue;
                        Block block3 = this.cRw.c(location.getWorld(), n10, i3, n11);
                        this.a(player, player2, qQ2, sR2, l2, block3, rI2);
                    }
                }
            }
        }
        this.a(player, player2, qQ2, sR2, l2, rI2);
        if (rI2.cRC != null) {
            double d3 = rI2.cRD;
            double d4 = this.cRw.aa(player, player2) ? -50.0 : 2.0;
            if (d3 > d4) {
                return this.a(player, player2, sR2, new rJ(rI2.cRC, null, rI2.cRD, "BEST_SCORE=" + rI2.cRD, false));
            }
        }
        Object object2 = rI2.cRB ? (rI2.cRd == null ? "CANDIDATE_REJECTED_SELF_DAMAGE_UNSAFE" : "CANDIDATE_REJECTED_SELF_DAMAGE_UNSAFE:" + rI2.cRd) : (rI2.cRA != null ? rI2.cRA : (rI2.cRE ? "BEST_SCORE_TOO_LOW=" + rI2.cRD : "NO_CANDIDATE_BASE"));
        return this.a(player, player2, sR2, new rJ(null, rI2.cRF, rI2.cRD, (String)object2, rI2.cRB));
    }

    private void a(Player player, Player player2, qQ qQ2, sR sR2, long l2, Block block, double d2, rI rI2) {
        rH rH2 = this.j(player, player2, qQ2, sR2, l2, block);
        if (!rH2.JC()) {
            return;
        }
        rI2.cRE = true;
        if (rH2.JB()) {
            double d3 = rH2.Dk() + d2;
            if (d3 > rI2.cRD) {
                rI2.cRD = d3;
                rI2.cRC = block;
            }
            return;
        }
        if (rH2.JD()) {
            rI2.cRB = true;
            if (rI2.cRd == null) {
                rI2.cRd = rH2.Jn();
            }
            if (rI2.cRF == null) {
                rI2.cRF = block;
            }
        }
        if (rI2.cRA == null || this.ag(rH2.Jn(), rI2.cRA)) {
            rI2.cRA = rH2.Jn();
            rI2.cRF = block;
        }
    }

    private void a(Player player, Player player2, qQ qQ2, sR sR2, long l2, Block block, rI rI2) {
        rH rH2 = this.i(player, player2, qQ2, sR2, l2, block);
        if (!rH2.JC()) {
            return;
        }
        rI2.cRE = true;
        if (!rH2.JB()) {
            if (rI2.cRA == null || this.ag(rH2.Jn(), rI2.cRA)) {
                rI2.cRA = rH2.Jn();
                rI2.cRF = block;
            }
            return;
        }
        this.a(rI2, block, rH2.Dk());
    }

    private void a(Player player, Player player2, qQ qQ2, sR sR2, long l2, rI rI2) {
        if (rI2.cRH.isEmpty()) {
            return;
        }
        for (rK rK2 : rI2.cRH) {
            this.a(player, player2, qQ2, sR2, l2, rK2.JI(), 0.0, rI2);
        }
    }

    private void a(rI rI2, Block block, double d2) {
        int n2;
        for (n2 = 0; n2 < rI2.cRH.size(); ++n2) {
            rK rK2 = rI2.cRH.get(n2);
            if (!this.b(rK2.JI(), block)) continue;
            if (d2 > rK2.JJ()) {
                rI2.cRH.set(n2, new rK(block, d2));
            }
            return;
        }
        if (rI2.cRH.size() < rI2.cRG) {
            rI2.cRH.add(new rK(block, d2));
            return;
        }
        n2 = -1;
        double d3 = Double.MAX_VALUE;
        for (int i2 = 0; i2 < rI2.cRH.size(); ++i2) {
            double d4 = rI2.cRH.get(i2).JJ();
            if (!(d4 < d3)) continue;
            d3 = d4;
            n2 = i2;
        }
        if (n2 >= 0 && d2 > d3) {
            rI2.cRH.set(n2, new rK(block, d2));
        }
    }

    private boolean ag(String string, String string2) {
        return this.dX(string) > this.dX(string2);
    }

    private int dX(String string) {
        if (string == null) {
            return 0;
        }
        if (string.startsWith("SELF_DAMAGE_UNSAFE")) {
            return 60;
        }
        if (string.startsWith("OUT_OF_REACH")) {
            return 50;
        }
        if (string.equals("NO_PLACEMENT_SPACE")) {
            return 45;
        }
        if (string.equals("LOS_FAIL")) {
            return 40;
        }
        if (string.equals("OUTSIDE_FOV")) {
            return 38;
        }
        if (string.equals("VERTICAL_INVALID")) {
            return 35;
        }
        if (string.equals("LOW_ENEMY_DAMAGE")) {
            return 30;
        }
        if (string.equals("BLOCKED_BY_PLAYER_POSITION")) {
            return 25;
        }
        return 10;
    }

    public Block ao(Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        double d2;
        if (player == null || player2 == null || sR2 == null || sR2.dbb == null) {
            return null;
        }
        if (sR2.dbd == null || !sR2.dbd.equals(player2.getUniqueId())) {
            this.v(sR2);
            return null;
        }
        long l3 = 1600L;
        if (qQ2 != null) {
            boolean bl2 = this.cRw.y1(player2);
            long l4 = this.cRw.a(qQ2, bl2);
            long l5 = this.cRw.b(qQ2, bl2);
            l3 = Math.max(l3, Math.max(l4, l5) + 260L);
        }
        if (l2 - sR2.dbc > l3) {
            this.v(sR2);
            return null;
        }
        Block block = this.cRw.ak(sR2.dbb);
        if (!this.aj(block) || !block.getWorld().equals((Object)player2.getWorld())) {
            this.v(sR2);
            return null;
        }
        Location location = block.getLocation().add(0.5, 1.0, 0.5);
        if (this.a(sR2, player2, location)) {
            this.v(sR2);
            return null;
        }
        if (this.g(player, player2, qQ2, sR2, l2, block)) {
            this.w(sR2);
            return null;
        }
        double d3 = this.cRw.h(location, player2.getLocation());
        double d4 = d2 = this.cRw.aa(player, player2) ? 2.85 : 4.5;
        if (d3 > d2) {
            this.v(sR2);
            return null;
        }
        if (!this.cRw.a(player, player2, block, sR2, l2)) {
            this.v(sR2);
            return null;
        }
        double d5 = player.getEyeLocation().distance(location);
        if (d5 > 4.5 || d5 < 0.8) {
            this.v(sR2);
            return null;
        }
        if (!this.cRw.n(player.getEyeLocation(), location)) {
            this.v(sR2);
            return null;
        }
        return block;
    }

    public boolean ad(Block block) {
        if (!this.ai(block)) {
            return false;
        }
        Location location = block.getLocation().add(0.5, 1.0, 0.5);
        if (!Bukkit.isOwnedByCurrentRegion((Location)location, (int)1)) {
            return false;
        }
        for (Entity entity : block.getWorld().getNearbyEntities(location, 0.6, 0.9, 0.6)) {
            if (!Bukkit.isOwnedByCurrentRegion((Entity)entity) || !(entity instanceof EnderCrystal) && !(entity instanceof Player)) continue;
            Location location2 = entity.getLocation();
            double d2 = Math.abs(location2.getY() - location.getY());
            double d3 = Math.sqrt(Math.pow(location2.getX() - location.getX(), 2.0) + Math.pow(location2.getZ() - location.getZ(), 2.0));
            if (!(d2 < 1.2) || !(d3 < 0.6)) continue;
            return false;
        }
        return true;
    }

    public boolean a(Block block, Player player, sR sR2, long l2) {
        if (!this.ai(block)) {
            return false;
        }
        Location location = block.getLocation().add(0.5, 1.0, 0.5);
        if (!Bukkit.isOwnedByCurrentRegion((Location)location, (int)1)) {
            return false;
        }
        for (Entity entity : block.getWorld().getNearbyEntities(location, 0.6, 0.9, 0.6)) {
            Location location2;
            if (!Bukkit.isOwnedByCurrentRegion((Entity)entity) || !(entity instanceof EnderCrystal) && !(entity instanceof Player) || player != null && entity instanceof Player && (location2 = (Player)entity).getUniqueId().equals(player.getUniqueId()) && this.a(player, sR2, block, l2)) continue;
            location2 = entity.getLocation();
            double d2 = Math.abs(location2.getY() - location.getY());
            double d3 = Math.sqrt(Math.pow(location2.getX() - location.getX(), 2.0) + Math.pow(location2.getZ() - location.getZ(), 2.0));
            if (!(d2 < 1.2) || !(d3 < 0.6)) continue;
            return false;
        }
        return true;
    }

    private boolean ai(Block block) {
        if (block == null) {
            return false;
        }
        Block block2 = this.cRw.a(block, BlockFace.UP);
        Block block3 = this.cRw.a(block2, BlockFace.UP);
        return block2.getType().isAir() && block3.getType().isAir();
    }

    public boolean a(Player player, sR sR2, Block block, long l2) {
        if (player == null || block == null) {
            return false;
        }
        double d2 = (double)block.getY() + 1.0;
        if (this.cRw.b(player, sR2, block, l2)) {
            return true;
        }
        return !player.isOnGround() && this.cRw.v1(player) >= 0.45 && this.cRw.e(d2, player.getLocation().getY());
    }

    private void b(sR sR2, Player player, Block block, long l2) {
        if (sR2 == null || block == null || block.getWorld() == null) {
            return;
        }
        sR2.dbb = block.getLocation().clone();
        sR2.dbc = l2;
        sR2.dbd = player == null ? null : player.getUniqueId();
        sR2.dbe = player == null ? null : player.getLocation().clone();
    }

    private void v(sR sR2) {
        if (sR2 == null) {
            return;
        }
        sR2.dbb = null;
        sR2.dbc = 0L;
        sR2.dbd = null;
        sR2.dbe = null;
    }

    private boolean a(sR sR2, Player player, Location location) {
        if (sR2 == null || player == null || location == null || sR2.dbe == null || sR2.dbe.getWorld() == null || !sR2.dbe.getWorld().equals((Object)player.getWorld())) {
            return false;
        }
        Location location2 = player.getLocation();
        double d2 = this.cRw.h(sR2.dbe, location2);
        double d3 = this.cRw.h(location, location2);
        return d2 > 2.25 && d3 > 3.25;
    }

    private boolean g(Player player, Player player2, qQ qQ2, sR sR2, long l2, Block block) {
        if (player == null || player2 == null || sR2 == null || block == null) {
            return false;
        }
        if (this.k(player, player2, qQ2, sR2, l2, block)) {
            return false;
        }
        if (!this.a(block, player2, sR2, l2)) {
            return true;
        }
        if (!this.cRw.a(player, player2, block, sR2, l2)) {
            return true;
        }
        Location location = block.getLocation().add(0.5, 1.0, 0.5);
        if (this.cRw.aa(player, player2) && this.cRw.h(location, player2.getLocation()) > 2.85) {
            return true;
        }
        double d2 = player.getEyeLocation().distance(location);
        if (d2 > 4.5 || d2 < 0.8) {
            return true;
        }
        if (!this.cRw.n(player.getEyeLocation(), location)) {
            return true;
        }
        rF rF2 = this.cRw.h(player, player2, block);
        return !rF2.Jh() || this.b(player, player2, block, rF2);
    }

    private void w(sR sR2) {
        if (sR2 == null) {
            return;
        }
        this.v(sR2);
        this.cRw.n(sR2);
        this.cRw.o(sR2);
        this.cRw.r(sR2);
        sR2.dbf = null;
        sR2.dbg = 0L;
        sR2.daB = false;
        sR2.daJ = false;
        sR2.dbC = false;
    }

    private void b(sR sR2, Block block) {
        if (sR2 == null || block == null) {
            return;
        }
        if (sR2.ddw != null && this.b(this.cRw.ak(sR2.ddw), block)) {
            this.cRw.n(sR2);
        }
        if (sR2.dbI != null && this.b(this.cRw.ak(sR2.dbI), block)) {
            sR2.dbI = null;
            sR2.dbH = 0L;
        }
        if (sR2.dbb != null && this.b(this.cRw.ak(sR2.dbb), block)) {
            this.v(sR2);
        }
    }

    private double h(Player player, Player player2, qQ qQ2, sR sR2, long l2, Block block) {
        return this.j(player, player2, qQ2, sR2, l2, block).Dk();
    }

    private rH i(Player player, Player player2, qQ qQ2, sR sR2, long l2, Block block) {
        double d2;
        double d3;
        if (player == null || player2 == null || qQ2 == null || sR2 == null || block == null) {
            return new rH(false, -999.0, "MISSING_CONTEXT", false);
        }
        if (!this.aj(block)) {
            return new rH(false, -999.0, "NO_CANDIDATE_BASE", false);
        }
        if (!this.cRw.a(player, player2, block, sR2, l2)) {
            return new rH(true, -999.0, "VERTICAL_INVALID", false);
        }
        if (this.a(player, player2, sR2, l2, block)) {
            return new rH(true, -999.0, "WAITING_POST_MELEE_LIFT", false);
        }
        Location location = block.getLocation().add(0.5, 1.0, 0.5);
        Location location2 = player.getEyeLocation();
        double d4 = location.getX() - location2.getX();
        double d5 = d4 * d4 + (d3 = location.getY() - location2.getY()) * d3 + (d2 = location.getZ() - location2.getZ()) * d2;
        if (d5 > 20.25 || d5 < 0.64) {
            return new rH(true, -999.0, "OUT_OF_REACH", false);
        }
        if (this.cRw.j(player, block) || this.cRw.c(block, player2)) {
            return new rH(true, -999.0, "BLOCKED_BY_PLAYER_POSITION", false);
        }
        if (!this.ai(block)) {
            return new rH(true, -999.0, "NO_PLACEMENT_SPACE", false);
        }
        if (!this.cRw.a(player, location, qQ2)) {
            return new rH(true, -999.0, "OUTSIDE_FOV", false);
        }
        double d6 = this.cRw.h(location, player2.getLocation());
        double d7 = player2.getLocation().getY() - ((double)block.getY() + 1.0);
        double d8 = 16.0 - d6 * 3.0 - Math.abs(d7) * 0.85 - Math.sqrt(d5) * 0.2 - this.h(player, location);
        if (d7 <= 1.0) {
            d8 += 4.0;
        }
        if (this.cRw.aa(player, player2)) {
            d8 += d6 <= 1.85 ? 4.0 : 1.0;
        }
        return new rH(true, d8, "FAST_ACCEPTED", false);
    }

    private rH j(Player player, Player player2, qQ qQ2, sR sR2, long l2, Block block) {
        double d2;
        if (player == null || player2 == null || qQ2 == null || sR2 == null || block == null) {
            return new rH(false, -999.0, "MISSING_CONTEXT", false);
        }
        if (!this.aj(block)) {
            return new rH(false, -999.0, "NO_CANDIDATE_BASE", false);
        }
        Location location = block.getLocation().add(0.5, 1.0, 0.5);
        double d3 = (double)block.getY() + 1.0;
        if (!this.cRw.a(player, player2, block, sR2, l2)) {
            return new rH(true, -999.0, "VERTICAL_INVALID", false);
        }
        if (this.a(player, player2, sR2, l2, block)) {
            return new rH(true, -999.0, "WAITING_POST_MELEE_LIFT", false);
        }
        double d4 = player.getEyeLocation().distance(location);
        if (d4 > 4.5 || d4 < 0.8) {
            return new rH(true, -999.0, "OUT_OF_REACH", false);
        }
        if (this.cRw.j(player, block) || this.cRw.c(block, player2)) {
            return new rH(true, -999.0, "BLOCKED_BY_PLAYER_POSITION", false);
        }
        if (!this.cRw.a(player, location, qQ2)) {
            return new rH(true, -999.0, "OUTSIDE_FOV", false);
        }
        if (!this.cRw.n(player.getEyeLocation(), location)) {
            return new rH(true, -999.0, "LOS_FAIL", false);
        }
        if (!this.a(block, player2, sR2, l2)) {
            return new rH(true, -999.0, "NO_PLACEMENT_SPACE", false);
        }
        rF rF2 = this.cRw.h(player, player2, block);
        if (this.b(player, player2, block, rF2)) {
            return new rH(true, -999.0, "BAD_SELF_DAMAGE_PLACEMENT " + rF2.Jo(), true);
        }
        if (!rF2.Jh()) {
            boolean bl2 = !rF2.Jx() || !rF2.Jz();
            return new rH(true, -999.0, "SELF_DAMAGE_UNSAFE " + rF2.Jo(), bl2);
        }
        double d5 = rF2.Jr();
        double d6 = rF2.Js();
        double d7 = player2.getLocation().getY() - d3;
        boolean bl3 = this.cRw.aa(player, player2) && this.cRw.a(player, player2, block, sR2, l2);
        double d8 = d2 = bl3 ? Math.min(0.05, this.am(d7)) : this.am(d7);
        if (d5 < d2) {
            return new rH(true, -999.0, "LOW_ENEMY_DAMAGE", false);
        }
        double d9 = d5 * qQ2.Hv() * 2.0 - d6 * qQ2.Hw() * 2.0 - this.h(player, location);
        if (bl3) {
            d9 += 3.0;
        }
        if (d7 <= 1.0) {
            d9 += 5.0;
        }
        if (d5 >= player2.getHealth()) {
            d9 += 150.0;
        }
        return new rH(true, d9, "ACCEPTED", false);
    }

    private double h(Player player, Location location) {
        if (player == null || location == null || location.getWorld() == null || !location.getWorld().equals((Object)player.getWorld())) {
            return 0.0;
        }
        Location location2 = player.getEyeLocation();
        Vector vector = location.toVector().subtract(location2.toVector());
        double d2 = Math.sqrt(vector.getX() * vector.getX() + vector.getZ() * vector.getZ());
        if (d2 < 1.0E-6 && Math.abs(vector.getY()) < 1.0E-6) {
            return 0.0;
        }
        float f2 = (float)Math.toDegrees(Math.atan2(-vector.getX(), vector.getZ()));
        float f3 = (float)(-Math.toDegrees(Math.atan2(vector.getY(), Math.max(1.0E-6, d2))));
        double d3 = Math.abs(this.ar(f2 - location2.getYaw()));
        double d4 = Math.abs(f3 - location2.getPitch());
        return d3 / 180.0 * 1.25 + d4 / 90.0 * 0.45;
    }

    private double ar(double d2) {
        if ((d2 %= 360.0) >= 180.0) {
            d2 -= 360.0;
        }
        if (d2 < -180.0) {
            d2 += 360.0;
        }
        return d2;
    }

    private double d(Block block, Player player) {
        if (block == null || player == null) {
            return Double.MAX_VALUE;
        }
        return this.cRw.h(block.getLocation().add(0.5, 1.0, 0.5), player.getLocation());
    }

    private boolean b(Player player, Player player2, Block block, rF rF2) {
        boolean bl2;
        boolean bl3;
        if (player == null || player2 == null || block == null || rF2 == null) {
            return true;
        }
        Location location = block.getLocation().add(0.5, 1.0, 0.5);
        boolean bl4 = this.b(player, player2, location, block, rF2.Js(), rF2.Jr());
        if (this.c(player, location, block) && !bl4) {
            return true;
        }
        double d2 = Math.sqrt(Math.pow(player.getLocation().getX() - location.getX(), 2.0) + Math.pow(player.getLocation().getZ() - location.getZ(), 2.0));
        double d3 = Math.abs(player.getLocation().getY() - location.getY());
        boolean bl5 = bl3 = d2 < 1.15 && d3 < 2.1;
        if (this.cRw.j(player, block) && rF2.Js() > 0.35) {
            return true;
        }
        if (bl4 && rF2.Jx()) {
            return false;
        }
        if (bl3 && rF2.Js() > 0.65) {
            return true;
        }
        boolean bl6 = bl2 = this.cRw.aa(player, player2) && this.cRw.f(player, player2, block);
        if (bl2 && rF2.Jh()) {
            return false;
        }
        if (rF2.Jr() < 0.75 && rF2.Js() > 0.35) {
            return true;
        }
        return rF2.Jr() < player2.getHealth() && rF2.Js() > Math.max(1.25, rF2.Jr() * 1.35);
    }

    private boolean b(Player player, Player player2, Location location, Block block, double d2, double d3) {
        if (player == null || player2 == null || location == null || block == null || block.getWorld() == null) {
            return false;
        }
        if (!player.getWorld().equals((Object)player2.getWorld()) || !player.getWorld().equals((Object)block.getWorld())) {
            return false;
        }
        Location location2 = player.getLocation();
        Location location3 = player2.getLocation();
        double d4 = location3.getY() - location2.getY();
        if (d4 < 0.75 || d4 > 1.45) {
            return false;
        }
        if (block.getY() != (int)Math.floor(location2.getY())) {
            return false;
        }
        double d5 = this.cRw.h(location2, location);
        if (d5 < 0.85 || d5 > 1.35) {
            return false;
        }
        if (this.cRw.h(location3, location) > 2.35) {
            return false;
        }
        double d6 = player.getHealth() + Math.max(0.0, player.getAbsorptionAmount());
        if (d2 >= Math.max(0.0, d6 - 0.01)) {
            return false;
        }
        return d3 >= Math.max(0.75, d2 * 0.65);
    }

    private boolean c(Player player, Location location, Block block) {
        if (player == null || location == null || block == null || block.getWorld() == null) {
            return true;
        }
        Location location2 = player.getLocation();
        if (!location2.getWorld().equals((Object)block.getWorld())) {
            return true;
        }
        if (this.m(player, block)) {
            return true;
        }
        double d2 = this.cRw.h(location2, location);
        double d3 = location.getY() - location2.getY();
        return d2 < 1.25 && d3 > -0.75 && d3 < 2.05;
    }

    private boolean m(Player player, Block block) {
        int n2;
        double d2;
        if (player == null || block == null || block.getWorld() == null) {
            return true;
        }
        Location location = player.getLocation();
        if (!location.getWorld().equals((Object)block.getWorld())) {
            return true;
        }
        double d3 = (double)block.getX() + 0.5 - location.getX();
        if (d3 * d3 + (d2 = (double)block.getZ() + 0.5 - location.getZ()) * d2 > 0.81) {
            return false;
        }
        int n3 = block.getY();
        return n3 >= (n2 = (int)Math.floor(location.getY())) - 1 && n3 <= n2 + 1;
    }

    private boolean aj(Block block) {
        return block != null && (block.getType() == Material.OBSIDIAN || block.getType() == Material.BEDROCK);
    }

    private boolean b(Block block, Block block2) {
        if (block == null || block2 == null) {
            return false;
        }
        return block.getWorld().equals((Object)block2.getWorld()) && block.getX() == block2.getX() && block.getY() == block2.getY() && block.getZ() == block2.getZ();
    }

    private boolean k(Player player, Player player2, qQ qQ2, sR sR2, long l2, Block block) {
        if (player == null || player2 == null || qQ2 == null || block == null) {
            return false;
        }
        Location location = block.getLocation().add(0.5, 1.0, 0.5);
        if (!Bukkit.isOwnedByCurrentRegion((Location)location, (int)1)) {
            return false;
        }
        for (Entity entity : block.getWorld().getNearbyEntities(location, 0.7, 1.1, 0.7)) {
            if (!(entity instanceof EnderCrystal)) continue;
            EnderCrystal enderCrystal = (EnderCrystal)entity;
            if (!Bukkit.isOwnedByCurrentRegion((Entity)entity) || !this.cRw.a(player, player2, qQ2, enderCrystal, sR2, l2)) continue;
            return true;
        }
        return false;
    }

    public boolean a(ud ud2, Player player, Block block, Player player2, qQ qQ2, sR sR2, long l2) {
        return this.a(ud2, player, player2, block, qQ2, sR2, l2);
    }
}

