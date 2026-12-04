/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.ai.tree;

import com.sheldera.nexusnpc.api.ai.tree.Behavior;
import com.sheldera.nexusnpc.api.ai.tree.BehaviorStatus;
import com.sheldera.nexusnpc.api.ai.tree.StatusMapper$1;
import java.util.function.Supplier;

public class StatusMapper
implements Behavior {
    private final Supplier<BehaviorStatus> asS;
    private final Behavior asT;

    private StatusMapper(Behavior behavior, Supplier<BehaviorStatus> supplier) {
        this.asT = behavior;
        this.asS = supplier;
    }

    @Override
    public void reset() {
        this.asT.reset();
    }

    @Override
    public BehaviorStatus run() {
        return this.asS.get();
    }

    @Override
    public boolean shouldExecute() {
        return this.asT.shouldExecute();
    }

    public static StatusMapper c(Behavior behavior, Supplier<BehaviorStatus> supplier) {
        return new StatusMapper(behavior, supplier);
    }

    public static Behavior g(Behavior behavior) {
        return new StatusMapper$1(behavior);
    }
}

