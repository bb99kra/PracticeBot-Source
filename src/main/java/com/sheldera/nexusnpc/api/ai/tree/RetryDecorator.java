/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.ai.tree;

import com.sheldera.nexusnpc.api.ai.tree.Behavior;
import com.sheldera.nexusnpc.api.ai.tree.BehaviorStatus;

public class RetryDecorator
implements Behavior {
    private final int asx;
    private int asy;
    private final Behavior asz;

    private RetryDecorator(Behavior behavior, int n2) {
        this.asx = n2;
        this.asz = behavior;
    }

    @Override
    public void reset() {
        this.asy = 0;
        this.asz.reset();
    }

    @Override
    public BehaviorStatus run() {
        BehaviorStatus behaviorStatus = this.asz.run();
        if (behaviorStatus == BehaviorStatus.FAILURE && (this.asx < 0 || ++this.asy < this.asx)) {
            this.reset();
            return BehaviorStatus.RUNNING;
        }
        return behaviorStatus;
    }

    @Override
    public boolean shouldExecute() {
        return this.asz.shouldExecute();
    }

    public static RetryDecorator a(Behavior behavior, int n2) {
        return new RetryDecorator(behavior, n2);
    }

    public static RetryDecorator f(Behavior behavior) {
        return RetryDecorator.a(behavior, -1);
    }
}

