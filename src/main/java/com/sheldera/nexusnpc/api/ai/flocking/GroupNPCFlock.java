/*
 * Decompiled with CFR 0.152.
 */
package com.sheldera.nexusnpc.api.ai.flocking;

import com.sheldera.nexusnpc.api.ai.flocking.NPCFlock;
import com.sheldera.nexusnpc.api.npc.NPC;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

public class GroupNPCFlock
implements NPCFlock {
    private final List<NPC> apH = new ArrayList<NPC>();
    private final double radius;

    public GroupNPCFlock(Iterable<NPC> iterable, double d2) {
        this.radius = d2;
    }

    @Override
    public Collection<NPC> z(NPC nPC) {
        if (this.radius < 0.0) {
            return this.apH;
        }
        return this.apH.stream().filter(nPC2 -> nPC.nr().getWorld() == nPC2.nr().getWorld() && nPC2.nr().distance(nPC.nr()) < this.radius).collect(Collectors.toList());
    }

    public List<NPC> jp() {
        return this.apH;
    }

    public static GroupNPCFlock b(Iterable<NPC> iterable) {
        return new GroupNPCFlock(iterable, -1.0);
    }

    public static GroupNPCFlock a(Iterable<NPC> iterable, double d2) {
        return new GroupNPCFlock(iterable, d2);
    }
}

