/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.Material
 *  org.bukkit.attribute.Attribute
 *  org.bukkit.block.Block
 *  org.bukkit.entity.Player
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.qQ;
import com.sheldera.practicebot.x.rd;
import com.sheldera.practicebot.x.rl;
import com.sheldera.practicebot.x.sR;
import com.sheldera.practicebot.x.sb;
import com.sheldera.practicebot.x.ud;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.attribute.Attribute;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;

final class rc {
    private static final int[] cMV = new int[]{0, 1, -1, 2, 3};
    private final rd cMW;

    rc(rd rd2) {
        this.cMW = rd2;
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

    private boolean a(sR sR2, Block block, long l2) {
        if (sR2 == null || block == null || sR2.dbQ == null) {
            return false;
        }
        if (l2 > sR2.dbR || sR2.dbQ.getWorld() == null || block.getWorld() == null || !sR2.dbQ.getWorld().equals((Object)block.getWorld())) {
            return false;
        }
        return sR2.dbQ.getBlockX() == block.getX() && sR2.dbQ.getBlockY() == block.getY() && sR2.dbQ.getBlockZ() == block.getZ();
    }

    private boolean a(Player player, Player player2, sR sR2, Block block, long l2) {
        return (this.b(sR2, block, l2) || this.a(sR2, block, l2)) && this.cMW.c(player, player2, block);
    }

    boolean a(ud ud2, Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        long l3;
        boolean bl2;
        boolean bl3;
        rl rl2 = this.cMW.HZ();
        if (!rl2.k(qQ2)) {
            return false;
        }
        if (sR2.dbS || sR2.dbT) {
            return false;
        }
        if (!this.cMW.i(player.getWorld())) {
            return false;
        }
        boolean bl4 = this.e(player, player2, sR2, l2);
        boolean bl5 = bl3 = sR2 != null && (sR2.dcf >= 3 || l2 <= sR2.dci || bl4);
        if (!bl3) {
            if (rl2.r(sR2, l2)) {
                return false;
            }
            if (rl2.s(player, player2, qQ2, sR2, l2)) {
                return false;
            }
            if (rl2.n(sR2, l2)) {
                return false;
            }
        } else {
            rl2.q(sR2);
            rl2.o(sR2);
            rl2.n(sR2);
            sR2.daB = false;
            sR2.dbC = false;
        }
        rl2.E(player);
        boolean bl6 = bl2 = rl2.l(player, Material.RESPAWN_ANCHOR) >= 1 && rl2.l(player, Material.GLOWSTONE) >= 1;
        if (!bl2 && !this.f(player, player2, sR2, l2)) {
            return false;
        }
        long l4 = l3 = bl4 ? 35L : Math.max(110L, rl2.a(qQ2, rl2.y1(player2)));
        if (l2 - sR2.dbK < l3) {
            return false;
        }
        if (!bl3 && !rl2.b(player, "anchor-plan", false)) {
            return false;
        }
        sb sb2 = this.cMW.b(player, player2, qQ2, sR2, l2);
        if (sb2 == null) {
            return false;
        }
        double d2 = this.cMW.a(player, player2, qQ2, sR2, l2);
        if (!bl3 && !this.cMW.a(sb2, d2, player, player2, qQ2, sR2, l2)) {
            return false;
        }
        return this.cMW.a(ud2, player, player2, qQ2, sR2, sb2, l2);
    }

    boolean b(ud ud2, Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        boolean bl2;
        rl rl2 = this.cMW.HZ();
        if (!rl2.k(qQ2)) {
            return false;
        }
        if (sR2 == null || sR2.dbS || sR2.dbT) {
            return false;
        }
        if (!this.cMW.i(player.getWorld())) {
            return false;
        }
        boolean bl3 = this.e(player, player2, sR2, l2);
        boolean bl4 = bl2 = bl3 || l2 <= sR2.dci;
        if (!bl2 && l2 - sR2.dbK < 35L) {
            return false;
        }
        if (!bl2 && !rl2.b(player, "charged-anchor", false)) {
            return false;
        }
        sb sb2 = this.c(player, player2, qQ2, sR2, l2);
        if (sb2 == null) {
            return false;
        }
        rl2.q(sR2);
        rl2.o(sR2);
        rl2.n(sR2);
        sR2.daB = false;
        sR2.dbC = false;
        return this.cMW.a(ud2, player, player2, qQ2, sR2, sb2, l2);
    }

    sb b(Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        boolean bl2;
        rl rl2 = this.cMW.HZ();
        boolean bl3 = bl2 = sR2 != null && (sR2.dcf >= 3 || l2 <= sR2.dci);
        if (!bl2 && !this.h(player, player2, sR2, l2)) {
            return null;
        }
        Location location = player2.getLocation();
        int n2 = location.getBlockX();
        int n3 = (int)Math.floor(location.getY());
        int n4 = location.getBlockZ();
        boolean bl4 = this.cMW.q1(player2) || this.cMW.r0(player2);
        boolean bl5 = this.cMW.t(player, player2);
        boolean bl6 = rl2.g(player, sR2) || player.getHealth() <= player.getAttribute(Attribute.MAX_HEALTH).getValue() * 0.38;
        boolean bl7 = l2 < sR2.dbM;
        sb sb2 = null;
        double d2 = -999.0;
        sb sb3 = this.a(player, player2, qQ2, sR2, l2, bl4, bl5, bl6, bl7);
        if (sb3 != null && (bl2 || sb3.Dk() > -25.0)) {
            return sb3;
        }
        boolean bl8 = bl2 || bl4 || bl5 || bl6 || bl7 || rl2.h(player.getLocation(), location) <= 3.2;
        int n5 = this.d(bl8, bl2);
        int n6 = 0;
        for (int i2 = 0; i2 <= 3; ++i2) {
            for (int i3 = -i2; i3 <= i2; ++i3) {
                for (int i4 = -i2; i4 <= i2; ++i4) {
                    if (Math.max(Math.abs(i3), Math.abs(i4)) != i2) continue;
                    for (int n7 : cMV) {
                        double d3;
                        boolean bl9;
                        Block block = rl2.c(player2.getWorld(), n2 + i3, n3 + n7, n4 + i4);
                        Location location2 = block.getLocation().add(0.5, 0.5, 0.5);
                        double d4 = player.getEyeLocation().distance(location2);
                        if (d4 > 4.15 || d4 < 0.95 || !rl2.a(player, location2, qQ2) || ++n6 > n5) continue;
                        boolean bl10 = block.getType() == Material.RESPAWN_ANCHOR;
                        int n8 = 0;
                        if (bl10) {
                            if (!this.a(player, player2, sR2, block, l2)) continue;
                            n8 = this.cMW.a(player2, block, 1, 1);
                        } else if (!this.cMW.a(player, player2, block, false) || this.cMW.a(player2, block, 3, 2) >= 1) continue;
                        double d5 = this.cMW.b(location2, player2);
                        double d6 = this.cMW.b(location2, player);
                        Block block2 = this.cMW.e(player, player2, block);
                        boolean bl11 = this.cMW.a(d6, player.getHealth(), d5, bl6);
                        double d7 = d6 * 0.48;
                        boolean bl12 = block2 != null && this.cMW.a(d7, player.getHealth(), d5, bl6);
                        boolean bl13 = this.cMW.a(player, player2, qQ2, sR2, l2, block, d5);
                        boolean bl14 = bl9 = !bl2 && this.cMW.a(d6, d7, d5, bl11, bl12, bl6, bl13);
                        if (!bl2 && !bl11 && !bl12 || bl9 && block2 == null || bl9 && !rl2.a(player, block2.getLocation().add(0.5, 0.5, 0.5), qQ2)) continue;
                        double d8 = d3 = bl13 || bl4 || rl2.h(player.getLocation(), location) <= 3.1 ? 1.25 : 1.9;
                        if (!bl2 && d5 < d3) continue;
                        double d9 = bl9 ? d7 : d6;
                        double d10 = rl2.h(location2, location);
                        double d11 = d5 * qQ2.Hv() * 2.4 - d9 * qQ2.Hw() * 2.1 - d10 * 0.45;
                        if (bl4) {
                            d11 += 6.5;
                        }
                        if (bl5) {
                            d11 += 5.5;
                        }
                        if (rl2.h(player.getLocation(), location) <= 3.1) {
                            d11 += 3.0;
                        }
                        if (bl7) {
                            d11 += 2.75;
                        }
                        if (bl6 && bl9 && d9 <= 3.5) {
                            d11 += 3.0;
                        }
                        if (bl6 && !bl9 && d9 <= 4.5) {
                            d11 += 1.25;
                        }
                        if (bl13) {
                            d11 += 6.0;
                        }
                        if (!bl9) {
                            d11 += 1.0;
                        }
                        if (bl10) {
                            d11 += this.cMW.z(block) ? 24.0 : 14.0;
                        }
                        if (bl10 && n8 >= 2) {
                            d11 += 4.0;
                        }
                        if (block.getY() >= n3 && block.getY() <= n3 + 1) {
                            d11 += 1.25;
                        }
                        if (d5 >= player2.getHealth()) {
                            d11 += 180.0;
                        }
                        if (!(d11 > d2)) continue;
                        d2 = d11;
                        sb2 = new sb(block2, block, location2, d5, d9, d11, bl6, bl7, bl4, bl9, bl13);
                    }
                }
            }
        }
        if (sb2 == null) {
            return null;
        }
        double d12 = sb2.Ks() ? 0.75 : (bl5 || sb2.Kq() || sb2.Ko() || sb2.Kp() ? 1.0 : 2.0);
        return bl2 || sb2.Dk() > d12 ? sb2 : null;
    }

    private boolean e(Player player, Player player2, sR sR2, long l2) {
        if (player == null || player2 == null || sR2 == null || sR2.dbO == null) {
            return false;
        }
        if (l2 > sR2.dbP || sR2.dbO.getWorld() == null || !player.getWorld().equals((Object)sR2.dbO.getWorld())) {
            return false;
        }
        Block block = this.cMW.HZ().ak(sR2.dbO);
        return block.getType() == Material.RESPAWN_ANCHOR && this.a(player, player2, sR2, block, l2);
    }

    private boolean f(Player player, Player player2, sR sR2, long l2) {
        if (player == null || player2 == null || player2.getWorld() == null || !player.getWorld().equals((Object)player2.getWorld())) {
            return false;
        }
        for (Block block : this.cMW.s1(player2)) {
            if (block.getType() != Material.RESPAWN_ANCHOR || !this.a(player, player2, sR2, block, l2)) continue;
            return true;
        }
        return false;
    }

    private boolean g(Player player, Player player2, sR sR2, long l2) {
        if (player == null || player2 == null || player2.getWorld() == null || !player.getWorld().equals((Object)player2.getWorld())) {
            return false;
        }
        for (Block block : this.cMW.s1(player2)) {
            if (block.getType() != Material.RESPAWN_ANCHOR || !this.cMW.z(block) || !this.a(player, player2, sR2, block, l2)) continue;
            return true;
        }
        return false;
    }

    private sb c(Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        boolean bl2 = this.cMW.q1(player2) || this.cMW.r0(player2);
        boolean bl3 = this.cMW.t(player, player2);
        boolean bl4 = this.cMW.HZ().g(player, sR2) || player.getHealth() <= player.getAttribute(Attribute.MAX_HEALTH).getValue() * 0.38;
        return this.a(player, player2, qQ2, sR2, l2, bl2, bl3, bl4, true);
    }

    private sb a(Player player, Player player2, qQ qQ2, sR sR2, long l2, boolean bl2, boolean bl3, boolean bl4, boolean bl5) {
        boolean bl6 = sR2 != null && (sR2.dcf >= 3 || l2 <= sR2.dci);
        Location location = player2.getLocation();
        sb sb2 = null;
        double d2 = -999.0;
        for (Block block : this.cMW.s1(player2)) {
            double d3;
            boolean bl7;
            boolean bl8;
            if (block.getType() != Material.RESPAWN_ANCHOR || !this.a(player, player2, sR2, block, l2)) continue;
            Location location2 = block.getLocation().add(0.5, 0.5, 0.5);
            boolean bl9 = this.b(sR2, block, l2);
            double d4 = this.cMW.b(location2, player2);
            double d5 = this.cMW.b(location2, player);
            boolean bl10 = this.cMW.z(block);
            boolean bl11 = this.cMW.a(d5, player.getHealth(), d4, bl4);
            Block block2 = bl10 ? null : this.cMW.e(player, player2, block);
            double d6 = d5 * 0.48;
            boolean bl12 = bl8 = !bl10 && block2 != null && this.cMW.a(d6, player.getHealth(), d4, bl4);
            if (!bl6 && !bl11 && !bl8) continue;
            boolean bl13 = this.cMW.a(player, player2, qQ2, sR2, l2, block, d4);
            boolean bl14 = bl7 = !bl6 && !bl10 && this.cMW.a(d5, d6, d4, bl11, bl8, bl4, bl13);
            if (bl7 && block2 == null) continue;
            double d7 = d3 = bl13 || bl2 || this.cMW.HZ().h(player.getLocation(), location) <= 3.1 ? 0.9375 : 1.25;
            if (!bl6 && !bl9 && d4 < d3 && !bl10) continue;
            double d8 = bl7 ? d6 : d5;
            double d9 = this.cMW.HZ().h(location2, location);
            double d10 = d4 * qQ2.Hv() * 2.4 - d8 * qQ2.Hw() * 2.1 - d9 * 0.45 + (bl10 ? 96.0 : 20.0) + (bl9 ? 140.0 : 0.0);
            if (bl2) {
                d10 += 6.5;
            }
            if (bl3) {
                d10 += 5.5;
            }
            if (bl5) {
                d10 += 4.0;
            }
            if (bl4 && d8 <= 4.5) {
                d10 += 2.5;
            }
            if (bl13) {
                d10 += 6.0;
            }
            if (d4 >= player2.getHealth()) {
                d10 += 180.0;
            }
            if (!(d10 > d2)) continue;
            d2 = d10;
            sb2 = new sb(block2, block, location2, d4, d8, d10, bl4, bl5, bl2, bl7, bl13);
        }
        return sb2;
    }

    private int d(boolean bl2, boolean bl3) {
        int n2 = this.cMW.HZ().Cu();
        if (bl3) {
            if (n2 >= 150) {
                return 96;
            }
            if (n2 >= 100) {
                return 128;
            }
            if (n2 >= 35) {
                return 180;
            }
            return 245;
        }
        if (n2 < 10) {
            return 245;
        }
        if (bl2) {
            if (n2 >= 150) {
                return 42;
            }
            if (n2 >= 100) {
                return 54;
            }
            if (n2 >= 35) {
                return 80;
            }
            if (n2 >= 20) {
                return 120;
            }
            return 245;
        }
        if (n2 >= 150) {
            return 18;
        }
        if (n2 >= 100) {
            return 24;
        }
        if (n2 >= 35) {
            return 36;
        }
        if (n2 >= 20) {
            return 56;
        }
        return 112;
    }

    boolean h(Player player, Player player2, sR sR2, long l2) {
        rl rl2 = this.cMW.HZ();
        double d2 = rl2.h(player.getLocation(), player2.getLocation());
        return d2 <= 4.6 || this.cMW.q1(player2) || this.cMW.r0(player2) || this.cMW.t(player, player2) || rl2.g(player, sR2) || l2 < sR2.dbM || player2.getHealth() <= 10.0;
    }
}

