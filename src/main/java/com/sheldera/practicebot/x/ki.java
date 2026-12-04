/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.common.collect.Iterables
 */
package com.sheldera.practicebot.x;

import com.google.common.collect.Iterables;
import com.sheldera.nexusnpc.api.astar.Agent;
import com.sheldera.nexusnpc.api.astar.Plan;
import com.sheldera.practicebot.x.kk;
import com.sheldera.practicebot.x.kv;

class ki
implements Plan {
    private int index = 0;
    private final kv[] bvv;

    public ki(Iterable<kk> iterable) {
        this.bvv = (kv[])Iterables.toArray((Iterable)Iterables.transform(iterable, kk2 -> kk2.bvx), kv.class);
    }

    public kv rQ() {
        return this.bvv[this.index];
    }

    @Override
    public boolean jY() {
        return this.index >= this.bvv.length;
    }

    @Override
    public void a(Agent agent) {
        ++this.index;
    }
}

