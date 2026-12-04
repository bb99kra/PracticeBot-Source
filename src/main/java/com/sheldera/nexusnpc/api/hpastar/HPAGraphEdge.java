/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.hpastar;

import com.sheldera.nexusnpc.api.hpastar.HPAGraphEdge$EdgeType;
import com.sheldera.nexusnpc.api.hpastar.HPAGraphNode;

public class HPAGraphEdge {
    final HPAGraphNode aEf;
    final HPAGraphNode aEg;
    final HPAGraphEdge$EdgeType aEh;
    final float aEi;

    public HPAGraphEdge(HPAGraphNode hPAGraphNode, HPAGraphNode hPAGraphNode2, HPAGraphEdge$EdgeType hPAGraphEdge$EdgeType, float f2) {
        this.aEf = hPAGraphNode;
        this.aEg = hPAGraphNode2;
        this.aEh = hPAGraphEdge$EdgeType;
        this.aEi = f2;
    }
}

