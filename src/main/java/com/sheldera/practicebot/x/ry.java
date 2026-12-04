/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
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
import com.sheldera.practicebot.x.rE;
import com.sheldera.practicebot.x.rF;
import com.sheldera.practicebot.x.rl;
import com.sheldera.practicebot.x.sH;
import com.sheldera.practicebot.x.sR;
import com.sheldera.practicebot.x.ud;
import java.util.UUID;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.entity.EnderCrystal;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.util.Vector;

final class ry {
    private final rE cQp;

    ry(rE rE2) {
        this.cQp = rE2;
    }

    boolean a(ud ud2, Player player, qQ qQ2, sR sR2, long l2) {
        rl rl2 = this.cQp.HZ();
        PracticeBotPlugin practiceBotPlugin = this.cQp.Ia();
        if (rl2.l(sR2)) {
            return false;
        }
        if (rl2.r(sR2, l2)) {
            return false;
        }
        if (rl2.d(player, sR2)) {
            return true;
        }
        EnderCrystal enderCrystal = this.cQp.b(player, qQ2);
        if (enderCrystal == null) {
            return false;
        }
        Location location = enderCrystal.getLocation();
        if (!rl2.a(player, location, qQ2)) {
            return false;
        }
        if (!rl2.o(player.getEyeLocation(), location.clone().add(0.0, 0.5, 0.0))) {
            return false;
        }
        long l3 = this.cQp.f(qQ2, sR2);
        if (l2 - sR2.cZv < l3 || rl2.a(qQ2, sR2, l2, "BREAK", false)) {
            return false;
        }
        double d2 = rl2.c(location, player);
        Block block = rl2.a(location, 0, -1, 0);
        double d3 = rl2.h(player.getLocation(), location);
        double d4 = location.getY() - player.getLocation().getY();
        if (d3 < 1.25 && d4 > -0.75 && d4 < 2.05) {
            return false;
        }
        if (!rl2.b(player, location, block)) {
            return false;
        }
        sH sH2 = rl2.a(player, d2, 0.0);
        if (!sH2.Jh()) {
            return false;
        }
        if (!rl2.a(sR2, enderCrystal, l2)) {
            return false;
        }
        rl2.a(sR2, qQ2, null, l2);
        if (!rl2.a(player, Material.END_CRYSTAL)) {
            sR2.daB = false;
            return false;
        }
        rl2.a(ud2, player, enderCrystal, sR2);
        player.attack((Entity)enderCrystal);
        player.swingMainHand();
        sR2.cZv = l2;
        rl2.d(qQ2, sR2);
        UUID uUID = enderCrystal.getUniqueId();
        practiceBotPlugin.BD().b((Entity)player, () -> {
            UUID uUID2 = sR2.dbB;
            if (uUID2 != null && !uUID.equals(uUID2)) {
                return;
            }
            rl2.v0(player);
            sR2.daB = false;
            sR2.dbC = false;
            rl2.o(sR2);
        }, 1L);
        return true;
    }

    boolean a(ud ud2, Player player, Player player2, EnderCrystal enderCrystal, qQ qQ2, sR sR2, long l2) {
        double d2;
        rl rl2 = this.cQp.HZ();
        PracticeBotPlugin practiceBotPlugin = this.cQp.Ia();
        if (rl2.l(sR2)) {
            return false;
        }
        if (rl2.r(sR2, l2)) {
            return false;
        }
        Location location = player.getLocation();
        Location location2 = enderCrystal.getLocation();
        Vector vector = location2.toVector().subtract(location.toVector());
        vector.setY(0);
        if (vector.lengthSquared() < 0.01) {
            return false;
        }
        vector.normalize();
        Block block = null;
        for (d2 = 0.5; d2 <= 1.5; d2 += 0.5) {
            Block block2;
            Location location3 = location.clone().add(vector.clone().multiply(d2));
            Block block3 = rl2.ak(location3);
            if (!block3.getType().isAir() || !this.cQp.k(player, block3) || (block2 = this.cQp.HZ().a(block3, BlockFace.DOWN)).getType() == Material.OBSIDIAN || !rl2.a(block3, player, player2, qQ2, false)) continue;
            block = block3;
            break;
        }
        if (block != null && rl2.k(player, Material.OBSIDIAN) && rl2.d(sR2, qQ2, l2) && (d2 = player.getEyeLocation().distance(block.getLocation().add(0.5, 0.5, 0.5))) <= 4.5) {
            rl2.a(sR2, qQ2, player2, l2);
            rl2.o(sR2, l2);
            rl2.a(player, Material.OBSIDIAN);
            if (block.getType().isAir() && this.cQp.k(player, block) && rl2.a(block, player, player2, qQ2, false)) {
                rl2.c(ud2, player, block.getLocation().add(0.5, 0.5, 0.5), sR2);
                block.setType(Material.OBSIDIAN);
                rl2.IH();
                player.swingMainHand();
                rl2.m(player, Material.OBSIDIAN);
            }
            practiceBotPlugin.BD().b((Entity)player, () -> {
                rl2.v0(player);
                sR2.daB = false;
            }, 1L);
            return true;
        }
        return false;
    }

    boolean l(ud ud2, Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        boolean bl2;
        boolean bl3;
        rl rl2 = this.cQp.HZ();
        if (this.cQp.HZ().r(sR2, l2)) {
            if (this.cQp.HZ().aa(player, player2) || this.cQp.HZ().d(player, player2, sR2) || this.cQp.HZ().q(sR2, l2)) {
                this.cQp.HZ().q(sR2);
            } else {
                return false;
            }
        }
        if (this.cQp.HZ().l(sR2)) {
            return false;
        }
        if (sR2.dbC) {
            return false;
        }
        if (this.cQp.HZ().d(player, sR2)) {
            return true;
        }
        if (this.cQp.HZ().n(sR2, l2)) {
            return false;
        }
        long l3 = this.cQp.f(qQ2, sR2);
        if (l2 - sR2.cZv < l3) {
            return false;
        }
        boolean bl4 = bl3 = rl2.aa(player, player2) || rl2.d(player, player2, sR2) || sR2.def;
        if (!rl2.b(player, player2, bl3)) {
            return false;
        }
        EnderCrystal enderCrystal = this.cQp.ak(player, player2, qQ2, sR2, l2);
        if (enderCrystal == null) {
            return false;
        }
        boolean bl5 = bl2 = rl2.aa(player, player2) || rl2.d(player, player2, sR2) || sR2.def || rl2.c(enderCrystal.getLocation(), player) >= 5.0;
        if (rl2.a(qQ2, sR2, l2, "BREAK", bl2)) {
            return false;
        }
        return this.a(ud2, player, enderCrystal, player2, qQ2, sR2, l2, bl3 || bl2);
    }

    boolean m(ud ud2, Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        rl rl2 = this.cQp.HZ();
        if (rl2.r(sR2, l2)) {
            return false;
        }
        if (!rl2.u(player, player2)) {
            return false;
        }
        if (rl2.n(sR2, l2)) {
            return false;
        }
        if (this.l(ud2, player, player2, qQ2, sR2, l2)) {
            return true;
        }
        if (!this.cQp.a(player, player2, sR2, qQ2, l2) && rl2.j(ud2, player, player2, qQ2, sR2, l2)) {
            return true;
        }
        if (rl2.k(qQ2) && rl2.a(ud2, player, player2, qQ2, sR2, l2)) {
            return true;
        }
        return this.v(ud2, player, player2, qQ2, sR2, l2);
    }

    boolean v(ud ud2, Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        rl rl2 = this.cQp.HZ();
        if (!qQ2.HB()) {
            return false;
        }
        if (l2 - sR2.dbL < 300L) {
            return false;
        }
        Block block = rl2.v(player, player2);
        if (block == null) {
            return false;
        }
        Location location = block.getLocation().add(0.5, 0.5, 0.5);
        if (!rl2.a(player, location, qQ2)) {
            return false;
        }
        if (player.getEyeLocation().distance(location) > 5.25) {
            return false;
        }
        if (!rl2.a(player.getEyeLocation(), block, 5.25)) {
            return false;
        }
        rl2.an(ud2);
        rl2.c(player, location);
        if (!rl2.a(player, Material.NETHERITE_PICKAXE, Material.DIAMOND_PICKAXE, Material.IRON_PICKAXE)) {
            return false;
        }
        if (player.breakBlock(block)) {
            player.swingMainHand();
            sR2.dbL = l2;
            sR2.cZv = l2;
            sR2.dai = 0L;
            rl2.x1(player);
            return true;
        }
        rl2.x1(player);
        return false;
    }

    boolean a(ud ud2, Player player, EnderCrystal enderCrystal, Player player2, qQ qQ2, sR sR2, long l2) {
        return this.a(ud2, player, enderCrystal, player2, qQ2, sR2, l2, false);
    }

    private boolean a(ud ud2, Player player, EnderCrystal enderCrystal, Player player2, qQ qQ2, sR sR2, long l2, boolean bl2) {
        rl rl2 = this.cQp.HZ();
        PracticeBotPlugin practiceBotPlugin = this.cQp.Ia();
        if (rl2.r(sR2, l2)) {
            if (rl2.aa(player, player2) || rl2.d(player, player2, sR2) || rl2.q(sR2, l2)) {
                rl2.q(sR2);
            } else {
                return false;
            }
        }
        if (!enderCrystal.isValid() || enderCrystal.isDead()) {
            rl2.o(sR2);
            return false;
        }
        if (!player2.isValid() || player2.isDead()) {
            rl2.o(sR2);
            return false;
        }
        Location location = enderCrystal.getLocation();
        Block block = rl2.a(location, 0, -1, 0);
        double d2 = (double)block.getY() + 1.0;
        double d3 = player2.getLocation().getY();
        if (!rl2.a(player, location, qQ2) && !rl2.aa(player, player2)) {
            rl2.o(sR2);
            return false;
        }
        if (!rl2.e(d2, d3)) {
            rl2.o(sR2);
            return false;
        }
        long l3 = this.cQp.f(qQ2, sR2);
        if (l2 - sR2.cZv < l3) {
            return false;
        }
        if (!rl2.a(player, player2, qQ2, enderCrystal, sR2, l2)) {
            rF rF2 = rl2.h(player, player2, block);
            rl2.o(sR2);
            return false;
        }
        if (!rl2.a(player, player2, enderCrystal, bl2)) {
            return false;
        }
        if (!rl2.a(sR2, enderCrystal, l2)) {
            return false;
        }
        rl2.a(sR2, qQ2, player2, l2);
        if (!rl2.a(player, Material.END_CRYSTAL)) {
            sR2.daB = false;
            return false;
        }
        rl2.a(ud2, player, enderCrystal, sR2);
        rl2.b(enderCrystal);
        player.attack((Entity)enderCrystal);
        player.swingMainHand();
        sR2.cZv = l2;
        rl2.d(qQ2, sR2);
        UUID uUID = enderCrystal.getUniqueId();
        practiceBotPlugin.BD().b((Entity)player, () -> {
            UUID uUID2 = sR2.dbB;
            if (uUID2 != null && !uUID.equals(uUID2)) {
                return;
            }
            rl2.v0(player);
            sR2.daB = false;
            sR2.dbC = false;
            rl2.o(sR2);
            rl2.a(ud2, player, player2, sR2, System.currentTimeMillis());
        }, 1L);
        return true;
    }

    boolean o(ud ud2, Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        boolean bl2;
        rl rl2 = this.cQp.HZ();
        if (!rl2.F(player2)) {
            return false;
        }
        this.cQp.f(player, player2, qQ2, sR2, l2);
        if (sR2.daJ || sR2.dbC) {
            return false;
        }
        double d2 = player.getLocation().distance(player2.getLocation());
        if (d2 > 3.35) {
            return false;
        }
        if (!rl2.o(player.getEyeLocation(), player2.getEyeLocation())) {
            return false;
        }
        rl2.r(sR2);
        rl2.p(sR2);
        boolean bl3 = bl2 = this.cQp.Ib().nextInt(100) < 55;
        if (bl2) {
            if (rl2.b(ud2, player, player2, sR2, l2, qQ2)) {
                return true;
            }
            return rl2.c(ud2, player, player2, sR2, l2, qQ2);
        }
        if (rl2.c(ud2, player, player2, sR2, l2, qQ2)) {
            return true;
        }
        return rl2.b(ud2, player, player2, sR2, l2, qQ2);
    }
}

