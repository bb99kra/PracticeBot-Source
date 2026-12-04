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
 *  org.bukkit.entity.Pose
 *  org.bukkit.util.BoundingBox
 *  org.bukkit.util.Vector
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.nM;
import com.sheldera.practicebot.x.qQ;
import com.sheldera.practicebot.x.qd;
import com.sheldera.practicebot.x.rl;
import com.sheldera.practicebot.x.sQ;
import com.sheldera.practicebot.x.sR;
import com.sheldera.practicebot.x.sT;
import com.sheldera.practicebot.x.ub;
import com.sheldera.practicebot.x.ud;
import com.sheldera.practicebot.x.uf;
import com.sheldera.practicebot.x.uk;
import java.util.Locale;
import java.util.UUID;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.entity.EnderCrystal;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.entity.Pose;
import org.bukkit.util.BoundingBox;
import org.bukkit.util.Vector;

public final class qX {
    private static final double cMd = 12.0;
    private static final double cMe = 0.9;
    private static final double cMf = 4.1;
    private static final double cMg = 4.65;
    private static final double cMh = 3.15;
    private static final double cMi = 3.7;
    private static final double cMj = 1.05;
    private static final double cMk = 4.75;
    private static final double cMl = 3.7;
    private static final double cMm = 4.35;
    private static final double cMn = 1.15;
    private static final double cMo = 4.75;
    private static final float cMp = 55.0f;
    private static final float cMq = 75.0f;
    private static final int cMr = 10;
    private static final long cMs = 420L;
    private static final long cMt = 650L;
    private static final long cMu = 1400L;
    private static final long cMv = 260L;
    private static final long cMw = 0L;
    private static final int cMx = 0;
    private static final long cMy = 340L;
    private static final long cMz = 340L;
    private final rl cMA;
    private final sT cMB;
    private final sQ cMC;

    public qX(rl rl2, sT sT2, sQ sQ2) {
        this.cMA = rl2;
        this.cMB = sT2;
        this.cMC = sQ2;
    }

    public Location p1(Player player) {
        if (player == null) {
            return null;
        }
        if (qd.f1(player)) {
            return qd.f0(player);
        }
        Location location = player.getLocation();
        if (location == null) {
            return null;
        }
        Pose pose = player.getPose();
        return location.clone().add(0.0, switch (pose) {
            case Pose.SNEAKING -> 1.27;
            case Pose.SLEEPING -> 0.2;
            default -> 1.62;
        }, 0.0);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public void a(ud var1_1, Player var2_2, Player var3_3, qQ var4_4) {
        block12: {
            block13: {
                if (var1_1 == null || var2_2 == null) {
                    return;
                }
                var5_5 = this.cMB.ar(var2_2.getUniqueId());
                var6_6 = System.currentTimeMillis();
                if (this.c(var2_2, var5_5)) {
                    return;
                }
                if (qX.f(var5_5, var6_6)) {
                    this.g(var5_5);
                    return;
                }
                if (this.b(var2_2, var5_5, var6_6)) {
                    return;
                }
                var8_7 = this.a(var5_5, var3_3);
                if (var5_5 == null || var8_7 == null || !this.cMA.m(var2_2, var8_7, var4_4, var5_5, var6_6)) break block12;
                if (var5_5.dbS && var5_5.dbN != null) {
                    this.b(var1_1, var2_2, var5_5.dbN, var5_5);
                    return;
                }
                var9_8 /* !! */  = (float[])var5_5.dbB;
                if (var9_8 /* !! */  == null) break block13;
                var10_9 = Bukkit.getEntity((UUID)var9_8 /* !! */ );
                if (!(var10_9 instanceof EnderCrystal)) ** GOTO lbl28
                var11_10 = (EnderCrystal)var10_9;
                if (!Bukkit.isOwnedByCurrentRegion((Entity)var10_9) || !var11_10.isValid() || var11_10.isDead()) ** GOTO lbl28
                if (this.a(var2_2, var8_7, var11_10, var5_5, var6_6)) {
                    this.cMA.o(var5_5);
                } else {
                    this.d(var1_1, var2_2, this.a(var11_10), var5_5);
                    return;
lbl28:
                    // 2 sources

                    this.cMA.o(var5_5);
                }
            }
            v0 = var10_9 = this.c(var5_5, var6_6) != false ? this.d(var2_2, var8_7, var5_5, var6_6) : null;
            if (var10_9 != null) {
                this.d(var1_1, var2_2, (Location)var10_9, var5_5);
                return;
            }
            this.e(var5_5);
        }
        if (var5_5 != null && var8_7 != null && this.s(var2_2, var8_7) && this.b(var2_2, var8_7, var5_5)) {
            this.an(var1_1);
            this.a(var1_1, var2_2, this.p1(var8_7), var5_5, true);
            return;
        }
        if (!this.s(var2_2, var8_7)) {
            var9_8 /* !! */  = this.cMC.ao(var2_2.getUniqueId());
            if (var9_8 /* !! */  != null) {
                var9_8 /* !! */ [0] = var2_2.getLocation().getYaw();
                var9_8 /* !! */ [1] = var2_2.getLocation().getPitch();
            }
            return;
        }
        this.an(var1_1);
        if (var5_5 == null) {
            this.c(var2_2, this.p1(var8_7));
            return;
        }
        this.a(var1_1, var2_2, this.p1(var8_7), var5_5, true);
    }

    public void b(ud ud2, Player player, Player player2, qQ qQ2) {
        if (ud2 == null || player == null) {
            return;
        }
        sR sR2 = this.cMB.ar(player.getUniqueId());
        long l2 = System.currentTimeMillis();
        if (this.c(player, sR2)) {
            return;
        }
        if (qX.f(sR2, l2)) {
            this.g(sR2);
            return;
        }
        if (this.b(player, sR2, l2)) {
            return;
        }
        Player player3 = this.a(sR2, player2);
        if (sR2 != null && this.cMA.IG() && l2 - sR2.cZO < 140L) {
            return;
        }
        if (sR2 != null) {
            sR2.cZO = l2;
            if (sR2.dbS && sR2.dbN != null) {
                this.b(ud2, player, sR2.dbN, sR2);
                return;
            }
            UUID uUID = sR2.dbB;
            if (uUID != null) {
                Entity entity = Bukkit.getEntity((UUID)uUID);
                if (entity instanceof EnderCrystal) {
                    EnderCrystal enderCrystal = (EnderCrystal)entity;
                    if (Bukkit.isOwnedByCurrentRegion((Entity)entity) && enderCrystal.isValid() && !enderCrystal.isDead()) {
                        this.d(ud2, player, this.a(enderCrystal), sR2);
                        return;
                    }
                }
                this.cMA.o(sR2);
            }
            if (this.b(sR2, l2)) {
                this.d(ud2, player, sR2.dbf, sR2);
                return;
            }
        }
        if (!this.s(player, player3)) {
            return;
        }
        this.an(ud2);
        if (sR2 == null) {
            this.c(player, this.p1(player3));
            return;
        }
        this.a(ud2, player, this.p1(player3), sR2, true);
    }

    public void a(ud ud2, Player player, Player player2, sR sR2, long l2) {
        if (player == null || sR2 == null) {
            return;
        }
        if (this.c(player, sR2) || this.b(player, sR2, l2)) {
            return;
        }
        if (sR2.dbS || sR2.dbT || sR2.daJ || sR2.dbC || sR2.dbB != null || sR2.ddJ || sR2.dbs || sR2.daC || sR2.daG) {
            return;
        }
        this.e(sR2);
        if (!(ud2 == null || this.cMA.IG() && l2 - sR2.dcP <= 250L)) {
            this.an(ud2);
            sR2.dcP = l2;
        }
        this.a(player, sR2, l2, 0.16f);
    }

    public void b(ud ud2, Player player, Player player2, sR sR2, long l2) {
        if (player == null || sR2 == null) {
            return;
        }
        if (this.c(player, sR2) || this.b(player, sR2, l2)) {
            return;
        }
        boolean bl2 = this.a(player, player2, sR2);
        if (sR2.dbS || sR2.dbT || sR2.daJ || sR2.dbC || sR2.ddJ || sR2.dbs || bl2) {
            return;
        }
        this.e(sR2);
        if (ud2 != null) {
            this.an(ud2);
        }
        this.a(player, sR2, l2, 0.08f);
    }

    public void a(Player player, Player player2, sR sR2, long l2) {
        boolean bl2;
        boolean bl3;
        if (player == null || sR2 == null) {
            return;
        }
        UUID uUID = this.s(player, player2) ? player2.getUniqueId() : null;
        boolean bl4 = bl3 = sR2.dak != null && !sR2.dak.equals(uUID);
        if (bl3) {
            this.a(player, sR2);
        }
        sR2.dak = uUID;
        if (qX.a(sR2, l2)) {
            if (uUID == null) {
                this.g(sR2);
            } else if (!uUID.equals(sR2.cZQ)) {
                sR2.cZQ = uUID;
                sR2.cZR = Integer.MIN_VALUE;
            }
        }
        if (sR2.dbB != null && this.c(sR2) == null) {
            this.cMA.o(sR2);
        }
        boolean bl5 = this.a(player, sR2, l2);
        if (sR2.ddw != null && !bl5) {
            this.cMA.n(sR2);
        }
        if (!(sR2.dbb == null || this.b(sR2.dbd, uUID) && this.s(this.cMA.ak(sR2.dbb)))) {
            this.a(sR2);
        }
        if (!(sR2.dbN == null || (sR2.dbS || sR2.dbT) && this.l(sR2.dbN, player.getLocation()))) {
            sR2.dbN = null;
        }
        Location location = this.e(sR2, l2);
        Location location2 = this.c(sR2);
        boolean bl6 = sR2.dbN != null && (sR2.dbS || sR2.dbT) && this.k(sR2.dbN, sR2.dbf);
        boolean bl7 = bl5 && (sR2.daB || sR2.daJ || sR2.dbC || this.d(sR2, l2)) && this.j(sR2.dbf, sR2.ddw);
        boolean bl8 = bl2 = sR2.daB && l2 <= sR2.dbg && this.aj(sR2.dbf);
        if (!(sR2.dbf == null || location != null || location2 != null || bl6 || bl7 || bl2)) {
            sR2.dbf = null;
            sR2.dbg = 0L;
            if (!sR2.dbS && !sR2.dbC) {
                sR2.daB = false;
            }
        }
    }

    private void a(Player player, sR sR2) {
        this.cMA.o(sR2);
        this.cMA.n(sR2);
        this.cMA.r(sR2);
        this.cMA.m(sR2);
        this.cMA.j(sR2);
        if (sR2.dbS || sR2.dbT) {
            this.cMA.e(player, sR2);
        }
        sR2.dbN = null;
        sR2.dbS = false;
        sR2.dbT = false;
        this.a(sR2);
        this.e(sR2);
        this.g(sR2);
        sR2.cZU = null;
        sR2.cZV = 0L;
        sR2.cZX = 0L;
        this.cMC.ap(player.getUniqueId());
    }

    private boolean a(Player player, sR sR2, long l2) {
        if (player == null || sR2 == null || sR2.ddw == null || l2 - sR2.ddx > 1540L || !this.l(player.getLocation(), sR2.ddw)) {
            return false;
        }
        return this.s(this.cMA.ak(sR2.ddw));
    }

    private boolean s(Block block) {
        if (block == null) {
            return false;
        }
        Material material = block.getType();
        return material == Material.OBSIDIAN || material == Material.BEDROCK;
    }

    private boolean aj(Location location) {
        if (location == null || location.getWorld() == null) {
            return false;
        }
        Block block = this.cMA.ak(location);
        Block block2 = this.cMA.a(block, BlockFace.DOWN);
        Material material = block.getType();
        Material material2 = block2.getType();
        return material == Material.OBSIDIAN || material == Material.BEDROCK || material == Material.RESPAWN_ANCHOR || material2 == Material.OBSIDIAN || material2 == Material.BEDROCK || material2 == Material.RESPAWN_ANCHOR;
    }

    private boolean j(Location location, Location location2) {
        if (!this.l(location, location2)) {
            return false;
        }
        return location.getBlockX() == location2.getBlockX() && location.getBlockZ() == location2.getBlockZ() && Math.abs(location.getY() - location2.getY()) <= 2.25;
    }

    private boolean k(Location location, Location location2) {
        return this.l(location, location2) && location.distanceSquared(location2) <= 1.25;
    }

    private boolean b(UUID uUID, UUID uUID2) {
        return uUID != null && uUID.equals(uUID2);
    }

    private void a(sR sR2) {
        sR2.dbb = null;
        sR2.dbc = 0L;
        sR2.dbd = null;
        sR2.dbe = null;
    }

    private boolean a(Player player, Player player2, sR sR2) {
        if (sR2 == null || !sR2.daC && !sR2.daG) {
            return false;
        }
        if (!this.s(player, player2)) {
            return false;
        }
        double d2 = 22.5625;
        if (player.getLocation().distanceSquared(player2.getLocation()) <= d2) {
            return true;
        }
        boolean bl2 = !this.cMA.C(player) && player.getVelocity().getY() < -0.1;
        return bl2 && this.h(player.getLocation(), player2.getLocation()) <= 4.75;
    }

    public void a(ud ud2, Player player, Location location, sR sR2) {
        this.a(ud2, player, location, sR2, false);
    }

    public void a(ud ud2, Player player, Location location, sR sR2, boolean bl2) {
        float f2;
        Player player2;
        if (location == null || player == null || ud2 == null) {
            return;
        }
        long l2 = System.currentTimeMillis();
        if (this.c(player, sR2)) {
            return;
        }
        Player player3 = player2 = sR2 == null ? null : this.a(sR2, null);
        if (player2 != null && this.d(player2, location) && qX.f(sR2, l2)) {
            this.g(sR2);
            this.c(player, sR2);
            return;
        }
        if (this.b(player, sR2, l2)) {
            return;
        }
        float f3 = player.getLocation().getYaw();
        float f4 = player.getLocation().getPitch();
        Location location2 = player.getEyeLocation();
        double d2 = location.getX() - location2.getX();
        double d3 = location.getY() - location2.getY();
        double d4 = location.getZ() - location2.getZ();
        double d5 = Math.sqrt(d2 * d2 + d4 * d4);
        if (d5 < 0.001) {
            d5 = 0.001;
        }
        float f5 = (float)Math.toDegrees(Math.atan2(-d2, d4));
        float f6 = (float)(-Math.toDegrees(Math.atan2(d3, d5)));
        f6 = Math.max(-75.0f, Math.min(75.0f, f6));
        if (!bl2 && sR2 != null && !sR2.daB && player2 != null && this.s(player, player2) && this.b(player, player2, sR2)) {
            f6 = Math.max(f6, -8.0f);
        }
        float[] fArray = this.cMC.a(player.getUniqueId(), (UUID uUID) -> new float[]{player.getLocation().getYaw(), player.getLocation().getPitch()});
        if (bl2 || !sR2.daB) {
            fArray[0] = player.getLocation().getYaw();
            fArray[1] = player.getLocation().getPitch();
        }
        float f7 = sR2.daB && !bl2 ? 0.5f : 0.62f;
        for (f2 = f5 - fArray[0]; f2 > 180.0f; f2 -= 360.0f) {
        }
        while (f2 < -180.0f) {
            f2 += 360.0f;
        }
        float f8 = fArray[0] + f2 * f7;
        float f9 = fArray[1] + (f6 - fArray[1]) * f7;
        f9 = Math.max(-75.0f, Math.min(75.0f, f9));
        fArray[0] = f8;
        fArray[1] = f9;
        this.a(player, f8, f9);
        this.a(player, sR2, f8, l2);
        Player player4 = this.a(sR2, null);
    }

    public void b(ud ud2, Player player, Location location, sR sR2) {
        if (player == null || location == null || location.getWorld() == null || !player.getWorld().equals((Object)location.getWorld())) {
            return;
        }
        if (ud2 != null) {
            this.an(ud2);
        }
        long l2 = System.currentTimeMillis();
        Location location2 = location.clone();
        if (sR2 != null) {
            sR2.dbf = location2.clone();
            sR2.dbg = Math.max(sR2.dbg, l2 + 260L);
            sR2.cZU = null;
            sR2.cZV = 0L;
            this.g(sR2);
        }
        this.a(player, location2, 75.0f, sR2, l2);
    }

    public boolean b(Player player, Player player2, sR sR2) {
        if (player == null || player2 == null) {
            return false;
        }
        if (sR2 != null && sR2.daB) {
            return false;
        }
        Location location = this.cMA.e(player, player2, sR2);
        if (location != null) {
            return true;
        }
        double d2 = player2.getLocation().getY() - player.getLocation().getY();
        double d3 = this.cMA.h(player.getLocation(), player2.getLocation());
        return d2 > 0.9 && d3 <= 12.0;
    }

    public boolean b(Player player, Player player2, sR sR2, long l2) {
        return this.a(player, player2, sR2, l2, false);
    }

    public void n0(Player player) {
        this.r(player, null);
    }

    public void r(Player player, Player player2) {
        if (player == null) {
            return;
        }
        long l2 = System.currentTimeMillis();
        sR sR2 = this.cMB.aq(player.getUniqueId());
        sR2.daf = 0;
        Player player3 = this.a(sR2, player2);
        this.a(player, player3, sR2, l2);
        if (qX.f(sR2, l2)) {
            this.g(sR2);
            return;
        }
        if (!this.s(player, player3)) {
            this.g(sR2);
            return;
        }
        sR2.cZQ = player3.getUniqueId();
        sR2.cZP = l2 + 650L;
        sR2.cZR = Integer.MIN_VALUE;
        this.c(player, player3, sR2, l2);
    }

    public float[] n1(Player player) {
        long l2;
        if (player == null) {
            return null;
        }
        sR sR2 = this.cMB.ar(player.getUniqueId());
        if (qX.a(sR2, l2 = System.currentTimeMillis())) {
            return new float[]{player.getLocation().getYaw(), player.getLocation().getPitch()};
        }
        float[] fArray = this.cMC.ao(player.getUniqueId());
        if (fArray != null) {
            return new float[]{fArray[0], fArray[1]};
        }
        return new float[]{player.getLocation().getYaw(), player.getLocation().getPitch()};
    }

    static boolean a(sR sR2, long l2) {
        return sR2 != null && l2 <= sR2.cZP;
    }

    public boolean b(Player player, sR sR2, long l2) {
        if (player == null || !qX.a(sR2, l2)) {
            return false;
        }
        Player player2 = this.b(player, sR2);
        if (player2 == null) {
            this.g(sR2);
            return false;
        }
        this.c(player, player2, sR2, l2);
        return true;
    }

    private Player b(Player player, sR sR2) {
        Player player2;
        if (player == null || sR2 == null || sR2.cZQ == null) {
            return null;
        }
        Entity entity = Bukkit.getEntity((UUID)sR2.cZQ);
        if (!(entity instanceof Player && Bukkit.isOwnedByCurrentRegion((Entity)(player2 = (Player)entity)) && this.s(player, player2))) {
            return null;
        }
        return player2;
    }

    private void c(Player player, Player player2, sR sR2, long l2) {
        int n2 = Bukkit.getCurrentTick();
        if (sR2.cZR == n2) {
            return;
        }
        sR2.cZR = n2;
        float[] fArray = this.b(player, this.p1(player2), 55.0f);
        float f2 = player.getLocation().getYaw();
        float f3 = player.getLocation().getPitch();
        float f4 = f2 + qX.clamp(qX.e(f2, fArray[0]), -72.0f, 72.0f);
        float f5 = f3 + qX.clamp(fArray[1] - f3, -42.0f, 42.0f);
        this.a(player, f4, f5);
        this.a(player, sR2, f4, l2);
        this.b(player, f4, f5);
    }

    private boolean a(Player player, Player player2, sR sR2, long l2, boolean bl2) {
        boolean bl3;
        double d2;
        if (player == null || player2 == null || !this.s(player, player2)) {
            return false;
        }
        Location location = player.getLocation();
        Location location2 = player2.getLocation();
        double d3 = location2.getY() - location.getY();
        boolean bl4 = d3 > 1.05;
        double d4 = bl4 ? 3.15 : 4.1;
        double d5 = d2 = bl4 ? 3.7 : 4.65;
        if (bl2 || this.b(sR2)) {
            d4 = Math.min(d4, 3.7);
            d2 = Math.min(d2, 4.35);
        }
        boolean bl5 = sR2 != null && player2.getUniqueId().equals(sR2.cZU) && l2 <= sR2.cZV;
        double d6 = bl5 ? d2 : d4;
        boolean bl6 = bl3 = this.h(location, location2) <= d6 && Math.abs(d3) <= 4.75;
        if (bl3) {
            if (sR2 != null) {
                sR2.cZU = player2.getUniqueId();
                sR2.cZV = l2 + 420L;
            }
            return true;
        }
        if (sR2 != null && player2.getUniqueId().equals(sR2.cZU)) {
            sR2.cZU = null;
            sR2.cZV = 0L;
        }
        return false;
    }

    public void c(ud ud2, Player player, Location location, sR sR2) {
        if (player == null || location == null || location.getWorld() == null || !player.getWorld().equals((Object)location.getWorld())) {
            return;
        }
        if (ud2 != null) {
            this.an(ud2);
        }
        long l2 = System.currentTimeMillis();
        Location location2 = location.clone();
        if (sR2 != null) {
            sR2.daB = true;
            sR2.daJ = true;
            sR2.dbf = location2.clone();
            sR2.dbg = Math.max(sR2.dbg, l2 + 260L);
            sR2.cZU = null;
            sR2.cZV = 0L;
            this.g(sR2);
        }
        this.a(player, location2, 75.0f, sR2, l2);
    }

    public void a(ud ud2, Player player, Block block, sR sR2) {
        Location location = this.t(block);
        if (location == null) {
            return;
        }
        this.c(ud2, player, location, sR2);
        if (sR2 != null) {
            long l2 = System.currentTimeMillis();
            sR2.dbh = location.clone();
            sR2.dbi = l2 + 0L;
            sR2.dbj = (long)Bukkit.getCurrentTick() + 0L;
        }
    }

    public void a(ud ud2, Player player, EnderCrystal enderCrystal, sR sR2) {
        Location location = this.a(enderCrystal);
        if (location == null) {
            return;
        }
        this.d(sR2);
        this.c(ud2, player, location, sR2);
    }

    public Location t(Block block) {
        if (block == null || block.getWorld() == null) {
            return null;
        }
        Vector vector = qX.n(block.getLocation().toVector());
        return new Location(block.getWorld(), vector.getX(), vector.getY(), vector.getZ());
    }

    static Vector n(Vector vector) {
        return vector.clone().add(new Vector(0.5, 0.995, 0.5));
    }

    public Location a(EnderCrystal enderCrystal) {
        if (enderCrystal == null || enderCrystal.getWorld() == null) {
            return null;
        }
        Vector vector = qX.c(enderCrystal.getBoundingBox());
        return new Location(enderCrystal.getWorld(), vector.getX(), vector.getY(), vector.getZ());
    }

    static Vector c(BoundingBox boundingBox) {
        return new Vector((boundingBox.getMinX() + boundingBox.getMaxX()) * 0.5, (boundingBox.getMinY() + boundingBox.getMaxY()) * 0.5, (boundingBox.getMinZ() + boundingBox.getMaxZ()) * 0.5);
    }

    public void a(ud ud2, Player player, Player player2, sR sR2, double d2) {
        if (player == null || player2 == null || !this.s(player, player2)) {
            return;
        }
        long l2 = System.currentTimeMillis();
        if (sR2 != null && this.cMA.r(sR2, l2)) {
            this.e(sR2);
        } else if (this.c(player, sR2)) {
            return;
        }
        if (this.b(player, sR2, l2)) {
            return;
        }
        if (d2 > 0.0 && player.getLocation().distanceSquared(player2.getLocation()) > d2 * d2) {
            return;
        }
        if (ud2 != null) {
            this.an(ud2);
        }
        float[] fArray = this.b(player, this.q0(player2), 55.0f);
        this.a(player, fArray[0], fArray[1]);
        this.a(player, sR2, fArray[0], l2);
        this.b(player, fArray[0], fArray[1]);
        if (sR2 != null) {
            sR2.cZU = player2.getUniqueId();
            sR2.cZV = l2 + 420L;
        }
    }

    public void b(ud ud2, Player player, Player player2, sR sR2, double d2) {
        if (player == null || player2 == null || !this.s(player, player2)) {
            return;
        }
        if (d2 > 0.0 && player.getLocation().distanceSquared(player2.getLocation()) > d2 * d2) {
            return;
        }
        if (ud2 != null) {
            this.an(ud2);
        }
        long l2 = System.currentTimeMillis();
        if (sR2 != null) {
            this.cMA.o(sR2);
            this.e(sR2);
            this.g(sR2);
            sR2.cZU = player2.getUniqueId();
            sR2.cZV = l2 + 420L;
        }
        this.a(player, this.q0(player2), 55.0f, sR2, l2);
    }

    public void a(ud ud2, Player player, Vector vector, sR sR2) {
        if (player == null || vector == null || !Double.isFinite(vector.getX()) || !Double.isFinite(vector.getY()) || !Double.isFinite(vector.getZ()) || vector.lengthSquared() < 1.0E-8) {
            return;
        }
        if (ud2 != null) {
            this.an(ud2);
        }
        long l2 = System.currentTimeMillis();
        if (sR2 != null) {
            this.cMA.o(sR2);
            this.cMA.n(sR2);
            this.e(sR2);
            this.g(sR2);
            sR2.cZU = null;
            sR2.cZV = 0L;
        }
        float[] fArray = qX.o(vector);
        this.a(player, fArray[0], fArray[1]);
        this.a(player, sR2, fArray[0], l2);
        this.b(player, fArray[0], fArray[1]);
    }

    public boolean a(ud ud2, Player player, Vector vector, sR sR2, float f2, float f3, float f4) {
        boolean bl2;
        if (player == null || vector == null || !Double.isFinite(vector.getX()) || !Double.isFinite(vector.getY()) || !Double.isFinite(vector.getZ()) || vector.lengthSquared() < 1.0E-8) {
            return false;
        }
        if (ud2 != null) {
            this.an(ud2);
        }
        long l2 = System.currentTimeMillis();
        if (sR2 != null) {
            this.cMA.o(sR2);
            this.cMA.n(sR2);
            this.e(sR2);
            this.g(sR2);
            sR2.cZU = null;
            sR2.cZV = 0L;
        }
        float[] fArray = qX.o(vector);
        float f5 = player.getLocation().getYaw();
        float f6 = player.getLocation().getPitch();
        float f7 = qX.e(f5, fArray[0]);
        float f8 = fArray[1] - f6;
        float f9 = Math.max(1.0f, f2);
        float f10 = Math.max(1.0f, f3);
        float f11 = Math.max(0.25f, f4);
        float f12 = f5 + qX.clamp(f7, -f9, f9);
        float f13 = f6 + qX.clamp(f8, -f10, f10);
        boolean bl3 = bl2 = Math.abs(f7) <= f9 && Math.abs(f8) <= f10;
        if (bl2) {
            f12 = fArray[0];
            f13 = fArray[1];
        }
        this.a(player, f12, f13);
        this.a(player, sR2, f12, l2);
        this.b(player, f12, f13);
        return bl2 && Math.abs(qX.e(f12, fArray[0])) <= f11 && Math.abs(f13 - fArray[1]) <= f11;
    }

    static float[] o(Vector vector) {
        double d2 = Math.sqrt(vector.getX() * vector.getX() + vector.getZ() * vector.getZ());
        if (d2 < 1.0E-8) {
            d2 = 1.0E-8;
        }
        float f2 = (float)Math.toDegrees(Math.atan2(-vector.getX(), vector.getZ()));
        float f3 = (float)(-Math.toDegrees(Math.atan2(vector.getY(), d2)));
        return new float[]{f2, qX.clamp(f3, -89.9f, 89.9f)};
    }

    static float e(float f2, float f3) {
        float f4;
        for (f4 = f3 - f2; f4 > 180.0f; f4 -= 360.0f) {
        }
        while (f4 < -180.0f) {
            f4 += 360.0f;
        }
        return f4;
    }

    private boolean b(sR sR2, long l2) {
        return sR2 != null && sR2.dbf != null && l2 <= sR2.dbg && (sR2.daJ || sR2.dbC || sR2.dbB != null || this.d(sR2, l2));
    }

    private boolean c(sR sR2, long l2) {
        return sR2 != null && (sR2.daJ || sR2.dbC || sR2.dbB != null || sR2.dbf != null && l2 <= sR2.dbg && this.d(sR2, l2));
    }

    private boolean d(sR sR2, long l2) {
        if (sR2 == null) {
            return false;
        }
        long l3 = Math.max(Math.max(sR2.cZu, sR2.cZv), Math.max(sR2.cZy, sR2.ddx));
        return l3 > 0L && l2 - l3 <= 340L;
    }

    private Location q0(Player player) {
        Location location = player.getLocation();
        double d2 = switch (player.getPose()) {
            case Pose.SWIMMING, Pose.FALL_FLYING, Pose.SPIN_ATTACK -> 0.35;
            case Pose.SNEAKING -> 0.95;
            case Pose.SLEEPING -> 0.2;
            default -> 1.15;
        };
        return location.clone().add(0.0, d2, 0.0);
    }

    private float[] b(Player player, Location location, float f2) {
        Location location2 = player.getEyeLocation();
        double d2 = location.getX() - location2.getX();
        double d3 = location.getY() - location2.getY();
        double d4 = location.getZ() - location2.getZ();
        double d5 = Math.sqrt(d2 * d2 + d4 * d4);
        if (d5 < 0.001) {
            d5 = 0.001;
        }
        float f3 = (float)Math.toDegrees(Math.atan2(-d2, d4));
        float f4 = (float)(-Math.toDegrees(Math.atan2(d3, d5)));
        f4 = Math.max(-f2, Math.min(f2, f4));
        return new float[]{f3, f4};
    }

    private boolean b(sR sR2) {
        return sR2 != null && (sR2.cew || sR2.dae || sR2.ddC || sR2.daf <= 10);
    }

    public void an(ud ud2) {
        if (ud2 == null) {
            return;
        }
        uf uf2 = ud2.NX();
        ub ub2 = ud2.ah(ub.class);
        boolean bl2 = ub2 != null && ub2.getFollowing() != null;
        boolean bl3 = uf2.isNavigating();
        uf2.getDefaultParameters().clearLookAt();
        uf2.getLocalParameters().clearLookAt();
        if (bl2) {
            ub2.follow(null);
        }
        if (bl2 || bl3) {
            ud2.NZ();
        }
    }

    public void c(Player player, Location location) {
        if (player == null || location == null) {
            return;
        }
        sR sR2 = this.cMB.ar(player.getUniqueId());
        long l2 = System.currentTimeMillis();
        if (this.c(player, sR2) || this.b(player, sR2, l2)) {
            return;
        }
        float f2 = player.getLocation().getYaw();
        float f3 = player.getLocation().getPitch();
        Location location2 = player.getEyeLocation();
        double d2 = location.getX() - location2.getX();
        double d3 = location.getY() - location2.getY();
        double d4 = location.getZ() - location2.getZ();
        double d5 = Math.sqrt(d2 * d2 + d4 * d4);
        if (d5 < 0.001) {
            d5 = 0.001;
        }
        float f4 = (float)Math.toDegrees(Math.atan2(-d2, d4));
        float f5 = (float)(-Math.toDegrees(Math.atan2(d3, d5)));
        float f6 = Math.max(-75.0f, Math.min(75.0f, f5));
        this.a(player, f4, f6);
    }

    public void d(ud ud2, Player player, Location location, sR sR2) {
        float f2;
        if (location == null || player == null || ud2 == null || sR2 == null) {
            return;
        }
        long l2 = System.currentTimeMillis();
        float f3 = player.getLocation().getYaw();
        float f4 = player.getLocation().getPitch();
        sR2.daB = true;
        if (this.b(player, sR2, l2)) {
            return;
        }
        this.an(ud2);
        Location location2 = this.a(player, location, sR2, l2);
        Location location3 = player.getEyeLocation();
        double d2 = location2.getX() - location3.getX();
        double d3 = location2.getY() - location3.getY();
        double d4 = location2.getZ() - location3.getZ();
        double d5 = Math.sqrt(d2 * d2 + d4 * d4);
        if (d5 < 0.001) {
            d5 = 0.001;
        }
        float f5 = (float)Math.toDegrees(Math.atan2(-d2, d4));
        float f6 = (float)(-Math.toDegrees(Math.atan2(d3, d5)));
        f6 = Math.max(-75.0f, Math.min(75.0f, f6));
        float[] fArray = this.cMC.a(player.getUniqueId(), (UUID uUID) -> new float[]{player.getLocation().getYaw(), player.getLocation().getPitch()});
        for (f2 = f5 - fArray[0]; f2 > 180.0f; f2 -= 360.0f) {
        }
        while (f2 < -180.0f) {
            f2 += 360.0f;
        }
        float f7 = 0.34f;
        float f8 = fArray[0] + qX.clamp(f2 * f7, -70.0f, 70.0f);
        float f9 = fArray[1] + qX.clamp((f6 - fArray[1]) * f7, -42.0f, 42.0f);
        f9 = Math.max(-75.0f, Math.min(75.0f, f9));
        fArray[0] = f8;
        fArray[1] = f9;
        this.a(player, f8, f9);
    }

    private Location a(Player player, Location location, sR sR2, long l2) {
        Location location2;
        Location location3 = this.e(sR2, l2);
        if (location3 != null) {
            sR2.dbf = location3.clone();
            sR2.dbg = Math.max(sR2.dbg, sR2.dbi);
            return location3;
        }
        Location location4 = this.c(sR2);
        if (location4 != null) {
            sR2.dbf = location4.clone();
            sR2.dbg = l2 + 450L;
            return location4;
        }
        if (sR2.ddw != null && l2 - sR2.ddx <= 340L) {
            boolean bl2;
            location2 = this.cMA.ak(sR2.ddw).getLocation().add(0.5, 1.0, 0.5);
            boolean bl3 = bl2 = sR2.daJ || sR2.dbC || sR2.dbB != null || this.d(sR2, l2);
            if (bl2 || this.l(location2, location) && this.e(location2, location) <= 1.44) {
                sR2.dbf = location2.clone();
                sR2.dbg = l2 + (bl2 ? 260L : 180L);
                return location2;
            }
            this.e(sR2);
        }
        if (sR2.dbf != null && l2 <= sR2.dbg && this.l(sR2.dbf, location) && this.e(sR2.dbf, location) <= 1.44) {
            return sR2.dbf.clone();
        }
        location2 = location.clone();
        sR2.dbf = location2.clone();
        sR2.dbg = l2 + 260L;
        return location2;
    }

    private Location c(sR sR2) {
        if (sR2 == null || sR2.dbB == null) {
            return null;
        }
        Entity entity = Bukkit.getEntity((UUID)sR2.dbB);
        if (entity instanceof EnderCrystal) {
            EnderCrystal enderCrystal = (EnderCrystal)entity;
            if (Bukkit.isOwnedByCurrentRegion((Entity)entity) && enderCrystal.isValid() && !enderCrystal.isDead()) {
                return this.a(enderCrystal);
            }
        }
        this.cMA.o(sR2);
        return null;
    }

    private Location e(sR sR2, long l2) {
        if (sR2 == null || sR2.dbh == null) {
            return null;
        }
        if (!qX.a(Bukkit.getCurrentTick(), sR2.dbj, l2, sR2.dbi)) {
            this.d(sR2);
            return null;
        }
        return sR2.dbh.clone();
    }

    static boolean a(long l2, long l3, long l4, long l5) {
        return l2 <= l3 || l4 <= l5;
    }

    private void d(sR sR2) {
        if (sR2 == null) {
            return;
        }
        if (this.l(sR2.dbf, sR2.dbh) && sR2.dbf.distanceSquared(sR2.dbh) <= 1.0E-6) {
            sR2.dbf = null;
            sR2.dbg = 0L;
        }
        sR2.dbh = null;
        sR2.dbi = 0L;
        sR2.dbj = -1L;
    }

    public boolean c(Player player, sR sR2) {
        if (player == null || sR2 == null) {
            return false;
        }
        long l2 = System.currentTimeMillis();
        Location location = this.e(sR2, l2);
        Location location2 = location;
        if (location2 == null && sR2.dbB != null && (location2 = this.c(sR2)) != null) {
            sR2.dbf = location2.clone();
            sR2.dbg = l2 + 260L;
        }
        if (location2 == null && this.b(sR2, l2)) {
            location2 = sR2.dbf;
        }
        if (location2 == null || location2.getWorld() == null || !player.getWorld().equals((Object)location2.getWorld())) {
            return false;
        }
        this.a(player, location2, 75.0f, sR2, l2);
        return true;
    }

    public boolean d(Player player, sR sR2) {
        if (player == null || sR2 == null) {
            return false;
        }
        long l2 = System.currentTimeMillis();
        Location location = this.e(sR2, l2);
        if (location == null || location.getWorld() == null || !player.getWorld().equals((Object)location.getWorld())) {
            return false;
        }
        this.a(player, location, 75.0f, sR2, l2);
        return true;
    }

    private Location d(Player player, Player player2, sR sR2, long l2) {
        if (player == null || player2 == null || sR2 == null || !player.getWorld().equals((Object)player2.getWorld())) {
            return null;
        }
        Location location = this.a(player, player2, sR2.ddw, sR2.ddx, l2, 340L);
        if (location != null) {
            return location;
        }
        if (sR2.dbd != null && sR2.dbd.equals(player2.getUniqueId())) {
            return this.a(player, player2, sR2.dbb, sR2.dbc, l2, 340L);
        }
        return null;
    }

    private Location a(Player player, Player player2, Location location, long l2, long l3, long l4) {
        if (location == null || l2 <= 0L || l3 - l2 > l4 || !player.getWorld().equals((Object)location.getWorld())) {
            return null;
        }
        Block block = this.cMA.ak(location);
        Material material = block.getType();
        if (material != Material.OBSIDIAN && material != Material.BEDROCK) {
            return null;
        }
        Location location2 = block.getLocation().add(0.5, 1.0, 0.5);
        if (!player2.getWorld().equals((Object)location2.getWorld())) {
            return null;
        }
        if (player.getEyeLocation().distance(location2) > 5.35) {
            return null;
        }
        if (this.h(player.getLocation(), player2.getLocation()) > 14.0 && this.h(location2, player2.getLocation()) > 5.2) {
            return null;
        }
        return location2;
    }

    private double h(Location location, Location location2) {
        double d2 = location.getX() - location2.getX();
        double d3 = location.getZ() - location2.getZ();
        return Math.sqrt(d2 * d2 + d3 * d3);
    }

    private boolean l(Location location, Location location2) {
        return location != null && location2 != null && location.getWorld() != null && location2.getWorld() != null && location.getWorld().equals((Object)location2.getWorld());
    }

    private double e(Location location, Location location2) {
        double d2 = location.getX() - location2.getX();
        double d3 = location.getZ() - location2.getZ();
        return d2 * d2 + d3 * d3;
    }

    private boolean a(Player player, Player player2, EnderCrystal enderCrystal, sR sR2, long l2) {
        if (player == null || player2 == null || enderCrystal == null || sR2 == null) {
            return false;
        }
        if (!player.getWorld().equals((Object)player2.getWorld()) || !player.getWorld().equals((Object)enderCrystal.getWorld())) {
            return false;
        }
        if (sR2.dbC || l2 - Math.max(sR2.cZu, sR2.cZv) < 180L) {
            return false;
        }
        Location location = player.getLocation();
        Location location2 = player2.getLocation();
        Location location3 = enderCrystal.getLocation();
        double d2 = location2.getX() - location.getX();
        double d3 = location2.getZ() - location.getZ();
        double d4 = location3.getX() - location.getX();
        double d5 = location3.getZ() - location.getZ();
        double d6 = d2 * d2 + d3 * d3;
        double d7 = d4 * d4 + d5 * d5;
        if (d6 < 1.0E-4 || d7 < 1.0E-4) {
            return false;
        }
        double d8 = Math.sqrt(d6);
        if (d8 <= 3.35) {
            return false;
        }
        double d9 = this.h(location3, location2);
        if (d9 <= 4.25) {
            return false;
        }
        double d10 = (d2 * d4 + d3 * d5) / Math.sqrt(d6 * d7);
        if (d10 < -0.18) {
            double d11 = this.cMA.c(location3, player);
            return d11 < 5.0;
        }
        return d9 > d8 + 1.25 && this.h(location, location3) <= 5.25;
    }

    private void a(ud ud2, Player player, Player player2, sR sR2, String string) {
        float f2;
        if (player == null) {
            return;
        }
        float f3 = player.getLocation().getYaw();
        float f4 = player.getLocation().getPitch();
        float f5 = f3;
        if (player2 != null && player2.isValid() && !player2.isDead() && player.getWorld().equals((Object)player2.getWorld()) && this.a(player, player2, sR2, System.currentTimeMillis(), false)) {
            double d2;
            Location location = player.getEyeLocation();
            Location location2 = player2.getLocation();
            double d3 = location2.getX() - location.getX();
            if (d3 * d3 + (d2 = location2.getZ() - location.getZ()) * d2 > 1.0E-4) {
                f5 = (float)Math.toDegrees(Math.atan2(-d3, d2));
            }
        }
        for (f2 = f5 - f3; f2 > 180.0f; f2 -= 360.0f) {
        }
        while (f2 < -180.0f) {
            f2 += 360.0f;
        }
        float f6 = f3 + f2 * 0.55f;
        float f7 = f4 * 0.45f;
        if (Math.abs(f7) < 0.35f) {
            f7 = 0.0f;
        }
        this.a(player, f6, f7);
        this.a(player, sR2, f6, System.currentTimeMillis());
        float f8 = f6;
        float f9 = f7;
        float[] fArray = this.cMC.a(player.getUniqueId(), (UUID uUID) -> new float[]{f8, f9});
        fArray[0] = f6;
        fArray[1] = f7;
    }

    private void a(Player player, sR sR2, long l2, float f2) {
        if (player == null) {
            return;
        }
        if (this.b(player, sR2, l2)) {
            return;
        }
        float f3 = player.getLocation().getYaw();
        float f4 = player.getLocation().getPitch() * f2;
        if (Math.abs(f4) < 0.35f) {
            f4 = 0.0f;
        }
        this.a(player, f3, f4);
        this.a(player, sR2, f3, l2);
        this.b(player, f3, f4);
    }

    private boolean d(Player player, Location location) {
        Location location2 = this.p1(player);
        return this.l(location2, location) && location2.distanceSquared(location) <= 0.25;
    }

    private void a(Player player, sR sR2, float f2, long l2) {
        if (player == null || sR2 == null) {
            return;
        }
        sR2.cZW = f2;
        sR2.cZX = l2 + 1400L;
    }

    private void a(Player player, float f2, float f3) {
        uk.applyPlayerRotation(player, f2, f3);
    }

    private void b(Player player, float f2, float f3) {
        if (player == null) {
            return;
        }
        float[] fArray = this.cMC.a(player.getUniqueId(), (UUID uUID) -> new float[]{f2, f3});
        fArray[0] = f2;
        fArray[1] = f3;
    }

    private void a(Player player, Location location, float f2, sR sR2, long l2) {
        float[] fArray = this.b(player, location, f2);
        this.a(player, fArray[0], fArray[1]);
        this.a(player, sR2, fArray[0], l2);
        this.b(player, fArray[0], fArray[1]);
    }

    private static float clamp(float f2, float f3, float f4) {
        return Math.max(f3, Math.min(f4, f2));
    }

    private void e(sR sR2) {
        if (sR2 == null) {
            return;
        }
        sR2.dbf = null;
        sR2.dbg = 0L;
        this.d(sR2);
        sR2.daB = false;
        sR2.daJ = false;
    }

    public void f(sR sR2) {
        if (sR2 == null) {
            return;
        }
        this.e(sR2);
        this.g(sR2);
    }

    private void g(sR sR2) {
        if (sR2 == null) {
            return;
        }
        sR2.cZP = 0L;
        sR2.cZQ = null;
        sR2.cZR = Integer.MIN_VALUE;
    }

    static boolean f(sR sR2, long l2) {
        return sR2 != null && (sR2.dbS || sR2.dbT || sR2.daB || sR2.daJ || sR2.dbC || sR2.dbB != null || sR2.dbh != null || l2 <= sR2.dbg || l2 <= sR2.daI || l2 <= sR2.deh || l2 <= sR2.daK || sR2.ddJ);
    }

    private Player a(sR sR2, Player player) {
        Player player2;
        Entity entity;
        if (sR2 != null && sR2.dak != null && (entity = Bukkit.getEntity((UUID)sR2.dak)) instanceof Player && Bukkit.isOwnedByCurrentRegion((Entity)(player2 = (Player)entity)) && nM.al(player2)) {
            return player2;
        }
        return player != null && Bukkit.isOwnedByCurrentRegion((Entity)player) ? player : null;
    }

    private boolean s(Player player, Player player2) {
        return nM.al(player2) && player.getWorld().equals((Object)player2.getWorld());
    }

    private String a(String string, boolean bl2, boolean bl3) {
        String string2;
        if (bl3) {
            return "anchor";
        }
        if (bl2) {
            return "crystal";
        }
        String string3 = string2 = string == null ? "" : string.toLowerCase(Locale.ROOT);
        if (string2.contains("anchor")) {
            return "anchor";
        }
        if (string2.contains("pearl")) {
            return "pearl";
        }
        if (string2.contains("overhead")) {
            return "overhead";
        }
        if (string2.contains("movement") || string2.contains("traversal") || string2.contains("jump")) {
            return "movement";
        }
        if (string2.contains("melee") || string2.contains("dtap") || string2.contains("sword") || string2.contains("mace")) {
            return "melee";
        }
        if (string2.contains("crystal") || string2.contains("obsidian")) {
            return "crystal";
        }
        return "target";
    }
}

