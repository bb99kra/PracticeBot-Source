/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.ai.tree;

import com.sheldera.nexusnpc.api.ai.tree.Behavior;
import com.sheldera.nexusnpc.api.ai.tree.BehaviorStatus;
import com.sheldera.nexusnpc.api.ai.tree.Decorator$Builder;
import java.util.Collection;
import java.util.function.Function;
import java.util.function.Predicate;

public class Decorator
implements Behavior {
    private final Collection<Runnable> asg;
    private final Collection<Runnable> ash;
    private final Collection<Predicate<Boolean>> asi;
    private final Collection<Function<BehaviorStatus, BehaviorStatus>> asj;
    private final Behavior ask;

    Decorator(Behavior behavior, Collection<Runnable> collection, Collection<Function<BehaviorStatus, BehaviorStatus>> collection2, Collection<Predicate<Boolean>> collection3, Collection<Runnable> collection4) {
        this.ask = behavior;
        this.ash = collection;
        this.asj = collection2;
        this.asi = collection3;
        this.asg = collection4;
    }

    @Override
    public void reset() {
        for (Runnable runnable : this.asg) {
            runnable.run();
        }
        this.ask.reset();
    }

    @Override
    public BehaviorStatus run() {
        for (Runnable object : this.ash) {
            object.run();
        }
        Object object = this.ask.run();
        for (Function<BehaviorStatus, BehaviorStatus> function : this.asj) {
            object = function.apply((BehaviorStatus)((Object)object));
        }
        return object;
    }

    @Override
    public boolean shouldExecute() {
        boolean bl2 = this.ask.shouldExecute();
        for (Predicate<Boolean> predicate : this.asi) {
            bl2 = predicate.test(bl2);
        }
        return bl2;
    }

    public static Decorator$Builder e(Behavior behavior) {
        return new Decorator$Builder(behavior);
    }
}

