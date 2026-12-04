/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.ai.tree;

import com.sheldera.nexusnpc.api.ai.tree.Behavior;
import com.sheldera.nexusnpc.api.ai.tree.BehaviorStatus;
import com.sheldera.nexusnpc.api.ai.tree.Decorator;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.function.Function;
import java.util.function.Predicate;

public class Decorator$Builder {
    private Collection<Runnable> asg = Collections.emptyList();
    private Collection<Runnable> ash = Collections.emptyList();
    private Collection<Predicate<Boolean>> asi = Collections.emptyList();
    private Collection<Function<BehaviorStatus, BehaviorStatus>> asj = Collections.emptyList();
    private final Behavior asl;

    Decorator$Builder(Behavior behavior) {
        this.asl = behavior;
    }

    public Decorator jI() {
        return new Decorator(this.asl, this.ash, this.asj, this.asi, this.asg);
    }

    public Decorator$Builder c(Runnable runnable) {
        if (this.ash == Collections.EMPTY_LIST) {
            this.ash = new ArrayList<Runnable>();
        }
        this.ash.add(runnable);
        return this;
    }

    public Decorator$Builder d(Runnable runnable) {
        if (this.asg == Collections.EMPTY_LIST) {
            this.asg = new ArrayList<Runnable>();
        }
        this.asg.add(runnable);
        return this;
    }

    public Decorator$Builder a(Predicate<Boolean> predicate) {
        if (this.asi == Collections.EMPTY_LIST) {
            this.asi = new ArrayList<Predicate<Boolean>>();
        }
        this.asi.add(predicate);
        return this;
    }

    public Decorator$Builder g(Function<BehaviorStatus, BehaviorStatus> function) {
        if (this.asj == Collections.EMPTY_LIST) {
            this.asj = new ArrayList<Function<BehaviorStatus, BehaviorStatus>>();
        }
        this.asj.add(function);
        return this;
    }
}

