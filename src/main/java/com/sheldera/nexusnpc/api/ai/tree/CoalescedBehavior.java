/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.ai.tree;

import com.sheldera.nexusnpc.api.ai.tree.Behavior;
import com.sheldera.nexusnpc.api.ai.tree.BehaviorStatus;
import java.util.List;

public class CoalescedBehavior
implements Behavior {
    private final List<Behavior> asb;

    public CoalescedBehavior(List<Behavior> list) {
        this.asb = list;
    }

    @Override
    public void reset() {
        for (Behavior behavior : this.asb) {
            behavior.reset();
        }
    }

    @Override
    public BehaviorStatus run() {
        for (Behavior behavior : this.asb) {
            BehaviorStatus behaviorStatus = behavior.run();
            if (behaviorStatus != BehaviorStatus.FAILURE && behaviorStatus != BehaviorStatus.RESET_AND_REMOVE) continue;
            return behaviorStatus;
        }
        return BehaviorStatus.SUCCESS;
    }

    @Override
    public boolean shouldExecute() {
        for (Behavior behavior : this.asb) {
            if (!behavior.shouldExecute()) continue;
            return true;
        }
        return false;
    }
}

