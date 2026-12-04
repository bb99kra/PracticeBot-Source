/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.hpastar;

import com.sheldera.nexusnpc.api.hpastar.HPAGraphNode;

class HPACluster$GraphFrontierNode
implements Comparable<HPACluster$GraphFrontierNode> {
    final float aDj;
    final HPAGraphNode aDk;

    HPACluster$GraphFrontierNode(HPAGraphNode hPAGraphNode, float f2) {
        this.aDk = hPAGraphNode;
        this.aDj = f2;
    }

    public int a(HPACluster$GraphFrontierNode hPACluster$GraphFrontierNode) {
        return Float.compare(this.aDj, hPACluster$GraphFrontierNode.aDj);
    }

    @Override
    public /* synthetic */ int compareTo(Object object) {
        return this.a((HPACluster$GraphFrontierNode)object);
    }
}

