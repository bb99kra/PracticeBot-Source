/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.Location
 *  org.bukkit.Material
 *  org.bukkit.entity.EnderCrystal
 *  org.bukkit.entity.EnderPearl
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.Player
 *  org.bukkit.projectiles.ProjectileSource
 *  org.bukkit.util.BoundingBox
 *  org.bukkit.util.RayTraceResult
 *  org.bukkit.util.Vector
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.x.qQ;
import com.sheldera.practicebot.x.qi;
import com.sheldera.practicebot.x.rl;
import com.sheldera.practicebot.x.sR;
import com.sheldera.practicebot.x.sc;
import com.sheldera.practicebot.x.sp;
import com.sheldera.practicebot.x.sr;
import com.sheldera.practicebot.x.ud;
import java.util.Objects;
import java.util.UUID;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.entity.EnderCrystal;
import org.bukkit.entity.EnderPearl;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.projectiles.ProjectileSource;
import org.bukkit.util.BoundingBox;
import org.bukkit.util.RayTraceResult;
import org.bukkit.util.Vector;

public final class ss {
    private static final double cWR = 4.5;
    private static final long cWS = 8000L;
    private static final long cWT = 100L;
    private static final long cWU = 90L;
    private final rl cWV;

    public ss(rl rl2) {
        this.cWV = rl2;
    }

    public boolean a(sR sR2, qQ qQ2, long l2) {
        if (sR2 == null || qQ2 == null || !this.cWV.Ik().f(qQ2)) {
            return false;
        }
        this.k(sR2, l2);
        return !sR2.ddu && !sR2.ddR && l2 >= sR2.ddy;
    }

    public void a(sR sR2, long l2, long l3) {
        if (sR2 == null) {
            return;
        }
        long l4 = l2 + Math.max(0L, l3);
        sR2.ddP = Math.max(sR2.ddP, l4);
    }

    public void j(sR sR2, long l2) {
        if (sR2 == null) {
            return;
        }
        this.cWV.p(sR2);
        sR2.ddJ = true;
        sR2.ddK = l2;
        this.a(sR2, l2, 100L);
    }

    public void j(sR sR2) {
        if (sR2 == null) {
            return;
        }
        sR2.ddJ = false;
        sR2.ddK = 0L;
    }

    public void b(sR sR2, qQ qQ2, long l2) {
        this.cWV.p(sR2);
        sR2.ddy = l2 + sp.r(qQ2);
        sR2.ddu = true;
        sR2.ddv = l2;
        sR2.cZL = l2;
        this.j(sR2);
        sR2.ddQ = l2 + 90L;
        this.a(sR2, l2, 90L);
        sR2.ddR = true;
        sR2.ddU = null;
    }

    public void a(sR sR2, qQ qQ2, long l2, EnderPearl enderPearl) {
        ProjectileSource projectileSource;
        this.b(sR2, qQ2, l2);
        sR2.ddU = enderPearl != null ? enderPearl.getUniqueId() : null;
        ProjectileSource projectileSource2 = projectileSource = enderPearl == null ? null : enderPearl.getShooter();
        if (projectileSource instanceof Player) {
            Player player = (Player)projectileSource;
            player.setCooldown(Material.ENDER_PEARL, Math.max(player.getCooldown(Material.ENDER_PEARL), 20));
        }
    }

    public void k(sR sR2) {
        if (sR2 == null) {
            return;
        }
        sR2.ddu = false;
        sR2.ddR = false;
        sR2.ddU = null;
        sR2.ddv = 0L;
    }

    public void k(sR sR2, long l2) {
        if (!sR2.ddu && !sR2.ddR) {
            return;
        }
        if (sR2.ddU != null) {
            Entity entity = Bukkit.getEntity((UUID)sR2.ddU);
            if (entity == null) {
                this.k(sR2);
                return;
            }
            if (Bukkit.isOwnedByCurrentRegion((Entity)entity) && (entity.isDead() || !entity.isValid())) {
                this.k(sR2);
                return;
            }
        } else if (sR2.ddv <= 0L || l2 - sR2.ddv > 250L) {
            this.k(sR2);
            return;
        }
        if (l2 - sR2.ddv > 8000L) {
            this.k(sR2);
        }
    }

    public boolean l(sR sR2, long l2) {
        if (sR2 == null) {
            return false;
        }
        this.k(sR2, l2);
        if (sR2.ddJ) {
            if (sR2.ddK <= 0L || l2 - sR2.ddK > 100L) {
                this.j(sR2);
            } else {
                return true;
            }
        }
        return l2 < sR2.ddP || l2 < sR2.ddQ;
    }

    public boolean a(sR sR2, qQ qQ2, long l2, boolean bl2) {
        if (!this.cWV.Ik().f(qQ2)) {
            return true;
        }
        return !this.a(sR2, qQ2, l2);
    }

    public boolean c(sR sR2, qQ qQ2, long l2) {
        return this.a(sR2, qQ2, l2, false);
    }

    public boolean m(sR sR2, long l2) {
        if (sR2 == null) {
            return false;
        }
        this.k(sR2, l2);
        return sR2.ddu || sR2.ddR;
    }

    public boolean n(sR sR2, long l2) {
        return this.l(sR2, l2);
    }

    public EnderCrystal U(Player player) {
        return this.a(player, null);
    }

    public EnderCrystal a(Player player, qQ qQ2) {
        EnderCrystal enderCrystal = null;
        double d2 = Double.MAX_VALUE;
        if (!Bukkit.isOwnedByCurrentRegion((Location)player.getLocation(), (int)1)) {
            return null;
        }
        for (Entity entity : player.getNearbyEntities(6.0, 6.0, 6.0)) {
            if (!(entity instanceof EnderCrystal)) continue;
            EnderCrystal enderCrystal2 = (EnderCrystal)entity;
            if (!Bukkit.isOwnedByCurrentRegion((Entity)entity) || enderCrystal2.isDead()) continue;
            Location location = enderCrystal2.getLocation();
            double d3 = player.getEyeLocation().distance(location);
            if (!(d3 <= 4.5) || !(d3 < d2) || qQ2 != null && !this.cWV.Im().a(player, location, qQ2) || !this.j(player, location) || !this.cWV.Im().n(player.getEyeLocation(), location)) continue;
            d2 = d3;
            enderCrystal = enderCrystal2;
        }
        return enderCrystal;
    }

    private boolean j(Player player, Location location) {
        if (player == null || location == null) {
            return false;
        }
        double d2 = this.cWV.h(player.getLocation(), location);
        double d3 = location.getY() - player.getLocation().getY();
        if (d2 < 1.25 && d3 > -0.75 && d3 < 2.05) {
            return false;
        }
        double d4 = this.c(player, location, this.cWV.In().c(location, player));
        return this.cWV.a(player, d4, 0.0).Jh();
    }

    private double c(Player player, Location location, double d2) {
        Location location2 = player.getLocation();
        double d3 = Math.max(0.0, d2) * 1.35 + (d2 > 0.0 ? 0.5 : 0.0);
        double d4 = this.cWV.h(location2, location);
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

    public int V(Player player) {
        int n2 = 0;
        if (!Bukkit.isOwnedByCurrentRegion((Location)player.getLocation(), (int)1)) {
            return n2;
        }
        for (Entity entity : player.getNearbyEntities(6.0, 6.0, 6.0)) {
            if (!(entity instanceof EnderCrystal)) continue;
            EnderCrystal enderCrystal = (EnderCrystal)entity;
            if (!Bukkit.isOwnedByCurrentRegion((Entity)entity) || enderCrystal.isDead()) continue;
            Location location = enderCrystal.getLocation();
            double d2 = player.getEyeLocation().distance(location);
            if (!(d2 <= 4.5) || !this.cWV.Im().n(player.getEyeLocation(), location)) continue;
            ++n2;
        }
        return n2;
    }

    public int a(Player player, long l2, int n2) {
        return this.a(player, null, l2, n2);
    }

    public int a(Player player, qQ qQ2, long l2, int n2) {
        EnderCrystal enderCrystal;
        if (player == null || n2 <= 0) {
            return 0;
        }
        int n3 = 0;
        EnderCrystal enderCrystal2 = null;
        for (int i2 = 0; i2 < n2 && (enderCrystal = this.a(player, qQ2)) != null && enderCrystal.isValid() && !enderCrystal.isDead() && (enderCrystal2 == null || !enderCrystal2.getUniqueId().equals(enderCrystal.getUniqueId()) || n3 <= 0) && this.cWV.Ip().a(player, Material.END_CRYSTAL); ++n3, ++i2) {
            sR sR2 = this.cWV.Ii().ar(player.getUniqueId());
            this.cWV.a(null, player, enderCrystal, sR2);
            player.attack((Entity)enderCrystal);
            player.swingMainHand();
            enderCrystal2 = enderCrystal;
        }
        return n3;
    }

    public boolean a(ud ud2, Player player, Player player2, qQ qQ2, sR sR2, Location location, Vector vector) {
        EnderPearl enderPearl;
        boolean bl2;
        UUID uUID;
        sc sc2;
        long l2 = System.currentTimeMillis();
        if (player == null || sR2 == null || qQ2 == null || location == null || !player.isValid() || player.isDead() || !this.a(sR2, qQ2, l2)) {
            this.ae(sR2);
            return false;
        }
        if (!(player2 == null || player2.isValid() && !player2.isDead() && player.getWorld().equals((Object)player2.getWorld()))) {
            this.ae(sR2);
            return false;
        }
        if (this.cWV.t(player, player2, qQ2, sR2, l2)) {
            this.ae(sR2);
            return false;
        }
        sc sc3 = sc2 = sR2 != null && sR2.daM != null && player2 != null && player2.getUniqueId().equals(sR2.daO) ? sR2.daM : this.cWV.k(player, player2, qQ2, sR2, l2);
        if (sc2.Kv()) {
            this.ae(sR2);
            return false;
        }
        if (vector == null || !this.cWV.Io().p(vector)) {
            this.ae(sR2);
            return false;
        }
        UUID uUID2 = uUID = player2 == null ? null : player2.getUniqueId();
        if (this.a(sR2, location, uUID, l2)) {
            location = sR2.ddL.clone();
            vector = sR2.ddM.clone();
        } else {
            sR2.ddL = location.clone();
            sR2.ddM = vector.clone();
            sR2.ddN = uUID;
            sR2.ddO = l2 + 850L;
        }
        boolean bl3 = player2 != null && !player2.isOnGround() && this.cWV.v1(player2) > 1.5;
        boolean bl4 = bl2 = bl3 ? this.cWV.a(player.getEyeLocation(), vector, player2) : this.cWV.b(player.getEyeLocation(), vector, location);
        if (!bl2) {
            this.ae(sR2);
            return false;
        }
        EnderCrystal enderCrystal = this.a(player, vector, qQ2);
        if (enderCrystal != null) {
            this.j(sR2, l2);
            this.cWV.a(ud2, player, enderCrystal, sR2);
            long l3 = this.cWV.b(qQ2, player2 != null && this.cWV.y1(player2));
            if (l2 - sR2.cZv >= l3 && this.cWV.Ip().a(player, Material.NETHERITE_SWORD, Material.DIAMOND_SWORD, Material.END_CRYSTAL)) {
                player.attack((Entity)enderCrystal);
                player.swingMainHand();
                sR2.cZv = l2;
                this.cWV.d(qQ2, sR2);
            }
            return true;
        }
        if (!this.cWV.Ip().a(player, Material.ENDER_PEARL)) {
            this.ae(sR2);
            return false;
        }
        sr sr2 = sp.s(qQ2);
        boolean bl5 = this.cWV.a(ud2, player, vector, sR2, sr2.Lb(), sr2.Lc(), sr2.Ld());
        if (!bl5) {
            this.j(sR2, l2);
            return true;
        }
        this.j(sR2);
        float[] fArray = this.cWV.Ij().ao(player.getUniqueId());
        if (fArray != null) {
            fArray[0] = player.getLocation().getYaw();
            fArray[1] = player.getLocation().getPitch();
        }
        if ((enderPearl = (EnderPearl)player.launchProjectile(EnderPearl.class, vector)) == null || !enderPearl.isValid()) {
            this.ae(sR2);
            return false;
        }
        player.swingMainHand();
        this.a(sR2, qQ2, l2, enderPearl);
        this.af(sR2);
        this.cWV.a(ud2, player, player2, sR2);
        return true;
    }

    private boolean a(sR sR2, Location location, UUID uUID, long l2) {
        return sR2.ddL != null && sR2.ddM != null && l2 <= sR2.ddO && Objects.equals(sR2.ddN, uUID) && sR2.ddL.getWorld() != null && location.getWorld() != null && sR2.ddL.getWorld().equals((Object)location.getWorld()) && sR2.ddL.distanceSquared(location) <= 36.0;
    }

    private void ae(sR sR2) {
        this.j(sR2);
        this.af(sR2);
    }

    private void af(sR sR2) {
        if (sR2 == null) {
            return;
        }
        sR2.ddL = null;
        sR2.ddM = null;
        sR2.ddN = null;
        sR2.ddO = 0L;
    }

    private EnderCrystal a(Player player, Vector vector, qQ qQ2) {
        if (player == null || vector == null || vector.lengthSquared() < 1.0E-8 || !Bukkit.isOwnedByCurrentRegion((Location)player.getLocation(), (int)1)) {
            return null;
        }
        Location location = player.getEyeLocation();
        Vector vector2 = vector.clone().normalize();
        EnderCrystal enderCrystal = null;
        double d2 = Double.MAX_VALUE;
        for (Entity entity : player.getNearbyEntities(5.0, 5.0, 5.0)) {
            double d3;
            BoundingBox boundingBox;
            RayTraceResult rayTraceResult;
            EnderCrystal enderCrystal2;
            if (!(entity instanceof EnderCrystal) || (enderCrystal2 = (EnderCrystal)entity).isDead() || !enderCrystal2.isValid() || !Bukkit.isOwnedByCurrentRegion((Entity)enderCrystal2)) continue;
            Location location2 = enderCrystal2.getLocation();
            if (qQ2 != null && !this.cWV.Im().a(player, location2, qQ2) || !this.cWV.Im().n(location, location2) || !this.j(player, location2) || (rayTraceResult = (boundingBox = enderCrystal2.getBoundingBox().clone().expand(0.18)).rayTrace(location.toVector(), vector2, 4.5)) == null || rayTraceResult.getHitPosition() == null || !((d3 = Math.sqrt(location.toVector().distanceSquared(rayTraceResult.getHitPosition()))) < d2)) continue;
            d2 = d3;
            enderCrystal = enderCrystal2;
        }
        return enderCrystal;
    }

    public void c(Player player, sR sR2, long l2) {
        this.k(sR2, l2);
    }

    public void v0(Player player) {
        if (player == null || !player.isValid() || player.isDead()) {
            return;
        }
        if (this.cWV.u1(player)) {
            return;
        }
        if (qi.h0(player)) {
            if (!this.cWV.Ip().a(player, Material.NETHERITE_SWORD)) {
                this.cWV.Ip().a(player, Material.DIAMOND_SWORD);
            }
            return;
        }
        sR sR2 = this.cWV.Ii().ar(player.getUniqueId());
        if (this.ab(sR2, System.currentTimeMillis())) {
            return;
        }
        if (!this.cWV.Ip().a(player, Material.TOTEM_OF_UNDYING)) {
            this.cWV.Ip().a(player, Material.END_CRYSTAL);
        }
    }

    public void x1(Player player) {
        this.cWV.Ia().BD().b((Entity)player, () -> {
            if (player == null || !player.isValid() || player.isDead()) {
                return;
            }
            this.v0(player);
        }, 1L);
    }

    public void i(Player player, sR sR2, long l2) {
        if (player == null || sR2 == null || !player.isValid() || player.isDead()) {
            return;
        }
        if (this.ab(sR2, l2)) {
            return;
        }
        this.v0(player);
    }

    private boolean ab(sR sR2, long l2) {
        return sR2 != null && (sR2.dao || sR2.daB || sR2.daJ || sR2.dbC || sR2.dbB != null || sR2.dbs || sR2.daC || sR2.daG || this.cWV.r(sR2, l2) || sR2.ddJ || this.l(sR2, l2) || sR2.dbS || sR2.dbT);
    }

    public boolean a(ud ud2, Player player, Location location, sR sR2, long l2) {
        Location location2 = player.getEyeLocation();
        Vector vector = location.toVector().subtract(location2.toVector());
        double d2 = vector.length();
        if (d2 < 1.0) {
            return false;
        }
        vector.normalize();
        if (!Bukkit.isOwnedByCurrentRegion((Location)player.getLocation(), (int)1)) {
            return false;
        }
        for (Entity entity : player.getNearbyEntities(8.0, 8.0, 8.0)) {
            double d3;
            Location location3;
            Vector vector2;
            double d4;
            if (!(entity instanceof EnderCrystal)) continue;
            EnderCrystal enderCrystal = (EnderCrystal)entity;
            if (!Bukkit.isOwnedByCurrentRegion((Entity)entity) || enderCrystal.isDead() || !((d4 = (vector2 = (location3 = enderCrystal.getLocation()).toVector().subtract(location2.toVector())).normalize().dot(vector)) > 0.7) || !((d3 = location2.distance(location3)) < d2 + 2.0) || !(d3 <= 4.5) || !this.cWV.Im().n(location2, location3) || !this.j(player, location3)) continue;
            this.j(sR2, l2);
            this.cWV.a(ud2, player, enderCrystal, sR2);
            if (!this.cWV.Ip().a(player, Material.END_CRYSTAL)) {
                this.j(sR2);
                return false;
            }
            this.cWV.Ia().BD().b((Entity)player, () -> {
                if (Bukkit.isOwnedByCurrentRegion((Entity)enderCrystal) && enderCrystal.isValid() && !enderCrystal.isDead()) {
                    if (!this.j(player, enderCrystal.getLocation()) || !this.cWV.Ip().a(player, Material.END_CRYSTAL)) {
                        this.j(sR2);
                        return;
                    }
                    this.cWV.a(ud2, player, enderCrystal, sR2);
                    player.attack((Entity)enderCrystal);
                    player.swingMainHand();
                }
                sR2.cZv = System.currentTimeMillis();
                this.cWV.d((qQ)null, sR2);
            }, 1L);
            return true;
        }
        return false;
    }
}

