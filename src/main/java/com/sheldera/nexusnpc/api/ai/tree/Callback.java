/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.ai.tree;

import com.sheldera.nexusnpc.api.ai.tree.Behavior;
import com.sheldera.nexusnpc.api.ai.tree.BehaviorStatus;
import java.util.function.Consumer;

public class Callback
implements Behavior {
    private final Consumer<BehaviorStatus> arY;
    private final Behavior arZ;

    private Callback(Behavior behavior, Consumer<BehaviorStatus> consumer) {
        this.arZ = behavior;
        this.arY = consumer;
    }

    @Override
    public void reset() {
        this.arZ.reset();
    }

    @Override
    public BehaviorStatus run() {
        BehaviorStatus behaviorStatus = this.arZ.run();
        switch (behaviorStatus) {
            case FAILURE: 
            case SUCCESS: 
            case RESET_AND_REMOVE: {
                this.arY.accept(behaviorStatus);
            }
        }
        return behaviorStatus;
    }

    @Override
    public boolean shouldExecute() {
        return this.arZ.shouldExecute();
    }

    public static Callback a(Behavior behavior, Consumer<BehaviorStatus> consumer) {
        return new Callback(behavior, consumer);
    }
}

