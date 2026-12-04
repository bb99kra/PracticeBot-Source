/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap
 *  org.bukkit.util.Vector
 */
package com.sheldera.nexusnpc.api.astar;

import com.sheldera.nexusnpc.api.astar.AStarNode;
import com.sheldera.nexusnpc.api.astar.AStarStorage;
import com.sheldera.nexusnpc.api.astar.pathfinder.VectorNode;
import com.sheldera.practicebot.x.nL;
import it.unimi.dsi.fastutil.longs.Long2FloatOpenHashMap;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.function.Supplier;
import org.bukkit.util.Vector;

public class PackedAStarStorage
implements AStarStorage {
    private final Long2FloatOpenHashMap atj = new Long2FloatOpenHashMap();
    private final Long2FloatOpenHashMap atk = new Long2FloatOpenHashMap();
    private final Queue<AStarNode> atl = new PriorityQueue<AStarNode>(128);
    public static final Supplier<AStarStorage> atm;
    private static final float atn = 1.0f;
    private static final /* synthetic */ String ato;
    private static final /* synthetic */ String atp;
    private static final /* synthetic */ String atq;

    @Override
    public void e(AStarNode aStarNode) {
        long l2 = this.a((VectorNode)aStarNode);
        this.atk.remove(l2);
        this.atj.put(l2, aStarNode.atf);
    }

    @Override
    public AStarNode jR() {
        return this.atl.peek();
    }

    @Override
    public void f(AStarNode aStarNode) {
        long l2 = this.a((VectorNode)aStarNode);
        this.atl.offer(aStarNode);
        this.atk.put(l2, aStarNode.atf);
        this.atj.remove(l2);
    }

    private long a(VectorNode vectorNode) {
        Vector vector = vectorNode.ke();
        return ((long)vector.getBlockX() & 0x3FFFFFFL) << 38 | ((long)vector.getBlockZ() & 0x3FFFFFFL) << 12 | (long)vector.getBlockY() & 0xFFFL;
    }

    @Override
    public AStarNode jX() {
        return this.atl.poll();
    }

    @Override
    public boolean g(AStarNode aStarNode) {
        float f2;
        long l2 = this.a((VectorNode)aStarNode);
        float f3 = this.atk.get(l2);
        if (f3 - 1.0f > aStarNode.atf) {
            this.atk.remove(l2);
            f3 = 0.0f;
        }
        if ((f2 = this.atj.get(l2)) - 1.0f > aStarNode.atf) {
            this.atj.remove(l2);
            f2 = 0.0f;
        }
        return f2 == 0.0f && f3 == 0.0f;
    }

    public String toString() {
        return ato + this.atj + atp + this.atk + atq;
    }

    static {
        ato = nL.h("czK+CvB8Pla21o+xp5t/P7KwphtBVpXmj3RQ", 1250091599);
        atp = nL.h("i5g8+GszMg==", -948595207);
        atq = nL.h("EQ==", -2117074706);
        atm = PackedAStarStorage::new;
    }
}

