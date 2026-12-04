/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.Location
 *  org.bukkit.Material
 *  org.bukkit.World
 *  org.bukkit.block.Block
 *  org.bukkit.entity.EnderCrystal
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.Player
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.qQ;
import com.sheldera.practicebot.x.qT;
import com.sheldera.practicebot.x.rE;
import com.sheldera.practicebot.x.rl;
import com.sheldera.practicebot.x.sR;
import com.sheldera.practicebot.x.sc;
import com.sheldera.practicebot.x.sd;
import java.util.HashSet;
import java.util.UUID;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.entity.EnderCrystal;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;

final class rD {
    private final rE cQA;
    private final rl cQB;

    rD(rE rE2) {
        this.cQA = rE2;
        this.cQB = rE2.HZ();
    }

    int c(Location location, int n2, int n3) {
        if (location == null || location.getWorld() == null) {
            return 0;
        }
        int n4 = 0;
        int n5 = location.getBlockX();
        int n6 = location.getBlockZ();
        World world = location.getWorld();
        for (int i2 = -n2; i2 <= n2; ++i2) {
            for (int i3 = -n2; i3 <= n2; ++i3) {
                Block block;
                Block block2 = this.cQB.c(world, n5 + i2, n3, n6 + i3);
                if (block2.getType() == Material.OBSIDIAN) {
                    ++n4;
                }
                if ((block = this.cQB.c(world, n5 + i2, n3 - 1, n6 + i3)).getType() != Material.OBSIDIAN) continue;
                ++n4;
            }
        }
        return n4;
    }

    int b(Location location, int n2, int n3, int n4) {
        if (location == null || location.getWorld() == null) {
            return 0;
        }
        int n5 = 0;
        int n6 = location.getBlockX();
        int n7 = location.getBlockZ();
        World world = location.getWorld();
        for (int i2 = n3; i2 <= n4; ++i2) {
            for (int i3 = -n2; i3 <= n2; ++i3) {
                for (int i4 = -n2; i4 <= n2; ++i4) {
                    Block block = this.cQB.c(world, n6 + i3, i2, n7 + i4);
                    if (block.getType() != Material.OBSIDIAN) continue;
                    ++n5;
                }
            }
        }
        return n5;
    }

    int e(Location location, double d2) {
        return this.a(location, d2, null, null, 0L);
    }

    int a(Location location, double d2, sR sR2, qQ qQ2, long l2) {
        if (location == null || location.getWorld() == null) {
            return 0;
        }
        int n2 = 0;
        for (EnderCrystal enderCrystal : this.cQA.HZ().c(location, d2)) {
            if (this.a((Entity)enderCrystal, sR2, qQ2, l2)) continue;
            ++n2;
        }
        return n2;
    }

    int b(Player player, double d2) {
        if (player == null) {
            return 0;
        }
        return this.e(player.getLocation(), d2);
    }

    EnderCrystal b(Player player, qQ qQ2) {
        rl rl2 = this.cQA.HZ();
        if (player == null) {
            return null;
        }
        Location location = player.getLocation();
        double d2 = location.getY();
        for (EnderCrystal enderCrystal : rl2.a(player, 6.0)) {
            double d3;
            double d4;
            Location location2;
            double d5;
            if (Math.abs(enderCrystal.getLocation().getX() - location.getX()) > 4.0 || Math.abs(enderCrystal.getLocation().getZ() - location.getZ()) > 4.0 || !((d5 = (location2 = enderCrystal.getLocation()).getY()) > d2 + 0.5) || !((d4 = rl2.h(location, location2)) < 3.0) || !((d3 = player.getEyeLocation().distance(location2)) <= 4.5) || qQ2 != null && !rl2.a(player, location2, qQ2)) continue;
            return enderCrystal;
        }
        return null;
    }

    boolean a(Entity entity, sR sR2, qQ qQ2, long l2) {
        if (entity == null || sR2 == null || qQ2 == null) {
            return false;
        }
        if (qQ2.Hs() != qT.PRO) {
            return false;
        }
        if (sR2.dan == null || !sR2.dan.equals(entity.getUniqueId())) {
            return false;
        }
        return l2 >= sR2.cZv && l2 - sR2.cZv <= 125L;
    }

    boolean b(Player player, Player player2, qQ qQ2, sR sR2, EnderCrystal enderCrystal, long l2) {
        rl rl2 = this.cQA.HZ();
        if (player == null || player2 == null || qQ2 == null || sR2 == null || enderCrystal == null) {
            return false;
        }
        if (!enderCrystal.isValid() || enderCrystal.isDead()) {
            return false;
        }
        if (this.a((Entity)enderCrystal, sR2, qQ2, l2)) {
            return false;
        }
        if (!player.getWorld().equals((Object)enderCrystal.getWorld()) || !player2.getWorld().equals((Object)enderCrystal.getWorld())) {
            return false;
        }
        if (this.cQA.a(player, player2, qQ2, enderCrystal, sR2, l2)) {
            return true;
        }
        Location location = enderCrystal.getLocation();
        double d2 = player.getEyeLocation().distance(location);
        if (d2 > 5.15) {
            return false;
        }
        if (!rl2.a(player, location, qQ2)) {
            return false;
        }
        if (!rl2.n(player.getEyeLocation(), location)) {
            return false;
        }
        double d3 = rl2.c(location, player2);
        double d4 = rl2.c(location, player);
        Block block = rl2.a(location, 0, -1, 0);
        double d5 = rl2.aa(player, player2) && rl2.a(player, player2, block, sR2, l2) ? 0.05 : 0.75;
        return d3 >= d5 && rl2.j(d4, player.getHealth() + Math.max(0.0, player.getAbsorptionAmount()), d3);
    }

    int a(Location location, double d2, Player player, Player player2, sR sR2, qQ qQ2, long l2) {
        if (location == null || location.getWorld() == null) {
            return 0;
        }
        int n2 = 0;
        for (EnderCrystal enderCrystal : this.cQA.HZ().c(location, d2)) {
            if (!this.b(player, player2, qQ2, sR2, enderCrystal, l2)) continue;
            ++n2;
        }
        return n2;
    }

    boolean a(Player player, Player player2, sR sR2, qQ qQ2, long l2) {
        HashSet<UUID> hashSet = new HashSet<UUID>();
        for (EnderCrystal enderCrystal : this.cQA.HZ().a(player, 3.0)) {
            if (!this.b(player, player2, qQ2, sR2, enderCrystal, l2)) continue;
            hashSet.add(enderCrystal.getUniqueId());
        }
        for (EnderCrystal enderCrystal : this.cQA.HZ().a(player2, 3.0)) {
            if (!this.b(player, player2, qQ2, sR2, enderCrystal, l2)) continue;
            hashSet.add(enderCrystal.getUniqueId());
        }
        return hashSet.size() >= 3;
    }

    boolean j(Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        return this.cQA.y(player, player2, qQ2, sR2, l2) || this.cQA.h(player, player2, qQ2, sR2, l2);
    }

    EnderCrystal y0(Player player) {
        rl rl2 = this.cQA.HZ();
        Location location = player.getLocation();
        double d2 = location.getY();
        for (EnderCrystal enderCrystal : rl2.a(player, 5.0)) {
            double d3;
            Location location2 = enderCrystal.getLocation();
            double d4 = location2.getY();
            double d5 = rl2.h(location, location2);
            double d6 = d4 - d2;
            if (!(d5 < 3.0) || !(d6 >= -0.5) || !(d6 <= 1.5) || !((d3 = rl2.c(location2, player)) > player.getHealth() * 0.4) && !(d3 > 8.0)) continue;
            return enderCrystal;
        }
        return null;
    }

    /*
     * Enabled aggressive block sorting
     */
    EnderCrystal ak(Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        double d2;
        Location location;
        Entity entity;
        double d3;
        rl rl2;
        block11: {
            block12: {
                rl2 = this.cQA.HZ();
                d3 = player2.getLocation().getY();
                sc sc2 = sR2.daM;
                if (sR2.daN == l2 && player2.getUniqueId().equals(sR2.daO) && sc2 != null && sc2.KB() == sd.BREAK_SAFE && (entity = sc2.KM()) != null && entity.isValid() && !entity.isDead() && player.getWorld().equals((Object)entity.getWorld())) {
                    return entity;
                }
                if (sR2.dbB == null) break block11;
                entity = Bukkit.getEntity((UUID)sR2.dbB);
                if (!(entity instanceof EnderCrystal)) break block12;
                EnderCrystal enderCrystal = (EnderCrystal)entity;
                if (!Bukkit.isOwnedByCurrentRegion((Entity)entity) || !entity.isValid() || entity.isDead()) break block12;
                Location location2 = enderCrystal.getLocation();
                double d4 = player.getEyeLocation().distance(location2);
                if (d4 > 4.5 || !rl2.a(player, location2, qQ2) || !rl2.n(player.getEyeLocation(), location2)) {
                    rl2.o(sR2);
                    break block11;
                } else {
                    location = rl2.a(location2, 0, -1, 0);
                    if (!rl2.d(sR2, (Block)location, l2)) {
                        rl2.o(sR2);
                        return null;
                    }
                    d2 = (double)location.getY() + 1.0;
                    if (!rl2.a(player, player2, (Block)location, sR2, l2) && !rl2.e(d2, d3)) {
                        rl2.o(sR2);
                        break block11;
                    } else {
                        double d5 = rl2.c(location2, player2);
                        double d6 = rl2.c(location2, player);
                        if (rl2.j(d6, player.getHealth() + Math.max(0.0, player.getAbsorptionAmount()), d5) && this.cQA.b(player, location2, (Block)location)) {
                            return enderCrystal;
                        }
                        rl2.o(sR2);
                    }
                }
                break block11;
            }
            rl2.o(sR2);
        }
        entity = null;
        double d7 = -999.0;
        for (EnderCrystal enderCrystal : rl2.a(player, 6.0)) {
            Block block;
            location = enderCrystal.getLocation();
            d2 = player.getEyeLocation().distance(location);
            if (d2 > 4.5 || !rl2.a(player, location, qQ2) || !rl2.n(player.getEyeLocation(), location) || !rl2.d(sR2, block = rl2.a(location, 0, -1, 0), l2)) continue;
            double d8 = (double)block.getY() + 1.0;
            if (!rl2.a(player, player2, block, sR2, l2) && !rl2.e(d8, d3) || !this.cQA.b(player, location, block)) continue;
            double d9 = rl2.c(location, player2);
            double d10 = rl2.c(location, player);
            if (!rl2.j(d10, player.getHealth() + Math.max(0.0, player.getAbsorptionAmount()), d9) || d9 < 1.0) continue;
            double d11 = d9 * 2.0 - d10 * qQ2.Hw() * 1.5;
            if (d9 >= player2.getHealth()) {
                d11 += 200.0;
            }
            if (!(d11 > d7)) continue;
            d7 = d11;
            entity = enderCrystal;
        }
        if (entity != null && d7 > 1.5) {
            if (!rl2.a(sR2, (EnderCrystal)entity, l2)) {
                return null;
            }
            return entity;
        }
        return null;
    }
}

