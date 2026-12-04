/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.ai.tree;

import com.sheldera.nexusnpc.api.ai.tree.Behavior;
import com.sheldera.nexusnpc.api.ai.tree.BehaviorStatus;

public class TimerDecorator
implements Behavior {
    private final int asZ;
    private int ticks;
    private final Behavior ata;

    private TimerDecorator(Behavior behavior, int n2) {
        this.asZ = n2;
        this.ata = behavior;
    }

    @Override
    public void reset() {
        this.ticks = 0;
        this.ata.reset();
    }

    @Override
    public BehaviorStatus run() {
        if (++this.ticks >= this.asZ) {
            return BehaviorStatus.FAILURE;
        }
        return this.ata.run();
    }

    @Override
    public boolean shouldExecute() {
        return this.ata.shouldExecute();
    }

    public static TimerDecorator b(Behavior behavior, int n2) {
        return new TimerDecorator(behavior, n2);
    }
}

