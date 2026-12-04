/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 *  org.bukkit.entity.Entity
 */
package com.sheldera.nexusnpc.api.ai.goals;

import com.sheldera.nexusnpc.api.ai.event.CancelReason;
import com.sheldera.nexusnpc.api.ai.goals.TargetNearbyEntityGoal$Builder;
import com.sheldera.nexusnpc.api.ai.tree.Behavior;
import com.sheldera.nexusnpc.api.ai.tree.BehaviorStatus;
import com.sheldera.nexusnpc.api.npc.NPC;
import java.util.List;
import java.util.function.Function;
import org.bukkit.Location;
import org.bukkit.entity.Entity;

public class TargetNearbyEntityGoal
implements Behavior {
    private final boolean apU;
    private final Function<Entity, Boolean> filter;
    private boolean apR;
    private final NPC apV;
    private final double apW;
    private CancelReason aps;
    private Entity apX;

    TargetNearbyEntityGoal(NPC nPC, boolean bl2, double d2, Function<Entity, Boolean> function) {
        this.apV = nPC;
        this.filter = function;
        this.apU = bl2;
        this.apW = d2;
    }

    @Override
    public void reset() {
        this.apV.jn().cancelNavigation();
        this.apX = null;
        this.apR = false;
        this.aps = null;
    }

    @Override
    public BehaviorStatus run() {
        if (this.apR) {
            return this.aps == null ? BehaviorStatus.SUCCESS : BehaviorStatus.FAILURE;
        }
        return BehaviorStatus.RUNNING;
    }

    @Override
    public boolean shouldExecute() {
        if (!this.apV.nv()) {
            return false;
        }
        List list = this.apV.jw().getNearbyEntities(this.apW, this.apW, this.apW);
        this.apX = null;
        Location location = this.apV.jw().getLocation();
        Location location2 = new Location(null, 0.0, 0.0, 0.0);
        list.sort((entity, entity2) -> Double.compare(entity.getLocation(location2).distanceSquared(location), entity2.getLocation(location2).distanceSquared(location)));
        for (Entity entity3 : list) {
            if (!this.filter.apply(entity3).booleanValue()) continue;
            this.apX = entity3;
            break;
        }
        if (this.apX != null) {
            this.apV.jn().b(this.apX, this.apU);
            this.apV.jn().iK().a(cancelReason -> {
                this.aps = cancelReason;
                this.apR = true;
            });
            return true;
        }
        return false;
    }

    public static TargetNearbyEntityGoal$Builder aa(NPC nPC) {
        return new TargetNearbyEntityGoal$Builder(nPC);
    }
}

