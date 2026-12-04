/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.practicebot.x;

import com.sheldera.nexusnpc.api.ai.tree.Behavior;
import com.sheldera.nexusnpc.api.ai.tree.BehaviorStatus;
import com.sheldera.practicebot.x.kf;
import com.sheldera.practicebot.x.ki;
import com.sheldera.practicebot.x.kj;
import com.sheldera.practicebot.x.kk;
import com.sheldera.practicebot.x.kv;
import com.sheldera.practicebot.x.lp;

class kh
implements Behavior {
    private ki bvs;
    private kv bvt;
    final /* synthetic */ kf bvu;

    kh(kf kf2) {
        this.bvu = kf2;
    }

    public void rT() {
        if (this.bvs == null) {
            return;
        }
        this.reset();
        if (this.bvu.npc.jn().isNavigating()) {
            this.bvu.npc.jn().cancelNavigation();
        }
    }

    @Override
    public void reset() {
        this.bvs = null;
        this.bvt = null;
    }

    @Override
    public BehaviorStatus run() {
        if (this.bvs != null && this.bvs.jY()) {
            this.bvt.by(this.bvu.npc);
            this.bvs = null;
        }
        if (this.bvs == null) {
            return BehaviorStatus.SUCCESS;
        }
        if (this.bvu.npc.jn().isNavigating()) {
            return BehaviorStatus.RUNNING;
        }
        kv kv2 = this.bvs.rQ();
        this.bvu.npc.jn().setTarget(lp.g(kv2.getLocation().getBlock()));
        this.bvu.npc.jn().iK().a(cancelReason -> {
            if (this.bvs != null) {
                this.bvs.a(this.bvu.npc);
            }
        });
        return BehaviorStatus.RUNNING;
    }

    @Override
    public boolean shouldExecute() {
        if (this.bvu.apl || this.bvu.buL.size() == 0 || !this.bvu.npc.nv() || this.bvu.npc.jn().isNavigating()) {
            return false;
        }
        this.bvt = this.bvu.buL.get(lp.sW().nextInt(this.bvu.buL.size()));
        if (!this.bvt.getLocation().getWorld().equals((Object)this.bvu.npc.jw().getWorld())) {
            this.bvt = null;
            return false;
        }
        this.bvs = kf.buQ.c(new kj(this.bvt), new kk(this.bvu, null, new kv(this.bvu.npc.nr())));
        return this.bvs != null;
    }
}

