/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.ai.tree;

import com.sheldera.nexusnpc.api.ai.tree.Behavior;
import com.sheldera.nexusnpc.api.ai.tree.BehaviorStatus;

public class TimeoutDecorator
implements Behavior {
    private final Behavior asW;
    private final int asX;
    private int asY;

    public TimeoutDecorator(Behavior behavior, int n2) {
        this.asW = behavior;
        this.asX = n2;
    }

    @Override
    public void reset() {
        this.asW.reset();
        this.asY = 0;
    }

    @Override
    public BehaviorStatus run() {
        if (this.asY >= this.asX) {
            this.asW.reset();
            return BehaviorStatus.FAILURE;
        }
        ++this.asY;
        BehaviorStatus behaviorStatus = this.asW.run();
        if (behaviorStatus != BehaviorStatus.RUNNING) {
            this.asY = 0;
        }
        return behaviorStatus;
    }

    @Override
    public boolean shouldExecute() {
        return this.asW.shouldExecute();
    }
}

