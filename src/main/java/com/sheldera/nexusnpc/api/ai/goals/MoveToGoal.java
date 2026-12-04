/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 */
package com.sheldera.nexusnpc.api.ai.goals;

import com.sheldera.nexusnpc.api.ai.event.CancelReason;
import com.sheldera.nexusnpc.api.ai.tree.Behavior;
import com.sheldera.nexusnpc.api.ai.tree.BehaviorStatus;
import com.sheldera.nexusnpc.api.npc.NPC;
import org.bukkit.Location;

public class MoveToGoal
implements Behavior {
    private boolean apR;
    private final NPC apS;
    private CancelReason aps;
    private final Location apT;

    public MoveToGoal(NPC nPC, Location location) {
        this.apS = nPC;
        this.apT = location;
    }

    @Override
    public void reset() {
        this.apS.jn().cancelNavigation();
        this.aps = null;
        this.apR = false;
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
        boolean bl2;
        boolean bl3 = bl2 = !this.apS.jn().isNavigating() && this.apT != null;
        if (bl2) {
            this.apS.jn().setTarget(this.apT);
            this.apS.jn().iK().a(cancelReason -> {
                this.apR = true;
                this.aps = cancelReason;
            });
        }
        return bl2;
    }
}

