/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.hpastar;

import com.sheldera.nexusnpc.api.hpastar.HPAGraphEdge;
import com.sheldera.nexusnpc.api.hpastar.HPAGraphNode;
import com.sheldera.practicebot.x.nL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class HPAGraphAStarNode
implements Comparable<HPAGraphAStarNode> {
    private final HPAGraphEdge aEb;
    float atf;
    float atg;
    final HPAGraphNode aEc;
    HPAGraphAStarNode aEd;
    private static final /* synthetic */ String aEe;

    public HPAGraphAStarNode(HPAGraphNode hPAGraphNode, HPAGraphEdge hPAGraphEdge) {
        this.aEc = hPAGraphNode;
        this.aEb = hPAGraphEdge;
    }

    public int a(HPAGraphAStarNode hPAGraphAStarNode) {
        return Float.compare(this.atf + this.atg, hPAGraphAStarNode.atf + hPAGraphAStarNode.atg);
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || this.getClass() != object.getClass()) {
            return false;
        }
        HPAGraphAStarNode hPAGraphAStarNode = (HPAGraphAStarNode)object;
        return this.aEc.aEk == hPAGraphAStarNode.aEc.aEk && this.aEc.aEl == hPAGraphAStarNode.aEc.aEl && this.aEc.aEm == hPAGraphAStarNode.aEc.aEm;
    }

    public int hashCode() {
        return 31 * (31 * (31 + this.aEc.aEk) + this.aEc.aEl) + this.aEc.aEm;
    }

    HPAGraphEdge mP() {
        return this.aEb;
    }

    public List<HPAGraphAStarNode> mQ() {
        ArrayList<HPAGraphAStarNode> arrayList = new ArrayList<HPAGraphAStarNode>();
        HPAGraphAStarNode hPAGraphAStarNode = this;
        while (hPAGraphAStarNode != null) {
            arrayList.add(hPAGraphAStarNode);
            hPAGraphAStarNode = hPAGraphAStarNode.aEd;
        }
        Collections.reverse(arrayList);
        return arrayList;
    }

    public String toString() {
        return (this.aEb != null ? this.aEb.aEf.toString() : "") + aEe + this.aEc.toString();
    }

    @Override
    public /* synthetic */ int compareTo(Object object) {
        return this.a((HPAGraphAStarNode)object);
    }

    static {
        aEe = nL.h("mZo=", 414166258);
    }
}

