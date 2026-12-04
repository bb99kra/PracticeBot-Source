/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.astar.AStarNode;
import com.sheldera.nexusnpc.api.astar.Plan;
import com.sheldera.practicebot.x.ab;
import com.sheldera.practicebot.x.ac;
import com.sheldera.practicebot.x.kf;
import com.sheldera.practicebot.x.ki;
import com.sheldera.practicebot.x.kv;
import com.sheldera.practicebot.x.nL;
import java.util.ArrayList;
import java.util.Objects;

class kk
extends AStarNode {
    final kv bvx;
    final /* synthetic */ kf bvy;
    private static final /* synthetic */ String bvz;
    private static final /* synthetic */ String bvA;

    public kk(kf kf2, kk kk2, kv kv2) {
        this.bvy = kf2;
        super(kk2);
        this.bvx = kv2;
    }

    @Override
    public Plan jS() {
        return new ki(this.jW());
    }

    public double e(kv kv2) {
        return this.bvx.e(kv2);
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || this.getClass() != object.getClass()) {
            return false;
        }
        kk kk2 = (kk)object;
        return Objects.equals(this.bvx, kk2.bvx);
    }

    @Override
    public Iterable<AStarNode> jT() {
        ac<kv> ac2 = this.jU() == null ? this.bvy.buO : this.bvy.buP;
        ab<kv> ab2 = ac2.b(this.bvy.buM == -1.0f ? (double)this.bvy.npc.jn().iI().jf() : (double)this.bvy.buM, this.bvx.getLocation().getBlockX(), this.bvx.getLocation().getBlockY(), this.bvx.getLocation().getBlockZ());
        ArrayList<AStarNode> arrayList = new ArrayList<AStarNode>();
        ab2.forEachRemaining(kv2 -> arrayList.add(new kk(this.bvy, this, (kv)kv2)));
        return arrayList;
    }

    @Override
    public int hashCode() {
        return 31 + (this.bvx == null ? 0 : this.bvx.hashCode());
    }

    public String toString() {
        return bvz + this.bvx + bvA;
    }

    static {
        bvz = nL.h("XAAoEViztTok+fvv", -610458366);
        bvA = nL.h("nQ==", 1342468675);
    }
}

