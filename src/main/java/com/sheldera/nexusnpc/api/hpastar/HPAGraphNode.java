/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.bukkit.util.Vector
 */
package com.sheldera.nexusnpc.api.hpastar;

import com.sheldera.nexusnpc.api.hpastar.HPAGraphEdge;
import com.sheldera.nexusnpc.api.hpastar.HPAGraphEdge$EdgeType;
import com.sheldera.practicebot.x.nL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.bukkit.util.Vector;

public class HPAGraphNode {
    final List<List<HPAGraphEdge>> aEj = new ArrayList<List<HPAGraphEdge>>();
    final int aEk;
    final int aEl;
    final int aEm;
    private static final /* synthetic */ String aEn;

    public HPAGraphNode(int n2, int n3, int n4) {
        this.aEk = n2;
        this.aEl = n3;
        this.aEm = n4;
    }

    public void a(int n2, HPAGraphNode hPAGraphNode, HPAGraphEdge$EdgeType hPAGraphEdge$EdgeType, float f2) {
        while (n2 >= this.aEj.size()) {
            this.aEj.add(new ArrayList());
        }
        while (n2 >= hPAGraphNode.aEj.size()) {
            hPAGraphNode.aEj.add(new ArrayList());
        }
        this.aEj.get(n2).add(new HPAGraphEdge(this, hPAGraphNode, hPAGraphEdge$EdgeType, f2));
        hPAGraphNode.aEj.get(n2).add(new HPAGraphEdge(hPAGraphNode, this, hPAGraphEdge$EdgeType, f2));
    }

    public double d(HPAGraphNode hPAGraphNode) {
        int n2 = this.aEk - hPAGraphNode.aEk;
        int n3 = this.aEl - hPAGraphNode.aEl;
        int n4 = this.aEm - hPAGraphNode.aEm;
        return Math.sqrt(n2 * n2 + n3 * n3 + n4 * n4);
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || this.getClass() != object.getClass()) {
            return false;
        }
        HPAGraphNode hPAGraphNode = (HPAGraphNode)object;
        return this.aEk == hPAGraphNode.aEk && this.aEl == hPAGraphNode.aEl && this.aEm == hPAGraphNode.aEm;
    }

    public List<HPAGraphEdge> M(int n2) {
        if (n2 >= this.aEj.size()) {
            return Collections.emptyList();
        }
        return this.aEj.get(n2);
    }

    public int hashCode() {
        return 31 * (31 * (31 + this.aEk) + this.aEl) + this.aEm;
    }

    public String toString() {
        return this.aEk + aEn + this.aEl + aEn + this.aEm;
    }

    public Vector mR() {
        return new Vector(this.aEk, this.aEl, this.aEm);
    }

    static {
        aEn = nL.h("qw==", 319182726);
    }
}

