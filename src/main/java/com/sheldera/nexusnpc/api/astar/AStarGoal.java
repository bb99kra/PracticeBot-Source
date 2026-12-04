/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.astar;

import com.sheldera.nexusnpc.api.astar.AStarNode;

public interface AStarGoal<T extends AStarNode> {
    public float a(T var1, T var2);

    public float a(T var1);

    public float b(T var1);

    public boolean c(T var1);
}

