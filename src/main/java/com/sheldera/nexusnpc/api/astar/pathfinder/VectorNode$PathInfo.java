/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.astar.pathfinder;

import com.sheldera.nexusnpc.api.ai.NavigatorParameters;
import com.sheldera.nexusnpc.api.astar.pathfinder.BlockSource;
import com.sheldera.nexusnpc.api.astar.pathfinder.VectorGoal;

class VectorNode$PathInfo {
    final BlockSource awg;
    final VectorGoal awh;
    final NavigatorParameters awi;

    VectorNode$PathInfo(BlockSource blockSource, NavigatorParameters navigatorParameters, VectorGoal vectorGoal) {
        this.awg = blockSource;
        this.awi = navigatorParameters;
        this.awh = vectorGoal;
    }
}

