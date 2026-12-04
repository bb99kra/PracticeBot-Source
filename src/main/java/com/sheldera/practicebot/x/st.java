/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.Material
 *  org.bukkit.World
 *  org.bukkit.entity.EnderCrystal
 *  org.bukkit.entity.EnderPearl
 *  org.bukkit.entity.Player
 *  org.bukkit.util.Vector
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.qQ;
import com.sheldera.practicebot.x.qT;
import com.sheldera.practicebot.x.rl;
import com.sheldera.practicebot.x.sR;
import com.sheldera.practicebot.x.sb;
import com.sheldera.practicebot.x.se;
import com.sheldera.practicebot.x.sp;
import com.sheldera.practicebot.x.sr;
import com.sheldera.practicebot.x.su;
import com.sheldera.practicebot.x.sv;
import com.sheldera.practicebot.x.ud;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.entity.EnderCrystal;
import org.bukkit.entity.EnderPearl;
import org.bukkit.entity.Player;
import org.bukkit.util.Vector;

public final class st {
    private static final long cWW = 110L;
    private static final double cWX = 0.65;
    private static final int cWY = 24;
    private static final int cWZ = 12;
    private final rl cXa;

    public st(rl rl2) {
        this.cXa = rl2;
    }

    private boolean a(Player player, Player player2, sR sR2, long l2, String string, double d2) {
        boolean bl2;
        boolean bl3 = bl2 = sR2 != null && (sR2.ddR || sR2.ddu || sR2.daG || sR2.daC || sR2.dai > 1800L || this.cXa.g(player, sR2));
        if (!bl2 && player2 != null) {
            bl2 = player2.getHealth() <= 6.0 || d2 >= 24.0;
        }
        return this.cXa.b(player, string, bl2);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public boolean c(ud ud2, Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        Location location;
        Vector vector;
        Location location2;
        if (!this.a(sR2, qQ2, l2)) {
            return false;
        }
        if (this.c(sR2, qQ2, l2)) {
            return false;
        }
        if (this.l(sR2, l2)) {
            return false;
        }
        if (this.d(player, player2, sR2)) {
            return false;
        }
        Location location3 = player.getLocation();
        double d2 = location3.distance(location2 = player2.getLocation());
        if (d2 < 3.0) {
            return false;
        }
        boolean bl2 = sR2.dai > 1400L || this.cXa.a(player, player2, sR2, d2) || this.g(player, sR2);
        sr sr2 = sp.s(qQ2);
        if (!bl2 && d2 < sr2.KY()) {
            return false;
        }
        if (!this.a(player, player2, sR2, l2, "pearl-engage", d2)) {
            return false;
        }
        if (this.t(player, player2, qQ2, sR2, l2)) {
            return false;
        }
        if (this.d(player, player2, qQ2, sR2, l2)) {
            return false;
        }
        if (!player2.isOnGround() && this.v1(player2) > 2.0) {
            if (!this.g(qQ2)) {
                return false;
            }
            se se2 = this.d(player.getEyeLocation(), player2);
            if (se2 == null || se2.cVg || !se2.cVd && !(se2.cVc <= 0.65)) return false;
            vector = this.a(se2.cVb, sr2);
            location = player2.getLocation().add(0.0, 1.0, 0.0);
        } else {
            int n2 = Math.max(3, Math.min(20, (int)Math.round(d2 / 1.5) + 2));
            Location location4 = this.cXa.r(player2, n2);
            Location location5 = location4 == null ? location2.clone() : location4.clone().subtract(0.0, 1.0, 0.0);
            Vector vector2 = location5.toVector().subtract(location2.toVector()).multiply(sr2.KZ());
            Location location6 = location2.clone().add(vector2);
            Vector vector3 = location6.toVector().subtract(location3.toVector());
            vector3.setY(0);
            if (vector3.lengthSquared() < 0.01) {
                return false;
            }
            vector3.normalize();
            double d3 = qQ2.Hs() == qT.EASY ? 3.2 : 2.7;
            Location location7 = location6.clone().subtract(vector3.clone().multiply(d3));
            double d4 = sr2.La();
            if (d4 > 0.0) {
                double d5 = (this.cXa.Ib().nextDouble() * 2.0 - 1.0) * d4;
                Vector vector4 = new Vector(-vector3.getZ(), 0.0, vector3.getX()).multiply(d5);
                location7.add(vector4);
            }
            if ((location = this.a(player.getWorld(), location7, location7.getY() - 1.0)) == null) {
                return false;
            }
            if (!bl2 && Math.abs(location.getY() - location3.getY()) > 6.0) {
                return false;
            }
            if (this.cXa.h(location3, location) < 4.0) {
                return false;
            }
            vector = this.p(player.getEyeLocation(), location);
            if (vector == null) {
                vector = this.q(player.getEyeLocation(), location);
            }
        }
        if (vector != null && this.p(vector)) return this.a(ud2, player, player2, qQ2, sR2, location, vector);
        return false;
    }

    public boolean d(Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        sb sb2;
        boolean bl2;
        if (player == null || player2 == null || !player.isValid() || !player2.isValid() || player.isDead() || player2.isDead()) {
            return false;
        }
        if (!player.getWorld().equals((Object)player2.getWorld())) {
            return false;
        }
        double d2 = player.getLocation().distance(player2.getLocation());
        boolean bl3 = bl2 = d2 <= 7.5 || this.q(sR2, l2);
        if (!bl2) {
            return false;
        }
        double d3 = this.a(player, player2, qQ2, sR2, l2);
        if (this.k(qQ2) && (sb2 = this.b(player, player2, qQ2, sR2, l2)) != null && this.a(qQ2, sR2, player2, l2, 120L) && this.a(sb2, d3, player, player2, qQ2, sR2, l2)) {
            return true;
        }
        boolean bl4 = this.a(player, player2, qQ2, sR2, l2, 120L);
        if (this.q(sR2, l2) && bl4) {
            return true;
        }
        if (d3 > 2.25 && bl4) {
            return true;
        }
        return this.d(sR2, qQ2, l2) && d2 <= 4.75 && this.a(player, player2, qQ2) > 4.0;
    }

    public boolean a(qQ qQ2, sR sR2, Player player, long l2, long l3) {
        if (sR2.dbS || sR2.dbT || sR2.daB || sR2.dbC) {
            return true;
        }
        long l4 = Math.max(110L, this.a(qQ2, this.y1(player)));
        return l2 + l3 - sR2.dbK >= l4;
    }

    public boolean a(Player player, Player player2, qQ qQ2, sR sR2, long l2, long l3) {
        if ((sR2.daB || sR2.daJ || sR2.dbC || l2 < sR2.deh) && this.g(player, player2, qQ2, sR2, l2)) {
            return true;
        }
        if (this.h(player, player2, qQ2, sR2, l2)) {
            long l4 = this.b(qQ2, this.y1(player2));
            return l2 + l3 - sR2.cZv >= l4;
        }
        if (!this.i(player, player2, qQ2, sR2, l2)) {
            return false;
        }
        long l5 = this.a(qQ2, this.y1(player2));
        return l2 + l3 - sR2.cZu >= l5;
    }

    public boolean d(ud ud2, Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        su su22;
        if (!this.a(sR2, qQ2, l2)) {
            return false;
        }
        if (this.c(sR2, qQ2, l2)) {
            return false;
        }
        if (this.l(sR2, l2)) {
            return false;
        }
        if (this.t(player, player2, qQ2, sR2, l2)) {
            return false;
        }
        Location location = player.getLocation();
        Location location2 = player2.getLocation();
        World world = player.getWorld();
        Vector vector = location.toVector().subtract(location2.toVector());
        vector.setY(0);
        if (vector.lengthSquared() < 0.01) {
            vector = new Vector(1, 0, 0);
        }
        vector.normalize();
        sr sr2 = sp.s(qQ2);
        HashMap<sv, su> hashMap = new HashMap<sv, su>();
        for (double d2 = 10.0; d2 <= sr2.Le(); d2 += 2.0) {
            for (double d3 = -90.0; d3 <= 90.0; d3 += sr2.Lf()) {
                double d4;
                Vector vector2 = this.d(vector.clone(), Math.toRadians(d3));
                Location location3 = location.clone().add(vector2.multiply(d2));
                Location location4 = this.a(world, location3, location3.getY() - 1.0);
                if (location4 == null || (d4 = this.h(location4, location2)) < 7.0) continue;
                double d5 = Math.abs(location4.getY() - location.getY()) * 0.45;
                double d6 = Math.abs(d2 - 15.0) * 0.12;
                double d7 = d4 - d5 - d6;
                sv sv2 = new sv(location4.getBlockX(), location4.getBlockY(), location4.getBlockZ());
                su su3 = (su)hashMap.get(sv2);
                if (su3 != null && !(d7 > su3.Li())) continue;
                hashMap.put(sv2, new su(location4.clone(), d7, d7));
            }
        }
        if (hashMap.isEmpty()) {
            return false;
        }
        ArrayList arrayList = new ArrayList(hashMap.values());
        arrayList.sort(Comparator.comparingDouble(su::Li).reversed());
        ArrayList<su> arrayList2 = new ArrayList<su>();
        for (su su22 : arrayList) {
            if (arrayList2.size() >= 24) break;
            boolean bl2 = !this.o(player2.getEyeLocation(), su22.Lh().clone().add(0.0, 1.0, 0.0));
            arrayList2.add(su22.au(su22.Li() + (bl2 ? 4.0 : 0.0)));
        }
        arrayList2.sort(Comparator.comparingDouble(su::Dk).reversed());
        Location location5 = null;
        su22 = null;
        double d8 = -1.7976931348623157E308;
        int n2 = 0;
        for (su su4 : arrayList2) {
            if (n2++ >= 12) break;
            Vector vector3 = this.p(player.getEyeLocation(), su4.Lh());
            if (vector3 == null || !(su4.Dk() > d8)) continue;
            d8 = su4.Dk();
            location5 = su4.Lh();
            su22 = vector3;
        }
        if (location5 == null || su22 == null) {
            return false;
        }
        return this.a(ud2, player, player2, qQ2, sR2, location5, (Vector)su22);
    }

    public boolean e(ud ud2, Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        boolean bl2;
        boolean bl3;
        double d2;
        if (!this.g(qQ2)) {
            return false;
        }
        if (this.k(qQ2) && sR2 != null && (sR2.dbS || sR2.dbT || sR2.dci > l2 || sR2.dbK > 0L && l2 - sR2.dbK <= 900L)) {
            return false;
        }
        if (!this.a(sR2, qQ2, l2)) {
            return false;
        }
        if (!this.F(player2)) {
            return false;
        }
        if (this.c(sR2, qQ2, l2)) {
            return false;
        }
        if (sR2.dbw) {
            return false;
        }
        if (sR2.daC) {
            return false;
        }
        if (l2 - sR2.cZL < 1000L) {
            return false;
        }
        if (!this.k(player, Material.ENDER_PEARL)) {
            return false;
        }
        if (!this.k(player, Material.MACE)) {
            return false;
        }
        if (player2.isOnGround()) {
            return false;
        }
        double d3 = this.v1(player2);
        double d4 = player2.getLocation().getY();
        double d5 = d4 - (d2 = player.getLocation().getY());
        boolean bl4 = d5 >= 2.0;
        boolean bl5 = bl3 = d3 >= 3.0;
        if (!bl4 && !bl3) {
            return false;
        }
        Location location = player2.getLocation();
        Location location2 = player.getLocation();
        double d6 = location2.distance(location);
        double d7 = this.h(location2, location);
        if (d6 < 2.0 || d6 > 40.0) {
            return false;
        }
        if (!this.a(player, player2, sR2, l2, "air-mace", d6)) {
            return false;
        }
        if (this.q(player, player2, qQ2, sR2, l2)) {
            return false;
        }
        if (this.t(player, player2, qQ2, sR2, l2)) {
            return false;
        }
        double d8 = player2.getVelocity().getY();
        boolean bl6 = d8 > 0.1;
        boolean bl7 = d8 < -0.1;
        boolean bl8 = bl2 = d5 >= 2.0;
        if (!bl6 && !bl7 && !bl2 && d3 < 4.0) {
            return false;
        }
        se se2 = this.d(player.getEyeLocation(), player2);
        if (se2 == null) {
            return false;
        }
        if (se2.cVg) {
            return false;
        }
        if (!se2.cVd && se2.cVc > 1.5) {
            return false;
        }
        Vector vector = this.a(se2.cVb, sp.s(qQ2));
        if (vector == null || !this.p(vector)) {
            return false;
        }
        long l3 = sR2.cZL;
        if (!this.a(ud2, player, player2, qQ2, sR2, player2.getLocation().add(0.0, 1.0, 0.0), vector)) {
            return false;
        }
        if (sR2.cZL <= l3) {
            return true;
        }
        sR2.daC = true;
        sR2.daD = l2;
        sR2.daE = player2.getUniqueId();
        sR2.daF = 5;
        sR2.daG = true;
        sR2.cZN = 0L;
        sR2.ddS = 0L;
        sR2.ddT = true;
        return true;
    }

    public double n(qQ qQ2) {
        return sp.s(qQ2).KY();
    }

    public int o(qQ qQ2) {
        return sp.s(qQ2).Lg();
    }

    private Vector a(Vector vector, sr sr2) {
        if (vector == null || sr2 == null) {
            return vector;
        }
        double d2 = sr2.La() * 2.2;
        if (d2 <= 0.0) {
            return vector.clone();
        }
        double d3 = (this.cXa.Ib().nextDouble() * 2.0 - 1.0) * Math.toRadians(d2);
        return this.d(vector.clone(), d3);
    }

    public boolean g(Player player, sR sR2) {
        return this.cXa.g(player, sR2);
    }

    public boolean a(sR sR2, qQ qQ2, long l2) {
        return this.cXa.a(sR2, qQ2, l2);
    }

    public boolean c(sR sR2, qQ qQ2, long l2) {
        return this.cXa.c(sR2, qQ2, l2);
    }

    public boolean l(sR sR2, long l2) {
        return this.cXa.l(sR2, l2);
    }

    public boolean d(Player player, Player player2, sR sR2) {
        return this.cXa.d(player, player2, sR2);
    }

    public boolean t(Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        return this.cXa.t(player, player2, qQ2, sR2, l2);
    }

    public double v1(Player player) {
        return this.cXa.v1(player);
    }

    public boolean g(qQ qQ2) {
        return this.cXa.g(qQ2);
    }

    public se d(Location location, Player player) {
        return this.cXa.d(location, player);
    }

    public int a(Player player, qQ qQ2, long l2, int n2) {
        return this.cXa.a(player, qQ2, l2, n2);
    }

    public boolean a(ud ud2, Player player, Player player2, qQ qQ2, sR sR2, Location location, Vector vector) {
        return this.cXa.a(ud2, player, player2, qQ2, sR2, location, vector);
    }

    public boolean q(sR sR2, long l2) {
        return this.cXa.q(sR2, l2);
    }

    public double a(Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        return this.cXa.a(player, player2, qQ2, sR2, l2);
    }

    public boolean k(qQ qQ2) {
        return this.cXa.k(qQ2);
    }

    public sb b(Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        return this.cXa.b(player, player2, qQ2, sR2, l2);
    }

    public boolean a(sb sb2, double d2, Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        return this.cXa.a(sb2, d2, player, player2, qQ2, sR2, l2);
    }

    public boolean d(sR sR2, qQ qQ2, long l2) {
        return this.cXa.d(sR2, qQ2, l2);
    }

    public double a(Player player, Player player2, qQ qQ2) {
        return this.cXa.a(player, player2, qQ2);
    }

    public boolean y1(Player player) {
        return this.cXa.y1(player);
    }

    public long a(qQ qQ2, boolean bl2) {
        return this.cXa.a(qQ2, bl2);
    }

    public boolean g(Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        return this.cXa.g(player, player2, qQ2, sR2, l2);
    }

    public boolean h(Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        return this.cXa.h(player, player2, qQ2, sR2, l2);
    }

    public boolean i(Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        return this.cXa.i(player, player2, qQ2, sR2, l2);
    }

    public long b(qQ qQ2, boolean bl2) {
        return this.cXa.b(qQ2, bl2);
    }

    public boolean k(Player player, Material material) {
        return this.cXa.k(player, material);
    }

    public Vector d(Vector vector, double d2) {
        return this.cXa.d(vector, d2);
    }

    public Location a(World world, Location location, double d2) {
        return this.cXa.a(world, location, d2);
    }

    public boolean o(Location location, Location location2) {
        return this.cXa.o(location, location2);
    }

    public Vector p(Location location, Location location2) {
        return this.cXa.p(location, location2);
    }

    public EnderCrystal a(Player player, qQ qQ2) {
        return this.cXa.a(player, qQ2);
    }

    public boolean a(Player player, Material ... materialArray) {
        return this.cXa.a(player, materialArray);
    }

    public void a(ud ud2, Player player, Location location, sR sR2) {
        this.cXa.a(ud2, player, location, sR2);
    }

    public void a(sR sR2, qQ qQ2, long l2, EnderPearl enderPearl) {
        this.cXa.a(sR2, qQ2, l2, enderPearl);
    }

    public boolean p(Vector vector) {
        return this.cXa.p(vector);
    }

    public Vector q(Location location, Location location2) {
        return this.cXa.q(location, location2);
    }

    public boolean F(Player player) {
        return this.cXa.F(player);
    }

    public boolean q(Player player, Player player2, qQ qQ2, sR sR2, long l2) {
        return this.cXa.q(player, player2, qQ2, sR2, l2);
    }

    public double h(Location location, Location location2) {
        return this.cXa.h(location, location2);
    }
}

