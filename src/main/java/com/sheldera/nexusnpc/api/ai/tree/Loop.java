/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.ai.tree;

import com.sheldera.nexusnpc.api.ai.tree.Behavior;
import com.sheldera.nexusnpc.api.ai.tree.BehaviorStatus;
import java.util.function.Supplier;

public class Loop
implements Behavior {
    private final Supplier<Boolean> ass;
    private final Behavior ast;

    public Loop(Behavior behavior, Supplier<Boolean> supplier) {
        this.ast = behavior;
        this.ass = supplier;
    }

    @Override
    public void reset() {
        this.ast.reset();
    }

    @Override
    public BehaviorStatus run() {
        BehaviorStatus behaviorStatus = this.ast.run();
        if (behaviorStatus == BehaviorStatus.SUCCESS) {
            this.ast.reset();
            if (this.ass.get().booleanValue() && this.ast.shouldExecute()) {
                return BehaviorStatus.RUNNING;
            }
        }
        return behaviorStatus;
    }

    @Override
    public boolean shouldExecute() {
        return this.ast.shouldExecute();
    }

    public static Loop a(Behavior behavior, Supplier<Boolean> supplier) {
        return new Loop(behavior, supplier);
    }
}

