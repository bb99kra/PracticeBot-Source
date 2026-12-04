/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Maps
 */
package com.sheldera.nexusnpc.api.astar;

import com.google.common.collect.Maps;
import com.sheldera.nexusnpc.api.astar.AStarNode;
import com.sheldera.nexusnpc.api.astar.AStarStorage;
import com.sheldera.practicebot.x.nL;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.function.Supplier;

public class SimpleAStarStorage
implements AStarStorage {
    private final Map<AStarNode, Float> atr = Maps.newHashMapWithExpectedSize((int)512);
    private final Map<AStarNode, Float> ats = Maps.newHashMapWithExpectedSize((int)128);
    private final Queue<AStarNode> att = new PriorityQueue<AStarNode>(128);
    public static final Supplier<AStarStorage> atu;
    private static final /* synthetic */ String atv;
    private static final /* synthetic */ String atw;
    private static final /* synthetic */ String atx;

    @Override
    public void e(AStarNode aStarNode) {
        this.ats.remove(aStarNode);
        this.atr.put(aStarNode, Float.valueOf(aStarNode.atf));
    }

    @Override
    public AStarNode jR() {
        return this.att.peek();
    }

    @Override
    public void f(AStarNode aStarNode) {
        this.att.offer(aStarNode);
        this.ats.put(aStarNode, Float.valueOf(aStarNode.atf));
        this.atr.remove(aStarNode);
    }

    @Override
    public AStarNode jX() {
        return this.att.poll();
    }

    @Override
    public boolean g(AStarNode aStarNode) {
        Float f2;
        Float f3 = this.ats.get(aStarNode);
        if (f3 != null && f3.floatValue() > aStarNode.atf) {
            this.ats.remove(aStarNode);
            f3 = null;
        }
        if ((f2 = this.atr.get(aStarNode)) != null && f2.floatValue() > aStarNode.atf) {
            this.atr.remove(aStarNode);
            f2 = null;
        }
        return f2 == null && f3 == null;
    }

    public String toString() {
        return atv + this.atr + atw + this.ats + atx;
    }

    static {
        atv = nL.h("K1qHVDGltK0Jrsos1YAIflYet4CvospW02tK", 1327352822);
        atw = nL.h("tElDqSQkTw==", -80288382);
        atx = nL.h("PA==", 965831700);
        atu = SimpleAStarStorage::new;
    }
}

