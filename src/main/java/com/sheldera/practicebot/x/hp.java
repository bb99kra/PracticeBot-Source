/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.ai.event.CancelReason;
import com.sheldera.nexusnpc.api.astar.pathfinder.Path;

public interface hp {
    default public void cancel() {
    }

    public Path pJ();

    public CancelReason pK();
}

