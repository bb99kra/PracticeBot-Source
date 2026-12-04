/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.hpastar;

class HPACluster$IntraFrontierNode
implements Comparable<HPACluster$IntraFrontierNode> {
    final float aDl;
    final int aDm;
    final int aDn;
    final int aDo;

    HPACluster$IntraFrontierNode(int n2, int n3, int n4, float f2) {
        this.aDm = n2;
        this.aDn = n3;
        this.aDo = n4;
        this.aDl = f2;
    }

    public int a(HPACluster$IntraFrontierNode hPACluster$IntraFrontierNode) {
        return Float.compare(this.aDl, hPACluster$IntraFrontierNode.aDl);
    }

    @Override
    public /* synthetic */ int compareTo(Object object) {
        return this.a((HPACluster$IntraFrontierNode)object);
    }
}

