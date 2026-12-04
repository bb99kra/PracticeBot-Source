/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.entity.Entity
 *  org.bukkit.entity.Player
 *  org.bukkit.util.Vector
 */
package com.sheldera.practicebot.npc.nexus;

import com.sheldera.nexusnpc.api.ai.AbstractPathStrategy;
import com.sheldera.nexusnpc.api.ai.EntityTarget;
import com.sheldera.nexusnpc.api.ai.NavigatorParameters;
import com.sheldera.nexusnpc.api.ai.TargetType;
import com.sheldera.nexusnpc.api.ai.event.CancelReason;
import com.sheldera.practicebot.x.ht;
import com.sheldera.practicebot.x.lc;
import com.sheldera.practicebot.x.nM;
import java.util.concurrent.ThreadLocalRandom;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.bukkit.util.Vector;

final class NexusNavigator$MaceGroundTargetStrategy
extends AbstractPathStrategy
implements EntityTarget {
    private static final double TARGET_MARGIN = 0.5;
    private static final double RETARGET_DISTANCE_SQUARED = 1.0;
    private final Entity entity;
    private final NavigatorParameters parameters;
    private final Player target;
    private final int retargetJitterTicks = ThreadLocalRandom.current().nextInt(5);
    private ht navigator;
    private Location pathTarget;
    private int ticksSincePathRefresh;

    NexusNavigator$MaceGroundTargetStrategy(Entity entity, Player player, NavigatorParameters navigatorParameters) {
        super(TargetType.ENTITY);
        this.entity = entity;
        this.target = player;
        this.parameters = navigatorParameters;
    }

    @Override
    public Location getCurrentDestination() {
        Location location = lc.getDestination(this.entity);
        return location != null ? location : (this.pathTarget != null ? this.pathTarget.clone() : this.target.getLocation());
    }

    @Override
    public Iterable<Vector> getPath() {
        return this.navigator == null ? null : this.navigator.getPath();
    }

    @Override
    public Entity getTarget() {
        return this.target;
    }

    @Override
    public Location getTargetAsLocation() {
        return this.target.getLocation();
    }

    @Override
    public boolean isAggressive() {
        return false;
    }

    boolean targets(Player player) {
        return player != null && this.target.getUniqueId().equals(player.getUniqueId());
    }

    @Override
    public void stop() {
        if (this.navigator != null) {
            this.navigator.stop();
            this.navigator = null;
        }
    }

    @Override
    public boolean update() {
        boolean bl2;
        if (!nM.al(this.target)) {
            this.setCancelReason(CancelReason.TARGET_DIED);
            return true;
        }
        if (this.target.getWorld() != this.entity.getWorld()) {
            this.setCancelReason(CancelReason.TARGET_MOVED_WORLD);
            return true;
        }
        Location location = this.entity.getLocation();
        Location location2 = this.target.getLocation();
        double d2 = location.getX() - location2.getX();
        double d3 = location.getZ() - location2.getZ();
        if (Math.abs(location.getY() - location2.getY()) < 1.0 && d2 * d2 + d3 * d3 <= 0.25) {
            this.stop();
            this.pathTarget = location2.clone();
            this.ticksSincePathRefresh = 0;
            return false;
        }
        ++this.ticksSincePathRefresh;
        boolean bl3 = this.entity.isOnGround() && Math.abs(this.entity.getVelocity().getY()) < 0.08;
        double d4 = d2 * d2 + d3 * d3;
        int n2 = (d4 <= 64.0 ? 10 : (d4 <= 400.0 ? 16 : 24)) + this.retargetJitterTicks;
        boolean bl4 = bl2 = this.pathTarget == null || this.pathTarget.getWorld() != location2.getWorld() || this.pathTarget.distanceSquared(location2) >= 1.0;
        if (this.navigator == null || bl3 && this.ticksSincePathRefresh >= n2 && bl2) {
            this.refreshPath(location2);
        }
        if (this.navigator == null) {
            return false;
        }
        boolean bl5 = this.navigator.update();
        CancelReason cancelReason = this.navigator.getCancelReason();
        if (bl5 || cancelReason == CancelReason.STUCK) {
            if (bl3 && this.ticksSincePathRefresh >= n2) {
                this.refreshPath(location2);
            }
            return false;
        }
        if (cancelReason != null) {
            this.setCancelReason(cancelReason);
            return true;
        }
        return false;
    }

    private void refreshPath(Location location) {
        this.stop();
        this.pathTarget = location.clone();
        this.navigator = lc.getTargetNavigator(this.entity, this.pathTarget, this.parameters);
        this.ticksSincePathRefresh = 0;
    }
}

