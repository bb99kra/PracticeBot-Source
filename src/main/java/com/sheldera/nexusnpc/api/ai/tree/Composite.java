/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Lists
 */
package com.sheldera.nexusnpc.api.ai.tree;

import com.google.common.collect.Lists;
import com.sheldera.nexusnpc.api.ai.tree.Behavior;
import com.sheldera.nexusnpc.api.ai.tree.BehaviorStatus;
import com.sheldera.nexusnpc.api.ai.tree.ParallelBehavior;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

public abstract class Composite
implements Behavior {
    private final List<Behavior> asc;
    private final List<Behavior> asd = Lists.newArrayListWithCapacity((int)0);
    protected final List<Behavior> ase = Lists.newArrayListWithCapacity((int)0);

    public Composite(Behavior ... behaviorArray) {
        this(Arrays.asList(behaviorArray));
    }

    public Composite(Collection<Behavior> collection) {
        this.asc = Lists.newArrayList(collection);
        Iterator<Behavior> iterator = this.asc.iterator();
        while (iterator.hasNext()) {
            Behavior behavior = iterator.next();
            if (!(behavior instanceof ParallelBehavior)) continue;
            this.asd.add(behavior);
            iterator.remove();
        }
    }

    public void a(Behavior behavior) {
        this.asc.add(behavior);
    }

    public List<Behavior> jG() {
        return this.asc;
    }

    public void b(Behavior behavior) {
        this.asc.remove(behavior);
    }

    @Override
    public void reset() {
        if (this.ase.size() > 0) {
            for (Behavior behavior : this.ase) {
                this.c(behavior);
            }
            this.ase.clear();
        }
    }

    @Override
    public boolean shouldExecute() {
        return this.asc.size() > 0;
    }

    protected void c(Behavior behavior) {
        if (behavior == null) {
            return;
        }
        behavior.reset();
    }

    protected void jH() {
        for (Behavior behavior : this.asd) {
            this.d(behavior);
        }
        Iterator<Behavior> iterator = this.ase.iterator();
        while (iterator.hasNext()) {
            Behavior behavior;
            behavior = iterator.next();
            BehaviorStatus behaviorStatus = behavior.run();
            switch (behaviorStatus) {
                case RESET_AND_REMOVE: {
                    this.asc.remove(behavior);
                }
                case FAILURE: 
                case SUCCESS: {
                    iterator.remove();
                    this.c(behavior);
                    break;
                }
            }
        }
    }

    private void d(Behavior behavior) {
        if (behavior.shouldExecute() && !this.ase.contains(behavior)) {
            this.ase.add(behavior);
        }
    }
}

