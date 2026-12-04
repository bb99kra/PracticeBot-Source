/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.ai.tree;

import com.sheldera.nexusnpc.api.ai.tree.Behavior;
import com.sheldera.nexusnpc.api.ai.tree.BehaviorStatus;

public class InverterDecorator
implements Behavior {
    private final Behavior asq;

    public InverterDecorator(Behavior behavior) {
        this.asq = behavior;
    }

    @Override
    public void reset() {
        this.asq.reset();
    }

    @Override
    public BehaviorStatus run() {
        BehaviorStatus behaviorStatus = this.asq.run();
        switch (behaviorStatus) {
            case SUCCESS: {
                return BehaviorStatus.FAILURE;
            }
            case FAILURE: {
                return BehaviorStatus.SUCCESS;
            }
        }
        return behaviorStatus;
    }

    @Override
    public boolean shouldExecute() {
        return this.asq.shouldExecute();
    }
}

