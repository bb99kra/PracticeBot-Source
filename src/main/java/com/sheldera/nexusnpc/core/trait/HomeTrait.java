/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.event.player.PlayerTeleportEvent$TeleportCause
 */
package com.sheldera.nexusnpc.core.trait;

import com.sheldera.nexusnpc.api.persistence.Persist;
import com.sheldera.nexusnpc.api.trait.Trait;
import com.sheldera.nexusnpc.api.trait.TraitName;
import com.sheldera.practicebot.x.iR;
import com.sheldera.practicebot.x.nL;
import org.bukkit.Location;
import org.bukkit.event.player.PlayerTeleportEvent;

@TraitName(value="hometrait")
public class HomeTrait
extends Trait {
    @Persist
    private int delay = -1;
    @Persist
    private double distance = -1.0;
    @Persist
    private Location location;
    @Persist
    private iR strategy = iR.TELEPORT;
    private int t;
    private static final /* synthetic */ String $e$0;

    public HomeTrait() {
        super($e$0);
    }

    public int getDelayTicks() {
        return this.delay;
    }

    public double getDistanceBlocks() {
        return this.distance;
    }

    public Location getHomeLocation() {
        return this.location == null ? null : this.location.clone();
    }

    public iR getReturnStrategy() {
        return this.strategy;
    }

    @Override
    public void run() {
        double d2;
        if (!this.npc.nv() || this.location == null || this.location.getWorld() == null || this.npc.jn().isNavigating()) {
            this.t = 0;
            return;
        }
        Location location = this.npc.nr();
        if (location == null || location.getWorld() == null) {
            this.t = 0;
            return;
        }
        boolean bl2 = location.getWorld().equals((Object)this.location.getWorld());
        double d3 = d2 = bl2 ? location.distanceSquared(this.location) : Double.POSITIVE_INFINITY;
        if (d2 < 0.01) {
            this.t = 0;
            return;
        }
        ++this.t;
        if (!(this.t <= this.delay && this.delay != -1 || this.distance != -1.0 && !(d2 >= this.distance * this.distance))) {
            if (this.strategy == iR.TELEPORT) {
                this.npc.a(this.location, PlayerTeleportEvent.TeleportCause.PLUGIN);
            } else if (this.strategy == iR.PATHFIND && bl2) {
                this.npc.jn().setTarget(this.location);
                this.npc.jn().iK().j(0.9).k(0.0).i(1.0);
            } else if (this.strategy == iR.PATHFIND) {
                this.npc.a(this.location, PlayerTeleportEvent.TeleportCause.PLUGIN);
            }
        }
    }

    public void setDelayTicks(int n2) {
        this.delay = n2;
    }

    public void setDistanceBlocks(double d2) {
        this.distance = d2;
    }

    public void setHomeLocation(Location location) {
        this.location = location == null ? null : location.clone();
        this.t = 0;
    }

    public void setReturnStrategy(iR iR2) {
        this.strategy = iR2;
    }

    static {
        $e$0 = nL.h("4FE9P1PQvH52", 1165573890);
    }
}

