/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Bukkit
 *  org.bukkit.Location
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.Projectile
 *  org.bukkit.event.EventHandler
 *  org.bukkit.event.entity.EntityDamageByEntityEvent
 *  org.bukkit.event.player.PlayerTeleportEvent$TeleportCause
 */
package com.sheldera.nexusnpc.core.trait;

import com.sheldera.nexusnpc.api.NexusCoreAPI;
import com.sheldera.nexusnpc.api.ai.flocking.Flocker;
import com.sheldera.nexusnpc.api.ai.flocking.RadiusNPCFlock;
import com.sheldera.nexusnpc.api.ai.flocking.SeparationBehavior;
import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.nexusnpc.api.util.SpigotUtil;
import com.sheldera.practicebot.x.gw;
import com.sheldera.practicebot.x.lp;
import com.sheldera.practicebot.x.nL;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Projectile;
import org.bukkit.event.EventHandler;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.player.PlayerTeleportEvent;

@TraitName(value="followtrait")
public class FollowTrait
extends Trait {
    private Entity entity;
    private Flocker flock;
    private volatile Location followingLocation;
    @Persist
    private UUID followingUUID;
    private Location lastNavigationTarget;
    @Persist
    private double margin = -1.0;
    @Persist
    private boolean protect;
    private final AtomicBoolean snapshotPending = new AtomicBoolean();
    private int snapshotTicks;
    private static final /* synthetic */ String $e$0;

    public FollowTrait() {
        super($e$0);
    }

    private void cancelNavigationIfActive() {
        if (SpigotUtil.oF() && this.npc.jn().isNavigating() && this.followingUUID != null) {
            this.npc.jn().cancelNavigation();
        } else if (this.npc.jn().isNavigating() && this.entity != null && this.npc.jn().iJ() != null && this.entity == this.npc.jn().iJ().getTarget()) {
            this.npc.jn().cancelNavigation();
        }
        this.lastNavigationTarget = null;
    }

    public void follow(Entity entity) {
        this.cancelNavigationIfActive();
        this.followingUUID = entity == null ? null : entity.getUniqueId();
        this.entity = entity;
        this.followingLocation = null;
        this.snapshotPending.set(false);
        this.snapshotTicks = 0;
    }

    public Entity getFollowing() {
        return this.entity;
    }

    public double getFollowingMargin() {
        return this.margin;
    }

    public UUID getFollowingUUID() {
        return this.followingUUID;
    }

    public boolean isActive() {
        return this.npc.nv() && this.entity != null;
    }

    public boolean isEnabled() {
        return this.followingUUID != null;
    }

    public boolean isProtecting() {
        return this.protect;
    }

    @Override
    public void onDespawn() {
        this.flock = null;
        this.lastNavigationTarget = null;
        this.snapshotPending.set(false);
    }

    @EventHandler
    private void onEntityDamage(EntityDamageByEntityEvent entityDamageByEntityEvent) {
        Entity entity;
        if (!this.protect || this.followingUUID == null || !entityDamageByEntityEvent.getEntity().getUniqueId().equals(this.followingUUID)) {
            return;
        }
        Entity entity2 = entityDamageByEntityEvent.getDamager();
        if (entity2 instanceof Projectile && (entity = (Projectile)entity2).getShooter() instanceof Entity) {
            entity2 = (Entity)entity.getShooter();
        }
        entity = entity2;
        Entity entity3 = this.npc.jw();
        if (entity3 == null) {
            return;
        }
        if (SpigotUtil.oF()) {
            NexusCoreAPI.in().a(entity, () -> {
                Location location = entity.getLocation().clone();
                NexusCoreAPI.in().a(entity3, () -> {
                    if (!this.npc.nv()) {
                        return;
                    }
                    if (NexusCoreAPI.in().i(entity)) {
                        this.npc.jn().b(entity, true);
                    } else if (this.npc.nr() != null && this.npc.nr().getWorld() == location.getWorld()) {
                        this.npc.jn().setTarget(location);
                    }
                });
            });
            return;
        }
        NexusCoreAPI.in().a(entity3, () -> {
            if (this.npc.nv()) {
                this.npc.jn().b(entity, true);
            }
        });
    }

    @Override
    public void onSpawn() {
        if (!SpigotUtil.oF()) {
            this.flock = new Flocker(this.npc, new RadiusNPCFlock(4.0, 4), new SeparationBehavior(1.0));
        }
    }

    @Override
    public void run() {
        if (SpigotUtil.oF()) {
            this.runRegionSafe();
            return;
        }
        if (this.entity == null || !this.entity.isValid()) {
            if (this.followingUUID == null) {
                return;
            }
            this.entity = Bukkit.getPlayer((UUID)this.followingUUID);
            if (this.entity == null) {
                this.entity = lp.r(this.followingUUID);
            }
            if (this.entity == null) {
                return;
            }
        }
        if (!this.isActive()) {
            return;
        }
        if (!this.npc.jw().getWorld().equals((Object)this.entity.getWorld())) {
            if (gw.FOLLOW_ACROSS_WORLDS.asBoolean()) {
                this.npc.a(this.entity.getLocation(), PlayerTeleportEvent.TeleportCause.PLUGIN);
            }
            return;
        }
        if (!this.npc.jn().isNavigating()) {
            this.npc.jn().b(this.entity, false);
            if (this.margin > 0.0) {
                this.npc.jn().iK().j(this.margin);
            }
        } else {
            this.flock.run();
        }
    }

    private void runRegionSafe() {
        double d2;
        Location location;
        Entity entity;
        if (this.followingUUID == null || !this.npc.nv()) {
            return;
        }
        if (this.entity == null) {
            this.entity = Bukkit.getPlayer((UUID)this.followingUUID);
            if (this.entity == null) {
                this.entity = Bukkit.getEntity((UUID)this.followingUUID);
            }
        }
        if ((entity = this.entity) != null && entity.isValid() && entity.getUniqueId().equals(this.followingUUID) && NexusCoreAPI.in().i(entity)) {
            this.runSameRegionFollow(entity);
            return;
        }
        if (entity != null && (--this.snapshotTicks <= 0 || this.followingLocation == null) && this.snapshotPending.compareAndSet(false, true)) {
            this.snapshotTicks = 4;
            if (NexusCoreAPI.in().b(entity, () -> {
                try {
                    if (!entity.isValid() || !entity.getUniqueId().equals(this.followingUUID)) {
                        this.entity = null;
                        this.followingLocation = null;
                        return;
                    }
                    this.followingLocation = entity.getLocation().clone();
                }
                finally {
                    this.snapshotPending.set(false);
                }
            }) == null) {
                this.snapshotPending.set(false);
                this.entity = null;
            }
        }
        if ((location = this.followingLocation) == null || location.getWorld() == null) {
            return;
        }
        Location location2 = this.npc.nr();
        if (location2 == null || location2.getWorld() == null) {
            return;
        }
        if (location2.getWorld() != location.getWorld()) {
            if (gw.FOLLOW_ACROSS_WORLDS.asBoolean()) {
                this.npc.a(location, PlayerTeleportEvent.TeleportCause.PLUGIN);
                this.lastNavigationTarget = null;
            }
            return;
        }
        double d3 = d2 = this.margin > 0.0 ? this.margin : 1.5;
        if (location2.distanceSquared(location) <= d2 * d2) {
            if (this.npc.jn().isNavigating()) {
                this.npc.jn().cancelNavigation();
            }
            this.lastNavigationTarget = null;
            return;
        }
        if (this.lastNavigationTarget == null || this.lastNavigationTarget.getWorld() != location.getWorld() || this.lastNavigationTarget.distanceSquared(location) >= 1.0 || !this.npc.jn().isNavigating()) {
            Location location3 = location.clone();
            this.npc.jn().setTarget(location3);
            this.npc.jn().iK().j(d2);
            this.lastNavigationTarget = location3;
        }
    }

    private void runSameRegionFollow(Entity entity) {
        boolean bl2;
        double d2;
        Location location = entity.getLocation();
        Location location2 = this.npc.nr();
        if (location2 == null || location2.getWorld() == null || location.getWorld() == null) {
            return;
        }
        this.followingLocation = location.clone();
        this.snapshotPending.set(false);
        this.snapshotTicks = 4;
        if (location2.getWorld() != location.getWorld()) {
            if (gw.FOLLOW_ACROSS_WORLDS.asBoolean()) {
                this.npc.a(location, PlayerTeleportEvent.TeleportCause.PLUGIN);
            }
            this.lastNavigationTarget = null;
            return;
        }
        double d3 = d2 = this.margin > 0.0 ? this.margin : 1.5;
        if (location2.distanceSquared(location) <= d2 * d2) {
            if (this.npc.jn().isNavigating()) {
                this.npc.jn().cancelNavigation();
            }
            this.lastNavigationTarget = null;
            return;
        }
        boolean bl3 = bl2 = this.npc.jn().isNavigating() && this.npc.jn().iJ() != null && entity.equals((Object)this.npc.jn().iJ().getTarget());
        if (!bl2) {
            this.npc.jn().b(entity, false);
            this.npc.jn().iK().j(d2);
        }
        this.lastNavigationTarget = null;
    }

    public void setFollowingMargin(double d2) {
        this.margin = d2;
        this.cancelNavigationIfActive();
    }

    public void setProtect(boolean bl2) {
        this.protect = bl2;
        this.cancelNavigationIfActive();
    }

    static {
        $e$0 = nL.h("f6fCoY65HWpK3u0=", 32943423);
    }
}

