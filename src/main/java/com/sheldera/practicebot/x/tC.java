/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.FluidCollisionMode
 *  org.bukkit.Location
 *  org.bukkit.World
 *  org.bukkit.block.Block
 *  org.bukkit.entity.EnderPearl
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.Player
 *  org.bukkit.entity.Projectile
 *  org.bukkit.event.EventHandler
 *  org.bukkit.event.EventPriority
 *  org.bukkit.event.Listener
 *  org.bukkit.event.entity.ProjectileHitEvent
 *  org.bukkit.event.entity.ProjectileLaunchEvent
 *  org.bukkit.event.player.PlayerTeleportEvent
 *  org.bukkit.event.player.PlayerTeleportEvent$TeleportCause
 *  org.bukkit.util.BoundingBox
 *  org.bukkit.util.RayTraceResult
 *  org.bukkit.util.Vector
 */
package com.sheldera.practicebot.x;

import com.sheldera.practicebot.PracticeBotPlugin;
import com.sheldera.practicebot.x.nM;
import com.sheldera.practicebot.x.tD;
import com.sheldera.practicebot.x.tE;
import com.sheldera.practicebot.x.tF;
import com.sheldera.practicebot.x.tG;
import com.sheldera.practicebot.x.ud;
import com.sheldera.practicebot.x.uk;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.bukkit.Bukkit;
import org.bukkit.FluidCollisionMode;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.entity.EnderPearl;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.entity.Projectile;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.ProjectileHitEvent;
import org.bukkit.event.entity.ProjectileLaunchEvent;
import org.bukkit.event.player.PlayerTeleportEvent;
import org.bukkit.util.BoundingBox;
import org.bukkit.util.RayTraceResult;
import org.bukkit.util.Vector;

public final class tC
implements Listener {
    private static final double dkV = (double)0.3f;
    private static final double dkW = 1.8;
    private static final double dkX = 0.9;
    private static final double dkY = 0.72;
    private static final double dkZ = 1.080000011920929;
    private static final long dla = 1500L;
    private static final int dlb = 200;
    private final PracticeBotPlugin dlc;
    private final Map<UUID, tF> dld = new ConcurrentHashMap<UUID, tF>();
    private final Map<UUID, tG> dle = new ConcurrentHashMap<UUID, tG>();

    public tC(PracticeBotPlugin practiceBotPlugin) {
        this.dlc = practiceBotPlugin;
    }

    @EventHandler(priority=EventPriority.MONITOR, ignoreCancelled=true)
    public void onPearlLaunch(ProjectileLaunchEvent projectileLaunchEvent) {
        Player player;
        EnderPearl enderPearl;
        Object object = projectileLaunchEvent.getEntity();
        if (!(object instanceof EnderPearl) || !((object = (enderPearl = (EnderPearl)object).getShooter()) instanceof Player) || this.aq((Entity)(player = (Player)object))) {
            return;
        }
        object = new tG(enderPearl.getLocation().clone());
        this.dle.put(enderPearl.getUniqueId(), (tG)object);
        object.aOf = this.dlc.BD().b((Entity)enderPearl, () -> this.c(enderPearl, (tG)object), () -> this.b(enderPearl, (tG)object), 1L, 1L);
    }

    @EventHandler(priority=EventPriority.MONITOR, ignoreCancelled=false)
    public void onPlayerPearlHitBot(ProjectileHitEvent projectileHitEvent) {
        if (projectileHitEvent.getEntity() instanceof EnderPearl && this.aq(projectileHitEvent.getHitEntity())) {
            projectileHitEvent.setCancelled(false);
        }
    }

    @EventHandler(priority=EventPriority.MONITOR)
    public void onPearlHit(ProjectileHitEvent projectileHitEvent) {
        Player player;
        Projectile projectile = projectileHitEvent.getEntity();
        if (!(projectile instanceof EnderPearl)) {
            return;
        }
        EnderPearl enderPearl = (EnderPearl)projectile;
        this.be(enderPearl.getUniqueId());
        projectile = enderPearl.getShooter();
        if (!(projectile instanceof Player) || !this.aq((Entity)(player = (Player)projectile))) {
            return;
        }
        this.dld.put(player.getUniqueId(), new tF(enderPearl.getLocation(), projectileHitEvent.getHitBlock(), projectileHitEvent.getHitBlockFace(), System.currentTimeMillis()));
    }

    private void a(EnderPearl enderPearl, tG tG2) {
        tE tE2;
        UUID uUID = enderPearl.getUniqueId();
        if (this.dle.get(uUID) != tG2 || !enderPearl.isValid() || enderPearl.isDead() || tG2.dlo++ >= 200) {
            this.be(uUID);
            return;
        }
        Location location = enderPearl.getLocation();
        Location location2 = tG2.dln;
        if (location2.getWorld() == null || location.getWorld() == null || !location2.getWorld().equals((Object)location.getWorld())) {
            tG2.dln = location.clone();
            return;
        }
        if (enderPearl.hasLeftShooter() && (tE2 = this.a(enderPearl, location2, location)) != null && this.dle.remove(uUID, tG2)) {
            if (tG2.aOf != null) {
                tG2.aOf.cancel();
            }
            try {
                enderPearl.hitEntity((Entity)tE2.Nq(), tE2.Nr());
            }
            catch (IllegalArgumentException | IllegalStateException runtimeException) {
                // empty catch block
            }
            return;
        }
        tG2.dln = location.clone();
    }

    private void be(UUID uUID) {
        tG tG2 = this.dle.remove(uUID);
        if (tG2 != null && tG2.aOf != null) {
            tG2.aOf.cancel();
        }
    }

    private tE a(EnderPearl enderPearl, Location location, Location location2) {
        BoundingBox boundingBox;
        if (!Bukkit.isOwnedByCurrentRegion((Location)location2, (int)1)) {
            return null;
        }
        Vector vector = location.toVector();
        Vector vector2 = location2.toVector().subtract(vector);
        double d2 = vector2.length();
        Vector vector3 = d2 > 1.0E-8 ? vector2.clone().multiply(1.0 / d2) : new Vector();
        double d3 = d2;
        if (d2 > 1.0E-8 && (boundingBox = location2.getWorld().rayTraceBlocks(location, vector3, d2, FluidCollisionMode.NEVER, true)) != null && boundingBox.getHitPosition() != null) {
            d3 = Math.sqrt(vector.distanceSquared(boundingBox.getHitPosition()));
        }
        boundingBox = enderPearl.getBoundingBox();
        double d4 = Math.max(0.125, boundingBox.getWidthX() * 0.5);
        double d5 = Math.max(0.125, boundingBox.getHeight() * 0.5);
        double d6 = Math.max(0.125, boundingBox.getWidthZ() * 0.5);
        BoundingBox boundingBox2 = BoundingBox.of((Vector)vector, (Vector)location2.toVector()).expand(d4 + 0.35, d5 + 0.35, d6 + 0.35);
        tE tE2 = null;
        double d7 = Double.MAX_VALUE;
        for (Entity entity : location2.getWorld().getNearbyEntities(boundingBox2)) {
            double d8;
            Vector vector4;
            Player player;
            if (!(entity instanceof Player) || !Bukkit.isOwnedByCurrentRegion((Entity)(player = (Player)entity)) || !this.aq((Entity)player)) continue;
            BoundingBox boundingBox3 = player.getBoundingBox().clone().expand(d4, d5, d6);
            if (boundingBox3.contains(vector)) {
                vector4 = vector;
            } else if (d3 > 1.0E-8) {
                RayTraceResult rayTraceResult = boundingBox3.rayTrace(vector, vector3, d3);
                if (rayTraceResult == null || rayTraceResult.getHitPosition() == null) continue;
                vector4 = rayTraceResult.getHitPosition();
            } else {
                if (!boundingBox3.contains(location2.toVector())) continue;
                vector4 = location2.toVector();
            }
            if (!((d8 = vector.distanceSquared(vector4)) < d7)) continue;
            d7 = d8;
            tE2 = new tE(player, vector4.clone());
        }
        return tE2;
    }

    @EventHandler(priority=EventPriority.MONITOR, ignoreCancelled=false)
    public void onPracticeBotEnderPearlTeleport(PlayerTeleportEvent playerTeleportEvent) {
        Location location;
        if (!this.dlc.Bf() || !this.dlc.Br() || playerTeleportEvent.getCause() != PlayerTeleportEvent.TeleportCause.ENDER_PEARL) {
            return;
        }
        Player player = playerTeleportEvent.getPlayer();
        if (!this.aq((Entity)player)) {
            return;
        }
        Location location2 = playerTeleportEvent.getFrom();
        Location location3 = playerTeleportEvent.getTo();
        if (location2 == null || location3 == null || location2.getWorld() == null || location3.getWorld() == null || !location2.getWorld().equals((Object)location3.getWorld())) {
            return;
        }
        tF tF2 = this.bf(player.getUniqueId());
        if (this.aQ(player)) {
            playerTeleportEvent.setCancelled(true);
            return;
        }
        playerTeleportEvent.setCancelled(false);
        if (this.dlc.Bs().xL() && (location = this.a(location2, location3, tF2)) != null) {
            location.setYaw(location3.getYaw());
            location.setPitch(location3.getPitch());
            if (location.distanceSquared(location3) > 1.0E-6) {
                playerTeleportEvent.setTo(location);
            }
        }
        this.c(player, location2, playerTeleportEvent.getTo());
    }

    @EventHandler(priority=EventPriority.MONITOR, ignoreCancelled=true)
    public void onPracticeBotPearlArrival(PlayerTeleportEvent playerTeleportEvent) {
        if (playerTeleportEvent.getCause() != PlayerTeleportEvent.TeleportCause.ENDER_PEARL || !this.aq((Entity)playerTeleportEvent.getPlayer()) || this.dlc.Bv() == null) {
            return;
        }
        this.dlc.Bv().al(playerTeleportEvent.getPlayer().getUniqueId());
    }

    @EventHandler(priority=EventPriority.MONITOR, ignoreCancelled=true)
    public void onCombatTargetTeleport(PlayerTeleportEvent playerTeleportEvent) {
        if (!this.dlc.Bf() || !this.dlc.Br()) {
            return;
        }
        Location location = playerTeleportEvent.getFrom();
        Location location2 = playerTeleportEvent.getTo();
        if (location2 == null || location2.getWorld() == null) {
            return;
        }
        if (location.getWorld() != null && location.getWorld().equals((Object)location2.getWorld()) && location.distanceSquared(location2) <= 0.0625) {
            return;
        }
        UUID uUID = playerTeleportEvent.getPlayer().getUniqueId();
        Location location3 = location2.clone();
        this.dlc.BD().c((Entity)playerTeleportEvent.getPlayer(), () -> this.dlc.BE().a(uUID, location3, System.currentTimeMillis()));
    }

    private tF bf(UUID uUID) {
        tF tF2 = this.dld.remove(uUID);
        if (tF2 == null || System.currentTimeMillis() - tF2.dlm > 1500L) {
            return null;
        }
        return tF2;
    }

    private Location a(Location location, Location location2, tF tF2) {
        tD tD2 = this.b(location, location2, tF2);
        if (tD2 != null) {
            Location location3 = this.a(location, location2, tD2);
            if (location3 != null && this.ap(location3)) {
                return location3;
            }
            Location location4 = this.d(location, location2, tD2.No());
            return location4 != null ? location4 : location2.clone();
        }
        if (this.ap(location2)) {
            return location2.clone();
        }
        Location location5 = this.t(location, location2);
        if (location5 != null) {
            return location5;
        }
        Location location6 = this.d(location, location2, Double.POSITIVE_INFINITY);
        return location6 != null ? location6 : location2.clone();
    }

    private Location d(Location location, Location location2, double d2) {
        World world = location2.getWorld();
        if (world == null || location.getWorld() == null || !world.equals((Object)location.getWorld())) {
            return null;
        }
        Vector vector = location2.toVector().subtract(location.toVector());
        for (int i2 = 47; i2 >= 5; --i2) {
            double d3 = (double)i2 / 48.0;
            Location location3 = location.clone().add(vector.clone().multiply(d3));
            if (location3.getY() > d2 || !this.ap(location3)) continue;
            location3.setYaw(location2.getYaw());
            location3.setPitch(location2.getPitch());
            return location3;
        }
        return null;
    }

    private void c(Player player, Location location, Location location2) {
        if (player == null || location == null || location2 == null || location.getWorld() == null || location2.getWorld() == null || !location.getWorld().equals((Object)location2.getWorld()) || location.distanceSquared(location2) <= 0.0625) {
            return;
        }
        Location location3 = location.clone();
        Location location4 = location2.clone();
        this.dlc.BD().b((Entity)player, () -> {
            if (!player.isValid() || player.isDead() || !this.aq((Entity)player)) {
                return;
            }
            Location location3 = player.getLocation();
            if (location3.getWorld() == null || !location3.getWorld().equals((Object)location4.getWorld())) {
                return;
            }
            if (location3.distanceSquared(location4) <= 1.0) {
                return;
            }
            Vector vector = location4.toVector().subtract(location3.toVector());
            double d2 = vector.lengthSquared();
            if (d2 <= 0.0625) {
                return;
            }
            double d3 = location3.toVector().subtract(location3.toVector()).dot(vector) / d2;
            if (d3 < 0.2) {
                player.teleportAsync(location4);
            }
        }, 1L);
    }

    private Location t(Location location, Location location2) {
        World world = location2.getWorld();
        if (world == null || location.getWorld() == null || !world.equals((Object)location.getWorld())) {
            return null;
        }
        Vector vector = location.toVector().subtract(location2.toVector());
        vector.setY(0.0);
        if (vector.lengthSquared() < 1.0E-6) {
            vector = new Vector(1.0, 0.0, 0.0);
        } else {
            vector.normalize();
        }
        Vector vector2 = new Vector(-vector.getZ(), 0.0, vector.getX());
        double[] dArray = new double[]{0.35, 0.7, 1.0, 1.35};
        double[] dArray2 = new double[]{0.0, 0.25, -0.25, 0.5, -0.5, 1.0, -1.0};
        double[][] dArrayArray = new double[][]{{1.0, 0.0}, {0.7, 0.7}, {0.7, -0.7}, {0.0, 1.0}, {0.0, -1.0}, {-0.7, 0.7}, {-0.7, -0.7}, {-1.0, 0.0}};
        for (double d2 : dArray) {
            for (double[] dArray3 : dArrayArray) {
                double d3 = location2.getX() + (vector.getX() * dArray3[0] + vector2.getX() * dArray3[1]) * d2;
                double d4 = location2.getZ() + (vector.getZ() * dArray3[0] + vector2.getZ() * dArray3[1]) * d2;
                for (double d5 : dArray2) {
                    Location location3 = new Location(world, d3, location2.getY() + d5, d4, location2.getYaw(), location2.getPitch());
                    if (!this.ap(location3)) continue;
                    return location3;
                }
            }
        }
        return null;
    }

    private tD b(Location location, Location location2, tF tF2) {
        if (location == null || location2 == null || location2.getY() <= location.getY() + 0.25) {
            return null;
        }
        tD tD2 = this.u(location, location2);
        if (tD2 != null) {
            return tD2;
        }
        tD tD3 = this.v(location, location2);
        if (tD3 != null) {
            return tD3;
        }
        if (tF2 != null && tF2.dlk != null && this.c(location, location2, tF2.dlk)) {
            return new tD(tF2.dlk, tF2.dlj);
        }
        RayTraceResult rayTraceResult = this.w(location, location2);
        if (rayTraceResult != null && rayTraceResult.getHitBlock() != null && this.c(location, location2, rayTraceResult.getHitBlock())) {
            return new tD(rayTraceResult.getHitBlock(), this.b(location2.getWorld(), rayTraceResult.getHitPosition()));
        }
        return null;
    }

    private tD u(Location location, Location location2) {
        World world = location2.getWorld();
        if (world == null || location.getWorld() == null || !world.equals((Object)location.getWorld())) {
            return null;
        }
        double d2 = location.getY() + 1.8;
        double d3 = d2 - 0.2;
        double d4 = location2.getY() + 0.35;
        if (d4 <= d3) {
            return null;
        }
        BoundingBox boundingBox = new BoundingBox(location2.getX() - 1.080000011920929, 0.0, location2.getZ() - 1.080000011920929, location2.getX() + 1.080000011920929, 1.0, location2.getZ() + 1.080000011920929);
        int n2 = this.floor(boundingBox.getMinX());
        int n3 = this.floor(boundingBox.getMaxX());
        int n4 = Math.max(world.getMinHeight(), this.floor(d3) - 1);
        int n5 = Math.min(world.getMaxHeight() - 1, this.floor(d4) + 1);
        int n6 = this.floor(boundingBox.getMinZ());
        int n7 = this.floor(boundingBox.getMaxZ());
        tD tD2 = null;
        double d5 = Double.MAX_VALUE;
        for (int i2 = n4; i2 <= n5; ++i2) {
            for (int i3 = n2; i3 <= n3; ++i3) {
                for (int i4 = n6; i4 <= n7; ++i4) {
                    Block block = world.getBlockAt(i3, i2, i4);
                    BoundingBox boundingBox2 = this.am(block);
                    if (boundingBox2 == null || !this.a(boundingBox2, boundingBox) || boundingBox2.getMaxY() < d3 || boundingBox2.getMinY() > d4 || !(boundingBox2.getMaxY() < d5)) continue;
                    d5 = boundingBox2.getMaxY();
                    Location location3 = new Location(world, location2.getX(), Math.min(boundingBox2.getMaxY(), Math.max(boundingBox2.getMinY(), location2.getY())), location2.getZ(), location2.getYaw(), location2.getPitch());
                    tD2 = new tD(block, location3);
                }
            }
        }
        return tD2;
    }

    private tD v(Location location, Location location2) {
        World world = location2.getWorld();
        if (world == null || location.getWorld() == null || !world.equals((Object)location.getWorld())) {
            return null;
        }
        double d2 = Math.min(location.getY() + 1.8, location2.getY());
        double d3 = Math.max(location.getY() + 1.8, location2.getY() + 1.8);
        BoundingBox boundingBox = new BoundingBox(location2.getX() - (double)0.3f, d2, location2.getZ() - (double)0.3f, location2.getX() + (double)0.3f, d3, location2.getZ() + (double)0.3f);
        int n2 = this.floor(boundingBox.getMinX());
        int n3 = this.floor(boundingBox.getMaxX());
        int n4 = Math.max(world.getMinHeight(), this.floor(boundingBox.getMinY()) - 1);
        int n5 = Math.min(world.getMaxHeight() - 1, this.floor(boundingBox.getMaxY()) + 1);
        int n6 = this.floor(boundingBox.getMinZ());
        int n7 = this.floor(boundingBox.getMaxZ());
        tD tD2 = null;
        double d4 = Double.MAX_VALUE;
        for (int i2 = n4; i2 <= n5; ++i2) {
            for (int i3 = n2; i3 <= n3; ++i3) {
                for (int i4 = n6; i4 <= n7; ++i4) {
                    Block block = world.getBlockAt(i3, i2, i4);
                    BoundingBox boundingBox2 = this.am(block);
                    if (boundingBox2 == null || !boundingBox2.overlaps(boundingBox) || !this.c(location, location2, block) || !(boundingBox2.getMaxY() < d4)) continue;
                    d4 = boundingBox2.getMaxY();
                    Location location3 = new Location(world, location2.getX(), Math.min(boundingBox2.getMaxY(), Math.max(boundingBox2.getMinY(), location2.getY())), location2.getZ(), location2.getYaw(), location2.getPitch());
                    tD2 = new tD(block, location3);
                }
            }
        }
        return tD2;
    }

    private boolean c(Location location, Location location2, Block block) {
        BoundingBox boundingBox = this.am(block);
        if (boundingBox == null || boundingBox.getVolume() <= 0.0) {
            return false;
        }
        double d2 = location.getY() + 1.8;
        double d3 = location2.getY();
        double d4 = location2.getY() + 1.8;
        boolean bl2 = d2 <= boundingBox.getMaxY() + 0.15 || location.getY() < boundingBox.getMinY();
        boolean bl3 = d3 >= boundingBox.getMaxY() - 0.08 || d4 > boundingBox.getMaxY() + 0.15;
        boolean bl4 = boundingBox.getMaxY() >= d2 - 0.2;
        return bl2 && bl3 && bl4;
    }

    private Location a(Location location, Location location2, tD tD2) {
        World world = location2.getWorld();
        BoundingBox boundingBox = this.am(tD2.dlf);
        if (world == null || boundingBox == null) {
            return null;
        }
        double d2 = tD2.dlg != null ? tD2.dlg.getX() : location2.getX();
        double d3 = tD2.dlg != null ? tD2.dlg.getZ() : location2.getZ();
        double d4 = boundingBox.getMinY() - 1.8 - 0.04;
        Vector vector = new Vector(location.getX() - d2, 0.0, location.getZ() - d3);
        if (vector.lengthSquared() > 1.0E-6) {
            vector.normalize();
        }
        Vector vector2 = new Vector(-vector.getZ(), 0.0, vector.getX());
        double[] dArray = new double[]{0.0, 0.35, 0.7, 1.0};
        double[] dArray2 = new double[]{0.0, 0.35, -0.35};
        double[] dArray3 = new double[]{0.0, -0.25, -0.5, -0.85, -1.25};
        for (double d5 : dArray) {
            for (double d6 : dArray2) {
                double d7 = d2 + vector.getX() * d5 + vector2.getX() * d6;
                double d8 = d3 + vector.getZ() * d5 + vector2.getZ() * d6;
                for (double d9 : dArray3) {
                    Location location3 = new Location(world, d7, d4 + d9, d8, location2.getYaw(), location2.getPitch());
                    if (!this.ap(location3)) continue;
                    return location3;
                }
            }
        }
        return null;
    }

    private RayTraceResult w(Location location, Location location2) {
        World world = location.getWorld();
        if (world == null || location2.getWorld() == null || !world.equals((Object)location2.getWorld())) {
            return null;
        }
        Vector vector = this.aq(location);
        Vector vector2 = this.aq(location2);
        Vector vector3 = vector2.clone().subtract(vector);
        double d2 = vector3.length();
        if (d2 <= 1.0E-6) {
            return null;
        }
        return world.rayTraceBlocks(this.b(world, vector), vector3.clone().normalize(), d2, FluidCollisionMode.NEVER, true);
    }

    private boolean ap(Location location) {
        World world = location.getWorld();
        if (world == null) {
            return false;
        }
        double d2 = location.getY();
        double d3 = d2 + 1.8;
        if (d2 < (double)world.getMinHeight() || d3 >= (double)world.getMaxHeight()) {
            return false;
        }
        BoundingBox boundingBox = new BoundingBox(location.getX() - (double)0.3f, d2, location.getZ() - (double)0.3f, location.getX() + (double)0.3f, d3, location.getZ() + (double)0.3f);
        int n2 = this.floor(boundingBox.getMinX());
        int n3 = this.floor(boundingBox.getMaxX());
        int n4 = this.floor(boundingBox.getMinY());
        int n5 = this.floor(boundingBox.getMaxY());
        int n6 = this.floor(boundingBox.getMinZ());
        int n7 = this.floor(boundingBox.getMaxZ());
        for (int i2 = n2; i2 <= n3; ++i2) {
            for (int i3 = n4; i3 <= n5; ++i3) {
                for (int i4 = n6; i4 <= n7; ++i4) {
                    Block block = world.getBlockAt(i2, i3, i4);
                    if (!this.b(block, boundingBox)) continue;
                    return false;
                }
            }
        }
        return true;
    }

    private boolean a(BoundingBox boundingBox, BoundingBox boundingBox2) {
        return boundingBox.getMaxX() > boundingBox2.getMinX() && boundingBox.getMinX() < boundingBox2.getMaxX() && boundingBox.getMaxZ() > boundingBox2.getMinZ() && boundingBox.getMinZ() < boundingBox2.getMaxZ();
    }

    private boolean b(Block block, BoundingBox boundingBox) {
        if (block == null || block.isPassable()) {
            return false;
        }
        try {
            BoundingBox boundingBox2 = this.am(block);
            return boundingBox2 != null && boundingBox2.getVolume() > 0.0 && boundingBox2.overlaps(boundingBox);
        }
        catch (Throwable throwable) {
            return block.getType().isSolid();
        }
    }

    private BoundingBox am(Block block) {
        if (block == null || block.isPassable()) {
            return null;
        }
        try {
            BoundingBox boundingBox = block.getBoundingBox();
            if (boundingBox != null && boundingBox.getVolume() > 0.0) {
                return boundingBox;
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        if (!block.getType().isSolid()) {
            return null;
        }
        return new BoundingBox((double)block.getX(), (double)block.getY(), (double)block.getZ(), (double)block.getX() + 1.0, (double)block.getY() + 1.0, (double)block.getZ() + 1.0);
    }

    private boolean aq(Entity entity) {
        Player player;
        block3: {
            block2: {
                if (!(entity instanceof Player)) break block2;
                player = (Player)entity;
                if (this.dlc.Br() && uk.Oa().f((Entity)player)) break block3;
            }
            return false;
        }
        ud ud2 = uk.Oa().at((Entity)player);
        return ud2 != null && this.dlc.BE() != null && this.dlc.BE().g(ud2) && ud2.o(nM.class);
    }

    private boolean aQ(Player player) {
        if (player == null || this.dlc.Bx() == null || !this.dlc.Br() || !uk.Oa().f((Entity)player)) {
            return false;
        }
        ud ud2 = uk.Oa().at((Entity)player);
        nM nM2 = ud2 == null ? null : ud2.ah(nM.class);
        return this.dlc.Bx().ae(nM2);
    }

    private Vector aq(Location location) {
        return location.toVector().add(new Vector(0.0, 0.9, 0.0));
    }

    private Location b(World world, Vector vector) {
        return new Location(world, vector.getX(), vector.getY(), vector.getZ());
    }

    private int floor(double d2) {
        return (int)Math.floor(d2);
    }

    private /* synthetic */ void b(EnderPearl enderPearl, tG tG2) {
        this.dle.remove(enderPearl.getUniqueId(), tG2);
    }

    private /* synthetic */ void c(EnderPearl enderPearl, tG tG2) {
        this.a(enderPearl, tG2);
    }
}

