/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.astar.AStarGoal;
import com.sheldera.nexusnpc.api.astar.AStarNode;
import com.sheldera.practicebot.x.kk;
import com.sheldera.practicebot.x.kv;

class kj
implements AStarGoal<kk> {
    private final kv bvw;

    public kj(kv kv2) {
        this.bvw = kv2;
    }

    @Override
    public float a(kk kk2, kk kk3) {
        return (float)kk2.e(kk3.bvx);
    }

    @Override
    public float b(kk kk2) {
        return this.c(kk2);
    }

    public float c(kk kk2) {
        return (float)kk2.e(this.bvw);
    }

    public boolean d(kk kk2) {
        return kk2.bvx.equals(this.bvw);
    }

    @Override
    public /* synthetic */ boolean c(AStarNode aStarNode) {
        return this.d((kk)aStarNode);
    }

    @Override
    public /* synthetic */ float b(AStarNode aStarNode) {
        return this.c((kk)aStarNode);
    }

    @Override
    public /* synthetic */ float a(AStarNode aStarNode) {
        return this.b((kk)aStarNode);
    }
}

