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

import com.sheldera.practicebot.x.qQ;
import com.sheldera.practicebot.x.rA;
import com.sheldera.practicebot.x.rB;
import com.sheldera.practicebot.x.rC;
import com.sheldera.practicebot.x.rE;
import com.sheldera.practicebot.x.rF;
import com.sheldera.practicebot.x.rJ;
import com.sheldera.practicebot.x.rl;
import com.sheldera.practicebot.x.sH;
import com.sheldera.practicebot.x.sR;
import com.sheldera.practicebot.x.sb;
import com.sheldera.practicebot.x.sc;
import com.sheldera.practicebot.x.sd;
import com.sheldera.practicebot.x.ud;
import java.util.Locale;
import java.util.Objects;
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

final class rz {
    private final rE cQq;
    private final rl cQr;

    rz(rE rE2) {
        this.cQq = rE2;
        this.cQr = rE2.HZ();
    }

    sc k(Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        sc sc2 = this.k(player, player2, sR2, l2);
        if (sc2 != null) {
            return sc2;
        }
        if (!this.a(player, player2, sR2, l2, "crystal-pressure-plan")) {
            sc sc3 = sc.dZ("HIGH_LOAD_THROTTLED");
            this.a(player, player2, sR2, sc3, l2);
            return sc3;
        }
        return this.n(null, player, player2, qQ2, sR2, l2);
    }

    sc n(ud ud2, Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        sc sc2 = this.k(player, player2, sR2, l2);
        if (sc2 != null) {
            return sc2;
        }
        sc sc3 = this.v(player, player2, qQ2, sR2, l2);
        this.a(sc3, sR2, l2);
        this.a(player, player2, sR2, sc3, l2);
        return sc3;
    }

    private void a(Player player, Player player2, sR sR2, sc sc2, long l2) {
        if (sR2 == null) {
            return;
        }
        sR2.daM = sc2;
        sR2.daN = l2;
        sR2.daO = player2 == null ? null : player2.getUniqueId();
        Location location = player == null ? null : player.getLocation();
        Location location2 = player2 == null ? null : player2.getLocation();
        sR2.daP = location == null ? Integer.MIN_VALUE : location.getBlockX();
        sR2.daQ = location == null ? Integer.MIN_VALUE : location.getBlockY();
        sR2.daR = location == null ? Integer.MIN_VALUE : location.getBlockZ();
        sR2.daS = location2 == null ? Integer.MIN_VALUE : location2.getBlockX();
        sR2.daT = location2 == null ? Integer.MIN_VALUE : location2.getBlockY();
        sR2.daU = location2 == null ? Integer.MIN_VALUE : location2.getBlockZ();
        sR2.daV = sR2.cZu;
        sR2.daW = sR2.cZv;
        sR2.daX = sR2.cZy;
        sR2.daY = this.I(player);
        sR2.daZ = this.J(player);
        sR2.dba = this.I(player2);
    }

    private sc k(Player player, Player player2, sR sR2, long l2) {
        boolean bl2;
        long l3;
        if (player == null || player2 == null || sR2 == null || sR2.daM == null) {
            return null;
        }
        if (!Objects.equals(sR2.daO, player2.getUniqueId())) {
            return null;
        }
        if (sR2.daN == l2) {
            return this.b(sR2.daM) ? sR2.daM : null;
        }
        boolean bl3 = this.t(sR2, l2);
        if (bl3 && this.a(sR2.daM)) {
            return null;
        }
        long l4 = l2 - sR2.daN;
        long l5 = l3 = this.a(sR2.daM) ? 150L : this.cQr.R(bl3);
        if (l4 < 0L || l4 > l3) {
            return null;
        }
        Location location = player.getLocation();
        Location location2 = player2.getLocation();
        if (sR2.daP != location.getBlockX() || sR2.daQ != location.getBlockY() || sR2.daR != location.getBlockZ() || sR2.daS != location2.getBlockX() || sR2.daT != location2.getBlockY() || sR2.daU != location2.getBlockZ() || sR2.daV != sR2.cZu || sR2.daW != sR2.cZv || sR2.daX != sR2.cZy) {
            return null;
        }
        int n2 = this.I(player);
        int n3 = this.J(player);
        boolean bl4 = bl2 = !bl3 && this.cQr.Cu() >= 150;
        if (!bl2) {
            if (sR2.daY != n2 || sR2.daZ != n3 || sR2.dba != this.I(player2)) {
                return null;
            }
        } else {
            int n4 = n2 + n3;
            int n5 = sR2.daY + sR2.daZ;
            if (n4 + 10 < n5) {
                return null;
            }
            if (n4 <= 80 && n4 != n5) {
                return null;
            }
        }
        return this.b(sR2.daM) ? sR2.daM : null;
    }

    private int I(Player player) {
        return player == null ? Integer.MIN_VALUE : (int)Math.round(player.getHealth() * 10.0);
    }

    private int J(Player player) {
        return player == null ? Integer.MIN_VALUE : (int)Math.round(Math.max(0.0, player.getAbsorptionAmount()) * 10.0);
    }

    private boolean t(sR sR2, long l2) {
        if (sR2 == null) {
            return false;
        }
        long l3 = Math.max(sR2.cZu, sR2.cZv);
        boolean bl2 = sR2.daB && (sR2.dbg > l2 || sR2.deh > l2 || l2 - l3 <= 450L);
        return sR2.dbC || sR2.daJ || bl2 || sR2.dbB != null || this.cQr.q(sR2, l2) || sR2.daK > l2 || l2 < sR2.daI || l2 < sR2.dbH;
    }

    private boolean a(Player player, Player player2, sR sR2, long l2, String string) {
        if (sR2 == null || this.t(sR2, l2)) {
            return true;
        }
        if (!this.cQr.IG()) {
            return true;
        }
        if (this.cQr.g(player, sR2)) {
            return true;
        }
        if (this.ae(player, player2)) {
            return true;
        }
        return this.cQr.b(player, string, false);
    }

    private boolean ae(Player player, Player player2) {
        double d2;
        double d3;
        if (player == null || player2 == null || player2.getHealth() > 8.0) {
            return false;
        }
        if (!player.getWorld().equals((Object)player2.getWorld())) {
            return false;
        }
        Location location = player.getLocation();
        Location location2 = player2.getLocation();
        double d4 = location.getX() - location2.getX();
        if (d4 * d4 + (d3 = location.getY() - location2.getY()) * d3 + (d2 = location.getZ() - location2.getZ()) * d2 > 56.25) {
            return false;
        }
        if (this.cQr.Cu() < 150) {
            return true;
        }
        return this.cQr.d(player, "low-health-crystal-pressure", false);
    }

    private boolean a(sc sc2) {
        return sc2 != null && sc2.KB() == sd.NONE && "HIGH_LOAD_THROTTLED".equals(sc2.hk());
    }

    private boolean b(sc sc2) {
        if (sc2 == null) {
            return false;
        }
        EnderCrystal enderCrystal = sc2.KM();
        if (enderCrystal != null && (!enderCrystal.isValid() || enderCrystal.isDead())) {
            return false;
        }
        return sc2.KA();
    }

    private sc v(Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        Block block;
        Block block2 = block = player2 == null ? null : this.cQr.x0(player2);
        if (player == null || player2 == null || qQ2 == null || sR2 == null) {
            return this.a(sd.INVALID_STALE, "MISSING_CONTEXT", block, block2, null, null, null, null, 0.0, 0.0, 0.0, 0.0, false, false, false, false, false, false);
        }
        if (!player.isValid() || player.isDead() || !player2.isValid() || player2.isDead()) {
            return this.a(sd.INVALID_STALE, "INVALID_ENTITY", block, block2, null, null, null, null, player.getHealth(), Math.max(0.0, player.getAbsorptionAmount()), 0.0, 0.0, false, false, false, false, false, false);
        }
        if (!player.getWorld().equals((Object)player2.getWorld())) {
            return this.a(sd.INVALID_STALE, "DIFFERENT_WORLD", block, block2, null, null, null, null, player.getHealth(), Math.max(0.0, player.getAbsorptionAmount()), 0.0, 0.0, false, false, false, false, false, false);
        }
        rB rB2 = this.a(player, player2, qQ2, sR2, l2, null);
        if (rB2 != null) {
            rF rF2 = this.a(player, player2, rB2.Jj().getLocation(), rB2.Jk());
            return new sc(sd.BREAK_SAFE, "BREAK_SAFE", block, block2 != null ? block2 : rB2.Jk(), rB2.Jk(), null, rB2.Jj().getLocation().clone(), rF2.Js(), rF2.Jr(), rF2.xn(), rF2.Jt(), rF2.Ji(), true, this.cQr.a(player, rB2.Jj().getLocation(), qQ2), true, true, true, true, rB2.Jj());
        }
        rJ rJ2 = this.cQr.Iw().an(player, player2, qQ2, sR2, l2);
        Block block3 = this.a(rJ2.JE(), rJ2.JF());
        if (block3 != null) {
            rB rB3 = this.a(player, player2, qQ2, sR2, l2, block3);
            if (rB3 != null) {
                rF rF3 = this.a(player, player2, rB3.Jj().getLocation(), rB3.Jk());
                return new sc(sd.BREAK_SAFE, "BREAK_SAFE", block, block2 != null ? block2 : rB3.Jk(), rB3.Jk(), null, rB3.Jj().getLocation().clone(), rF3.Js(), rF3.Jr(), rF3.xn(), rF3.Jt(), rF3.Ji(), true, this.cQr.a(player, rB3.Jj().getLocation(), qQ2), true, true, true, true, rB3.Jj());
            }
            return this.a(player, player2, qQ2, sR2, l2, block, block2, block3);
        }
        Block block4 = this.w(player, player2, qQ2, sR2, l2);
        if (block4 != null) {
            Location location = block4.getLocation().add(0.5, 1.0, 0.5);
            rF rF4 = this.a(player, player2, location, block4);
            return new sc(sd.CREATE_OBSIDIAN_PRESSURE, "CREATE_OBSIDIAN_PRESSURE", block, block2 != null ? block2 : block4, null, block4, location, rF4.Js(), rF4.Jr(), rF4.xn(), rF4.Jt(), rF4.Ji(), this.cQr.n(player.getEyeLocation(), location), this.cQr.a(player, location, qQ2), this.cQr.e((double)block4.getY() + 1.0, player2.getLocation().getY()), player.getEyeLocation().distance(block4.getLocation().add(0.5, 0.5, 0.5)) <= 4.5, true, this.cQr.k(player, Material.OBSIDIAN) && this.cQr.k(player, Material.END_CRYSTAL), null);
        }
        String string = rJ2.JH() == null || rJ2.JH().isBlank() ? "INVALID_NO_BASE" : rJ2.JH();
        sd sd2 = this.dT(string);
        return this.a(sd2, string, block, block2, null, null, null, null, player.getHealth(), Math.max(0.0, player.getAbsorptionAmount()), 0.0, 0.0, false, false, false, false, false, this.cQr.k(player, Material.END_CRYSTAL));
    }

    private sc a(Player player, Player player2, qQ qQ2, sR sR2, long l2, Block block, Block block2, Block block3) {
        Object object;
        sd sd2;
        Location location = block3.getLocation().add(0.5, 1.0, 0.5);
        boolean bl2 = this.cQr.k(player, Material.END_CRYSTAL);
        boolean bl3 = this.a(player, player2, sR2, l2, block3);
        boolean bl4 = this.cQr.a(block3, player2, sR2, l2);
        boolean bl5 = player.getEyeLocation().distance(location) <= 4.5 && player.getEyeLocation().distance(location) >= 0.8;
        boolean bl6 = this.cQr.n(player.getEyeLocation(), location);
        boolean bl7 = this.cQr.a(player, location, qQ2);
        boolean bl8 = this.cQr.a(player, player2, block3, sR2, l2);
        rF rF2 = this.a(player, player2, location, block3);
        double d2 = player2.getLocation().getY() - ((double)block3.getY() + 1.0);
        boolean bl9 = this.b(player, player2, sR2, l2, block3);
        double d3 = bl9 ? Math.min(0.05, this.cQr.am(d2)) : this.cQr.am(d2);
        boolean bl10 = rF2.Jr() >= d3;
        boolean bl11 = this.a(player, player2, block3, rF2);
        if (!bl2) {
            sd2 = sd.INVALID_NO_RESOURCES;
            object = "INVALID_NO_RESOURCES";
        } else if (bl3) {
            sd2 = sd.INVALID_STALE;
            object = "WAITING_POST_MELEE_LIFT";
        } else if (!bl4) {
            sd2 = sd.INVALID_NO_SPACE;
            object = "INVALID_NO_SPACE";
        } else if (!bl5) {
            sd2 = sd.INVALID_OUT_OF_REACH;
            object = "INVALID_OUT_OF_REACH";
        } else if (!bl6) {
            sd2 = sd.INVALID_NO_LOS;
            object = "INVALID_NO_LOS";
        } else if (!bl8) {
            sd2 = sd.INVALID_VERTICAL;
            object = "INVALID_VERTICAL";
        } else if (!bl10) {
            sd2 = sd.INVALID_LOW_DAMAGE;
            object = "INVALID_LOW_DAMAGE";
        } else if (bl11) {
            sd2 = sd.INVALID_STALE;
            object = "BAD_SELF_DAMAGE_PLACEMENT:" + rF2.Jo();
        } else if (rF2.Jh()) {
            sd2 = sd.PLACE_SAFE;
            object = "PLACE_SAFE";
        } else if (this.c(rF2) && this.a(player2, block3, rF2)) {
            sd2 = sd.SELF_DAMAGE_UNSAFE_RECOVERY;
            object = "SELF_DAMAGE_UNSAFE:" + rF2.Jm() + ":" + rF2.Jn();
        } else {
            sd2 = sd.INVALID_STALE;
            object = "INVALID_STALE:" + rF2.Jm() + ":" + rF2.Jn();
        }
        return new sc(sd2, (String)object, block, block2 != null ? block2 : block3, block3, null, location, rF2.Js(), rF2.Jr(), rF2.xn(), rF2.Jt(), rF2.Ji(), bl6, bl7, bl8, bl5, bl4, bl2, null);
    }

    private sc a(sd sd2, String string, Block block, Block block2, Block block3, Block block4, Location location, EnderCrystal enderCrystal, double d2, double d3, double d4, double d5, boolean bl2, boolean bl3, boolean bl4, boolean bl5, boolean bl6, boolean bl7) {
        return new sc(sd2, string, block, block2, (Block)(sc.aj(block3) ? block3 : null), block4, location, d4, d5, d2, d3, 0.0, bl2, bl3, bl4, bl5, bl6, bl7, enderCrystal);
    }

    private Block a(Block block, Block block2) {
        if (sc.aj(block)) {
            return block;
        }
        if (sc.aj(block2)) {
            return block2;
        }
        return null;
    }

    private Block w(Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        if (this.m(player, player2, sR2, l2)) {
            return null;
        }
        if (!(this.cQr.i(qQ2) && this.cQr.d(sR2, qQ2, l2) && !sR2.daH && this.cQr.k(player, Material.OBSIDIAN) && this.cQr.k(player, Material.END_CRYSTAL))) {
            return null;
        }
        return this.cQr.e(player, player2, qQ2, sR2, l2);
    }

    private sd dT(String string) {
        if (string == null) {
            return sd.INVALID_NO_BASE;
        }
        if (string.contains("NO_RESOURCE") || string.contains("NO_END_CRYSTAL")) {
            return sd.INVALID_NO_RESOURCES;
        }
        if (string.contains("LOS")) {
            return sd.INVALID_NO_LOS;
        }
        if (string.contains("OUT_OF_REACH")) {
            return sd.INVALID_OUT_OF_REACH;
        }
        if (string.contains("VERTICAL")) {
            return sd.INVALID_VERTICAL;
        }
        if (string.contains("SPACE") || string.contains("COLLISION")) {
            return sd.INVALID_NO_SPACE;
        }
        if (string.contains("LOW_ENEMY_DAMAGE")) {
            return sd.INVALID_LOW_DAMAGE;
        }
        return sd.INVALID_NO_BASE;
    }

    private rB a(Player player, Player player2, qQ qQ2, sR sR2, long l2, Block block) {
        Entity entity;
        if (player == null || player2 == null || sR2 == null) {
            return null;
        }
        if (sR2.dbB != null && (entity = Bukkit.getEntity((UUID)sR2.dbB)) instanceof EnderCrystal) {
            EnderCrystal enderCrystal;
            EnderCrystal enderCrystal2 = (EnderCrystal)entity;
            if (Bukkit.isOwnedByCurrentRegion((Entity)entity) && enderCrystal2.isValid() && !enderCrystal2.isDead() && sc.aj((Block)(enderCrystal = this.cQr.a(enderCrystal2.getLocation(), 0, -1, 0))) && (block == null || this.b((Block)enderCrystal, block)) && !this.a(player, player2, sR2, l2, (Block)enderCrystal) && this.cQr.a(player, player2, qQ2, enderCrystal2, sR2, l2)) {
                return new rB(enderCrystal2, (Block)enderCrystal);
            }
        }
        if (block == null || block.getWorld() == null) {
            return null;
        }
        entity = block.getLocation().add(0.5, 1.0, 0.5);
        for (EnderCrystal enderCrystal : this.cQr.c((Location)entity, 1.1)) {
            if (!(Math.abs(enderCrystal.getLocation().getX() - entity.getX()) <= 0.7) || !(Math.abs(enderCrystal.getLocation().getZ() - entity.getZ()) <= 0.7) || this.a(player, player2, sR2, l2, block) || !this.cQr.a(player, player2, qQ2, enderCrystal, sR2, l2)) continue;
            return new rB(enderCrystal, block);
        }
        return null;
    }

    private void a(sc sc2, sR sR2, long l2) {
        if (sc2 == null) {
            return;
        }
        if (!sc2.KA()) {
            // empty if block
        }
        if (!sc2.Kw() || !sc2.Kt()) {
            // empty if block
        }
    }

    boolean y1(Player player) {
        if (player == null) {
            return false;
        }
        if (player.isOnGround()) {
            return false;
        }
        return this.cQq.HZ().v1(player) > 0.45;
    }

    boolean aa(Player player, Player player2) {
        if (player == null || player2 == null) {
            return false;
        }
        if (player2.isOnGround()) {
            return false;
        }
        double d2 = player2.getLocation().getY() - player.getLocation().getY();
        if (d2 <= 0.5 || d2 > 13.0) {
            return false;
        }
        return this.cQr.h(player.getLocation(), player2.getLocation()) <= 12.0;
    }

    long a(qQ qQ2, boolean bl2) {
        return qQ2.HK();
    }

    long b(qQ qQ2, boolean bl2) {
        return qQ2.HN();
    }

    long e(qQ qQ2, sR sR2) {
        if (qQ2 == null) {
            return 0L;
        }
        if (sR2 == null) {
            return qQ2.a(this.cQq.Ib());
        }
        if (sR2.cZw < 1L || sR2.cZw < qQ2.HJ() || sR2.cZw > qQ2.HK()) {
            sR2.cZw = qQ2.a(this.cQq.Ib());
        }
        return sR2.cZw;
    }

    long f(qQ qQ2, sR sR2) {
        if (qQ2 == null) {
            return 0L;
        }
        if (sR2 == null) {
            return qQ2.b(this.cQq.Ib());
        }
        if (sR2.cZx < 1L || sR2.cZx < qQ2.HM() || sR2.cZx > qQ2.HN()) {
            sR2.cZx = qQ2.b(this.cQq.Ib());
        }
        return sR2.cZx;
    }

    void c(qQ qQ2, sR sR2) {
        if (sR2 == null) {
            return;
        }
        sR2.cZw = qQ2 == null ? -1L : qQ2.a(this.cQq.Ib());
        this.s(sR2);
    }

    void d(qQ qQ2, sR sR2) {
        if (sR2 == null) {
            return;
        }
        sR2.cZx = qQ2 == null ? -1L : qQ2.b(this.cQq.Ib());
        this.s(sR2);
    }

    boolean a(qQ qQ2, sR sR2, long l2, String string, boolean bl2) {
        long l3;
        long l4;
        if (qQ2 == null || sR2 == null || bl2 || string == null || string.isBlank()) {
            return false;
        }
        if (!qQ2.HV()) {
            this.s(sR2);
            return false;
        }
        if (string.equals(sR2.dbn) && l2 < sR2.dbk) {
            return true;
        }
        if (string.equals(sR2.dbn) && l2 < sR2.dbl) {
            return false;
        }
        if (l2 < sR2.dbm) {
            return false;
        }
        sR2.dbm = l2 + 120L;
        int n2 = qQ2.HR();
        if (n2 > 0 && this.cQq.Ib().nextInt(100) < n2 && (l4 = qQ2.d(this.cQq.Ib())) > 0L) {
            sR2.dbn = string;
            sR2.dbk = l2 + l4;
            sR2.dbl = sR2.dbk + 220L;
            return true;
        }
        int n3 = qQ2.HO();
        if (n3 > 0 && this.cQq.Ib().nextInt(100) < n3 && (l3 = qQ2.c(this.cQq.Ib())) > 0L) {
            sR2.dbn = string;
            sR2.dbk = l2 + l3;
            sR2.dbl = sR2.dbk + 220L;
            return true;
        }
        return false;
    }

    void s(sR sR2) {
        if (sR2 == null) {
            return;
        }
        sR2.dbk = 0L;
        sR2.dbl = 0L;
        sR2.dbm = 0L;
        sR2.dbn = "";
    }

    boolean k(Player player, Block block) {
        if (player == null || block == null || block.getWorld() == null) {
            return false;
        }
        if (!player.getWorld().equals((Object)block.getWorld())) {
            return false;
        }
        Block block2 = this.cQr.a(block, BlockFace.DOWN);
        if (block2.getType() == Material.OBSIDIAN) {
            return false;
        }
        if (!block2.getType().isSolid() || this.ab(block2)) {
            boolean bl2 = false;
            for (BlockFace blockFace : new BlockFace[]{BlockFace.NORTH, BlockFace.SOUTH, BlockFace.EAST, BlockFace.WEST, BlockFace.DOWN}) {
                Block block3 = this.cQr.a(block, blockFace);
                if (!block3.getType().isSolid() || this.ab(block3) || block3.getType() == Material.OBSIDIAN) continue;
                bl2 = true;
                break;
            }
            if (!bl2) {
                return false;
            }
        }
        if (this.ab(block)) {
            return false;
        }
        Location location = block.getLocation().add(0.5, 0.5, 0.5);
        double d2 = player.getEyeLocation().distance(location);
        if (d2 > 4.5) {
            return false;
        }
        if (!this.cQr.b(player, block, 4.5)) {
            return false;
        }
        return this.cQr.aa(block);
    }

    boolean ab(Block block) {
        return this.cQq.HZ().ab(block);
    }

    boolean ac(Block block) {
        return this.cQq.HZ().ac(block);
    }

    rF h(Player player, Player player2, Block block) {
        Location location = block == null ? null : block.getLocation().add(0.5, 1.0, 0.5);
        return this.a(player, player2, location, block);
    }

    rF a(Player player, Player player2, Location location, Block block) {
        double d2;
        double d3 = 0.0;
        double d4 = 0.0;
        double d5 = player == null ? 0.0 : player.getHealth();
        double d6 = d2 = player == null ? 0.0 : Math.max(0.0, player.getAbsorptionAmount());
        if (player2 != null && location != null) {
            d3 = this.cQr.c(location, player2);
        }
        if (player != null && location != null) {
            d4 = this.b(player, location, this.cQr.c(location, player));
        }
        sH sH2 = this.cQr.a(player, d4, d3);
        rA rA2 = this.a(player, player2, location, block, d4, d3);
        boolean bl2 = rA2.Jh();
        String string = rA2.hk();
        if (this.b(player, player2, location, block)) {
            bl2 = false;
            string = "UNCOVERED_EXPOSED_LOWER_BASE";
        }
        return new rF(block, location, d3, d4, d5, d2, sH2.Ju(), sH2.Ji(), rA2.Ji(), sH2.Jh(), sH2.hk(), bl2, string);
    }

    private boolean b(Player player, Player player2, Location location, Block block) {
        if (player == null || player2 == null || location == null || block == null || block.getWorld() == null) {
            return true;
        }
        if (!player.getWorld().equals((Object)block.getWorld()) || !player2.getWorld().equals((Object)block.getWorld())) {
            return true;
        }
        if (Math.floor(player2.getLocation().getY()) <= (double)block.getY()) {
            return false;
        }
        double d2 = location.getY() - player.getLocation().getY();
        if (d2 <= -0.75 || d2 >= 1.75) {
            return false;
        }
        return !this.f(player, location);
    }

    private boolean f(Player player, Location location) {
        Location location2 = player.getLocation();
        double[][] dArrayArray = new double[][]{{0.0, 0.2, 0.0}, {0.0, 0.9, 0.0}, {0.0, 1.6, 0.0}, {0.32, 0.9, 0.0}, {-0.32, 0.9, 0.0}, {0.0, 0.9, 0.32}, {0.0, 0.9, -0.32}};
        int n2 = 0;
        for (double[] dArray : dArrayArray) {
            Location location3 = location2.clone().add(dArray[0], dArray[1], dArray[2]);
            if (this.cQr.o(location, location3)) continue;
            ++n2;
        }
        return n2 >= 2;
    }

    boolean b(Player player, Location location, Block block) {
        double d2 = player == null || location == null ? 0.0 : this.b(player, location, this.cQq.HZ().c(location, player));
        return this.a(player, null, location, block, d2, 0.0).Jh();
    }

    private double b(Player player, Location location, double d2) {
        if (player == null || location == null || location.getWorld() == null) {
            return Math.max(0.0, d2);
        }
        Location location2 = player.getLocation();
        if (location2.getWorld() == null || !location2.getWorld().equals((Object)location.getWorld())) {
            return Double.MAX_VALUE;
        }
        double d3 = Math.max(0.0, d2) * 1.35 + (d2 > 0.0 ? 0.5 : 0.0);
        double d4 = this.cQr.h(location2, location);
        double d5 = location.getY() - location2.getY();
        if (d5 > -0.75 && d5 < 2.5) {
            if (d4 < 1.75) {
                d3 = Math.max(d3, 12.0);
            } else if (d4 < 2.5) {
                d3 = Math.max(d3, 8.0);
            } else if (d4 < 3.25) {
                d3 = Math.max(d3, 5.0);
            }
        }
        return d3;
    }

    boolean j(Player player, Block block) {
        Location location = player.getLocation();
        double d2 = Math.abs(location.getX() - ((double)block.getX() + 0.5));
        double d3 = Math.abs(location.getZ() - ((double)block.getZ() + 0.5));
        double d4 = location.getY() - (double)block.getY();
        return d2 < 0.8 && d3 < 0.8 && d4 > 0.8 && d4 < 1.6;
    }

    boolean e(Player player, Location location) {
        Location location2 = player.getLocation().add(0.0, 1.0, 0.0);
        Vector vector = location2.toVector().subtract(location.toVector());
        double d2 = vector.length();
        if (d2 < 0.5) {
            return false;
        }
        vector.normalize();
        for (double d3 = 0.3; d3 < d2; d3 += 0.3) {
            Location location3 = location.clone().add(vector.clone().multiply(d3));
            Block block = this.cQr.ak(location3);
            Material material = block.getType();
            if (material != Material.OBSIDIAN && material != Material.BEDROCK && material != Material.CRYING_OBSIDIAN && material != Material.ANCIENT_DEBRIS && material != Material.RESPAWN_ANCHOR) continue;
            return true;
        }
        return false;
    }

    void f(Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        boolean bl2;
        if (sR2 == null) {
            return;
        }
        if (this.cQr.q(sR2, l2) && !this.x(player, player2, qQ2, sR2, l2)) {
            long l3 = this.t(sR2);
            long l4 = this.a(qQ2, player2);
            if (l3 <= 0L || l2 - l3 > l4) {
                this.cQr.n(sR2);
            }
        }
        if (sR2.dbB != null && !this.z(player, player2, qQ2, sR2, l2)) {
            this.cQr.o(sR2);
        }
        boolean bl3 = bl2 = sR2.daB || sR2.dbC || l2 < sR2.deh;
        if (!bl2) {
            return;
        }
        long l5 = Math.max(Math.max(sR2.cZu, sR2.cZv), sR2.ddx);
        if (l5 > 0L && l2 - l5 < 180L) {
            return;
        }
        if (!this.g(player, player2, qQ2, sR2, l2)) {
            sR2.daB = false;
            sR2.dbC = false;
            sR2.deh = 0L;
            this.cQr.o(sR2);
            this.cQr.n(sR2);
        }
    }

    boolean x(Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        if (!this.cQr.q(sR2, l2)) {
            return false;
        }
        Block block = this.cQr.ak(sR2.ddw);
        if (this.cQr.Iq().e(sR2, block, l2)) {
            if (this.cQr.Iq().c(player2, sR2, block, l2)) {
                return true;
            }
            Location location = block.getLocation().add(0.5, 1.0, 0.5);
            rF rF2 = this.a(player, player2, location, block);
            return this.cQr.a(block, player2, sR2, l2) && this.cQr.a(player, player2, block, sR2, l2) && rF2.Jh();
        }
        return this.b(player, player2, qQ2, sR2, l2, block);
    }

    boolean g(Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        if (this.cQr.IG() && sR2 != null && !this.t(sR2, l2) && !this.cQr.b(player, "safe-crystal-action", false)) {
            sc sc2 = this.k(player, player2, sR2, l2);
            return sc2 != null && sc2.Kt();
        }
        if (this.h(player, player2, qQ2, sR2, l2)) {
            return true;
        }
        return this.i(player, player2, qQ2, sR2, l2);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    boolean y(Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        if (sR2 == null) return false;
        if (sR2.dbB == null) {
            return false;
        }
        Entity entity = Bukkit.getEntity((UUID)sR2.dbB);
        if (!(entity instanceof EnderCrystal)) return false;
        EnderCrystal enderCrystal = (EnderCrystal)entity;
        if (!Bukkit.isOwnedByCurrentRegion((Entity)entity)) return false;
        if (!this.a(player, player2, qQ2, enderCrystal, sR2, l2)) return false;
        return true;
    }

    boolean z(Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        EnderCrystal enderCrystal;
        block9: {
            block8: {
                if (sR2 == null || sR2.dbB == null) {
                    return false;
                }
                Entity entity = Bukkit.getEntity((UUID)sR2.dbB);
                if (!(entity instanceof EnderCrystal)) break block8;
                enderCrystal = (EnderCrystal)entity;
                if (Bukkit.isOwnedByCurrentRegion((Entity)entity) && enderCrystal.isValid() && !enderCrystal.isDead()) break block9;
            }
            this.cQr.o(sR2);
            return false;
        }
        if (player == null || player2 == null || !player.getWorld().equals((Object)enderCrystal.getWorld()) || !player.getWorld().equals((Object)player2.getWorld())) {
            return false;
        }
        Location location = enderCrystal.getLocation();
        if (player.getEyeLocation().distance(location) > 4.5) {
            return false;
        }
        if (!this.cQr.n(player.getEyeLocation(), location)) {
            return false;
        }
        Block block = this.cQr.a(location, 0, -1, 0);
        if (!this.cQr.a(player, player2, block, sR2, l2)) {
            return false;
        }
        return this.a(player, player2, qQ2, enderCrystal, sR2, l2);
    }

    boolean h(Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        if (this.y(player, player2, qQ2, sR2, l2)) {
            return true;
        }
        if (player == null || player2 == null || !player.getWorld().equals((Object)player2.getWorld())) {
            return false;
        }
        for (EnderCrystal enderCrystal : this.cQr.a(player, 6.0)) {
            if (!this.a(player, player2, qQ2, enderCrystal, sR2, l2)) continue;
            return true;
        }
        return false;
    }

    private boolean af(Player player, Player player2) {
        int n2;
        if (player == null || player2 == null || !player2.isOnGround()) {
            return false;
        }
        int n3 = (int)Math.floor(player.getLocation().getY());
        return Math.abs(n3 - (n2 = (int)Math.floor(player2.getLocation().getY()))) <= 1;
    }

    private boolean l(Player player, Player player2, sR sR2, long l2) {
        if (!this.af(player, player2)) {
            return false;
        }
        if (this.cQr.Iq().j(player2, sR2, l2)) {
            return false;
        }
        return sR2 == null || l2 - sR2.dbW > 980L;
    }

    private boolean m(Player player, Player player2, sR sR2, long l2) {
        return this.af(player, player2) && !this.cQr.Iq().j(player2, sR2, l2);
    }

    private boolean a(Player player, Player player2, sR sR2, long l2, Block block) {
        return this.af(player, player2) && !this.cQr.b(player2, sR2, block, l2);
    }

    private boolean b(Player player, Player player2, sR sR2, long l2, Block block) {
        return player != null && player2 != null && sR2 != null && block != null && this.cQr.aa(player, player2) && this.cQr.a(player, player2, block, sR2, l2);
    }

    boolean a(Player player, Player player2, qQ qQ2, EnderCrystal enderCrystal, sR sR2, long l2) {
        double d2;
        if (player == null || player2 == null || qQ2 == null || enderCrystal == null) {
            return false;
        }
        if (!enderCrystal.isValid() || enderCrystal.isDead()) {
            return false;
        }
        if (!player.getWorld().equals((Object)enderCrystal.getWorld()) || !player.getWorld().equals((Object)player2.getWorld())) {
            return false;
        }
        Location location = enderCrystal.getLocation();
        if (player.getEyeLocation().distance(location) > 4.5) {
            return false;
        }
        if (!this.cQr.a(player, location, qQ2) && !this.cQr.aa(player, player2)) {
            return false;
        }
        if (!this.cQr.n(player.getEyeLocation(), location)) {
            return false;
        }
        Block block = this.cQr.a(location, 0, -1, 0);
        if (!this.cQr.a(player, player2, block, sR2, l2)) {
            return false;
        }
        rF rF2 = this.a(player, player2, location, block);
        boolean bl2 = this.b(player, player2, sR2, l2, block);
        double d3 = player2.getLocation().getY() - ((double)block.getY() + 1.0);
        double d4 = d2 = bl2 ? Math.min(0.05, this.cQr.am(d3)) : 0.75;
        if (rF2.Jr() < d2) {
            return false;
        }
        if (this.a(player, player2, block, rF2)) {
            return false;
        }
        return rF2.Jh();
    }

    boolean i(Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        sc sc2 = this.k(player, player2, qQ2, sR2, l2);
        if (sc2.KB() == sd.PLACE_SAFE || sc2.KB() == sd.CREATE_OBSIDIAN_PRESSURE) {
            return true;
        }
        if (this.a(sc2)) {
            return false;
        }
        if (sc2.Kw()) {
            return false;
        }
        if (this.cQq.a(player, player2, sR2, qQ2, l2)) {
            return false;
        }
        if (this.cQr.Iw().am(player, player2, qQ2, sR2, l2) != null) {
            return true;
        }
        double d2 = this.cQr.b(player, player2, qQ2);
        if (this.cQr.q(sR2, l2)) {
            Block block = this.cQr.ak(sR2.ddw);
            if (this.b(player, player2, qQ2, sR2, l2, block)) {
                return true;
            }
            this.cQr.n(sR2);
        }
        if (l2 < sR2.dbH && sR2.dbI != null) {
            d2 = Math.max(d2, this.cQr.a(player, player2, qQ2, this.cQr.ak(sR2.dbI)));
        }
        if (this.cQr.i(qQ2) && this.cQr.d(sR2, qQ2, l2) && this.cQr.k(player, Material.OBSIDIAN) && !sR2.daH && !this.cQq.a(player, player2, sR2, qQ2, l2)) {
            d2 = Math.max(d2, this.cQr.a(player, player2, qQ2));
        }
        return d2 > 1.5;
    }

    boolean ao(double d2) {
        return Double.isFinite(d2) && d2 > -900.0;
    }

    boolean aa(Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        Block block;
        sc sc2 = this.k(player, player2, qQ2, sR2, l2);
        if (sc2.KB() == sd.PLACE_SAFE || sc2.KB() == sd.BREAK_SAFE || sc2.KB() == sd.CREATE_OBSIDIAN_PRESSURE) {
            return true;
        }
        if (this.a(sc2)) {
            return false;
        }
        if (sc2.Kw()) {
            return false;
        }
        if (player == null || player2 == null || qQ2 == null || sR2 == null) {
            return false;
        }
        if (!player.isValid() || player.isDead() || !player2.isValid() || player2.isDead()) {
            return false;
        }
        if (!player.getWorld().equals((Object)player2.getWorld()) || !this.cQr.k(player, Material.END_CRYSTAL)) {
            return false;
        }
        if (this.cQq.a(player, player2, sR2, qQ2, l2)) {
            return false;
        }
        if (this.cQr.q(sR2, l2)) {
            block = this.cQr.ak(sR2.ddw);
            if (this.b(player, player2, qQ2, sR2, l2, block)) {
                return true;
            }
            this.cQr.n(sR2);
        }
        if (l2 < sR2.dbH && sR2.dbI != null && this.ao(this.cQr.a(player, player2, qQ2, block = this.cQr.ak(sR2.dbI)))) {
            return true;
        }
        if (this.ae(player, player2, qQ2, sR2, l2)) {
            return true;
        }
        if (this.cQr.Iw().am(player, player2, qQ2, sR2, l2) != null) {
            return true;
        }
        return this.ao(this.cQr.b(player, player2, qQ2));
    }

    boolean ab(Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        Object object;
        if (player == null || player2 == null || qQ2 == null || sR2 == null) {
            return false;
        }
        if (!player.isValid() || player.isDead() || !player2.isValid() || player2.isDead()) {
            return false;
        }
        if (!player.getWorld().equals((Object)player2.getWorld())) {
            return false;
        }
        if (this.x(player, player2, qQ2, sR2, l2)) {
            return true;
        }
        if (l2 < sR2.dbH && sR2.dbI != null) {
            return true;
        }
        if (sR2.dbB != null) {
            object = Bukkit.getEntity((UUID)sR2.dbB);
            if (object instanceof EnderCrystal) {
                EnderCrystal enderCrystal = (EnderCrystal)object;
                if (Bukkit.isOwnedByCurrentRegion((Entity)object) && enderCrystal.isValid() && !enderCrystal.isDead()) {
                    return true;
                }
            }
            this.cQr.o(sR2);
        }
        if (this.ae(player, player2, qQ2, sR2, l2)) {
            return true;
        }
        if (this.cQr.IG() && !this.t(sR2, l2) && !this.cQr.b(player, "crystal-spam-continuation", false)) {
            object = this.k(player, player2, sR2, l2);
            return object != null && ((sc)object).Kt();
        }
        if (this.h(player, player2, qQ2, sR2, l2)) {
            return true;
        }
        return this.aa(player, player2, qQ2, sR2, l2);
    }

    boolean ac(Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        if (player == null || player2 == null || qQ2 == null || sR2 == null) {
            return false;
        }
        if (this.cQq.HZ().r(sR2, l2)) {
            return false;
        }
        if (sR2.daB || sR2.daJ || sR2.dbC || l2 < sR2.deh) {
            return true;
        }
        if (l2 < sR2.daI) {
            return true;
        }
        if (this.z(player, player2, qQ2, sR2, l2)) {
            return true;
        }
        if (this.cQr.IG() && !this.t(sR2, l2) && !this.cQr.b(player, "live-crystal-spam", false)) {
            sc sc2 = this.k(player, player2, sR2, l2);
            return sc2 != null && sc2.Kt();
        }
        if (this.h(player, player2, qQ2, sR2, l2)) {
            return true;
        }
        return this.aa(player, player2, qQ2, sR2, l2);
    }

    boolean m(Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        boolean bl2;
        if (player == null || player2 == null || qQ2 == null || sR2 == null) {
            return false;
        }
        if (!player.isValid() || player.isDead() || !player2.isValid() || player2.isDead()) {
            return false;
        }
        if (!player.getWorld().equals((Object)player2.getWorld())) {
            return false;
        }
        this.f(player, player2, qQ2, sR2, l2);
        sc sc2 = this.k(player, player2, qQ2, sR2, l2);
        if (this.a(sc2)) {
            boolean bl3;
            boolean bl4 = bl3 = sR2.daB || sR2.daJ || sR2.dbC || sR2.dbB != null || this.cQr.q(sR2, l2) || l2 < sR2.dbH && sR2.dbI != null;
            if (bl3) {
                this.cQr.a(sR2, player2, l2 + this.a(qQ2, player2));
                return true;
            }
            this.cQr.r(sR2);
            return false;
        }
        if (sc2.Kt()) {
            this.cQr.a(sR2, player2, l2 + this.a(qQ2, player2));
            return true;
        }
        if (sc2.Kw()) {
            this.cQr.a(sR2, player2, l2 + this.a(qQ2, player2));
            return true;
        }
        if (sR2.dbS || sR2.dbT) {
            return true;
        }
        if (this.p(player, player2, qQ2, sR2, l2)) {
            return true;
        }
        long l3 = this.a(qQ2, player2);
        boolean bl5 = this.x(player, player2, qQ2, sR2, l2);
        boolean bl6 = bl2 = sR2.daB || sR2.daJ || sR2.dbC || bl5 || l2 < sR2.dbH && sR2.dbI != null || this.z(player, player2, qQ2, sR2, l2);
        if (bl2) {
            this.cQr.a(sR2, player2, l2 + l3);
            return true;
        }
        this.cQr.r(sR2);
        return false;
    }

    boolean n(Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        return this.m(player, player2, qQ2, sR2, l2);
    }

    boolean o(Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        if (player == null || player2 == null || qQ2 == null || sR2 == null) {
            return false;
        }
        if (!player.isValid() || player.isDead() || !player2.isValid() || player2.isDead()) {
            return false;
        }
        if (!player.getWorld().equals((Object)player2.getWorld())) {
            return false;
        }
        this.f(player, player2, qQ2, sR2, l2);
        sc sc2 = this.k(player, player2, qQ2, sR2, l2);
        if (sc2.Ku()) {
            return true;
        }
        if (this.a(sc2)) {
            return false;
        }
        Block block = this.ag(player, player2, qQ2, sR2, l2);
        if (this.b(player, player2, qQ2, sR2, l2, block)) {
            return true;
        }
        if (this.c(player, player2, qQ2, sR2, l2, block).Jl()) {
            return true;
        }
        Block block2 = this.cQr.w1(player2);
        return !this.b(block, block2) && (this.b(player, player2, qQ2, sR2, l2, block2) || this.c(player, player2, qQ2, sR2, l2, block2).Jl());
    }

    boolean q(Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        if (this.n(player, player2, sR2, l2)) {
            return sR2.ddc;
        }
        sc sc2 = this.k(player, player2, qQ2, sR2, l2);
        boolean bl2 = sc2.Ku() || sc2.Kw() ? true : (this.a(sc2) ? false : this.o(player, player2, qQ2, sR2, l2) || this.m(player, player2, qQ2, sR2, l2));
        this.c(player, player2, sR2, l2, bl2);
        return bl2;
    }

    boolean r(Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        if (player == null || player2 == null || qQ2 == null || sR2 == null) {
            return false;
        }
        if (!player.isValid() || player.isDead() || !player2.isValid() || player2.isDead()) {
            return false;
        }
        if (!player.getWorld().equals((Object)player2.getWorld())) {
            return false;
        }
        return this.k(player, player2, qQ2, sR2, l2).Kw();
    }

    boolean p(Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        if (this.o(player, player2, sR2, l2)) {
            return sR2.ddl;
        }
        if (this.cQr.IG() && sR2 != null && !sR2.dbS && !sR2.dbT && l2 > sR2.dci && sR2.dcf < 3 && !this.cQr.b(player, "anchor-melee-suppression", false)) {
            this.d(player, player2, sR2, l2, false);
            return false;
        }
        boolean bl2 = this.ad(player, player2, qQ2, sR2, l2);
        this.d(player, player2, sR2, l2, bl2);
        return bl2;
    }

    private boolean ad(Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        boolean bl2;
        boolean bl3;
        boolean bl4;
        if (!this.cQr.k(qQ2)) {
            return false;
        }
        if (player == null || player2 == null || sR2 == null) {
            return false;
        }
        if (!this.cQr.i(player.getWorld())) {
            return false;
        }
        boolean bl5 = sR2.dcf >= 3 || l2 <= sR2.dci;
        boolean bl6 = !this.cQr.i(qQ2);
        boolean bl7 = bl4 = bl5 || bl6 || sR2.dbS || sR2.dbT || l2 < sR2.dbM || player2.getHealth() <= 10.0 || this.cQr.h(player.getLocation(), player2.getLocation()) <= 4.6;
        if (!bl4) {
            return false;
        }
        if (this.cQr.l(player, Material.RESPAWN_ANCHOR) <= 0 || this.cQr.l(player, Material.GLOWSTONE) <= 0) {
            return false;
        }
        boolean bl8 = bl3 = bl5 || bl6 || this.cQr.h(player, player2, sR2, l2);
        if (!bl3) {
            return false;
        }
        boolean bl9 = this.cQr.a(qQ2, sR2, player2, l2, 180L);
        if (!(bl9 || bl5 || bl6)) {
            return false;
        }
        sb sb2 = this.cQr.b(player, player2, qQ2, sR2, l2);
        if (sb2 == null) {
            return false;
        }
        double d2 = this.cQr.a(player, player2, qQ2, sR2, l2);
        boolean bl10 = bl2 = bl5 || this.cQr.a(sb2, d2, player, player2, qQ2, sR2, l2);
        if (bl9 && bl2) {
            return true;
        }
        if (bl6) {
            return !this.e(player, player2, sR2, l2, bl9);
        }
        if (bl2 && d2 <= 1.5) {
            return !this.e(player, player2, sR2, l2, bl9);
        }
        return false;
    }

    private boolean n(Player player, Player player2, sR sR2, long l2) {
        return player != null && player2 != null && sR2 != null && sR2.ddd == l2 && player2.getUniqueId().equals(sR2.dde) && player.getLocation().getBlockX() == sR2.ddf && player.getLocation().getBlockY() == sR2.ddg && player.getLocation().getBlockZ() == sR2.ddh && player2.getLocation().getBlockX() == sR2.ddi && player2.getLocation().getBlockY() == sR2.ddj && player2.getLocation().getBlockZ() == sR2.ddk;
    }

    private void c(Player player, Player player2, sR sR2, long l2, boolean bl2) {
        if (player == null || player2 == null || sR2 == null) {
            return;
        }
        sR2.ddc = bl2;
        sR2.ddd = l2;
        sR2.dde = player2.getUniqueId();
        sR2.ddf = player.getLocation().getBlockX();
        sR2.ddg = player.getLocation().getBlockY();
        sR2.ddh = player.getLocation().getBlockZ();
        sR2.ddi = player2.getLocation().getBlockX();
        sR2.ddj = player2.getLocation().getBlockY();
        sR2.ddk = player2.getLocation().getBlockZ();
    }

    private boolean o(Player player, Player player2, sR sR2, long l2) {
        return player != null && player2 != null && sR2 != null && sR2.ddm == l2 && player2.getUniqueId().equals(sR2.ddn) && player.getLocation().getBlockX() == sR2.ddo && player.getLocation().getBlockY() == sR2.ddp && player.getLocation().getBlockZ() == sR2.ddq && player2.getLocation().getBlockX() == sR2.ddr && player2.getLocation().getBlockY() == sR2.dds && player2.getLocation().getBlockZ() == sR2.ddt;
    }

    private void d(Player player, Player player2, sR sR2, long l2, boolean bl2) {
        if (player == null || player2 == null || sR2 == null) {
            return;
        }
        sR2.ddl = bl2;
        sR2.ddm = l2;
        sR2.ddn = player2.getUniqueId();
        sR2.ddo = player.getLocation().getBlockX();
        sR2.ddp = player.getLocation().getBlockY();
        sR2.ddq = player.getLocation().getBlockZ();
        sR2.ddr = player2.getLocation().getBlockX();
        sR2.dds = player2.getLocation().getBlockY();
        sR2.ddt = player2.getLocation().getBlockZ();
    }

    boolean e(Player player, Player player2, sR sR2, long l2, boolean bl2) {
        if (bl2) {
            return false;
        }
        if (player == null || player2 == null || sR2 == null) {
            return false;
        }
        if (player.getLocation().distance(player2.getLocation()) > 3.25) {
            return false;
        }
        if (!this.cQr.o(player.getEyeLocation(), player2.getEyeLocation())) {
            return false;
        }
        if (l2 - sR2.cZB < 500L) {
            return false;
        }
        if (l2 < sR2.dce) {
            return true;
        }
        if (l2 - sR2.dcd < 350L) {
            return false;
        }
        sR2.dcd = l2;
        if (this.cQq.Ib().nextInt(100) < 45) {
            sR2.dce = l2 + 240L;
            return true;
        }
        return false;
    }

    private long t(sR sR2) {
        return Math.max(Math.max(Math.max(sR2.cZu, sR2.cZv), Math.max(sR2.cZy, sR2.ddx)), Math.max(sR2.dbK, sR2.dbW));
    }

    private boolean ae(Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        if (player == null || player2 == null || qQ2 == null || sR2 == null) {
            return false;
        }
        if (this.l(player, player2, sR2, l2)) {
            return false;
        }
        Block block = this.cQr.w1(player2);
        if (block == null || !this.n(player2, block)) {
            return false;
        }
        if (this.cQr.k(player, Material.END_CRYSTAL) && this.cQr.z(player, player2) != null) {
            return true;
        }
        return this.af(player, player2, qQ2, sR2, l2);
    }

    private boolean af(Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        if (player == null || player2 == null || qQ2 == null || sR2 == null) {
            return false;
        }
        if (this.m(player, player2, sR2, l2)) {
            return false;
        }
        if (!(this.cQr.i(qQ2) && this.cQr.d(sR2, qQ2, l2) && !sR2.daH && this.cQr.k(player, Material.END_CRYSTAL) && this.cQr.k(player, Material.OBSIDIAN))) {
            return false;
        }
        return this.cQr.e(player, player2, qQ2, sR2, l2) != null;
    }

    private Block ag(Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        Block block;
        EnderCrystal enderCrystal;
        Entity entity;
        sc sc2 = this.k(player, player2, qQ2, sR2, l2);
        if (sc.aj(sc2.KE())) {
            return sc2.KE();
        }
        if (this.cQr.q(sR2, l2) && sR2.ddw != null) {
            entity = this.cQr.ak(sR2.ddw);
            if (this.af((Block)entity) && this.b(player, player2, qQ2, sR2, l2, (Block)entity)) {
                return entity;
            }
            this.cQr.n(sR2);
        }
        if (sR2.dbB != null) {
            entity = Bukkit.getEntity((UUID)sR2.dbB);
            if (entity instanceof EnderCrystal) {
                enderCrystal = (EnderCrystal)entity;
                if (Bukkit.isOwnedByCurrentRegion((Entity)entity) && enderCrystal.isValid() && !enderCrystal.isDead()) {
                    return this.cQr.a(enderCrystal.getLocation(), 0, -1, 0);
                }
            }
            this.cQr.o(sR2);
        }
        if (sc.aj((Block)(entity = this.cQr.w1(player2)))) {
            return entity;
        }
        enderCrystal = this.cQr.Iw().ao(player, player2, qQ2, sR2, l2);
        if (enderCrystal != null) {
            return enderCrystal;
        }
        Block block2 = this.cQr.Iw().am(player, player2, qQ2, sR2, l2);
        if (block2 != null) {
            return block2;
        }
        if (l2 < sR2.dbH && sR2.dbI != null && this.b(player, player2, qQ2, sR2, l2, block = this.cQr.ak(sR2.dbI))) {
            return block;
        }
        return null;
    }

    private boolean b(Player player, Player player2, qQ qQ2, sR sR2, long l2, Block block) {
        if (block == null || !this.n(player2, block)) {
            return false;
        }
        if (this.a(player, player2, sR2, l2, block)) {
            return false;
        }
        if (this.e(player, player2, qQ2, sR2, l2, block)) {
            return true;
        }
        if (this.d(player, player2, qQ2, sR2, l2, block)) {
            return true;
        }
        if (this.c(player, player2, qQ2, sR2, l2, block).Jl()) {
            return true;
        }
        Block block2 = this.cQr.w1(player2);
        return this.b(block, block2) && this.ae(player, player2, qQ2, sR2, l2);
    }

    private rC c(Player player, Player player2, qQ qQ2, sR sR2, long l2, Block block) {
        if (player == null || player2 == null || qQ2 == null || sR2 == null) {
            return rC.dW("MISSING_CONTEXT");
        }
        if (block == null) {
            return rC.dW("NO_BASE");
        }
        if (!this.n(player2, block)) {
            return rC.dW("TARGET_NOT_ABOVE_BASE_PLANE");
        }
        if (!this.cQr.k(player, Material.END_CRYSTAL)) {
            return rC.dW("NO_END_CRYSTAL");
        }
        if (!this.cQr.a(block, player2, sR2, l2)) {
            return rC.dW("NO_PLACEMENT_SPACE");
        }
        Location location = block.getLocation().add(0.5, 1.0, 0.5);
        double d2 = player.getEyeLocation().distance(location);
        if (d2 > 4.5 || d2 < 0.8) {
            return rC.dW("OUT_OF_REACH");
        }
        if (!this.cQr.n(player.getEyeLocation(), location)) {
            return rC.dW("LOS_FAIL");
        }
        if (!this.cQr.a(player, location, qQ2)) {
            return rC.dW("FOV_FAIL");
        }
        if (!this.cQr.a(player, player2, block, sR2, l2)) {
            return rC.dW("VERTICAL_INVALID");
        }
        rF rF2 = this.a(player, player2, location, block);
        if (rF2.Jh()) {
            return rC.dW("PLACEMENT_SAFE");
        }
        if (!this.a(player2, block, rF2)) {
            return rC.dW("LOW_VALUE_UNSAFE_CANDIDATE");
        }
        if (!this.c(rF2)) {
            return rC.dW("NON_SELF_DAMAGE_REJECTION");
        }
        return rC.a("TARGET_BASE_PRESSURE_UNSAFE_SELF_RECOVERY:" + rF2.Jm() + ":" + rF2.Jn() + " enemy=" + this.ap(rF2.Jr()) + " self=" + this.ap(rF2.Js()), block);
    }

    private boolean a(qQ qQ2, Player player, Block block, rF rF2) {
        if (qQ2 == null || player == null || rF2 == null || !sc.aj(block)) {
            return false;
        }
        if (!this.n(player, block)) {
            return false;
        }
        if (!this.a(player, block, rF2)) {
            return false;
        }
        return this.a(rF2);
    }

    private boolean a(Player player, Player player2, Block block, rF rF2) {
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
        double d2 = this.cQr.h(player.getLocation(), location);
        double d3 = Math.abs(player.getLocation().getY() - location.getY());
        boolean bl5 = bl3 = d2 < 1.15 && d3 < 2.1;
        if (this.j(player, block) && rF2.Js() > 0.35) {
            return true;
        }
        if (bl4 && rF2.Jx()) {
            return false;
        }
        if (bl3 && rF2.Js() > 0.65) {
            return true;
        }
        boolean bl6 = bl2 = this.cQr.aa(player, player2) && this.cQr.f(player, player2, block);
        if (bl2 && rF2.Jh()) {
            return false;
        }
        if (rF2.Jr() < 0.75 && rF2.Js() > 0.35) {
            return true;
        }
        return rF2.Jr() < player2.getHealth() && rF2.Js() > Math.max(1.25, rF2.Jr() * 1.35);
    }

    private boolean a(rF rF2) {
        if (rF2 == null || rF2.Jh() || rF2.Jx()) {
            return false;
        }
        if (!this.dU(rF2.Jy())) {
            return false;
        }
        return rF2.Jz() || "LETHAL_BUFFER".equals(rF2.JA());
    }

    private boolean dU(String string) {
        return "EFFECTIVE_HEALTH_BUFFER".equals(string) || "HIGH_SELF_DAMAGE_RATIO".equals(string);
    }

    private double b(rF rF2) {
        return rF2.xn() + rF2.Jt() - rF2.Js();
    }

    private boolean a(Player player, Block block, rF rF2) {
        if (player == null || block == null || rF2 == null) {
            return false;
        }
        double d2 = player.getLocation().getY() - ((double)block.getY() + 1.0);
        double d3 = Math.max(4.0, this.cQq.HZ().am(d2));
        return rF2.Jr() >= d3 || rF2.Jr() >= player.getHealth();
    }

    private boolean c(rF rF2) {
        if (rF2 == null || rF2.Jh()) {
            return false;
        }
        return !rF2.Jx() || !rF2.Jz() && this.dV(rF2.JA());
    }

    private boolean dV(String string) {
        if (string == null) {
            return false;
        }
        return string.equals("EFFECTIVE_HEALTH_BUFFER") || string.equals("LETHAL_BUFFER") || string.equals("LOWER_LEVEL_CLOSE_RANGE") || string.equals("HIGH_SELF_DAMAGE_RATIO");
    }

    private boolean d(Player player, Player player2, qQ qQ2, sR sR2, long l2, Block block) {
        double d2;
        if (block == null || !this.cQr.k(player, Material.END_CRYSTAL)) {
            return false;
        }
        if (this.a(player, player2, sR2, l2, block)) {
            return false;
        }
        if (!this.cQr.a(block, player2, sR2, l2)) {
            return false;
        }
        Location location = block.getLocation().add(0.5, 1.0, 0.5);
        if (player.getEyeLocation().distance(location) > 4.5) {
            return false;
        }
        if (!this.cQr.n(player.getEyeLocation(), location)) {
            return false;
        }
        if (!this.cQr.a(player, player2, block, sR2, l2)) {
            return false;
        }
        rF rF2 = this.a(player, player2, location, block);
        double d3 = d2 = this.b(player, player2, sR2, l2, block) ? 0.05 : 0.5;
        if (rF2.Jr() < d2) {
            return false;
        }
        return rF2.Jh();
    }

    /*
     * Unable to fully structure code
     */
    private boolean e(Player var1_1, Player var2_2, qQ var3_3, sR var4_4, long var5_5, Block var7_6) {
        block5: {
            if (var7_6 == null) {
                return false;
            }
            if (var4_4.dbB == null) break block5;
            var8_7 = Bukkit.getEntity((UUID)var4_4.dbB);
            if (!(var8_7 instanceof EnderCrystal)) ** GOTO lbl-1000
            var9_8 = (EnderCrystal)var8_7;
            if (Bukkit.isOwnedByCurrentRegion((Entity)var8_7) && var9_8.isValid() && !var9_8.isDead()) {
                var10_9 = this.cQr.a(var9_8.getLocation(), 0, -1, 0);
                if (this.b(var7_6, (Block)var10_9) && this.a(var1_1, var2_2, var3_3, var4_4, var9_8, var5_5)) {
                    return true;
                }
            } else lbl-1000:
            // 2 sources

            {
                this.cQr.o(var4_4);
            }
        }
        var8_7 = var7_6.getLocation().add(0.5, 1.0, 0.5);
        for (EnderCrystal var10_9 : this.cQr.c((Location)var8_7, 1.1)) {
            if (!(Math.abs(var10_9.getLocation().getX() - var8_7.getX()) <= 0.7) || !(Math.abs(var10_9.getLocation().getZ() - var8_7.getZ()) <= 0.7) || !this.a(var1_1, var2_2, var3_3, var4_4, var10_9, var5_5)) continue;
            return true;
        }
        return false;
    }

    private boolean a(Player player, Player player2, qQ qQ2, sR sR2, EnderCrystal enderCrystal, long l2) {
        double d2;
        if (enderCrystal == null || !enderCrystal.isValid() || enderCrystal.isDead()) {
            return false;
        }
        if (!player.getWorld().equals((Object)enderCrystal.getWorld()) || !player.getWorld().equals((Object)player2.getWorld())) {
            return false;
        }
        Location location = enderCrystal.getLocation();
        if (player.getEyeLocation().distance(location) > 4.5) {
            return false;
        }
        if (!this.cQr.n(player.getEyeLocation(), location)) {
            return false;
        }
        Block block = this.cQr.a(location, 0, -1, 0);
        if (!this.cQr.a(player, player2, block, sR2, l2)) {
            return false;
        }
        double d3 = this.cQr.c(location, player2);
        double d4 = d2 = this.b(player, player2, sR2, l2, block) ? 0.05 : 0.75;
        if (d3 < d2) {
            return false;
        }
        rF rF2 = this.a(player, player2, location, block);
        if (this.a(player, player2, block, rF2)) {
            return false;
        }
        return rF2.Jh();
    }

    private Block ah(Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        Block block;
        Block block2;
        EnderCrystal enderCrystal;
        sc sc2 = this.k(player, player2, qQ2, sR2, l2);
        if (sc.aj(sc2.KE())) {
            return sc2.KE();
        }
        if (sR2 == null) {
            Block block3 = player2 == null ? null : this.cQq.HZ().w1(player2);
            return sc.aj(block3) ? block3 : null;
        }
        if (this.u(sR2, l2) && sR2.ddw != null && this.af((Block)(enderCrystal = this.cQr.ak(sR2.ddw)))) {
            return enderCrystal;
        }
        enderCrystal = this.u(sR2);
        if (enderCrystal != null) {
            return this.cQr.a(enderCrystal.getLocation(), 0, -1, 0);
        }
        Block block4 = block2 = player2 == null ? null : this.cQq.HZ().w1(player2);
        if (sc.aj(block2)) {
            return block2;
        }
        Block block5 = this.cQq.HZ().Iw().ao(player, player2, qQ2, sR2, l2);
        if (block5 != null) {
            return block5;
        }
        Block block6 = this.cQq.HZ().Iw().am(player, player2, qQ2, sR2, l2);
        if (block6 != null) {
            return block6;
        }
        if (l2 < sR2.dbH && sR2.dbI != null && this.b(player, player2, qQ2, sR2, l2, block = this.cQr.ak(sR2.dbI))) {
            return block;
        }
        return null;
    }

    private boolean u(sR sR2, long l2) {
        if (sR2 == null || sR2.ddw == null) {
            return false;
        }
        if (l2 - sR2.ddx > 800L) {
            return false;
        }
        Material material = this.cQr.ak(sR2.ddw).getType();
        return material == Material.OBSIDIAN || material == Material.BEDROCK;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private EnderCrystal u(sR sR2) {
        if (sR2 == null) return null;
        if (sR2.dbB == null) {
            return null;
        }
        Entity entity = Bukkit.getEntity((UUID)sR2.dbB);
        if (!(entity instanceof EnderCrystal)) return null;
        EnderCrystal enderCrystal = (EnderCrystal)entity;
        if (!Bukkit.isOwnedByCurrentRegion((Entity)entity)) return null;
        if (!enderCrystal.isValid()) return null;
        if (enderCrystal.isDead()) return null;
        EnderCrystal enderCrystal2 = enderCrystal;
        return enderCrystal2;
    }

    private boolean ai(Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        EnderCrystal enderCrystal = this.u(sR2);
        return enderCrystal != null && this.a(player, player2, qQ2, enderCrystal, sR2, l2);
    }

    private boolean f(Player player, Player player2, qQ qQ2, sR sR2, long l2, Block block) {
        Location location;
        if (block == null) {
            return false;
        }
        EnderCrystal enderCrystal = this.u(sR2);
        if (enderCrystal != null && this.b(block, (Block)(location = this.cQr.a(enderCrystal.getLocation(), 0, -1, 0))) && this.a(player, player2, qQ2, sR2, enderCrystal, l2)) {
            return true;
        }
        location = block.getLocation().add(0.5, 1.0, 0.5);
        for (EnderCrystal enderCrystal2 : this.cQr.c(location, 1.1)) {
            if (!(Math.abs(enderCrystal2.getLocation().getX() - location.getX()) <= 0.7) || !(Math.abs(enderCrystal2.getLocation().getZ() - location.getZ()) <= 0.7) || !this.a(player, player2, qQ2, sR2, enderCrystal2, l2)) continue;
            return true;
        }
        return false;
    }

    private boolean aj(Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        if (!this.u(sR2, l2) || sR2.ddw == null) {
            return false;
        }
        Block block = this.cQr.ak(sR2.ddw);
        if (this.cQr.Iq().e(sR2, block, l2)) {
            if (this.cQr.Iq().c(player2, sR2, block, l2)) {
                return true;
            }
            Location location = block.getLocation().add(0.5, 1.0, 0.5);
            rF rF2 = this.a(player, player2, location, block);
            return this.cQr.a(block, player2, sR2, l2) && this.cQr.a(player, player2, block, sR2, l2) && rF2.Jh();
        }
        return this.b(player, player2, qQ2, sR2, l2, block);
    }

    private rA a(Player player, Player player2, Location location, Block block, double d2, double d3) {
        if (player == null || location == null || block == null) {
            return new rA(false, "MISSING_CONTEXT", 0.0);
        }
        double d4 = player.getHealth() + Math.max(0.0, player.getAbsorptionAmount());
        double d5 = Math.max(0.0, d4 - 0.01);
        if (d2 >= d5) {
            return new rA(false, "LETHAL_SELF_DAMAGE", d5);
        }
        if (this.c(player, location, block) && !this.b(player, player2, location, block, d2, d3)) {
            return new rA(false, "CRYSTAL_TOO_CLOSE_TO_BOT_BODY", d5);
        }
        return new rA(true, "SAFE_FOR_BOT", d5);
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
        double d5 = this.cQr.h(location2, location);
        if (d5 < 0.85 || d5 > 1.35) {
            return false;
        }
        if (this.cQr.h(location3, location) > 2.35) {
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
        double d2 = this.cQr.h(location2, location);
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
        double d3 = (double)block.getX() + 0.5;
        double d4 = (double)block.getZ() + 0.5;
        double d5 = d3 - location.getX();
        if (d5 * d5 + (d2 = d4 - location.getZ()) * d2 > 0.81) {
            return false;
        }
        int n3 = block.getY();
        return n3 >= (n2 = (int)Math.floor(location.getY())) - 1 && n3 <= n2 + 1;
    }

    private boolean c(sR sR2, Player player, long l2) {
        return sR2 != null && player != null && sR2.daL != null && sR2.daL.equals(player.getUniqueId()) && l2 <= sR2.daK;
    }

    private boolean i(Player player, Player player2, Block block) {
        if (player == null || player2 == null || block == null) {
            return false;
        }
        if (Math.floor(player2.getLocation().getY()) <= (double)block.getY()) {
            return false;
        }
        return Math.abs(player.getLocation().getY() - ((double)block.getY() + 1.0)) <= 0.75;
    }

    private boolean af(Block block) {
        return block != null && (block.getType() == Material.OBSIDIAN || block.getType() == Material.BEDROCK);
    }

    private String ag(Block block) {
        return block == null ? "null" : block.getX() + "," + block.getY() + "," + block.getZ();
    }

    private String ap(double d2) {
        return String.format(Locale.ROOT, "%.2f", d2);
    }

    private boolean n(Player player, Block block) {
        if (player == null || block == null) {
            return false;
        }
        return Math.floor(player.getLocation().getY()) > (double)block.getY();
    }

    private boolean b(Block block, Block block2) {
        if (block == null || block2 == null) {
            return false;
        }
        return block.getWorld() != null && block.getWorld().equals((Object)block2.getWorld()) && block.getX() == block2.getX() && block.getY() == block2.getY() && block.getZ() == block2.getZ();
    }

    private long a(qQ qQ2, Player player) {
        boolean bl2 = this.y1(player);
        long l2 = this.a(qQ2, bl2);
        long l3 = this.b(qQ2, bl2);
        return Math.max(260L, Math.max(l2, l3) + 140L);
    }
}

