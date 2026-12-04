/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.ai.tree;

import com.sheldera.nexusnpc.api.ai.tree.Behavior;
import com.sheldera.nexusnpc.api.ai.tree.BehaviorStatus;
import com.sheldera.nexusnpc.api.ai.tree.Composite;
import java.util.Collection;

public class ParallelComposite
extends Composite {
    public ParallelComposite(Collection<Behavior> collection) {
        super(collection);
    }

    @Override
    public BehaviorStatus run() {
        if (this.ase.isEmpty()) {
            return BehaviorStatus.SUCCESS;
        }
        this.jH();
        return BehaviorStatus.RUNNING;
    }

    @Override
    public boolean shouldExecute() {
        return true;
    }
}

