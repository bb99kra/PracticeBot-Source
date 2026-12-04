/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.astar;

import com.sheldera.nexusnpc.api.astar.Plan;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public abstract class AStarNode
implements Comparable<AStarNode> {
    float atf;
    float atg;
    AStarNode ath;
    List<AStarNode> ati;

    public AStarNode(AStarNode aStarNode) {
        this.ath = aStarNode;
    }

    public abstract Plan jS();

    public int d(AStarNode aStarNode) {
        return Float.compare(this.atf + this.atg, aStarNode.atf + aStarNode.atg);
    }

    public abstract boolean equals(Object var1);

    public abstract Iterable<AStarNode> jT();

    protected AStarNode jU() {
        return this.ath;
    }

    protected float jV() {
        return this.atf + this.atg;
    }

    public abstract int hashCode();

    protected <T extends AStarNode> Iterable<T> jW() {
        if (this.ati != null) {
            return this.ati;
        }
        this.ati = new ArrayList<AStarNode>();
        AStarNode aStarNode = this;
        while (aStarNode != null) {
            this.ati.add(aStarNode);
            aStarNode = aStarNode.ath;
        }
        Collections.reverse(this.ati);
        return this.ati;
    }

    @Override
    public /* synthetic */ int compareTo(Object object) {
        return this.d((AStarNode)object);
    }
}

