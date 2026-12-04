/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.astar;

import com.sheldera.nexusnpc.api.astar.AStarGoal;
import com.sheldera.nexusnpc.api.astar.AStarNode;
import com.sheldera.nexusnpc.api.astar.AStarStorage;

public class AStarMachine$AStarState<T extends AStarNode> {
    final AStarGoal<T> atc;
    final T atd;
    final AStarStorage ate;

    AStarMachine$AStarState(AStarGoal<T> aStarGoal, T t2, AStarStorage aStarStorage) {
        this.atc = aStarGoal;
        this.atd = t2;
        this.ate = aStarStorage;
    }

    public T jR() {
        return (T)this.ate.jR();
    }

    public boolean isEmpty() {
        return this.ate.jR() == null;
    }
}

