/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.Location
 */
package com.sheldera.nexusnpc.api.ai.goals;

import com.sheldera.nexusnpc.api.ai.goals.MoveToGoal;
import com.sheldera.nexusnpc.api.ai.tree.Behavior;
import com.sheldera.nexusnpc.api.ai.tree.BehaviorStatus;
import com.sheldera.nexusnpc.api.npc.NPC;
import java.util.List;
import java.util.stream.Collectors;
import org.bukkit.Location;

public class FollowPathGoal
implements Behavior {
    private int apO;
    private final NPC apP;
    private final List<MoveToGoal> apQ;

    public FollowPathGoal(NPC nPC, List<MoveToGoal> list) {
        this.apP = nPC;
        this.apQ = list;
    }

    @Override
    public void reset() {
        this.apP.jn().cancelNavigation();
        this.apO = 0;
    }

    @Override
    public BehaviorStatus run() {
        BehaviorStatus behaviorStatus;
        if (this.apO >= this.apQ.size()) {
            return BehaviorStatus.SUCCESS;
        }
        if (!this.apP.jn().isNavigating()) {
            this.setPath();
        }
        if ((behaviorStatus = this.apQ.get(this.apO).run()) == BehaviorStatus.SUCCESS) {
            ++this.apO;
            this.setPath();
            return BehaviorStatus.RUNNING;
        }
        return behaviorStatus;
    }

    private void setPath() {
        if (this.apO >= this.apQ.size()) {
            return;
        }
        this.apQ.get(this.apO).shouldExecute();
    }

    @Override
    public boolean shouldExecute() {
        return !this.apP.jn().isNavigating() && this.apQ != null;
    }

    public static FollowPathGoal b(NPC nPC, List<MoveToGoal> list) {
        return new FollowPathGoal(nPC, list);
    }

    public static FollowPathGoal c(NPC nPC, List<Location> list) {
        return new FollowPathGoal(nPC, list.stream().map(location -> new MoveToGoal(nPC, (Location)location)).collect(Collectors.toList()));
    }
}

