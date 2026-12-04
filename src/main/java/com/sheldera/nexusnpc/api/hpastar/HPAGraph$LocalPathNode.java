/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.hpastar;

class HPAGraph$LocalPathNode
implements Comparable<HPAGraph$LocalPathNode> {
    final float aDV;
    final float aDW;
    final HPAGraph$LocalPathNode aDX;
    final int aDY;
    final int aDZ;
    final int aEa;

    HPAGraph$LocalPathNode(int n2, int n3, int n4, float f2, float f3, HPAGraph$LocalPathNode hPAGraph$LocalPathNode) {
        this.aDY = n2;
        this.aDZ = n3;
        this.aEa = n4;
        this.aDV = f2;
        this.aDW = f3;
        this.aDX = hPAGraph$LocalPathNode;
    }

    public int a(HPAGraph$LocalPathNode hPAGraph$LocalPathNode) {
        return Float.compare(this.aDV + this.aDW, hPAGraph$LocalPathNode.aDV + hPAGraph$LocalPathNode.aDW);
    }

    @Override
    public /* synthetic */ int compareTo(Object object) {
        return this.a((HPAGraph$LocalPathNode)object);
    }
}

