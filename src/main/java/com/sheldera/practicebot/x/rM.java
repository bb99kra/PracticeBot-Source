/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.Location
 *  org.bukkit.Material
 *  org.bukkit.block.Block
 *  org.bukkit.entity.EnderCrystal
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.Player
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.qQ;
import com.sheldera.practicebot.x.rl;
import com.sheldera.practicebot.x.sR;
import java.util.UUID;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.entity.EnderCrystal;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;

public final class rM {
    private static final double cRY = -1.15;
    private static final double cRZ = 0.75;
    private static final double cSa = 13.0;
    private static final long cSb = 420L;
    private static final long cSc = 980L;
    private static final double cSd = 0.45;
    private static final double cSe = 0.34;
    private static final double cSf = 1.08;
    private static final long cSg = 200L;
    private static final long cSh = 150L;
    private static final long cSi = 800L;
    private final rl cSj;

    public rM(rl rl2) {
        this.cSj = rl2;
    }

    public boolean e(double d2, double d3) {
        double d4 = d3 - d2;
        double d5 = d3 - (d2 - 1.0);
        return d4 >= -1.15 && d5 >= 0.75 && d5 <= 13.0 && d4 <= 13.0;
    }

    public double k(Player player, Player player2, Block block) {
        return player2 == null ? 0.0 : player2.getLocation().getY();
    }

    public boolean f(Player player, Player player2, Block block) {
        if (block == null) {
            return false;
        }
        double d2 = this.k(player, player2, block);
        double d3 = (double)block.getY() + 1.0;
        if (this.e(d3, d2)) {
            return true;
        }
        if (player != null && player2 != null && this.cSj.aa(player, player2)) {
            double d4 = d2 - d3;
            double d5 = d2 - (double)block.getY();
            double d6 = (double)block.getY() - Math.floor(player.getLocation().getY());
            return d4 >= -1.15 && d5 >= 0.75 && d6 >= -2.0 && d6 <= 4.0;
        }
        return false;
    }

    public double g(Player player, Player player2, Block block) {
        if (block == null) {
            return 999.0;
        }
        return this.k(player, player2, block) - ((double)block.getY() + 1.0);
    }

    public boolean e(sR sR2, Block block, long l2) {
        if (sR2 == null || block == null || sR2.dcb == null) {
            return false;
        }
        if (l2 > sR2.dcc) {
            this.x(sR2);
            return false;
        }
        Location location = sR2.dcb;
        return location.getWorld() != null && location.getWorld().equals((Object)block.getWorld()) && location.getBlockX() == block.getX() && location.getBlockY() == block.getY() && location.getBlockZ() == block.getZ();
    }

    public void x(sR sR2) {
        if (sR2 == null) {
            return;
        }
        sR2.dcb = null;
        sR2.dcc = 0L;
    }

    public void y(sR sR2) {
        if (sR2 == null) {
            return;
        }
        sR2.dbU = null;
        sR2.dbV = 0L;
        sR2.dbW = 0L;
        sR2.dbX = Double.NaN;
        sR2.dbY = null;
        sR2.dbZ = null;
        sR2.dca = null;
        this.x(sR2);
    }

    public double q(Player player, sR sR2) {
        if (player == null || sR2 == null || Double.isNaN(sR2.dbX)) {
            return 0.0;
        }
        return Math.max(0.0, player.getLocation().getY() - sR2.dbX);
    }

    public boolean h(Player player, sR sR2) {
        return player != null && sR2 != null && sR2.dbU != null && sR2.dbU.equals(player.getUniqueId());
    }

    public boolean j(Player player, sR sR2, long l2) {
        if (!this.h(player, sR2)) {
            return false;
        }
        if (sR2.dbW <= 0L || l2 < sR2.dbW) {
            return false;
        }
        if (l2 > sR2.dbV) {
            return false;
        }
        if (l2 - sR2.dbW > 420L) {
            return false;
        }
        return this.q(player, sR2) <= 0.45 || l2 - sR2.dbW <= 85L;
    }

    public boolean b(Player player, sR sR2, Block block, long l2) {
        if (!this.e(sR2, block, l2)) {
            return false;
        }
        if (!this.h(player, sR2)) {
            return false;
        }
        if (sR2.dbW <= 0L || l2 < sR2.dbW) {
            return false;
        }
        if (l2 - sR2.dbW > 980L) {
            return false;
        }
        double d2 = this.q(player, sR2);
        if (d2 >= 0.34 && d2 <= 1.08) {
            return true;
        }
        if (l2 - sR2.dbW <= 160L) {
            for (int i2 = 1; i2 <= 3; ++i2) {
                double d3;
                Location location = this.cSj.Io().a(player, sR2, i2);
                if (location == null || !((d3 = Math.max(0.0, location.getY() - sR2.dbX)) >= 0.34) || !(d3 <= 1.08)) continue;
                return true;
            }
        }
        return false;
    }

    public boolean c(Player player, sR sR2, Block block, long l2) {
        if (!this.e(sR2, block, l2)) {
            return false;
        }
        if (!this.h(player, sR2)) {
            return false;
        }
        if (sR2.dbW <= 0L || l2 < sR2.dbW) {
            return false;
        }
        if (l2 - sR2.dbW > 980L) {
            return false;
        }
        if (this.b(player, sR2, block, l2)) {
            return false;
        }
        return this.q(player, sR2) < 0.34;
    }

    public double b(Player player, Player player2, Block block, sR sR2, long l2) {
        double d2;
        double d3 = d2 = player2 == null ? 0.0 : player2.getLocation().getY();
        if (this.b(player2, sR2, block, l2)) {
            return Math.max(d2, (double)block.getY() + 1.0);
        }
        return d2;
    }

    public boolean a(Player player, Player player2, Block block, sR sR2, long l2) {
        if (block == null) {
            return false;
        }
        double d2 = this.b(player, player2, block, sR2, l2);
        double d3 = (double)block.getY() + 1.0;
        if (this.e(d3, d2)) {
            return true;
        }
        if (player != null && player2 != null && this.cSj.aa(player, player2)) {
            double d4 = d2 - d3;
            double d5 = d2 - (double)block.getY();
            double d6 = (double)block.getY() - Math.floor(player.getLocation().getY());
            return d4 >= -1.15 && d5 >= 0.75 && d6 >= -2.0 && d6 <= 4.0;
        }
        return false;
    }

    public boolean d(sR sR2, qQ qQ2, long l2) {
        if (!this.cSj.Ik().i(qQ2)) {
            return false;
        }
        if (sR2.daH) {
            return false;
        }
        return l2 >= sR2.dbG;
    }

    public void o(sR sR2, long l2) {
        sR2.daH = true;
        sR2.cZy = l2;
        sR2.dbG = l2 + 200L;
    }

    public boolean l(sR sR2) {
        return sR2 != null && (sR2.dbS || sR2.dbT);
    }

    public void p(sR sR2, long l2) {
        sR2.dbC = true;
        sR2.dbD = l2;
    }

    public void m(sR sR2) {
        sR2.dbC = false;
        sR2.dbD = 0L;
    }

    public void a(sR sR2, Player player, long l2) {
        if (sR2 == null || player == null) {
            return;
        }
        sR2.daL = player.getUniqueId();
        sR2.daK = Math.max(sR2.daK, l2);
    }

    public boolean b(sR sR2, Player player, long l2) {
        if (sR2 == null || player == null) {
            return false;
        }
        if (sR2.daL == null || !sR2.daL.equals(player.getUniqueId())) {
            this.r(sR2);
            return false;
        }
        if (l2 > sR2.daK) {
            this.r(sR2);
            return false;
        }
        return true;
    }

    public void r(sR sR2) {
        if (sR2 == null) {
            return;
        }
        sR2.daK = 0L;
        sR2.daL = null;
    }

    public boolean c(sR sR2, Block block, long l2) {
        if (!this.d(sR2, block, l2)) {
            return false;
        }
        sR2.ddw = block.getLocation().clone();
        sR2.ddx = l2;
        return true;
    }

    public boolean d(sR sR2, Block block, long l2) {
        boolean bl2;
        Entity entity;
        if (sR2 == null || block == null || block.getWorld() == null) {
            return false;
        }
        Location location = block.getLocation();
        if (this.r(sR2.ddw, location)) {
            return true;
        }
        Entity entity2 = entity = sR2.dbB == null ? null : Bukkit.getEntity((UUID)sR2.dbB);
        if (entity instanceof EnderCrystal) {
            EnderCrystal enderCrystal = (EnderCrystal)entity;
            if (Bukkit.isOwnedByCurrentRegion((Entity)entity) && enderCrystal.isValid() && !enderCrystal.isDead()) {
                Block block2 = this.cSj.a(enderCrystal.getLocation(), 0, -1, 0);
                return this.r(block2.getLocation(), location);
            }
        }
        if (sR2.ddw == null) {
            return true;
        }
        boolean bl3 = bl2 = sR2.daB || sR2.daJ || sR2.dbC || l2 - sR2.ddx <= 800L;
        if (bl2) {
            return false;
        }
        this.n(sR2);
        return true;
    }

    public boolean a(sR sR2, EnderCrystal enderCrystal, long l2) {
        Block block;
        if (sR2 == null || enderCrystal == null || !enderCrystal.isValid() || enderCrystal.isDead()) {
            return false;
        }
        if (sR2.dbB != null && !sR2.dbB.equals(enderCrystal.getUniqueId()) && (block = Bukkit.getEntity((UUID)sR2.dbB)) instanceof EnderCrystal) {
            EnderCrystal enderCrystal2 = (EnderCrystal)block;
            if (!Bukkit.isOwnedByCurrentRegion((Entity)block) || enderCrystal2.isValid() && !enderCrystal2.isDead()) {
                return false;
            }
        }
        if (!this.c(sR2, block = this.cSj.a(enderCrystal.getLocation(), 0, -1, 0), l2)) {
            return false;
        }
        sR2.dbB = enderCrystal.getUniqueId();
        sR2.dbE = l2;
        sR2.dbF = 0L;
        return true;
    }

    public void n(sR sR2) {
        if (sR2 == null) {
            return;
        }
        Location location = sR2.ddw;
        sR2.ddw = null;
        sR2.ddx = 0L;
        if (location != null && sR2.dbB == null && !sR2.dbC && !sR2.daJ && this.r(sR2.dbf, location)) {
            sR2.dbf = null;
            sR2.dbg = 0L;
            sR2.deh = 0L;
            sR2.daB = false;
        }
    }

    public boolean q(sR sR2, long l2) {
        if (sR2.ddw == null) {
            return false;
        }
        if (l2 - sR2.ddx > 800L) {
            this.n(sR2);
            return false;
        }
        Block block = this.cSj.ak(sR2.ddw);
        if (block.getType() != Material.OBSIDIAN) {
            this.n(sR2);
            return false;
        }
        return true;
    }

    public void d(Player player, sR sR2, long l2) {
        EnderCrystal enderCrystal;
        block12: {
            block11: {
                if (sR2.dbB == null) {
                    return;
                }
                Entity entity = Bukkit.getEntity((UUID)sR2.dbB);
                if (!(entity instanceof EnderCrystal)) break block11;
                enderCrystal = (EnderCrystal)entity;
                if (Bukkit.isOwnedByCurrentRegion((Entity)entity) && !entity.isDead()) break block12;
            }
            this.o(sR2);
            return;
        }
        double d2 = player.getEyeLocation().distance(enderCrystal.getLocation());
        if (d2 > 5.5) {
            this.o(sR2);
            return;
        }
        if (!this.cSj.Im().n(player.getEyeLocation(), enderCrystal.getLocation())) {
            if (sR2.dbF == 0L) {
                sR2.dbF = l2;
            } else if (l2 - sR2.dbF > 150L) {
                this.o(sR2);
            }
        } else {
            sR2.dbF = 0L;
        }
    }

    public void o(sR sR2) {
        if (sR2 == null) {
            return;
        }
        sR2.dbB = null;
        sR2.dbE = 0L;
        sR2.dbF = 0L;
        sR2.dbC = false;
        sR2.dbf = null;
        sR2.dbg = 0L;
        sR2.dbh = null;
        sR2.dbi = 0L;
        sR2.dbj = -1L;
        sR2.daB = false;
        sR2.daJ = false;
    }

    private boolean r(Location location, Location location2) {
        return location != null && location2 != null && location.getWorld() != null && location2.getWorld() != null && location.getWorld().equals((Object)location2.getWorld()) && location.getBlockX() == location2.getBlockX() && (location.getBlockY() == location2.getBlockY() || location.getBlockY() == location2.getBlockY() + 1) && location.getBlockZ() == location2.getBlockZ();
    }
}

