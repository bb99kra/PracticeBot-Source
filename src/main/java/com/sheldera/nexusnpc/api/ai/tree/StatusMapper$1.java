/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.ai.tree;

import com.sheldera.nexusnpc.api.ai.tree.Behavior;
import com.sheldera.nexusnpc.api.ai.tree.BehaviorStatus;

class StatusMapper$1
implements Behavior {
    final /* synthetic */ Behavior asU;

    StatusMapper$1(Behavior behavior) {
        this.asU = behavior;
    }

    @Override
    public void reset() {
        this.asU.reset();
    }

    @Override
    public BehaviorStatus run() {
        BehaviorStatus behaviorStatus = this.asU.run();
        switch (behaviorStatus) {
            case FAILURE: 
            case SUCCESS: {
                return BehaviorStatus.RESET_AND_REMOVE;
            }
        }
        return behaviorStatus;
    }

    @Override
    public boolean shouldExecute() {
        return this.asU.shouldExecute();
    }
}

